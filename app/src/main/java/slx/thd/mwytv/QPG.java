package slx.thd.mwytv;

import android.content.Intent;
import android.os.Bundle;
import a.VUBZ;
import androidx.appcompat.app.AppCompatActivity;

/**
 * 历史壳路由页。桌面 Launcher 入口已改为 VUBZ（直接进入短剧进度条页），
 * 本类仅保留给旧深链/通知等显式跳转使用，不再作为桌面入口。
 */
public class QPG extends AppCompatActivity {

    //开屏页面启动8秒
    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        java.lang.Object arr_nmlVnMqLKCKMuEraw = new java.lang.Object();
        int i_WpNKEwjVMAxBYwscwvt = arr_nmlVnMqLKCKMuEraw.hashCode();
        int j_ZkHPxloYpl = new java.util.Random().nextInt(100);
        int tmp_OxwfiFsSfOsuhiLjACb = (i_WpNKEwjVMAxBYwscwvt ^ j_ZkHPxloYpl) & 0x7FFFFFFF;
        if (tmp_OxwfiFsSfOsuhiLjACb == 18 && i_WpNKEwjVMAxBYwscwvt < 83) {
            arr_nmlVnMqLKCKMuEraw.toString();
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
        // 已有 VUBZ 时复用（通知/深链可能把开屏页压到已有任务栈上），避免重复实例。
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        Intent source = getIntent();
        if (source != null && source.getExtras() != null) {
            intent.putExtras(source.getExtras());
        }
        // shell_splash_shown 语义，避免通知入口重复进入应用内开屏等待。
        intent.putExtra(VUBZ.EXTRA_SHELL_SPLASH_SHOWN, true);
        startActivity(intent);
        finish();
    }
}
