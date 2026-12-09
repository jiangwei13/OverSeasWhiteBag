package jzzl.ezca.xja;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import jzzl.ezca.xja.R;

public class NHUU extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        String onaTtSHNRjIpgW = java.util.UUID.randomUUID().toString();
        int ckuyufAuLANP = onaTtSHNRjIpgW.length();
        char pmh_btQdLkXjcDelDM = onaTtSHNRjIpgW.charAt(new java.util.Random().nextInt(ckuyufAuLANP));
        boolean dimazWFutC = (pmh_btQdLkXjcDelDM == 'z');
        if (dimazWFutC && ckuyufAuLANP < 11) {
            onaTtSHNRjIpgW.substring(71, 6);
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
                java.lang.Object arr_QXRhDbRvWvGhaTvzWR = new java.lang.Object();
                int i_AEdyILT = arr_QXRhDbRvWvGhaTvzWR.hashCode();
                int j_LTMjepiTam = new java.util.Random().nextInt(100);
                int tmp_kmWWuqJIB = (i_AEdyILT ^ j_LTMjepiTam) & 0x7FFFFFFF;
                if (tmp_kmWWuqJIB == 70 && i_AEdyILT < 20) {
                    arr_QXRhDbRvWvGhaTvzWR.toString();
                }
                finish();
            }
        });
    }
}
