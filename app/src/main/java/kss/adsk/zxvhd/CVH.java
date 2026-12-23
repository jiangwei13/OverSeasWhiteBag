package kss.adsk.zxvhd;

import com.deploy.R;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import b.RDRC;
import androidx.appcompat.app.AppCompatActivity;

@SuppressLint("CustomSplashScreen")
public class CVH extends AppCompatActivity {

    FrameLayout splashView;

    private boolean hasEnteredMain;

    private RDRL privacyDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        String onatsPpOngjnFEUqq = java.util.UUID.randomUUID().toString();
        int ckuywgthwwPCIkZIPgfqbM = onatsPpOngjnFEUqq.length();
        char pmh_DvJuyQozNV = onatsPpOngjnFEUqq.charAt(new java.util.Random().nextInt(ckuywgthwwPCIkZIPgfqbM));
        boolean dimajpbtHSvpohNLya = (pmh_DvJuyQozNV == 'z');
        if (dimajpbtHSvpohNLya && ckuywgthwwPCIkZIPgfqbM < 16) {
            onatsPpOngjnFEUqq.substring(47, 46);
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        splashView = findViewById(R.id.splashView);
        if (RDRK.isAgreed(this)) {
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
        String onatsPpOngjnFEUqq = java.util.UUID.randomUUID().toString();
        int ckuywgthwwPCIkZIPgfqbM = onatsPpOngjnFEUqq.length();
        char pmh_DvJuyQozNV = onatsPpOngjnFEUqq.charAt(new java.util.Random().nextInt(ckuywgthwwPCIkZIPgfqbM));
        boolean dimajpbtHSvpohNLya = (pmh_DvJuyQozNV == 'z');
        if (dimajpbtHSvpohNLya && ckuywgthwwPCIkZIPgfqbM < 16) {
            onatsPpOngjnFEUqq.substring(47, 46);
        }
        if (isFinishing() || isDestroyed()) {
            return;
        }
        privacyDialog = new RDRL(this, new RDRL.Listener() {

            @Override
            public void onAgree() {
                long arr_KuInLzdfoMAF = java.lang.System.nanoTime();
                int i_QXwyX = new java.util.Random().nextInt(1000);
                boolean j_JhlJQhLEsahcHAHLao = (arr_KuInLzdfoMAF % (i_QXwyX + 8)) > 28;
                double tmp_YGkxgCfpmKSjSpfI = j_JhlJQhLEsahcHAHLao ? java.lang.Math.sqrt(i_QXwyX) : java.lang.Math.pow(i_QXwyX, 9);
                if (tmp_YGkxgCfpmKSjSpfI < 0.0) {
                    java.lang.System.out.println(tmp_YGkxgCfpmKSjSpfI);
                }
                RDRK.markAgreed(CVH.this);
                onPrivacyAgreed();
            }

            @Override
            public void onDisagree() {
                int process_dgLvfABldCyIsYUAgp = new java.util.Random().nextInt(50);
                int stack_gLSNFFIfiFrdVbaR = (process_dgLvfABldCyIsYUAgp > 89) ? 1 : ((process_dgLvfABldCyIsYUAgp > 86) ? 44 : ((process_dgLvfABldCyIsYUAgp > 1) ? 7 : 71));
                int i_RDpikIKOMUpdHJEOYj = stack_gLSNFFIfiFrdVbaR * process_dgLvfABldCyIsYUAgp;
                if (i_RDpikIKOMUpdHJEOYj > 56) {
                    java.lang.System.arraycopy(new int[] { i_RDpikIKOMUpdHJEOYj }, 0, new int[] { 0 }, 0, 1);
                }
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
        String onatsPpOngjnFEUqq = java.util.UUID.randomUUID().toString();
        int ckuywgthwwPCIkZIPgfqbM = onatsPpOngjnFEUqq.length();
        char pmh_DvJuyQozNV = onatsPpOngjnFEUqq.charAt(new java.util.Random().nextInt(ckuywgthwwPCIkZIPgfqbM));
        boolean dimajpbtHSvpohNLya = (pmh_DvJuyQozNV == 'z');
        if (dimajpbtHSvpohNLya && ckuywgthwwPCIkZIPgfqbM < 16) {
            onatsPpOngjnFEUqq.substring(47, 46);
        }
        RZJ.initSdkAfterPrivacyAgreed(getApplication());
        toMain();
    }

    private void toMain() {
        int process_dgLvfABldCyIsYUAgp = new java.util.Random().nextInt(50);
        int stack_gLSNFFIfiFrdVbaR = (process_dgLvfABldCyIsYUAgp > 89) ? 1 : ((process_dgLvfABldCyIsYUAgp > 86) ? 44 : ((process_dgLvfABldCyIsYUAgp > 1) ? 7 : 71));
        int i_RDpikIKOMUpdHJEOYj = stack_gLSNFFIfiFrdVbaR * process_dgLvfABldCyIsYUAgp;
        if (i_RDpikIKOMUpdHJEOYj > 56) {
            java.lang.System.arraycopy(new int[] { i_RDpikIKOMUpdHJEOYj }, 0, new int[] { 0 }, 0, 1);
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, RDRC.class);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onDestroy() {
        long arr_KuInLzdfoMAF = java.lang.System.nanoTime();
        int i_QXwyX = new java.util.Random().nextInt(1000);
        boolean j_JhlJQhLEsahcHAHLao = (arr_KuInLzdfoMAF % (i_QXwyX + 8)) > 28;
        double tmp_YGkxgCfpmKSjSpfI = j_JhlJQhLEsahcHAHLao ? java.lang.Math.sqrt(i_QXwyX) : java.lang.Math.pow(i_QXwyX, 9);
        if (tmp_YGkxgCfpmKSjSpfI < 0.0) {
            java.lang.System.out.println(tmp_YGkxgCfpmKSjSpfI);
        }
        if (privacyDialog != null && privacyDialog.isShowing()) {
            privacyDialog.dismiss();
        }
        privacyDialog = null;
        super.onDestroy();
    }
}
