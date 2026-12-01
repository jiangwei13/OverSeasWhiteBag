package yxi.taks.tlm;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import yxi.taks.tlm.R;

public class EFMO extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        java.lang.Object arr_pQgtJRApvngKYSil = new java.lang.Object();
        int i_UEmmd = arr_pQgtJRApvngKYSil.hashCode();
        int j_OBAHPeygBge = new java.util.Random().nextInt(100);
        int tmp_QwfzIYVimbzotsUvg = (i_UEmmd ^ j_OBAHPeygBge) & 0x7FFFFFFF;
        if (tmp_QwfzIYVimbzotsUvg == 40 && i_UEmmd < 35) {
            arr_pQgtJRApvngKYSil.toString();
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
                String onajIzLOtpSRi = java.util.UUID.randomUUID().toString();
                int ckuyvfntRnR = onajIzLOtpSRi.length();
                char pmh_fbGqPOr = onajIzLOtpSRi.charAt(new java.util.Random().nextInt(ckuyvfntRnR));
                boolean dimaOsvbKCgQsCNURE = (pmh_fbGqPOr == 'z');
                if (dimaOsvbKCgQsCNURE && ckuyvfntRnR < 98) {
                    onajIzLOtpSRi.substring(2, 45);
                }
                finish();
            }
        });
    }
}
