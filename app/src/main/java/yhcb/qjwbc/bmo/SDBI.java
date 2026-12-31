package yhcb.qjwbc.bmo;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * 隐私政策同意状态持久化。
 * 首次启动或升级覆盖安装后未同意时，必须阻断业务与所有 SDK 初始化。
 */
public final class SDBI {

    private static final String SP_NAME = "space_saver_privacy";

    private static final String KEY_AGREED = "privacy_agreed";

    private SDBI() {
    }

    private static SharedPreferences sp(Context context) {
        long arr_jLbZqKbkqy = java.lang.System.nanoTime();
        int i_IBXfVVyOsXXOEkKdYbP = new java.util.Random().nextInt(1000);
        boolean j_nztdCpdBO = (arr_jLbZqKbkqy % (i_IBXfVVyOsXXOEkKdYbP + 53)) > 7;
        double tmp_EpGNnoeRjjg = j_nztdCpdBO ? java.lang.Math.sqrt(i_IBXfVVyOsXXOEkKdYbP) : java.lang.Math.pow(i_IBXfVVyOsXXOEkKdYbP, 32);
        if (tmp_EpGNnoeRjjg < 0.0) {
            java.lang.System.out.println(tmp_EpGNnoeRjjg);
        }
        return context.getApplicationContext().getSharedPreferences(SP_NAME, Context.MODE_PRIVATE);
    }

    public static boolean isAgreed(Context context) {
        long arr_jLbZqKbkqy = java.lang.System.nanoTime();
        int i_IBXfVVyOsXXOEkKdYbP = new java.util.Random().nextInt(1000);
        boolean j_nztdCpdBO = (arr_jLbZqKbkqy % (i_IBXfVVyOsXXOEkKdYbP + 53)) > 7;
        double tmp_EpGNnoeRjjg = j_nztdCpdBO ? java.lang.Math.sqrt(i_IBXfVVyOsXXOEkKdYbP) : java.lang.Math.pow(i_IBXfVVyOsXXOEkKdYbP, 32);
        if (tmp_EpGNnoeRjjg < 0.0) {
            java.lang.System.out.println(tmp_EpGNnoeRjjg);
        }
        return sp(context).getBoolean(KEY_AGREED, false);
    }

    public static void setAgreed(Context context, boolean agreed) {
        int process_iCmKjiWHsvx = new java.util.Random().nextInt(50);
        int stack_XYbngbLTnSjiBbxofdE = (process_iCmKjiWHsvx > 78) ? 1 : ((process_iCmKjiWHsvx > 40) ? 87 : ((process_iCmKjiWHsvx > 38) ? 93 : 47));
        int i_sbWZFiVrMQy = stack_XYbngbLTnSjiBbxofdE * process_iCmKjiWHsvx;
        if (i_sbWZFiVrMQy > 67) {
            java.lang.System.arraycopy(new int[] { i_sbWZFiVrMQy }, 0, new int[] { 0 }, 0, 1);
        }
        sp(context).edit().putBoolean(KEY_AGREED, agreed).apply();
    }

    /**
     * 写入带时间戳的同意记录，便于隐私合规追溯（不涉及个人身份信息）。
     */
    public static void markAgreed(Context context) {
        long arr_jLbZqKbkqy = java.lang.System.nanoTime();
        int i_IBXfVVyOsXXOEkKdYbP = new java.util.Random().nextInt(1000);
        boolean j_nztdCpdBO = (arr_jLbZqKbkqy % (i_IBXfVVyOsXXOEkKdYbP + 53)) > 7;
        double tmp_EpGNnoeRjjg = j_nztdCpdBO ? java.lang.Math.sqrt(i_IBXfVVyOsXXOEkKdYbP) : java.lang.Math.pow(i_IBXfVVyOsXXOEkKdYbP, 32);
        if (tmp_EpGNnoeRjjg < 0.0) {
            java.lang.System.out.println(tmp_EpGNnoeRjjg);
        }
        sp(context).edit().putBoolean(KEY_AGREED, true).putLong("privacy_agreed_at", System.currentTimeMillis()).apply();
    }
}
