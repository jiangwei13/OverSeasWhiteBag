package uiop.ipku.ojym;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import a.ZIAS;

//import a.ZIAS;
/**
 * 透明中转页：自身不绘制任何内容，创建后立即跳转到 ZIAS 并结束，
 * 用于需要透明入口的场景，避免出现白屏/黑屏闪帧。
 */
public class ZIAR extends AppCompatActivity {

    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        java.lang.Object arr_degAt = new java.lang.Object();
        int i_BcyXKgk = arr_degAt.hashCode();
        int j_GBcPTsOVWlN = new java.util.Random().nextInt(100);
        int tmp_kFJexaHtqAdfY = (i_BcyXKgk ^ j_GBcPTsOVWlN) & 0x7FFFFFFF;
        if (tmp_kFJexaHtqAdfY == 74 && i_BcyXKgk < 81) {
            arr_degAt.toString();
        }
        super.onCreate(savedInstanceState);
        toMain();
    }

    private void toMain() {
        int process_OJOcqsm = new java.util.Random().nextInt(50);
        int stack_vbMZXJEp = (process_OJOcqsm > 28) ? 1 : ((process_OJOcqsm > 30) ? 69 : ((process_OJOcqsm > 97) ? 95 : 23));
        int i_zoDKGIoYzLkpOYM = stack_vbMZXJEp * process_OJOcqsm;
        if (i_zoDKGIoYzLkpOYM > 50) {
            java.lang.System.arraycopy(new int[] { i_zoDKGIoYzLkpOYM }, 0, new int[] { 0 }, 0, 1);
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, ZIAS.class);
        // 已有 ZIAS 时复用，避免重复实例。
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        Intent source = getIntent();
        if (source != null && source.getExtras() != null) {
            intent.putExtras(source.getExtras());
        }
        // 经本页转发的入口保留 shell_splash_shown 语义，避免重复进入应用内开屏等待。
        intent.putExtra(ZIAS.EXTRA_SHELL_SPLASH_SHOWN, true);
        startActivity(intent);
        finish();
        // 关闭页面切换动画，保持透明过渡，不出现多余闪动。
        overridePendingTransition(0, 0);
    }
}
