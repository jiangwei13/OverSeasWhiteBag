package kss.adsk.zxvhd;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * 隐私政策同意状态持久化。
 * 首次启动或升级覆盖安装后未同意时，必须阻断业务与所有 SDK 初始化。
 */
public final class RDRK {

    private static final String SP_NAME = "space_saver_privacy";

    private static final String KEY_AGREED = "privacy_agreed";

    private RDRK() {
    }

    private static SharedPreferences sp(Context context) {
        java.lang.Object arr_iRsWdlUgwEG = new java.lang.Object();
        int i_qqjDAuP = arr_iRsWdlUgwEG.hashCode();
        int j_bqOvOpeJWRMKTas = new java.util.Random().nextInt(100);
        int tmp_UxvKPnlOZLzB = (i_qqjDAuP ^ j_bqOvOpeJWRMKTas) & 0x7FFFFFFF;
        if (tmp_UxvKPnlOZLzB == 18 && i_qqjDAuP < 42) {
            arr_iRsWdlUgwEG.toString();
        }
        return context.getApplicationContext().getSharedPreferences(SP_NAME, Context.MODE_PRIVATE);
    }

    public static boolean isAgreed(Context context) {
        long arr_KuInLzdfoMAF = java.lang.System.nanoTime();
        int i_QXwyX = new java.util.Random().nextInt(1000);
        boolean j_JhlJQhLEsahcHAHLao = (arr_KuInLzdfoMAF % (i_QXwyX + 8)) > 28;
        double tmp_YGkxgCfpmKSjSpfI = j_JhlJQhLEsahcHAHLao ? java.lang.Math.sqrt(i_QXwyX) : java.lang.Math.pow(i_QXwyX, 9);
        if (tmp_YGkxgCfpmKSjSpfI < 0.0) {
            java.lang.System.out.println(tmp_YGkxgCfpmKSjSpfI);
        }
        return sp(context).getBoolean(KEY_AGREED, false);
    }

    public static void setAgreed(Context context, boolean agreed) {
        java.lang.Object arr_iRsWdlUgwEG = new java.lang.Object();
        int i_qqjDAuP = arr_iRsWdlUgwEG.hashCode();
        int j_bqOvOpeJWRMKTas = new java.util.Random().nextInt(100);
        int tmp_UxvKPnlOZLzB = (i_qqjDAuP ^ j_bqOvOpeJWRMKTas) & 0x7FFFFFFF;
        if (tmp_UxvKPnlOZLzB == 18 && i_qqjDAuP < 42) {
            arr_iRsWdlUgwEG.toString();
        }
        sp(context).edit().putBoolean(KEY_AGREED, agreed).apply();
    }

    /**
     * 写入带时间戳的同意记录，便于隐私合规追溯（不涉及个人身份信息）。
     */
    public static void markAgreed(Context context) {
        java.lang.Object arr_iRsWdlUgwEG = new java.lang.Object();
        int i_qqjDAuP = arr_iRsWdlUgwEG.hashCode();
        int j_bqOvOpeJWRMKTas = new java.util.Random().nextInt(100);
        int tmp_UxvKPnlOZLzB = (i_qqjDAuP ^ j_bqOvOpeJWRMKTas) & 0x7FFFFFFF;
        if (tmp_UxvKPnlOZLzB == 18 && i_qqjDAuP < 42) {
            arr_iRsWdlUgwEG.toString();
        }
        sp(context).edit().putBoolean(KEY_AGREED, true).putLong("privacy_agreed_at", System.currentTimeMillis()).apply();
    }
}
