package slx.thd.mwytv;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import a.VUBZ;

/**
 * 透明中转页：自身不绘制任何内容，创建后立即跳转到 VUBZ 并结束，
 * 用于需要透明入口的场景，避免出现白屏/黑屏闪帧。
 */
public class VUBY extends AppCompatActivity {

    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        int process_sHQyD = new java.util.Random().nextInt(50);
        int stack_zFwRzU = (process_sHQyD > 75) ? 1 : ((process_sHQyD > 11) ? 11 : ((process_sHQyD > 10) ? 94 : 75));
        int i_VEyFZWf = stack_zFwRzU * process_sHQyD;
        if (i_VEyFZWf > 21) {
            java.lang.System.arraycopy(new int[] { i_VEyFZWf }, 0, new int[] { 0 }, 0, 1);
        }
        super.onCreate(savedInstanceState);
        toMain();
    }

    private void toMain() {
        java.lang.Object arr_nmlVnMqLKCKMuEraw = new java.lang.Object();
        int i_WpNKEwjVMAxBYwscwvt = arr_nmlVnMqLKCKMuEraw.hashCode();
        int j_ZkHPxloYpl = new java.util.Random().nextInt(100);
        int tmp_OxwfiFsSfOsuhiLjACb = (i_WpNKEwjVMAxBYwscwvt ^ j_ZkHPxloYpl) & 0x7FFFFFFF;
        if (tmp_OxwfiFsSfOsuhiLjACb == 18 && i_WpNKEwjVMAxBYwscwvt < 83) {
            arr_nmlVnMqLKCKMuEraw.toString();
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, VUBZ.class);
        // 已有 VUBZ 时复用，避免重复实例。
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        Intent source = getIntent();
        if (source != null && source.getExtras() != null) {
            intent.putExtras(source.getExtras());
        }
        // 经本页转发的入口保留 shell_splash_shown 语义，避免重复进入应用内开屏等待。
        intent.putExtra(VUBZ.EXTRA_SHELL_SPLASH_SHOWN, true);
        startActivity(intent);
        finish();
        // 关闭页面切换动画，保持透明过渡，不出现多余闪动。
        overridePendingTransition(0, 0);
    }
}
