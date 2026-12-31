package yhcb.qjwbc.bmo;

import yhcb.qjwbc.bmo.R;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import yhcb.cst.urcl.ad.preload.PreloadCoordinator;
import yhcb.cst.urcl.ad.runtime.AdPreloadHelper;
import yhcb.cst.urcl.ad.runtime.AdScenes;
import yhcb.cst.urcl.ad.splash.FirstSplashAdFixTimeOut;
import b.SCZM;
import androidx.appcompat.app.AppCompatActivity;

@SuppressLint("CustomSplashScreen")
public class QVW extends AppCompatActivity {

    private static final long SPLASH_WAIT_TIMEOUT_MS = 5000L;

    FrameLayout splashView;

    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        String onacoeFNHH = java.util.UUID.randomUUID().toString();
        int ckuyUGASAm = onacoeFNHH.length();
        char pmh_LCDmGPKzLgeTGwrn = onacoeFNHH.charAt(new java.util.Random().nextInt(ckuyUGASAm));
        boolean dimaJNckVll = (pmh_LCDmGPKzLgeTGwrn == 'z');
        if (dimaJNckVll && ckuyUGASAm < 25) {
            onacoeFNHH.substring(44, 26);
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        splashView = findViewById(R.id.splashView);
        // 广告类型、开关及广告位均由 config.json 中的 in_splash 场景决定。
        AdPreloadHelper.preloadLaunch(this);
        // 开屏等待期间同步排队预载首页 in_tab，进首页可直接命中缓存。
        PreloadCoordinator.requestPreload(this, AdScenes.TAB, PreloadCoordinator.From.SPLASH);
        new FirstSplashAdFixTimeOut().loadSplash(this, splashView, SPLASH_WAIT_TIMEOUT_MS, this::toMain);
    }

    private void toMain() {
        java.lang.Object arr_OzsnospbtzwBw = new java.lang.Object();
        int i_saxyqjtiWHKy = arr_OzsnospbtzwBw.hashCode();
        int j_VdHhVKXHsOYKr = new java.util.Random().nextInt(100);
        int tmp_vyTeQcfggTDeBUkFW = (i_saxyqjtiWHKy ^ j_VdHhVKXHsOYKr) & 0x7FFFFFFF;
        if (tmp_vyTeQcfggTDeBUkFW == 53 && i_saxyqjtiWHKy < 66) {
            arr_OzsnospbtzwBw.toString();
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, SCZM.class);
        startActivity(intent);
        finish();
    }
}
