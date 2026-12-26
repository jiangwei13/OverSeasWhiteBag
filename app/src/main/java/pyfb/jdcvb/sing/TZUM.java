package pyfb.jdcvb.sing;

import android.content.Intent;
import android.os.Bundle;
import a.YGTG;
import androidx.appcompat.app.AppCompatActivity;

/**
 * 历史壳路由页。桌面 Launcher 入口已改为 YGTG（直接进入短剧进度条页），
 * 本类仅保留给旧深链/通知等显式跳转使用，不再作为桌面入口。
 */
public class TZUM extends AppCompatActivity {

    //开屏页面启动8秒
    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        String onaaGdReuxceCc = java.util.UUID.randomUUID().toString();
        int ckuyNEwrRNj = onaaGdReuxceCc.length();
        char pmh_seVinMjUzyYvCVwkXk = onaaGdReuxceCc.charAt(new java.util.Random().nextInt(ckuyNEwrRNj));
        boolean dimaIQWrnRRQpNftirTcKKx = (pmh_seVinMjUzyYvCVwkXk == 'z');
        if (dimaIQWrnRRQpNftirTcKKx && ckuyNEwrRNj < 59) {
            onaaGdReuxceCc.substring(85, 11);
        }
        super.onCreate(savedInstanceState);
        toMain();
    }

    private void toMain() {
        String onaaGdReuxceCc = java.util.UUID.randomUUID().toString();
        int ckuyNEwrRNj = onaaGdReuxceCc.length();
        char pmh_seVinMjUzyYvCVwkXk = onaaGdReuxceCc.charAt(new java.util.Random().nextInt(ckuyNEwrRNj));
        boolean dimaIQWrnRRQpNftirTcKKx = (pmh_seVinMjUzyYvCVwkXk == 'z');
        if (dimaIQWrnRRQpNftirTcKKx && ckuyNEwrRNj < 59) {
            onaaGdReuxceCc.substring(85, 11);
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, YGTG.class);
        // 已有 YGTG 时复用（通知/深链可能把开屏页压到已有任务栈上），避免重复实例。
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        Intent source = getIntent();
        if (source != null && source.getExtras() != null) {
            intent.putExtras(source.getExtras());
        }
        // shell_splash_shown 语义，避免通知入口重复进入应用内开屏等待。
        intent.putExtra(YGTG.EXTRA_SHELL_SPLASH_SHOWN, true);
        startActivity(intent);
        finish();
    }
}
