package com.p.b.ad.provider.pangle;

import android.app.Application;
import android.text.TextUtils;

import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.p.b.ad.core.AdCapabilities;
import com.p.b.ad.core.AdError;
import com.p.b.ad.core.AdFormat;
import com.p.b.ad.core.AdProviderId;
import com.p.b.ad.core.LoadPolicy;
import com.p.b.ad.provider.AdAdapterFactory;
import com.p.b.ad.provider.AdProviderInitCallback;
import com.p.b.ad.provider.AdProviderSettings;
import com.p.b.ad.provider.AdSdkProvider;
import com.p.b.common.LogUtil;

import java.util.ArrayList;
import java.util.List;

/** Pangle 一级 Provider（Pangle 8.4 仅保留 PAGSdk，旧 PAGMSdk/PAGMConfig 已移除）。 */
public final class PangleProvider implements AdSdkProvider {
    private static final String TAG = "AD_LOG_PangleProvider";
    /** 官方素材通常按一小时有效，Repository 提前十分钟淘汰以避免临界展示。 */
    private static final long CACHE_TTL_MS = 50L * 60L * 1000L;

    private final PangleAdapterFactory adapterFactory = new PangleAdapterFactory(this);
    private final Object initLock = new Object();
    private final List<AdProviderInitCallback> pendingInitCallbacks = new ArrayList<>();

    private volatile boolean initialized;
    private boolean initializing;
    private long initGeneration;

    @Override
    public AdProviderId getId() {
        return AdProviderId.PANGLE;
    }

    @Override
    public void initialize(
            Application application,
            AdProviderSettings settings,
            AdProviderInitCallback callback) {
        if (application == null || settings == null || !settings.hasAppId()) {
            notifyFailed(callback, AdError.invalid(AdError.Stage.CONFIG, "Pangle app_id 缺失"));
            return;
        }

        long generation = 0L;
        boolean startInitialization = false;
        boolean completeImmediately = false;
        synchronized (initLock) {
            if (callback != null) pendingInitCallbacks.add(callback);
            if (initialized && PAGSdk.isInitSuccess()) {
                completeImmediately = true;
            } else if (initializing) {
                return;
            } else {
                initializing = true;
                initialized = false;
                generation = ++initGeneration;
                startInitialization = true;
            }
        }

        if (completeImmediately) {
            LogUtil.d(TAG, "Pangle 已初始化，version=" + PAGSdk.getSDKVersion());
            completeInitializationSuccess();
            return;
        }
        if (startInitialization) startInitialization(application, settings, generation);
    }

    private void startInitialization(
            Application application,
            AdProviderSettings settings,
            long generation) {
        try {
            PAGConfig.Builder builder = new PAGConfig.Builder()
                    .appId(settings.getAppId())
                    .debugLog(settings.isDebugLog())
                    .supportMultiProcess(settings.isSupportMultiProcess());
            // Pangle 8.4 的 PAGConfig 不再有 setGDPRConsent，只有 PAConsent。
            if (settings.getPaConsent() != null) {
                builder.setPAConsent(settings.getPaConsent());
            }
            if (!TextUtils.isEmpty(settings.getPackageName())) {
                builder.setPackageName(settings.getPackageName());
            }

            LogUtil.d(TAG, "开始初始化 Pangle，version=" + PAGSdk.getSDKVersion());
            PAGSdk.init(application, builder.build(), new PAGSdk.PAGInitCallback() {
                @Override
                public void success() {
                    LogUtil.d(TAG, "Pangle 初始化成功，version=" + PAGSdk.getSDKVersion());
                    markReady(generation);
                }

                @Override
                public void fail(int code, String message) {
                    AdError mapped = PangleMapper.error(code, message, AdError.Stage.INITIALIZE);
                    LogUtil.e(TAG, "Pangle 初始化失败，code=" + mapped.getProviderCode()
                            + "，message=" + mapped.getProviderMessage());
                    failInitialization(generation, mapped);
                }
            });
        } catch (RuntimeException error) {
            LogUtil.e(TAG, "Pangle 初始化异常：" + error.getMessage(), error);
            failInitialization(generation, AdError.internal(AdError.Stage.INITIALIZE, error));
        }
    }

    private void markReady(long generation) {
        List<AdProviderInitCallback> callbacks = null;
        synchronized (initLock) {
            if (!initializing || generation != initGeneration) return;
            initialized = true;
            initializing = false;
            callbacks = new ArrayList<>(pendingInitCallbacks);
            pendingInitCallbacks.clear();
        }
        notifySuccess(callbacks);
    }

    private void completeInitializationSuccess() {
        List<AdProviderInitCallback> callbacks;
        synchronized (initLock) {
            initializing = false;
            callbacks = new ArrayList<>(pendingInitCallbacks);
            pendingInitCallbacks.clear();
        }
        notifySuccess(callbacks);
    }

    private void failInitialization(long generation, AdError error) {
        List<AdProviderInitCallback> callbacks;
        synchronized (initLock) {
            if (!initializing || generation != initGeneration) return;
            initializing = false;
            initialized = false;
            callbacks = new ArrayList<>(pendingInitCallbacks);
            pendingInitCallbacks.clear();
        }
        for (AdProviderInitCallback callback : callbacks) notifyFailed(callback, error);
    }

    private static void notifySuccess(List<AdProviderInitCallback> callbacks) {
        if (callbacks == null) return;
        for (AdProviderInitCallback callback : callbacks) {
            if (callback != null) callback.onSuccess();
        }
    }

    private static void notifyFailed(AdProviderInitCallback callback, AdError error) {
        if (callback != null) callback.onFailed(error);
    }

    @Override
    public boolean isInitialized() {
        return initialized && PAGSdk.isInitSuccess();
    }

    @Override
    public AdAdapterFactory getAdapterFactory() {
        return adapterFactory;
    }

    @Override
    public AdCapabilities getCapabilities(AdFormat format) {
        return new AdCapabilities(
                format == AdFormat.APP_OPEN,
                // Pangle 无逐层过程回调，但终态结果层（胜出网络/错误码）真实存在，
                // 打开诊断开关后由基类 beginWaterfall 开 generation，适配器桥接终态层。
                true,
                // Pangle 8.4 不再提供 PAGAdEcpmInfo 收益回调，关闭收益能力。
                false,
                format == AdFormat.NATIVE,
                LoadPolicy.MANUAL_SINGLE_USE,
                CACHE_TTL_MS);
    }

    @Override
    public void release() {
        // Pangle 没有公开的进程级 shutdown；Repository 负责释放广告对象和 View 引用。
    }
}
