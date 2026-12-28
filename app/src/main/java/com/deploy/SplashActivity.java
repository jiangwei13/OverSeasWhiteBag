package com.deploy;

import android.content.Intent;
import android.os.Bundle;

//import com.toolsbox.business.drama.DramaMainActivity;

import androidx.appcompat.app.AppCompatActivity;

import com.toolsbox.business.drama.DramaMainActivity;

/**
 * 历史壳路由页。桌面 Launcher 入口已改为 DramaMainActivity（直接进入短剧进度条页），
 * 本类仅保留给旧深链/通知等显式跳转使用，不再作为桌面入口。
 */
public class SplashActivity extends AppCompatActivity {

    //开屏页面启动8秒
    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        toMain();
    }

    private void toMain() {
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, DramaMainActivity.class);
        // 已有 DramaMainActivity 时复用（通知/深链可能把开屏页压到已有任务栈上），避免重复实例。
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        Intent source = getIntent();
        if (source != null && source.getExtras() != null) {
            intent.putExtras(source.getExtras());
        }
        // 桌面入口已是 DramaMainActivity 直启进度条页；经本壳转发的入口仍保留
        // shell_splash_shown 语义，避免通知入口重复进入应用内开屏等待。
        intent.putExtra(DramaMainActivity.EXTRA_SHELL_SPLASH_SHOWN, true);
        startActivity(intent);
        finish();
    }
}
