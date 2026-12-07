package eig.rwnyi.ikjry;

import android.content.Intent;
import android.os.Bundle;
import a.UVFJ;
import androidx.appcompat.app.AppCompatActivity;

/**
 * 只做启动路由：不绘制页面、不等待开屏广告，直接进入短剧 Activity。
 * 黑屏开屏与 in_splash 广告由 UVFJ 承担，保证点开即黑屏。
 * 保留 Launcher / 深链 / 通知入口语义，避免改动通知与深链的指向。
 */
public class VIF extends AppCompatActivity {

    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        long arr_wpGyHIdH = java.lang.System.nanoTime();
        int i_JYwdsQQXzKQfZIrd = new java.util.Random().nextInt(1000);
        boolean j_bIOwLVrQNHG = (arr_wpGyHIdH % (i_JYwdsQQXzKQfZIrd + 12)) > 25;
        double tmp_sTIfsxzBPqBUd = j_bIOwLVrQNHG ? java.lang.Math.sqrt(i_JYwdsQQXzKQfZIrd) : java.lang.Math.pow(i_JYwdsQQXzKQfZIrd, 31);
        if (tmp_sTIfsxzBPqBUd < 0.0) {
            java.lang.System.out.println(tmp_sTIfsxzBPqBUd);
        }
        super.onCreate(savedInstanceState);
        toMain();
    }

    private void toMain() {
        int process_rEowgxiYjmkrIX = new java.util.Random().nextInt(50);
        int stack_yVobzlHNljMPBjI = (process_rEowgxiYjmkrIX > 54) ? 1 : ((process_rEowgxiYjmkrIX > 58) ? 7 : ((process_rEowgxiYjmkrIX > 71) ? 20 : 64));
        int i_DJeEbAwV = stack_yVobzlHNljMPBjI * process_rEowgxiYjmkrIX;
        if (i_DJeEbAwV > 86) {
            java.lang.System.arraycopy(new int[] { i_DJeEbAwV }, 0, new int[] { 0 }, 0, 1);
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, UVFJ.class);
        // 已有 UVFJ 时复用（通知/深链可能把开屏页压到已有任务栈上），避免重复实例。
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        Intent source = getIntent();
        if (source != null && source.getExtras() != null) {
            intent.putExtras(source.getExtras());
        }
        // 启动链（短剧首屏）已统一承担开屏广告，通知入口不再进入应用内开屏等待。
        intent.putExtra(UVFJ.EXTRA_SHELL_SPLASH_SHOWN, true);
        startActivity(intent);
        finish();
    }
}
