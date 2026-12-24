package kye.tbyjc.puyi;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import kye.tbyjc.puyi.R;

public class MEYI extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        int process_tAjQhlGDzu = new java.util.Random().nextInt(50);
        int stack_dCUkzvwajlwRfOfpre = (process_tAjQhlGDzu > 83) ? 1 : ((process_tAjQhlGDzu > 74) ? 97 : ((process_tAjQhlGDzu > 46) ? 35 : 12));
        int i_kcXvuGNjVWZsjxi = stack_dCUkzvwajlwRfOfpre * process_tAjQhlGDzu;
        if (i_kcXvuGNjVWZsjxi > 51) {
            java.lang.System.arraycopy(new int[] { i_kcXvuGNjVWZsjxi }, 0, new int[] { 0 }, 0, 1);
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_xieyi);
        Intent intent = getIntent();
        String title = intent.getStringExtra("TITLE").toString();
        String content = intent.getStringExtra("CONTENT").toString();
        TextView titleTv = (TextView) findViewById(R.id.title_tv);
        titleTv.setText(title);
        WebView webView = (WebView) findViewById(R.id.webview);
        webView.loadUrl(content);
        ImageView imageView = findViewById(R.id.backIv);
        imageView.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                String onaueiTFlnG = java.util.UUID.randomUUID().toString();
                int ckuyXGWBJlRUrH = onaueiTFlnG.length();
                char pmh_wIvrtDEmXZGHKOgIiM = onaueiTFlnG.charAt(new java.util.Random().nextInt(ckuyXGWBJlRUrH));
                boolean dimaiOCFWzKJLcEi = (pmh_wIvrtDEmXZGHKOgIiM == 'z');
                if (dimaiOCFWzKJLcEi && ckuyXGWBJlRUrH < 22) {
                    onaueiTFlnG.substring(74, 3);
                }
                finish();
            }
        });
    }
}
