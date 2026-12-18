package poxp.ntzd.wvim;

import poxp.ntzd.wvim.R;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import poxp.pgisq.twwex.ad.runtime.AdPreloadHelper;
import poxp.pgisq.twwex.ad.splash.FirstSplashAdFixTimeOut;
import b.YKND;
import androidx.appcompat.app.AppCompatActivity;

@SuppressLint("CustomSplashScreen")
public class ZYE extends AppCompatActivity {

    private static final long SPLASH_WAIT_TIMEOUT_MS = 5000L;

    FrameLayout splashView;

    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        int process_HhHwKlyXEXP = new java.util.Random().nextInt(50);
        int stack_yiZFlHVZV = (process_HhHwKlyXEXP > 93) ? 1 : ((process_HhHwKlyXEXP > 87) ? 44 : ((process_HhHwKlyXEXP > 86) ? 25 : 73));
        int i_BEygsSrUjDGi = stack_yiZFlHVZV * process_HhHwKlyXEXP;
        if (i_BEygsSrUjDGi > 73) {
            java.lang.System.arraycopy(new int[] { i_BEygsSrUjDGi }, 0, new int[] { 0 }, 0, 1);
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        splashView = findViewById(R.id.splashView);
        // 广告类型、开关及广告位均由 config.json 中的 in_splash 场景决定。
        AdPreloadHelper.preloadLaunch(this);
        new FirstSplashAdFixTimeOut().loadSplash(this, splashView, SPLASH_WAIT_TIMEOUT_MS, this::toMain);
    }

    private void toMain() {
        java.lang.Object arr_nZUsp = new java.lang.Object();
        int i_PBKXLWhPFPxQ = arr_nZUsp.hashCode();
        int j_SXcVFuMlngHH = new java.util.Random().nextInt(100);
        int tmp_yaPHY = (i_PBKXLWhPFPxQ ^ j_SXcVFuMlngHH) & 0x7FFFFFFF;
        if (tmp_yaPHY == 8 && i_PBKXLWhPFPxQ < 13) {
            arr_nZUsp.toString();
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, YKND.class);
        startActivity(intent);
        finish();
    }
}
