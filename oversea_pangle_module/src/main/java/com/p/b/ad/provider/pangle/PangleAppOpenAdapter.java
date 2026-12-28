package com.p.b.ad.provider.pangle;

import android.app.Activity;
import android.content.Context;

//import com.bytedance.sdk.openadsdk.api.model.PAGAdEcpmInfo;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadCallback;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.p.b.ad.action.AdActionListener;
import com.p.b.ad.core.AdCapabilities;
import com.p.b.ad.core.AdError;
import com.p.b.ad.core.AdSlot;
import com.p.b.ad.core.LoadPolicy;
import com.p.b.pl223.hhoosstt.GAdBase;
import com.p.b.pl223.hhoosstt.NConst;

/** Pangle App Open Adapter；与 TradPlus Splash 的 ViewGroup 展示方式完全隔离。 */
public final class PangleAppOpenAdapter extends GAdBase {
    private volatile PAGAppOpenAd ad;
    private final PangleRevenueReporter revenueReporter = new PangleRevenueReporter();

    PangleAppOpenAdapter(AdSlot slot, AdCapabilities capabilities) {
        super(slot.getPlacementId(), slot.getProvider(), slot.getFormat(), capabilities, slot.getLoadPolicy());
    }

    @Override
    protected void load(Context context) {
        final long generation = getActiveLoadGeneration();
        final long waterfallGeneration = getActiveWaterfallGeneration();
        Activity activity = PangleActivityUtils.findValidActivity(context);
        if (activity == null) {
            callLoadFail(generation, AdError.invalid(
                    AdError.Stage.LOAD, "Pangle App Open 加载缺少有效 Activity"));
            return;
        }
        PAGAppOpenRequest request = new PAGAppOpenRequest();
        PAGAppOpenAd.loadAd(getPlacementId(), request, new PAGAppOpenAdLoadCallback() {
            @Override public void onError(PAGErrorModel error) {
                AdError adError = PangleMapper.error(error, AdError.Stage.LOAD);
                // 终态失败层桥在前：错误码进 layer_error_code_counts，attempt 自动补记。
                onWaterfallLayerFailed(waterfallGeneration, adError, PangleMapper.syntheticLayer());
                callLoadFail(generation, adError);
            }

            @Override public void onAdLoaded(PAGAppOpenAd loadedAd) {
                if (!isActiveLoadGeneration(generation)) return;
                 if (loadedAd == null) {
                    AdError adError = AdError.invalid(
                            AdError.Stage.LOAD, "Pangle App Open 返回空广告");
                    onWaterfallLayerFailed(waterfallGeneration, adError, PangleMapper.syntheticLayer());
                    callLoadFail(generation, adError);
                    return;
                }
                ad = loadedAd;
                revenueReporter.onAdLoaded(loadedAd);
                // 终态成功层桥在前：胜出网络先进层记录再报成功。
                onWaterfallLayerLoaded(PangleMapper.winLayerOrNullSafety(loadedAd));
                callLoadSuccess(generation);
            }
        });
    }

    @Override
    public boolean isReady() {
        PAGAppOpenAd current = ad;
        boolean ready = current != null && current.isReady();
        if (ready) markReadyFromProvider();
        return ready;
    }

    @Override
    public void show(Activity activity, AdActionListener listener) {
        PAGAppOpenAd current = ad;
        if (!isReady()) {
            rejectShow(listener, AdError.invalid(AdError.Stage.SHOW, "App Open 广告未就绪"));
            return;
        }
        if (!beginShow(listener)) return;
        if (!PangleActivityUtils.isValid(activity) || current == null) {
            callShowFail(AdError.invalid(AdError.Stage.SHOW, "Activity 或 App Open 广告未就绪"));
            return;
        }
        current.setAdInteractionCallback(new PAGAppOpenAdInteractionCallback() {
            @Override public void onAdShowed() {
                callAdShow(PangleMapper.metadata(current, getAdFormat(), getPlacementId()));
            }
            @Override public void onAdClicked() {
                callAdClicked(PangleMapper.metadata(current, getAdFormat(), getPlacementId()));
            }
            @Override public void onAdDismissed() {
                if (getLoadPolicy() == LoadPolicy.MANUAL_SINGLE_USE) ad = null;
                revenueReporter.clear(current);
                callAdClose();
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

    @Override protected int getType() { return NConst.SPLASH; }

    @Override
    public void onDestory() {
        super.onDestory();
        ad = null;
        revenueReporter.clear();
    }
}
