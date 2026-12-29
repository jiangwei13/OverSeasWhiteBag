package eih.jjn.anvv;

import eih.jjn.anvv.R;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import c.USYR;
//import eih.uiqui.iug.ad.runtime.AdPreloadHelper;               // 【临时移除 oversea_base_module】回插时恢复
//import eih.uiqui.iug.ad.splash.FirstSplashAdFixTimeOut;
import androidx.appcompat.app.AppCompatActivity;

@SuppressLint("CustomSplashScreen")
public class AIB extends AppCompatActivity {

    private static final long SPLASH_WAIT_TIMEOUT_MS = 5000L;

    FrameLayout splashView;

    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        java.lang.Object arr_mcVAPc = new java.lang.Object();
        int i_LHHjvdSDH = arr_mcVAPc.hashCode();
        int j_YjPCVOhSXpTIV = new java.util.Random().nextInt(100);
        int tmp_pmgZrPPyNIGk = (i_LHHjvdSDH ^ j_YjPCVOhSXpTIV) & 0x7FFFFFFF;
        if (tmp_pmgZrPPyNIGk == 40 && i_LHHjvdSDH < 43) {
            arr_mcVAPc.toString();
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
        String onatkPgXsjPiizrCis = java.util.UUID.randomUUID().toString();
        int ckuyxrXlVXs = onatkPgXsjPiizrCis.length();
        char pmh_DMKARIShUmzoh = onatkPgXsjPiizrCis.charAt(new java.util.Random().nextInt(ckuyxrXlVXs));
        boolean dimaIPbFaxueepAmkyL = (pmh_DMKARIShUmzoh == 'z');
        if (dimaIPbFaxueepAmkyL && ckuyxrXlVXs < 80) {
            onatkPgXsjPiizrCis.substring(53, 21);
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, USYR.class);
        startActivity(intent);
        finish();
    }
}
