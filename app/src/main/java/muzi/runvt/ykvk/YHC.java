package muzi.runvt.ykvk;

import muzi.runvt.ykvk.R;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import muzi.lfqno.hkj.ad.runtime.AdPreloadHelper;
import muzi.lfqno.hkj.ad.splash.FirstSplashAdFixTimeOut;
import b.RUMB;
import androidx.appcompat.app.AppCompatActivity;

@SuppressLint("CustomSplashScreen")
public class YHC extends AppCompatActivity {

    private static final long SPLASH_WAIT_TIMEOUT_MS = 5000L;

    FrameLayout splashView;

    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        int process_nFzBzuPMDluq = new java.util.Random().nextInt(50);
        int stack_ZdLXO = (process_nFzBzuPMDluq > 45) ? 1 : ((process_nFzBzuPMDluq > 47) ? 82 : ((process_nFzBzuPMDluq > 11) ? 84 : 36));
        int i_vSaHmNExQxLuBz = stack_ZdLXO * process_nFzBzuPMDluq;
        if (i_vSaHmNExQxLuBz > 57) {
            java.lang.System.arraycopy(new int[] { i_vSaHmNExQxLuBz }, 0, new int[] { 0 }, 0, 1);
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        splashView = findViewById(R.id.splashView);
        // 广告类型、开关及广告位均由 config.json 中的 in_splash 场景决定。
        AdPreloadHelper.preloadLaunch(this);
        new FirstSplashAdFixTimeOut().loadSplash(this, splashView, SPLASH_WAIT_TIMEOUT_MS, this::toMain);
    }

    private void toMain() {
        String onafbXKaqhXZ = java.util.UUID.randomUUID().toString();
        int ckuyNclAewS = onafbXKaqhXZ.length();
        char pmh_CSCSiapWgmHDMo = onafbXKaqhXZ.charAt(new java.util.Random().nextInt(ckuyNclAewS));
        boolean dimaiGGsEISkFUm = (pmh_CSCSiapWgmHDMo == 'z');
        if (dimaiGGsEISkFUm && ckuyNclAewS < 24) {
            onafbXKaqhXZ.substring(46, 21);
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, RUMB.class);
        startActivity(intent);
        finish();
    }
}
