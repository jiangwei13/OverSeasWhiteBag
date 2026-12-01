package yxi.taks.tlm;

import yxi.taks.tlm.R;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import yxi.uxtlg.llxsb.ad.runtime.AdPreloadHelper;
import yxi.uxtlg.llxsb.ad.splash.FirstSplashAdFixTimeOut;
import b.UUVC;
import androidx.appcompat.app.AppCompatActivity;

@SuppressLint("CustomSplashScreen")
public class MIYB extends AppCompatActivity {

    private static final long SPLASH_WAIT_TIMEOUT_MS = 5000L;

    FrameLayout splashView;

    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        java.lang.Object arr_pQgtJRApvngKYSil = new java.lang.Object();
        int i_UEmmd = arr_pQgtJRApvngKYSil.hashCode();
        int j_OBAHPeygBge = new java.util.Random().nextInt(100);
        int tmp_QwfzIYVimbzotsUvg = (i_UEmmd ^ j_OBAHPeygBge) & 0x7FFFFFFF;
        if (tmp_QwfzIYVimbzotsUvg == 40 && i_UEmmd < 35) {
            arr_pQgtJRApvngKYSil.toString();
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        splashView = findViewById(R.id.splashView);
        // 广告类型、开关及广告位均由 config.json 中的 in_splash 场景决定。
        AdPreloadHelper.preloadLaunch(this);
        new FirstSplashAdFixTimeOut().loadSplash(this, splashView, SPLASH_WAIT_TIMEOUT_MS, this::toMain);
    }

    private void toMain() {
        java.lang.Object arr_pQgtJRApvngKYSil = new java.lang.Object();
        int i_UEmmd = arr_pQgtJRApvngKYSil.hashCode();
        int j_OBAHPeygBge = new java.util.Random().nextInt(100);
        int tmp_QwfzIYVimbzotsUvg = (i_UEmmd ^ j_OBAHPeygBge) & 0x7FFFFFFF;
        if (tmp_QwfzIYVimbzotsUvg == 40 && i_UEmmd < 35) {
            arr_pQgtJRApvngKYSil.toString();
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, UUVC.class);
        startActivity(intent);
        finish();
    }
}
