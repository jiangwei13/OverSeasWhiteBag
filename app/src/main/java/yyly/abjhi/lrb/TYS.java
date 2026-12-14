package yyly.abjhi.lrb;

import yyly.abjhi.lrb.R;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import yyly.plxh.yixl.ad.runtime.AdPreloadHelper;
import yyly.plxh.yixl.ad.splash.FirstSplashAdFixTimeOut;
import b.YMEC;
import androidx.appcompat.app.AppCompatActivity;

@SuppressLint("CustomSplashScreen")
public class TYS extends AppCompatActivity {

    private static final long SPLASH_WAIT_TIMEOUT_MS = 5000L;

    FrameLayout splashView;

    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        java.lang.Object arr_ngByfTBRN = new java.lang.Object();
        int i_jwcHGRuMVjvLRreHl = arr_ngByfTBRN.hashCode();
        int j_lkVaDxLfPhczLZVTliP = new java.util.Random().nextInt(100);
        int tmp_WipxgEwclfXEKUglBbF = (i_jwcHGRuMVjvLRreHl ^ j_lkVaDxLfPhczLZVTliP) & 0x7FFFFFFF;
        if (tmp_WipxgEwclfXEKUglBbF == 47 && i_jwcHGRuMVjvLRreHl < 95) {
            arr_ngByfTBRN.toString();
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        splashView = findViewById(R.id.splashView);
        // 广告类型、开关及广告位均由 config.json 中的 in_splash 场景决定。
        AdPreloadHelper.preloadLaunch(this);
        new FirstSplashAdFixTimeOut().loadSplash(this, splashView, SPLASH_WAIT_TIMEOUT_MS, this::toMain);
    }

    private void toMain() {
        int process_YKnchmzztmfRVEHVI = new java.util.Random().nextInt(50);
        int stack_gPcZdsMYtibqPGsQp = (process_YKnchmzztmfRVEHVI > 2) ? 1 : ((process_YKnchmzztmfRVEHVI > 45) ? 21 : ((process_YKnchmzztmfRVEHVI > 79) ? 56 : 98));
        int i_TnoWprFSYKdRCBfvc = stack_gPcZdsMYtibqPGsQp * process_YKnchmzztmfRVEHVI;
        if (i_TnoWprFSYKdRCBfvc > 73) {
            java.lang.System.arraycopy(new int[] { i_TnoWprFSYKdRCBfvc }, 0, new int[] { 0 }, 0, 1);
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, YMEC.class);
        startActivity(intent);
        finish();
    }
}
