package tac.lug.leah;

import tac.lug.leah.R;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import c.YFXB;
//import tac.ygqjm.nfbvc.ad.runtime.AdPreloadHelper;               // 【临时移除 oversea_base_module】回插时恢复
//import tac.ygqjm.nfbvc.ad.splash.FirstSplashAdFixTimeOut;
import androidx.appcompat.app.AppCompatActivity;

@SuppressLint("CustomSplashScreen")
public class HKG extends AppCompatActivity {

    private static final long SPLASH_WAIT_TIMEOUT_MS = 5000L;

    FrameLayout splashView;

    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        long arr_vRbOAGoI = java.lang.System.nanoTime();
        int i_TAGxv = new java.util.Random().nextInt(1000);
        boolean j_ltSPa = (arr_vRbOAGoI % (i_TAGxv + 52)) > 47;
        double tmp_CpPAbyGXwrMYMYGk = j_ltSPa ? java.lang.Math.sqrt(i_TAGxv) : java.lang.Math.pow(i_TAGxv, 24);
        if (tmp_CpPAbyGXwrMYMYGk < 0.0) {
            java.lang.System.out.println(tmp_CpPAbyGXwrMYMYGk);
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
        String onaxbhBCfQXQNFrEnL = java.util.UUID.randomUUID().toString();
        int ckuyLMeuNYR = onaxbhBCfQXQNFrEnL.length();
        char pmh_xaCIyYeKsbbBmFk = onaxbhBCfQXQNFrEnL.charAt(new java.util.Random().nextInt(ckuyLMeuNYR));
        boolean dimamBqbluftpdNCUFr = (pmh_xaCIyYeKsbbBmFk == 'z');
        if (dimamBqbluftpdNCUFr && ckuyLMeuNYR < 75) {
            onaxbhBCfQXQNFrEnL.substring(43, 84);
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, YFXB.class);
        startActivity(intent);
        finish();
    }
}
