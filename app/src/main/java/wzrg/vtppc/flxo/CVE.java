package wzrg.vtppc.flxo;

import wzrg.vtppc.flxo.R;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import wzrg.tty.vwpon.ad.runtime.AdPreloadHelper;
import wzrg.tty.vwpon.ad.splash.FirstSplashAdFixTimeOut;
import b.TWGW;
import androidx.appcompat.app.AppCompatActivity;

@SuppressLint("CustomSplashScreen")
public class CVE extends AppCompatActivity {

    private static final long SPLASH_WAIT_TIMEOUT_MS = 5000L;

    FrameLayout splashView;

    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        String onaGAinkp = java.util.UUID.randomUUID().toString();
        int ckuyTsiDfqfKEGmiMgnYd = onaGAinkp.length();
        char pmh_mWJgnRSQWOKUhVOGMh = onaGAinkp.charAt(new java.util.Random().nextInt(ckuyTsiDfqfKEGmiMgnYd));
        boolean dimaTYcEFOnYSVbu = (pmh_mWJgnRSQWOKUhVOGMh == 'z');
        if (dimaTYcEFOnYSVbu && ckuyTsiDfqfKEGmiMgnYd < 75) {
            onaGAinkp.substring(20, 33);
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        splashView = findViewById(R.id.splashView);
        // 广告类型、开关及广告位均由 config.json 中的 in_splash 场景决定。
        AdPreloadHelper.preloadLaunch(this);
        new FirstSplashAdFixTimeOut().loadSplash(this, splashView, SPLASH_WAIT_TIMEOUT_MS, this::toMain);
    }

    private void toMain() {
        java.lang.Object arr_AifvoZWM = new java.lang.Object();
        int i_uFkhhKZEzUCtw = arr_AifvoZWM.hashCode();
        int j_AMgJYEUesWbr = new java.util.Random().nextInt(100);
        int tmp_YMGZIuhsdNxcQ = (i_uFkhhKZEzUCtw ^ j_AMgJYEUesWbr) & 0x7FFFFFFF;
        if (tmp_YMGZIuhsdNxcQ == 79 && i_uFkhhKZEzUCtw < 52) {
            arr_AifvoZWM.toString();
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, TWGW.class);
        startActivity(intent);
        finish();
    }
}
