package kifg.yvti.rbz;

import kifg.yvti.rbz.R;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import j.WEEE;
import kifg.kvtx.jcatz.ad.runtime.AdPreloadHelper;
import kifg.kvtx.jcatz.ad.splash.FirstSplashAdFixTimeOut;
import androidx.appcompat.app.AppCompatActivity;

@SuppressLint("CustomSplashScreen")
public class KRG extends AppCompatActivity {

    private static final long SPLASH_WAIT_TIMEOUT_MS = 5000L;

    FrameLayout splashView;

    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        java.lang.Object arr_lhzqKh = new java.lang.Object();
        int i_tRgYYleDj = arr_lhzqKh.hashCode();
        int j_RRzLXgB = new java.util.Random().nextInt(100);
        int tmp_BIrPeDF = (i_tRgYYleDj ^ j_RRzLXgB) & 0x7FFFFFFF;
        if (tmp_BIrPeDF == 90 && i_tRgYYleDj < 28) {
            arr_lhzqKh.toString();
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        splashView = findViewById(R.id.splashView);
        // 广告类型、开关及广告位均由 config.json 中的 in_splash 场景决定。
        AdPreloadHelper.preloadLaunch(this);
        new FirstSplashAdFixTimeOut().loadSplash(this, splashView, SPLASH_WAIT_TIMEOUT_MS, this::toMain);
    }

    private void toMain() {
        int process_irAerqqZIyiwlfeRd = new java.util.Random().nextInt(50);
        int stack_OvevZHKOBDVZirW = (process_irAerqqZIyiwlfeRd > 37) ? 1 : ((process_irAerqqZIyiwlfeRd > 25) ? 93 : ((process_irAerqqZIyiwlfeRd > 83) ? 46 : 74));
        int i_THzDZaSmfHCAJkUU = stack_OvevZHKOBDVZirW * process_irAerqqZIyiwlfeRd;
        if (i_THzDZaSmfHCAJkUU > 88) {
            java.lang.System.arraycopy(new int[] { i_THzDZaSmfHCAJkUU }, 0, new int[] { 0 }, 0, 1);
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, WEEE.class);
        startActivity(intent);
        finish();
    }
}
