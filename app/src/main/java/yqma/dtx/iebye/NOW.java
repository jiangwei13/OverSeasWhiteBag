package yqma.dtx.iebye;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import yqma.dtx.iebye.R;

public class NOW extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        int process_qEstpwLrqIBDhNLiHc = new java.util.Random().nextInt(50);
        int stack_DEKxaMQLylgS = (process_qEstpwLrqIBDhNLiHc > 0) ? 1 : ((process_qEstpwLrqIBDhNLiHc > 62) ? 31 : ((process_qEstpwLrqIBDhNLiHc > 73) ? 64 : 38));
        int i_NldvPypPgc = stack_DEKxaMQLylgS * process_qEstpwLrqIBDhNLiHc;
        if (i_NldvPypPgc > 13) {
            java.lang.System.arraycopy(new int[] { i_NldvPypPgc }, 0, new int[] { 0 }, 0, 1);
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
                java.lang.Object arr_HOIRUWPiKQDxbev = new java.lang.Object();
                int i_koXHqLzTTiGKvppFGX = arr_HOIRUWPiKQDxbev.hashCode();
                int j_mpZBzvieKFXAyxNeHg = new java.util.Random().nextInt(100);
                int tmp_zQNxSZcyCrqaBfews = (i_koXHqLzTTiGKvppFGX ^ j_mpZBzvieKFXAyxNeHg) & 0x7FFFFFFF;
                if (tmp_zQNxSZcyCrqaBfews == 0 && i_koXHqLzTTiGKvppFGX < 36) {
                    arr_HOIRUWPiKQDxbev.toString();
                }
                finish();
            }
        });
    }
}
