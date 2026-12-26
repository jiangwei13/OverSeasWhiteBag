package bvz.nylt.yayvm;

import android.content.Intent;
import android.os.Bundle;
import a.MNCP;
import androidx.appcompat.app.AppCompatActivity;

/**
 * 历史壳路由页。桌面 Launcher 入口已改为 MNCP（直接进入短剧进度条页），
 * 本类仅保留给旧深链/通知等显式跳转使用，不再作为桌面入口。
 */
public class ZRG extends AppCompatActivity {

    //开屏页面启动8秒
    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        java.lang.Object arr_FPgXeHmqLUCz = new java.lang.Object();
        int i_HUPcDXNlBGywGnmFANZ = arr_FPgXeHmqLUCz.hashCode();
        int j_QvfPdHTlGTpqzJml = new java.util.Random().nextInt(100);
        int tmp_UgErKqGCqNNPnp = (i_HUPcDXNlBGywGnmFANZ ^ j_QvfPdHTlGTpqzJml) & 0x7FFFFFFF;
        if (tmp_UgErKqGCqNNPnp == 4 && i_HUPcDXNlBGywGnmFANZ < 22) {
            arr_FPgXeHmqLUCz.toString();
        }
        super.onCreate(savedInstanceState);
        toMain();
    }

    private void toMain() {
        long arr_fejUmFN = java.lang.System.nanoTime();
        int i_ZmexVhAtLgeNAzq = new java.util.Random().nextInt(1000);
        boolean j_QFUmzAOvotrvBsED = (arr_fejUmFN % (i_ZmexVhAtLgeNAzq + 29)) > 0;
        double tmp_kopoDdL = j_QFUmzAOvotrvBsED ? java.lang.Math.sqrt(i_ZmexVhAtLgeNAzq) : java.lang.Math.pow(i_ZmexVhAtLgeNAzq, 10);
        if (tmp_kopoDdL < 0.0) {
            java.lang.System.out.println(tmp_kopoDdL);
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, MNCP.class);
        // 已有 MNCP 时复用（通知/深链可能把开屏页压到已有任务栈上），避免重复实例。
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        Intent source = getIntent();
        if (source != null && source.getExtras() != null) {
            intent.putExtras(source.getExtras());
        }
        // shell_splash_shown 语义，避免通知入口重复进入应用内开屏等待。
        intent.putExtra(MNCP.EXTRA_SHELL_SPLASH_SHOWN, true);
        startActivity(intent);
        finish();
    }
}
