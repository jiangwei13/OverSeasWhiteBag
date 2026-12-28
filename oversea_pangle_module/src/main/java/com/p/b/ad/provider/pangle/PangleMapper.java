package com.p.b.ad.provider.pangle;

import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.p.b.ad.core.AdError;
import com.p.b.ad.core.AdFormat;
import com.p.b.ad.core.AdMetadata;
import com.p.b.ad.core.AdProviderId;
import com.p.b.ad.core.AdRevenue;
import com.p.b.ad.core.AdWaterfallLayer;

import android.os.SystemClock;
import java.util.Map;

/**
 * Pangle SDK 对象到中立模型的唯一转换边界。
 *
 * Pangle 8.4 移除了 PAGAdEcpmInfo / PAGRevenueInfo 等收益回调模型，
 * 收益相关映射改为不可用，胜出层仅保留可安全读取的诊断信息。
 */
final class PangleMapper {
    /** Pangle 单终态回调下合成层的网络名：代表「pangle 整体」这一真实事实。 */
    private static final String SYNTHETIC_SOURCE_NAME = "pangle";

    private PangleMapper() {
    }

    static AdError error(int code, String message, AdError.Stage stage) {
        AdError.Category category;
        if (code == 98764 || code == 10002 || code == 10003) {
            category = AdError.Category.NETWORK;
        } else if (code == 20001 || code == 20002) {
            category = AdError.Category.NO_FILL;
        } else if (code == 10000 || code == 4000 || code == 10004) {
            category = AdError.Category.INVALID_REQUEST;
        } else {
            category = AdError.Category.SDK;
        }
        return new AdError(stage, category, String.valueOf(code), message);
    }

    static AdError error(PAGErrorModel error, AdError.Stage stage) {
        if (error == null) {
            // Pangle 内部失败（bidding/内部超时）可能回调 onError(null)。
            // 错误原因 SDK 不透出，但回调到达时序是真实事实：与事件公共参数
            // 的 boot_elapsed 联用可区分「秒回失败」与「长时间无响应超时」。
            return new AdError(
                    stage,
                    AdError.Category.UNKNOWN,
                    "unknown",
                    "onError(null) callback@elapsed=" + SystemClock.elapsedRealtime());
        }
        return error(error.getErrorCode(), error.getErrorMessage(), stage);
    }

    // ----------------------------- waterfall 终态层映射 -----------------------------

    /** 加载成功时的胜出层：8.4 无 PAGAdEcpmInfo，退化为合成层。 */
    static AdWaterfallLayer winLayer(PangleAd ad) {
        return syntheticLayer();
    }

    /** 加载失败时的合成层：Pangle 单终态回调，失败前无逐层信息，用 pangle 整体记录事实。 */
    static AdWaterfallLayer syntheticLayer() {
        return new AdWaterfallLayer(
                0,
                SYNTHETIC_SOURCE_NAME,
                "",
                "",
                "",
                "",
                true,
                false);
    }

    /** 胜出层信息读取的 null/异常安全包装：拿不到时退化为合成层，不阻塞成功主链。 */
    static AdWaterfallLayer winLayerOrNullSafety(PangleAd ad) {
        if (ad == null) {
            return syntheticLayer();
        }
        try {
            return winLayer(ad);
        } catch (RuntimeException ignored) {
            // 胜出层信息可能尚未准备好，退化为合成层。
            return syntheticLayer();
        }
    }

    static AdMetadata metadata(PangleAd ad, AdFormat format, String placementId) {
        AdMetadata.Builder builder = baseMetadata(format, placementId);
        if (ad == null) return builder.build();
        try {
            Map<String, Object> extras = ad.getMediaExtraInfo();
            if (extras != null) {
                // SDK 未承诺这些字段的业务语义，只作为诊断附加值保留。
                for (Map.Entry<String, Object> entry : extras.entrySet()) {
                    Object value = entry.getValue();
                    if (value instanceof String || value instanceof Number || value instanceof Boolean) {
                        builder.extra(entry.getKey(), value);
                    }
                }
            }
        } catch (RuntimeException ignored) {
            // 元数据是可选能力，读取失败不能影响展示主链。
        }
        return builder.build();
    }

    /** Pangle 8.4 无收益回调模型，统一返回不可用。 */
    static AdRevenue revenue(PangleAd ad, AdFormat format, String placementId) {
        AdMetadata metadata = metadata(ad, format, placementId);
        return AdRevenue.unavailable(metadata, "pangle_8_4_no_ecpm_info");
    }

    private static AdMetadata.Builder baseMetadata(AdFormat format, String placementId) {
        return AdMetadata.builder(AdProviderId.PANGLE, format, placementId);
    }
}
