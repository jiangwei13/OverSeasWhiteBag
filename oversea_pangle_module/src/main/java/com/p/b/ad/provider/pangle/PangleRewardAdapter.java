package com.p.b.ad.provider.pangle;

import android.app.Activity;
import android.content.Context;

import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.p.b.ad.action.AdActionListener;
import com.p.b.ad.core.AdCapabilities;
import com.p.b.ad.core.AdError;
import com.p.b.ad.core.AdReward;
import com.p.b.ad.core.AdSlot;
import com.p.b.pl223.hhoosstt.GAdBase;
import com.p.b.pl223.hhoosstt.NConst;

/** Pangle 激励视频 Adapter。 */
public final class PangleRewardAdapter extends GAdBase {
    private volatile PAGRewardedAd ad;
    private final PangleRevenueReporter revenueReporter = new PangleRevenueReporter();

    PangleRewardAdapter(AdSlot slot, AdCapabilities capabilities) {
        super(slot.getPlacementId(), slot.getProvider(), slot.getFormat(), capabilities, slot.getLoadPolicy());
    }

    @Override
    protected void load(Context context) {
        final long generation = getActiveLoadGeneration();
        final long waterfallGeneration = getActiveWaterfallGeneration();
        Activity activity = PangleActivityUtils.findValidActivity(context);
        if (activity == null) {
            callLoadFail(generation, AdError.invalid(
                    AdError.Stage.LOAD, "Pangle 激励加载缺少有效 Activity"));
            return;
        }
        PAGRewardedAd.loadAd(
                getPlacementId(),
                new PAGRewardedRequest(),
                new PAGRewardedAdLoadCallback() {
                    @Override public void onError(PAGErrorModel error) {
                        AdError adError = PangleMapper.error(error, AdError.Stage.LOAD);
                        // 终态失败层桥在前：错误码进 layer_error_code_counts，attempt 自动补记。
                        onWaterfallLayerFailed(waterfallGeneration, adError, PangleMapper.syntheticLayer());
                        callLoadFail(generation, adError);
                    }
                    @Override public void onAdLoaded(PAGRewardedAd loadedAd) {
                        if (!isActiveLoadGeneration(generation)) return;
                        if (loadedAd == null) {
                            AdError adError = AdError.invalid(
                                    AdError.Stage.LOAD, "Pangle 激励返回空广告");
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

    @Override public boolean isReady() { return ad != null && isStateReady(); }

    @Override
    public void show(Activity activity, AdActionListener listener) {
        PAGRewardedAd current = ad;
        if (!isReady()) {
            rejectShow(listener, AdError.invalid(AdError.Stage.SHOW, "激励广告未就绪"));
            return;
        }
        if (!beginShow(listener)) return;
        if (!PangleActivityUtils.isValid(activity) || current == null) {
            callShowFail(AdError.invalid(AdError.Stage.SHOW, "Activity 或激励广告未就绪"));
            return;
        }
        current.setAdInteractionCallback(new PAGRewardedAdInteractionCallback() {
            @Override public void onAdShowed() {
                callAdShow(PangleMapper.metadata(current, getAdFormat(), getPlacementId()));
            }
            @Override public void onAdClicked() {
                callAdClicked(PangleMapper.metadata(current, getAdFormat(), getPlacementId()));
            }
            @Override public void onAdDismissed() {
                ad = null;
                revenueReporter.clear(current);
                callAdClose();
            }
            @Override public void onUserEarnedReward(PAGRewardItem item) {
                callRewardEarned(new AdReward(
                        item == null ? null : item.getRewardAmount(),
                        item == null ? "" : item.getRewardName()));
            }
            @Override public void onUserEarnedRewardFail(PAGErrorModel error) {
                callRewardFailed(PangleMapper.error(error, AdError.Stage.REWARD));
            }
            @Override public void onAdShowFailed(PAGErrorModel error) {
                ad = null;
                revenueReporter.clear(current);
                callShowFail(PangleMapper.error(error, AdError.Stage.SHOW));
            }
        });
        current.show(activity);
    }

    @Override protected int getType() { return NConst.REWORD; }

    @Override
    public void onDestory() {
        super.onDestory();
        ad = null;
        revenueReporter.clear();
    }
}
