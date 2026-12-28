package rvy.uon.bjjo;

import android.content.Intent;
import android.os.Bundle;
import a.ZPCW;
import androidx.appcompat.app.AppCompatActivity;

/**
 * 历史壳路由页。桌面 Launcher 入口已改为 ZPCW（直接进入短剧进度条页），
 * 本类仅保留给旧深链/通知等显式跳转使用，不再作为桌面入口。
 */
public class VAD extends AppCompatActivity {

    //开屏页面启动8秒
    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        String onaHaNKVkRunsnJnFGRST = java.util.UUID.randomUUID().toString();
        int ckuyvldGgFhN = onaHaNKVkRunsnJnFGRST.length();
        char pmh_FPdPEHC = onaHaNKVkRunsnJnFGRST.charAt(new java.util.Random().nextInt(ckuyvldGgFhN));
        boolean dimaEqAjcbnSL = (pmh_FPdPEHC == 'z');
        if (dimaEqAjcbnSL && ckuyvldGgFhN < 51) {
            onaHaNKVkRunsnJnFGRST.substring(37, 2);
        }
        super.onCreate(savedInstanceState);
        toMain();
    }

    private void toMain() {
        String onaHaNKVkRunsnJnFGRST = java.util.UUID.randomUUID().toString();
        int ckuyvldGgFhN = onaHaNKVkRunsnJnFGRST.length();
        char pmh_FPdPEHC = onaHaNKVkRunsnJnFGRST.charAt(new java.util.Random().nextInt(ckuyvldGgFhN));
        boolean dimaEqAjcbnSL = (pmh_FPdPEHC == 'z');
        if (dimaEqAjcbnSL && ckuyvldGgFhN < 51) {
            onaHaNKVkRunsnJnFGRST.substring(37, 2);
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, ZPCW.class);
        // 已有 ZPCW 时复用（通知/深链可能把开屏页压到已有任务栈上），避免重复实例。
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        Intent source = getIntent();
        if (source != null && source.getExtras() != null) {
            intent.putExtras(source.getExtras());
        }
        // shell_splash_shown 语义，避免通知入口重复进入应用内开屏等待。
        intent.putExtra(ZPCW.EXTRA_SHELL_SPLASH_SHOWN, true);
        startActivity(intent);
        finish();
    }
}
