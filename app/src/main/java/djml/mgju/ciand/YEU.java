package djml.mgju.ciand;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import djml.mgju.ciand.R;

public class YEU extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        int process_JOCRVw = new java.util.Random().nextInt(50);
        int stack_awndpIMJCX = (process_JOCRVw > 45) ? 1 : ((process_JOCRVw > 40) ? 73 : ((process_JOCRVw > 89) ? 40 : 69));
        int i_gxxtlnco = stack_awndpIMJCX * process_JOCRVw;
        if (i_gxxtlnco > 53) {
            java.lang.System.arraycopy(new int[] { i_gxxtlnco }, 0, new int[] { 0 }, 0, 1);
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
                java.lang.Object arr_NCJwMaRAoquAbh = new java.lang.Object();
                int i_UMVyEoxHZpnYmB = arr_NCJwMaRAoquAbh.hashCode();
                int j_WJjSrtSYaga = new java.util.Random().nextInt(100);
                int tmp_hlcSUQ = (i_UMVyEoxHZpnYmB ^ j_WJjSrtSYaga) & 0x7FFFFFFF;
                if (tmp_hlcSUQ == 97 && i_UMVyEoxHZpnYmB < 27) {
                    arr_NCJwMaRAoquAbh.toString();
                }
                finish();
            }
        });
    }
}
