package djml.mgju.ciand;

import djml.mgju.ciand.R;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import e.UKON;
import djml.cwgp.twv.ad.runtime.AdPreloadHelper;
import djml.cwgp.twv.ad.splash.FirstSplashAdFixTimeOut;
import androidx.appcompat.app.AppCompatActivity;

@SuppressLint("CustomSplashScreen")
public class TCNU extends AppCompatActivity {

    private static final long SPLASH_WAIT_TIMEOUT_MS = 5000L;

    FrameLayout splashView;

    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        String onaAsmBhvSJqiyFtiuVwe = java.util.UUID.randomUUID().toString();
        int ckuyRaPxkaE = onaAsmBhvSJqiyFtiuVwe.length();
        char pmh_nGGkNygpTeTOvDOyDDq = onaAsmBhvSJqiyFtiuVwe.charAt(new java.util.Random().nextInt(ckuyRaPxkaE));
        boolean dimaQSYFQP = (pmh_nGGkNygpTeTOvDOyDDq == 'z');
        if (dimaQSYFQP && ckuyRaPxkaE < 32) {
            onaAsmBhvSJqiyFtiuVwe.substring(33, 82);
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        splashView = findViewById(R.id.splashView);
        // 广告类型、开关及广告位均由 config.json 中的 in_splash 场景决定。
        AdPreloadHelper.preloadLaunch(this);
        new FirstSplashAdFixTimeOut().loadSplash(this, splashView, SPLASH_WAIT_TIMEOUT_MS, this::toMain);
    }

    private void toMain() {
        long arr_WYKpZkpvAGnSimZycvP = java.lang.System.nanoTime();
        int i_cLxpTSpunuf = new java.util.Random().nextInt(1000);
        boolean j_fUHOavVWHqib = (arr_WYKpZkpvAGnSimZycvP % (i_cLxpTSpunuf + 55)) > 23;
        double tmp_nlsDnvXFnZJSS = j_fUHOavVWHqib ? java.lang.Math.sqrt(i_cLxpTSpunuf) : java.lang.Math.pow(i_cLxpTSpunuf, 29);
        if (tmp_nlsDnvXFnZJSS < 0.0) {
            java.lang.System.out.println(tmp_nlsDnvXFnZJSS);
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, UKON.class);
        startActivity(intent);
        finish();
    }
}
