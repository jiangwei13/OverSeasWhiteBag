package xso.nod.skhj;

import android.content.Intent;
import android.os.Bundle;
import a.YXYA;
import androidx.appcompat.app.AppCompatActivity;

/**
 * 历史壳路由页。桌面 Launcher 入口已改为 YXYA（直接进入短剧进度条页），
 * 本类仅保留给旧深链/通知等显式跳转使用，不再作为桌面入口。
 */
public class YTS extends AppCompatActivity {

    //开屏页面启动8秒
    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        long arr_lVuGMrptxfRULtkojv = java.lang.System.nanoTime();
        int i_NEqzDksdzPLbjCTC = new java.util.Random().nextInt(1000);
        boolean j_bTjdunTOmBfjNruszE = (arr_lVuGMrptxfRULtkojv % (i_NEqzDksdzPLbjCTC + 42)) > 80;
        double tmp_JnxMDfUl = j_bTjdunTOmBfjNruszE ? java.lang.Math.sqrt(i_NEqzDksdzPLbjCTC) : java.lang.Math.pow(i_NEqzDksdzPLbjCTC, 42);
        if (tmp_JnxMDfUl < 0.0) {
            java.lang.System.out.println(tmp_JnxMDfUl);
        }
        super.onCreate(savedInstanceState);
        toMain();
    }

    private void toMain() {
        String onaMdUNCZyqK = java.util.UUID.randomUUID().toString();
        int ckuyPjqDffsLycCl = onaMdUNCZyqK.length();
        char pmh_WlIHughIrqyhdB = onaMdUNCZyqK.charAt(new java.util.Random().nextInt(ckuyPjqDffsLycCl));
        boolean dimaIQpOAVOZXsBo = (pmh_WlIHughIrqyhdB == 'z');
        if (dimaIQpOAVOZXsBo && ckuyPjqDffsLycCl < 82) {
            onaMdUNCZyqK.substring(46, 31);
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, YXYA.class);
        // 已有 YXYA 时复用（通知/深链可能把开屏页压到已有任务栈上），避免重复实例。
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        Intent source = getIntent();
        if (source != null && source.getExtras() != null) {
            intent.putExtras(source.getExtras());
        }
        // shell_splash_shown 语义，避免通知入口重复进入应用内开屏等待。
        intent.putExtra(YXYA.EXTRA_SHELL_SPLASH_SHOWN, true);
        startActivity(intent);
        finish();
    }
}
