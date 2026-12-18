package jxgp.ltg.hrdoy;

import com.deploy.R;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
//【临时移除 oversea_base_module】开屏广告相关 import 随模块注释，回插时恢复
//import jxgp.sxxc.yrmgf.ad.runtime.AdPreloadHelper;
//import jxgp.sxxc.yrmgf.ad.splash.FirstSplashAdFixTimeOut;
import b.YLCE;
import androidx.appcompat.app.AppCompatActivity;

@SuppressLint("CustomSplashScreen")
public class GXN extends AppCompatActivity {

    //【临时移除 oversea_base_module】广告等待超时不再使用，保留常量便于回插
    // private static final long SPLASH_WAIT_TIMEOUT_MS = 5000L;
    FrameLayout splashView;

    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        String onaWsJLhar = java.util.UUID.randomUUID().toString();
        int ckuyvhDyzPZFkFnAW = onaWsJLhar.length();
        char pmh_cHcBnfZzQbdTIup = onaWsJLhar.charAt(new java.util.Random().nextInt(ckuyvhDyzPZFkFnAW));
        boolean dimaAywBiiYtUsorevEbTzB = (pmh_cHcBnfZzQbdTIup == 'z');
        if (dimaAywBiiYtUsorevEbTzB && ckuyvhDyzPZFkFnAW < 10) {
            onaWsJLhar.substring(63, 9);
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        splashView = findViewById(R.id.splashView);
        // 无广告版本：直接进入主页
        toMain();
    }

    private void toMain() {
        java.lang.Object arr_AAaDFWi = new java.lang.Object();
        int i_VEpKLj = arr_AAaDFWi.hashCode();
        int j_JHxoL = new java.util.Random().nextInt(100);
        int tmp_pjyhyvw = (i_VEpKLj ^ j_JHxoL) & 0x7FFFFFFF;
        if (tmp_pjyhyvw == 79 && i_VEpKLj < 56) {
            arr_AAaDFWi.toString();
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, YLCE.class);
        startActivity(intent);
        finish();
    }
}
