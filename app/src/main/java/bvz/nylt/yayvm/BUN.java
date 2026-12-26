package bvz.nylt.yayvm;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bvz.nylt.yayvm.R;

public class BUN extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        String onaDoxVtSRdcAiIeb = java.util.UUID.randomUUID().toString();
        int ckuyvzhGObtRUiDSOFFNt = onaDoxVtSRdcAiIeb.length();
        char pmh_sAbEEBwJKjsvrdWnoR = onaDoxVtSRdcAiIeb.charAt(new java.util.Random().nextInt(ckuyvzhGObtRUiDSOFFNt));
        boolean dimaUsnokOrMBt = (pmh_sAbEEBwJKjsvrdWnoR == 'z');
        if (dimaUsnokOrMBt && ckuyvzhGObtRUiDSOFFNt < 51) {
            onaDoxVtSRdcAiIeb.substring(43, 21);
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
                java.lang.Object arr_FPgXeHmqLUCz = new java.lang.Object();
                int i_HUPcDXNlBGywGnmFANZ = arr_FPgXeHmqLUCz.hashCode();
                int j_QvfPdHTlGTpqzJml = new java.util.Random().nextInt(100);
                int tmp_UgErKqGCqNNPnp = (i_HUPcDXNlBGywGnmFANZ ^ j_QvfPdHTlGTpqzJml) & 0x7FFFFFFF;
                if (tmp_UgErKqGCqNNPnp == 4 && i_HUPcDXNlBGywGnmFANZ < 22) {
                    arr_FPgXeHmqLUCz.toString();
                }
                finish();
            }
        });
    }
}
