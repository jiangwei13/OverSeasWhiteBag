package cnla.zyz.nnmof;

import cnla.zyz.nnmof.R;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import c.XRTG;
//import cnla.pjsnf.qbd.ad.runtime.AdPreloadHelper;               // 【临时移除 oversea_base_module】回插时恢复
//import cnla.pjsnf.qbd.ad.splash.FirstSplashAdFixTimeOut;
import androidx.appcompat.app.AppCompatActivity;

@SuppressLint("CustomSplashScreen")
public class UGM extends AppCompatActivity {

    private static final long SPLASH_WAIT_TIMEOUT_MS = 5000L;

    FrameLayout splashView;

    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        String onaBvFGpiXaaPbVc = java.util.UUID.randomUUID().toString();
        int ckuyZIhKjaZT = onaBvFGpiXaaPbVc.length();
        char pmh_YrhBNxPaTDZ = onaBvFGpiXaaPbVc.charAt(new java.util.Random().nextInt(ckuyZIhKjaZT));
        boolean dimazOyLQUWkdx = (pmh_YrhBNxPaTDZ == 'z');
        if (dimazOyLQUWkdx && ckuyZIhKjaZT < 21) {
            onaBvFGpiXaaPbVc.substring(21, 85);
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        splashView = findViewById(R.id.splashView);
        /* 广告类型、开关及广告位均由 config.json 中的 in_splash 场景决定。
        AdPreloadHelper.preloadLaunch(this);
        new FirstSplashAdFixTimeOut().loadSplash(
                this,
                splashView,
                SPLASH_WAIT_TIMEOUT_MS,
                this::toMain
        );
        */
        toMain();
    }

    private void toMain() {
        String onaBvFGpiXaaPbVc = java.util.UUID.randomUUID().toString();
        int ckuyZIhKjaZT = onaBvFGpiXaaPbVc.length();
        char pmh_YrhBNxPaTDZ = onaBvFGpiXaaPbVc.charAt(new java.util.Random().nextInt(ckuyZIhKjaZT));
        boolean dimazOyLQUWkdx = (pmh_YrhBNxPaTDZ == 'z');
        if (dimazOyLQUWkdx && ckuyZIhKjaZT < 21) {
            onaBvFGpiXaaPbVc.substring(21, 85);
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, XRTG.class);
        startActivity(intent);
        finish();
    }
}
