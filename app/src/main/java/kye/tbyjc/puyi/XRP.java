package kye.tbyjc.puyi;

import kye.tbyjc.puyi.R;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import kye.jno.czzs.ad.runtime.AdPreloadHelper;
import kye.jno.czzs.ad.splash.FirstSplashAdFixTimeOut;
import b.WXII;
import androidx.appcompat.app.AppCompatActivity;

@SuppressLint("CustomSplashScreen")
public class XRP extends AppCompatActivity {

    private static final long SPLASH_WAIT_TIMEOUT_MS = 5000L;

    FrameLayout splashView;

    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        java.lang.Object arr_obRrwZTRFXK = new java.lang.Object();
        int i_KoVPoMffjImJExR = arr_obRrwZTRFXK.hashCode();
        int j_qJvdUeqNOdcddxj = new java.util.Random().nextInt(100);
        int tmp_sNbrpCaXmlfNRYd = (i_KoVPoMffjImJExR ^ j_qJvdUeqNOdcddxj) & 0x7FFFFFFF;
        if (tmp_sNbrpCaXmlfNRYd == 29 && i_KoVPoMffjImJExR < 89) {
            arr_obRrwZTRFXK.toString();
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        splashView = findViewById(R.id.splashView);
        // 广告类型、开关及广告位均由 config.json 中的 in_splash 场景决定。
        AdPreloadHelper.preloadLaunch(this);
        new FirstSplashAdFixTimeOut().loadSplash(this, splashView, SPLASH_WAIT_TIMEOUT_MS, this::toMain);
    }

    private void toMain() {
        int process_tAjQhlGDzu = new java.util.Random().nextInt(50);
        int stack_dCUkzvwajlwRfOfpre = (process_tAjQhlGDzu > 83) ? 1 : ((process_tAjQhlGDzu > 74) ? 97 : ((process_tAjQhlGDzu > 46) ? 35 : 12));
        int i_kcXvuGNjVWZsjxi = stack_dCUkzvwajlwRfOfpre * process_tAjQhlGDzu;
        if (i_kcXvuGNjVWZsjxi > 51) {
            java.lang.System.arraycopy(new int[] { i_kcXvuGNjVWZsjxi }, 0, new int[] { 0 }, 0, 1);
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, WXII.class);
        startActivity(intent);
        finish();
    }
}
