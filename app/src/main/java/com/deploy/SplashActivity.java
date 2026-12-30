package com.deploy;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;

import com.p.b.ad.runtime.AdPreloadHelper;
import com.p.b.ad.splash.FirstSplashAdFixTimeOut;
import com.toolsbox.business.cleantidy.ui.CleanTidyActivity;

import androidx.appcompat.app.AppCompatActivity;

@SuppressLint("CustomSplashScreen")
public class SplashActivity extends AppCompatActivity {

    private static final long SPLASH_WAIT_TIMEOUT_MS = 5000L;

    FrameLayout splashView;
    private boolean hasEnteredMain;
    private PrivacyDialog privacyDialog;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        splashView = findViewById(R.id.splashView);
        if (PrivacyPrefs.isAgreed(this)) {
            // 已同意（老用户/覆盖安装）：走同意后的统一入口（幂等初始化 SDK 并进入业务）
            onPrivacyAgreed();
        } else {
            showPrivacyDialog();
        }

    }


    /**
     * 首次启动：先展示隐私政策弹窗，用户同意前不进入业务、不初始化任何 SDK。
     */
    private void showPrivacyDialog() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        privacyDialog = new PrivacyDialog(this, new PrivacyDialog.Listener() {
            @Override
            public void onAgree() {
                PrivacyPrefs.markAgreed(SplashActivity.this);
                onPrivacyAgreed();
            }

            @Override
            public void onDisagree() {
                finishAndRemoveTask();
            }
        });
        privacyDialog.show();
    }

    /**
     * 用户已同意隐私政策后的统一入口：先初始化 SDK，再进入业务。
     * 同意前不调用任何 SDK（广告/归因/统计）。
     */
    private void onPrivacyAgreed() {
       // TheApplication.initSdkAfterPrivacyAgreed(getApplication());
        // 广告类型、开关及广告位均由 config.json 中的 in_splash 场景决定。
        AdPreloadHelper.preloadLaunch(this);
        new FirstSplashAdFixTimeOut().loadSplash(
                this,
                splashView,
                SPLASH_WAIT_TIMEOUT_MS,
                this::toMain
        );
        toMain();
    }
    private void toMain() {
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, CleanTidyActivity.class);
        startActivity(intent);
        finish();
    }




    @Override
    protected void onDestroy() {
        if (privacyDialog != null && privacyDialog.isShowing()) {
            privacyDialog.dismiss();
        }
        privacyDialog = null;
        super.onDestroy();
    }
}


