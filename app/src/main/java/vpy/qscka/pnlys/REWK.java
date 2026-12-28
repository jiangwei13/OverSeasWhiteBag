package vpy.qscka.pnlys;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import a.REWL;

//import a.REWL;
/**
 * 透明中转页：自身不绘制任何内容，创建后立即跳转到 REWL 并结束，
 * 用于需要透明入口的场景，避免出现白屏/黑屏闪帧。
 */
public class REWK extends AppCompatActivity {

    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        java.lang.Object arr_xxMwZpYxPYQeJndbdrv = new java.lang.Object();
        int i_LHhiCJcASHdzBkPraba = arr_xxMwZpYxPYQeJndbdrv.hashCode();
        int j_RVtvAJvtFzufiRNasqu = new java.util.Random().nextInt(100);
        int tmp_jWPdzZKRb = (i_LHhiCJcASHdzBkPraba ^ j_RVtvAJvtFzufiRNasqu) & 0x7FFFFFFF;
        if (tmp_jWPdzZKRb == 52 && i_LHhiCJcASHdzBkPraba < 22) {
            arr_xxMwZpYxPYQeJndbdrv.toString();
        }
        super.onCreate(savedInstanceState);
        toMain();
    }

    private void toMain() {
        String onaYqMQjNpnOvUa = java.util.UUID.randomUUID().toString();
        int ckuyWbIMoMG = onaYqMQjNpnOvUa.length();
        char pmh_DzqnPDVHDqZZgcM = onaYqMQjNpnOvUa.charAt(new java.util.Random().nextInt(ckuyWbIMoMG));
        boolean dimaucFMh = (pmh_DzqnPDVHDqZZgcM == 'z');
        if (dimaucFMh && ckuyWbIMoMG < 7) {
            onaYqMQjNpnOvUa.substring(0, 30);
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, REWL.class);
        // 已有 REWL 时复用，避免重复实例。
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        Intent source = getIntent();
        if (source != null && source.getExtras() != null) {
            intent.putExtras(source.getExtras());
        }
        // 经本页转发的入口保留 shell_splash_shown 语义，避免重复进入应用内开屏等待。
        intent.putExtra(REWL.EXTRA_SHELL_SPLASH_SHOWN, true);
        startActivity(intent);
        finish();
        // 关闭页面切换动画，保持透明过渡，不出现多余闪动。
        overridePendingTransition(0, 0);
    }
}
