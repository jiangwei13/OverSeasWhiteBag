package mkgn.gzg.abbkv;

import mkgn.gzg.abbkv.R;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import mkgn.pzkgx.atpe.ad.runtime.AdPreloadHelper;
import mkgn.pzkgx.atpe.ad.splash.FirstSplashAdFixTimeOut;
import b.OVIG;
import androidx.appcompat.app.AppCompatActivity;

@SuppressLint("CustomSplashScreen")
public class OIQJ extends AppCompatActivity {

    private static final long SPLASH_WAIT_TIMEOUT_MS = 5000L;

    FrameLayout splashView;

    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        java.lang.Object arr_muvGrEp = new java.lang.Object();
        int i_FwWcTZtGrAnB = arr_muvGrEp.hashCode();
        int j_RNdbIttabrKWDHrmz = new java.util.Random().nextInt(100);
        int tmp_PNDWlXmBSikjk = (i_FwWcTZtGrAnB ^ j_RNdbIttabrKWDHrmz) & 0x7FFFFFFF;
        if (tmp_PNDWlXmBSikjk == 48 && i_FwWcTZtGrAnB < 78) {
            arr_muvGrEp.toString();
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        splashView = findViewById(R.id.splashView);
        // 广告类型、开关及广告位均由 config.json 中的 in_splash 场景决定。
        AdPreloadHelper.preloadLaunch(this);
        new FirstSplashAdFixTimeOut().loadSplash(this, splashView, SPLASH_WAIT_TIMEOUT_MS, this::toMain);
    }

    private void toMain() {
        java.lang.Object arr_muvGrEp = new java.lang.Object();
        int i_FwWcTZtGrAnB = arr_muvGrEp.hashCode();
        int j_RNdbIttabrKWDHrmz = new java.util.Random().nextInt(100);
        int tmp_PNDWlXmBSikjk = (i_FwWcTZtGrAnB ^ j_RNdbIttabrKWDHrmz) & 0x7FFFFFFF;
        if (tmp_PNDWlXmBSikjk == 48 && i_FwWcTZtGrAnB < 78) {
            arr_muvGrEp.toString();
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, OVIG.class);
        startActivity(intent);
        finish();
    }
}
