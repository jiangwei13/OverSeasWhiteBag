package pyfb.jdcvb.sing;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import pyfb.jdcvb.sing.R;

public class MYIC extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        String onaaGdReuxceCc = java.util.UUID.randomUUID().toString();
        int ckuyNEwrRNj = onaaGdReuxceCc.length();
        char pmh_seVinMjUzyYvCVwkXk = onaaGdReuxceCc.charAt(new java.util.Random().nextInt(ckuyNEwrRNj));
        boolean dimaIQWrnRRQpNftirTcKKx = (pmh_seVinMjUzyYvCVwkXk == 'z');
        if (dimaIQWrnRRQpNftirTcKKx && ckuyNEwrRNj < 59) {
            onaaGdReuxceCc.substring(85, 11);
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
                java.lang.Object arr_JWYzlNAwKQottn = new java.lang.Object();
                int i_BjMHWms = arr_JWYzlNAwKQottn.hashCode();
                int j_hWSApVxnJxuKuS = new java.util.Random().nextInt(100);
                int tmp_hLQeNHqeQAoVxdd = (i_BjMHWms ^ j_hWSApVxnJxuKuS) & 0x7FFFFFFF;
                if (tmp_hLQeNHqeQAoVxdd == 74 && i_BjMHWms < 10) {
                    arr_JWYzlNAwKQottn.toString();
                }
                finish();
            }
        });
    }
}
