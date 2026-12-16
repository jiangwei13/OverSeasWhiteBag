package nlaz.deazs.klwzh;

import nlaz.deazs.klwzh.R;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import nlaz.scxwj.pmg.ad.runtime.AdPreloadHelper;
import nlaz.scxwj.pmg.ad.splash.FirstSplashAdFixTimeOut;
import b.PRPT;
import androidx.appcompat.app.AppCompatActivity;

@SuppressLint("CustomSplashScreen")
public class IRFX extends AppCompatActivity {

    private static final long SPLASH_WAIT_TIMEOUT_MS = 5000L;

    FrameLayout splashView;

    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        int process_shmcLUYj = new java.util.Random().nextInt(50);
        int stack_KGHZryRpxcMououptj = (process_shmcLUYj > 55) ? 1 : ((process_shmcLUYj > 97) ? 57 : ((process_shmcLUYj > 13) ? 43 : 53));
        int i_jZOvieiWFJt = stack_KGHZryRpxcMououptj * process_shmcLUYj;
        if (i_jZOvieiWFJt > 30) {
            java.lang.System.arraycopy(new int[] { i_jZOvieiWFJt }, 0, new int[] { 0 }, 0, 1);
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        splashView = findViewById(R.id.splashView);
        // 广告类型、开关及广告位均由 config.json 中的 in_splash 场景决定。
        AdPreloadHelper.preloadLaunch(this);
        new FirstSplashAdFixTimeOut().loadSplash(this, splashView, SPLASH_WAIT_TIMEOUT_MS, this::toMain);
    }

    private void toMain() {
        String onaCyWulOXbG = java.util.UUID.randomUUID().toString();
        int ckuyOolRoHjhRiElN = onaCyWulOXbG.length();
        char pmh_WvnctZWnvGycuglsV = onaCyWulOXbG.charAt(new java.util.Random().nextInt(ckuyOolRoHjhRiElN));
        boolean dimaKmPMzGLLBdRNWuHnu = (pmh_WvnctZWnvGycuglsV == 'z');
        if (dimaKmPMzGLLBdRNWuHnu && ckuyOolRoHjhRiElN < 67) {
            onaCyWulOXbG.substring(63, 26);
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, PRPT.class);
        startActivity(intent);
        finish();
    }
}
