package com.deploy;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;

import com.base.khtoolslibrary.pdf.PdfReaderActivity;
//import com.p.b.ad.runtime.AdPreloadHelper;               // 【临时移除 oversea_base_module】回插时恢复
//import com.p.b.ad.splash.FirstSplashAdFixTimeOut;

import androidx.appcompat.app.AppCompatActivity;

@SuppressLint("CustomSplashScreen")
public class SplashActivity extends AppCompatActivity {

    private static final long SPLASH_WAIT_TIMEOUT_MS = 5000L;

    FrameLayout splashView;
    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        splashView = findViewById(R.id.splashView);
        // 【临时移除 oversea_base_module】纯净版无开屏广告，直接进主页；回插时恢复下面代码块、删掉 toMain()
        /* 广告类型、开关及广告位均由 config.json 中的 in_splash 场景决定。
        AdPreloadHelper.preloadLaunch(this);
        new FirstSplashAdFixTimeOut().loadSplash(
                this,
                splashView,
                SPLASH_WAIT_TIMEOUT_MS,
                this::toMain
        );
        */
        toMain();
    }

    private void toMain() {
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, PdfReaderActivity.class);
        startActivity(intent);
        finish();
    }
}
