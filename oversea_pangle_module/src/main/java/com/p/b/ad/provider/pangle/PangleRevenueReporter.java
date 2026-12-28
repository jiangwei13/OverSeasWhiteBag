package com.p.b.ad.provider.pangle;

import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.p.b.common.LogUtil;

/**
 * Pangle 展示收益上报器。
 *
 * Pangle 8.4 已移除 PAGAdEcpmInfo 及 onAdReturnRevenue 回调，
 * 保留空实现以维持各 Adapter 调用点不变；收益能力由 Provider 关闭。
 */
final class PangleRevenueReporter {
    private static final String TAG = "AD_LOG_PangleRevenue";

    void onAdLoaded(PangleAd ad) {
        // Pangle 8.4 无收益回调，无需登记。
    }

    void clear(PangleAd ad) {
        // Pangle 8.4 无收益回调，无需清理。
    }

    void clear() {
        // Pangle 8.4 无收益回调，无需清理。
    }
}
