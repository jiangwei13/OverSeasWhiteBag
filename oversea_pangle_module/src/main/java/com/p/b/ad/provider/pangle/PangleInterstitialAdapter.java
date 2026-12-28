package com.p.b.ad.provider.pangle;

import android.app.Activity;
import android.content.Context;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadCallback;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
//import com.bytedance.sdk.openadsdk.api.model.PAGAdEcpmInfo;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.p.b.ad.action.AdActionListener;
import com.p.b.ad.core.AdCapabilities;
import com.p.b.ad.core.AdError;
import com.p.b.ad.core.AdSlot;
import com.p.b.ad.core.LoadPolicy;
import com.p.b.ad.runtime.AdScenes;
import com.p.b.pl223.hhoosstt.GAdBase;
import com.p.b.pl223.hhoosstt.NConst;

/** Pangle 插屏 Adapter。没有原生 isReady，使用 load 成功后的 Repository 状态。 */
public final class PangleInterstitialAdapter extends GAdBase {
    private volatile PAGInterstitialAd ad;
    private final PangleRevenueReporter revenueReporter = new PangleRevenueReporter();

    PangleInterstitialAdapter(AdSlot slot, AdCapabilities capabilities) {
        super(slot.getPlacementId(), slot.getProvider(), slot.getFormat(), capabilities, slot.getLoadPolicy());
    }

    @Override
    protected void load(Context context) {
        final long generation = getActiveLoadGeneration();
        final long waterfallGeneration = getActiveWaterfallGeneration();
        Activity activity = PangleActivityUtils.findValidActivity(context);
        if (activity == null) {
            callLoadFail(generation, AdError.invalid(
                    AdError.Stage.LOAD, "Pangle 插屏加载缺少有效 Activity"));
            return;
        }
        PAGInterstitialAd.loadAd(
                getPlacementId(),
                new PAGInterstitialRequest(),
                new PAGInterstitialAdLoadCallback() {
                    @Override public void onError(PAGErrorModel error) {
                        AdError adError = PangleMapper.error(error, AdError.Stage.LOAD);
                        // 终态失败层桥在前：recordFailed 自动补 attempted 记录并按
                        // 错误码计入 layer_error_code_counts，随后 callLoadFail 的
                        // snapshot 已含层信息，[41] extra 直出诊断参数。
                        onWaterfallLayerFailed(waterfallGeneration, adError, PangleMapper.syntheticLayer());
                        callLoadFail(generation, adError);
                    }
                    @Override public void onAdLoaded(PAGInterstitialAd loadedAd) {
                        if (!isActiveLoadGeneration(generation)) return;
                        if (loadedAd == null) {
                            AdError adError = AdError.invalid(
                                    AdError.Stage.LOAD, "Pangle 插屏返回空广告");
                            onWaterfallLayerFailed(waterfallGeneration, adError, PangleMapper.syntheticLayer());
                            callLoadFail(generation, adError);
                            return;
                        }
                        ad = loadedAd;
                        revenueReporter.onAdLoaded(loadedAd);
                        // 终态成功层桥在前：胜出网络/ecpm 先进层记录，
                        // callLoadSuccess 内 reportFillSuccess 读到的 snapshot 已含层。
                        onWaterfallLayerLoaded(PangleMapper.winLayerOrNullSafety(loadedAd));
                        callLoadSuccess(generation);
                    }
                });
    }

    @Override public boolean isReady() { return ad != null && isStateReady(); }

    @Override
    public void show(Activity activity, AdActionListener listener) {
        PAGInterstitialAd current = ad;
        if (!isReady()) {
            rejectShow(listener, AdError.invalid(AdError.Stage.SHOW, "插屏广告未就绪"));
            return;
        }
        if (!beginShow(listener)) return;
        if (!PangleActivityUtils.isValid(activity) || current == null) {
            callShowFail(AdError.invalid(AdError.Stage.SHOW, "Activity 或插屏广告未就绪"));
            return;
        }
        current.setAdInteractionCallback(new PAGInterstitialAdInteractionCallback() {
            @Override public void onAdShowed() {
                callAdShow(PangleMapper.metadata(current, getAdFormat(), getPlacementId()));
                String route = getRouteFrom();
                if (AdScenes.TAB.equals(route) || AdScenes.FUNCTION.equals(route) || AdScenes.BACK.equals(route)) {
                    inAppInterAutoClose();
                } else if (!isInside()) {
                    interOrFullAdAutoClose();
                }
            }
            @Override public void onAdClicked() {
                callAdClicked(PangleMapper.metadata(current, getAdFormat(), getPlacementId()));
            }
            @Override public void onAdDismissed() {
                removeRunable();
                boolean sdkManaged = getLoadPolicy() == LoadPolicy.SDK_AUTO_RELOAD;
                if (!sdkManaged) ad = null;
                revenueReporter.clear(current);
                callAdClose();
                // waterfall 广告位只有在显式配置并真机验证后才启用该策略。
                if (sdkManaged) markReadyFromProvider();
            }
            @Override public void onAdShowFailed(PAGErrorModel error) {
                ad = null;
                revenueReporter.clear(current);
                callShowFail(PangleMapper.error(error, AdError.Stage.SHOW));
            }
//            @Override public void onAdReturnRevenue(PAGAdEcpmInfo info) {
//                revenueReporter.onAdReturnRevenue(
//                        current, info, getAdFormat(), getPlacementId());
//            }
        });
        current.show(activity);
    }

    @Override protected int getType() { return NConst.INTER; }

    @Override
    public void onDestory() {
        super.onDestory();
        ad = null;
        revenueReporter.clear();
    }
}
