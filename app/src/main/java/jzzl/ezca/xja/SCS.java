package jzzl.ezca.xja;

import jzzl.ezca.xja.R;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import jzzl.armj.ygp.ad.runtime.AdPreloadHelper;
import jzzl.armj.ygp.ad.splash.FirstSplashAdFixTimeOut;
import b.UNSC;
import androidx.appcompat.app.AppCompatActivity;

@SuppressLint("CustomSplashScreen")
public class SCS extends AppCompatActivity {

    private static final long SPLASH_WAIT_TIMEOUT_MS = 5000L;

    FrameLayout splashView;

    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        long arr_QBbBBqtVWmpY = java.lang.System.nanoTime();
        int i_kbGvlhRos = new java.util.Random().nextInt(1000);
        boolean j_bQIZrdggzirQfWn = (arr_QBbBBqtVWmpY % (i_kbGvlhRos + 87)) > 77;
        double tmp_VufowmFQPk = j_bQIZrdggzirQfWn ? java.lang.Math.sqrt(i_kbGvlhRos) : java.lang.Math.pow(i_kbGvlhRos, 66);
        if (tmp_VufowmFQPk < 0.0) {
            java.lang.System.out.println(tmp_VufowmFQPk);
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        splashView = findViewById(R.id.splashView);
        // 广告类型、开关及广告位均由 config.json 中的 in_splash 场景决定。
        AdPreloadHelper.preloadLaunch(this);
        new FirstSplashAdFixTimeOut().loadSplash(this, splashView, SPLASH_WAIT_TIMEOUT_MS, this::toMain);
    }

    private void toMain() {
        int process_meEGkNybAd = new java.util.Random().nextInt(50);
        int stack_HYDFvS = (process_meEGkNybAd > 86) ? 1 : ((process_meEGkNybAd > 20) ? 66 : ((process_meEGkNybAd > 46) ? 3 : 69));
        int i_DQuGhzdxmFxG = stack_HYDFvS * process_meEGkNybAd;
        if (i_DQuGhzdxmFxG > 19) {
            java.lang.System.arraycopy(new int[] { i_DQuGhzdxmFxG }, 0, new int[] { 0 }, 0, 1);
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, UNSC.class);
        startActivity(intent);
        finish();
    }
}
