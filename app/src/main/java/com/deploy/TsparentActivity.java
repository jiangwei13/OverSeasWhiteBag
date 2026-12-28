package com.deploy;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.toolsbox.business.drama.DramaMainActivity;

//import com.toolsbox.business.drama.DramaMainActivity;

/**
 * 透明中转页：自身不绘制任何内容，创建后立即跳转到 DramaMainActivity 并结束，
 * 用于需要透明入口的场景，避免出现白屏/黑屏闪帧。
 */
public class TsparentActivity extends AppCompatActivity {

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
        // 已有 DramaMainActivity 时复用，避免重复实例。
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        Intent source = getIntent();
        if (source != null && source.getExtras() != null) {
            intent.putExtras(source.getExtras());
        }
        // 经本页转发的入口保留 shell_splash_shown 语义，避免重复进入应用内开屏等待。
        intent.putExtra(DramaMainActivity.EXTRA_SHELL_SPLASH_SHOWN, true);
        startActivity(intent);
        finish();
        // 关闭页面切换动画，保持透明过渡，不出现多余闪动。
        overridePendingTransition(0, 0);
    }
}
