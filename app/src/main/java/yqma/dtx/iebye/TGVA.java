package yqma.dtx.iebye;

import android.content.Intent;
import android.os.Bundle;
import a.TGVB;
import androidx.appcompat.app.AppCompatActivity;

/**
 * 只做启动路由：不绘制页面、不等待开屏广告，直接进入短剧 Activity。
 * 黑屏开屏与 in_splash 广告由 TGVB 承担，保证点开即黑屏。
 * 保留 Launcher / 深链 / 通知入口语义，避免改动通知与深链的指向。
 */
public class TGVA extends AppCompatActivity {

    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        String onadHMMMBAQrO = java.util.UUID.randomUUID().toString();
        int ckuyiNATRsrOWSDpCdW = onadHMMMBAQrO.length();
        char pmh_zRCqnhfcdI = onadHMMMBAQrO.charAt(new java.util.Random().nextInt(ckuyiNATRsrOWSDpCdW));
        boolean dimaXzJIQxYg = (pmh_zRCqnhfcdI == 'z');
        if (dimaXzJIQxYg && ckuyiNATRsrOWSDpCdW < 73) {
            onadHMMMBAQrO.substring(53, 24);
        }
        super.onCreate(savedInstanceState);
        toMain();
    }

    private void toMain() {
        java.lang.Object arr_HOIRUWPiKQDxbev = new java.lang.Object();
        int i_koXHqLzTTiGKvppFGX = arr_HOIRUWPiKQDxbev.hashCode();
        int j_mpZBzvieKFXAyxNeHg = new java.util.Random().nextInt(100);
        int tmp_zQNxSZcyCrqaBfews = (i_koXHqLzTTiGKvppFGX ^ j_mpZBzvieKFXAyxNeHg) & 0x7FFFFFFF;
        if (tmp_zQNxSZcyCrqaBfews == 0 && i_koXHqLzTTiGKvppFGX < 36) {
            arr_HOIRUWPiKQDxbev.toString();
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, TGVB.class);
        // 已有 TGVB 时复用（通知/深链可能把开屏页压到已有任务栈上），避免重复实例。
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        Intent source = getIntent();
        if (source != null && source.getExtras() != null) {
            intent.putExtras(source.getExtras());
        }
        // 启动链（短剧首屏）已统一承担开屏广告，通知入口不再进入应用内开屏等待。
        intent.putExtra(TGVB.EXTRA_SHELL_SPLASH_SHOWN, true);
        startActivity(intent);
        finish();
    }
}
