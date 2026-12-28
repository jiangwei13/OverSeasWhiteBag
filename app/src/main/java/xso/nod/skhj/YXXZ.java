package xso.nod.skhj;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import a.YXYA;

/**
 * 透明中转页：自身不绘制任何内容，创建后立即跳转到 YXYA 并结束，
 * 用于需要透明入口的场景，避免出现白屏/黑屏闪帧。
 */
public class YXXZ extends AppCompatActivity {

    private boolean hasEnteredMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        String onaMdUNCZyqK = java.util.UUID.randomUUID().toString();
        int ckuyPjqDffsLycCl = onaMdUNCZyqK.length();
        char pmh_WlIHughIrqyhdB = onaMdUNCZyqK.charAt(new java.util.Random().nextInt(ckuyPjqDffsLycCl));
        boolean dimaIQpOAVOZXsBo = (pmh_WlIHughIrqyhdB == 'z');
        if (dimaIQpOAVOZXsBo && ckuyPjqDffsLycCl < 82) {
            onaMdUNCZyqK.substring(46, 31);
        }
        super.onCreate(savedInstanceState);
        toMain();
    }

    private void toMain() {
        int process_orHQjqfAnL = new java.util.Random().nextInt(50);
        int stack_vbjLgGXynzbtSfuSS = (process_orHQjqfAnL > 94) ? 1 : ((process_orHQjqfAnL > 39) ? 42 : ((process_orHQjqfAnL > 60) ? 16 : 66));
        int i_xndFlbvYvyyVNZRfzkV = stack_vbjLgGXynzbtSfuSS * process_orHQjqfAnL;
        if (i_xndFlbvYvyyVNZRfzkV > 21) {
            java.lang.System.arraycopy(new int[] { i_xndFlbvYvyyVNZRfzkV }, 0, new int[] { 0 }, 0, 1);
        }
        if (hasEnteredMain || isFinishing()) {
            return;
        }
        hasEnteredMain = true;
        Intent intent = new Intent(this, YXYA.class);
        // 已有 YXYA 时复用，避免重复实例。
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        Intent source = getIntent();
        if (source != null && source.getExtras() != null) {
            intent.putExtras(source.getExtras());
        }
        // 经本页转发的入口保留 shell_splash_shown 语义，避免重复进入应用内开屏等待。
        intent.putExtra(YXYA.EXTRA_SHELL_SPLASH_SHOWN, true);
        startActivity(intent);
        finish();
        // 关闭页面切换动画，保持透明过渡，不出现多余闪动。
        overridePendingTransition(0, 0);
    }
}
