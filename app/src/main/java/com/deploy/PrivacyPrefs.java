package com.deploy;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * 隐私政策同意状态持久化。
 * 首次启动或升级覆盖安装后未同意时，必须阻断业务与所有 SDK 初始化。
 */
public final class PrivacyPrefs {

    private static final String SP_NAME = "space_saver_privacy";
    private static final String KEY_AGREED = "privacy_agreed";

    private PrivacyPrefs() {
    }

    private static SharedPreferences sp(Context context) {
        return context.getApplicationContext()
                .getSharedPreferences(SP_NAME, Context.MODE_PRIVATE);
    }

    public static boolean isAgreed(Context context) {
        return sp(context).getBoolean(KEY_AGREED, false);
    }

    public static void setAgreed(Context context, boolean agreed) {
        sp(context).edit().putBoolean(KEY_AGREED, agreed).apply();
    }

    /**
     * 写入带时间戳的同意记录，便于隐私合规追溯（不涉及个人身份信息）。
     */
    public static void markAgreed(Context context) {
        sp(context).edit()
                .putBoolean(KEY_AGREED, true)
                .putLong("privacy_agreed_at", System.currentTimeMillis())
                .apply();
    }
}
