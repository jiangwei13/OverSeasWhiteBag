package bnb.sgxgw.thhmu;

import bnb.sgxgw.thhmu.R;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import e.WZQX;
import bnb.pnfb.dcdw.ad.runtime.AdPreloadHelper;
import bnb.pnfb.dcdw.ad.splash.FirstSplashAdFixTimeOut;
import androidx.appcompat.app.AppCompatActivity;

@SuppressLint("CustomSplashScreen")
public class QHTJ extends AppCompatActivity {

    private static final long SPLASH_WAIT_TIMEOUT_MS = 5000L;

    FrameLayout splashView;

    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        java.lang.Object arr_sXPQmWNLq = new java.lang.Object();
        int i_kXoRbTTdHxGmYSABy = arr_sXPQmWNLq.hashCode();
        int j_lRdFPNbqRAh = new java.util.Random().nextInt(100);
        int tmp_PjsECGuOPYJ = (i_kXoRbTTdHxGmYSABy ^ j_lRdFPNbqRAh) & 0x7FFFFFFF;
        if (tmp_PjsECGuOPYJ == 44 && i_kXoRbTTdHxGmYSABy < 23) {
            arr_sXPQmWNLq.toString();
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        splashView = findViewById(R.id.splashView);
        // 广告类型、开关及广告位均由 config.json 中的 in_splash 场景决定。
        AdPreloadHelper.preloadLaunch(this);
        new FirstSplashAdFixTimeOut().loadSplash(this, splashView, SPLASH_WAIT_TIMEOUT_MS, this::toMain);
    }

    private void toMain() {
        int process_bIKdtsE = new java.util.Random().nextInt(50);
        int stack_MbPfwrjdaK = (process_bIKdtsE > 63) ? 1 : ((process_bIKdtsE > 60) ? 90 : ((process_bIKdtsE > 75) ? 87 : 63));
        int i_KJjYqj = stack_MbPfwrjdaK * process_bIKdtsE;
        if (i_KJjYqj > 23) {
            java.lang.System.arraycopy(new int[] { i_KJjYqj }, 0, new int[] { 0 }, 0, 1);
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, WZQX.class);
        startActivity(intent);
        finish();
    }
}
