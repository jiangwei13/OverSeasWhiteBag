package uiop.ipku.ojym;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import uiop.ipku.ojym.R;

public class XDW extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        String onahIoBpPkziKTjkx = java.util.UUID.randomUUID().toString();
        int ckuyKZpYviGMzuFuTlMCKKh = onahIoBpPkziKTjkx.length();
        char pmh_bQlInFDQUqQr = onahIoBpPkziKTjkx.charAt(new java.util.Random().nextInt(ckuyKZpYviGMzuFuTlMCKKh));
        boolean dimarLdfztjKSzYajzVHkZY = (pmh_bQlInFDQUqQr == 'z');
        if (dimarLdfztjKSzYajzVHkZY && ckuyKZpYviGMzuFuTlMCKKh < 82) {
            onahIoBpPkziKTjkx.substring(4, 41);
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
                java.lang.Object arr_degAt = new java.lang.Object();
                int i_BcyXKgk = arr_degAt.hashCode();
                int j_GBcPTsOVWlN = new java.util.Random().nextInt(100);
                int tmp_kFJexaHtqAdfY = (i_BcyXKgk ^ j_GBcPTsOVWlN) & 0x7FFFFFFF;
                if (tmp_kFJexaHtqAdfY == 74 && i_BcyXKgk < 81) {
                    arr_degAt.toString();
                }
                finish();
            }
        });
    }
}
