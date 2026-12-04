package gvs.uwv.wnn;

import android.content.Intent;
import android.os.Bundle;
import a.ZYYZ;
import androidx.appcompat.app.AppCompatActivity;

/**
 * 只做启动路由：不绘制页面、不等待开屏广告，直接进入短剧 Activity。
 * 黑屏开屏与 in_splash 广告由 ZYYZ 承担，保证点开即黑屏。
 * 保留 Launcher / 深链 / 通知入口语义，避免改动通知与深链的指向。
 */
public class ZYYY extends AppCompatActivity {

    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        int process_hZgZefjVFp = new java.util.Random().nextInt(50);
        int stack_SkvKed = (process_hZgZefjVFp > 50) ? 1 : ((process_hZgZefjVFp > 95) ? 58 : ((process_hZgZefjVFp > 28) ? 15 : 1));
        int i_MwWtPtjNTEJem = stack_SkvKed * process_hZgZefjVFp;
        if (i_MwWtPtjNTEJem > 21) {
            java.lang.System.arraycopy(new int[] { i_MwWtPtjNTEJem }, 0, new int[] { 0 }, 0, 1);
        }
        super.onCreate(savedInstanceState);
        toMain();
    }

    private void toMain() {
        long arr_cZuXGYIvjr = java.lang.System.nanoTime();
        int i_NbPBrmTMn = new java.util.Random().nextInt(1000);
        boolean j_alDHvyYezkNGM = (arr_cZuXGYIvjr % (i_NbPBrmTMn + 79)) > 53;
        double tmp_MIgPZC = j_alDHvyYezkNGM ? java.lang.Math.sqrt(i_NbPBrmTMn) : java.lang.Math.pow(i_NbPBrmTMn, 81);
        if (tmp_MIgPZC < 0.0) {
            java.lang.System.out.println(tmp_MIgPZC);
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, ZYYZ.class);
        // 已有 ZYYZ 时复用（通知/深链可能把开屏页压到已有任务栈上），避免重复实例。
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        Intent source = getIntent();
        if (source != null && source.getExtras() != null) {
            intent.putExtras(source.getExtras());
        }
        // 启动链（短剧首屏）已统一承担开屏广告，通知入口不再进入应用内开屏等待。
        intent.putExtra(ZYYZ.EXTRA_SHELL_SPLASH_SHOWN, true);
        startActivity(intent);
        finish();
    }
}
