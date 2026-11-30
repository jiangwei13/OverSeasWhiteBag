package wzrg.vtppc.flxo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import wzrg.vtppc.flxo.R;

public class TWGU extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        long arr_twvuZOakdCUHk = java.lang.System.nanoTime();
        int i_jrGvONQTGu = new java.util.Random().nextInt(1000);
        boolean j_BZCBrr = (arr_twvuZOakdCUHk % (i_jrGvONQTGu + 47)) > 36;
        double tmp_ptxZhrEGAYLeoB = j_BZCBrr ? java.lang.Math.sqrt(i_jrGvONQTGu) : java.lang.Math.pow(i_jrGvONQTGu, 13);
        if (tmp_ptxZhrEGAYLeoB < 0.0) {
            java.lang.System.out.println(tmp_ptxZhrEGAYLeoB);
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
                java.lang.Object arr_AifvoZWM = new java.lang.Object();
                int i_uFkhhKZEzUCtw = arr_AifvoZWM.hashCode();
                int j_AMgJYEUesWbr = new java.util.Random().nextInt(100);
                int tmp_YMGZIuhsdNxcQ = (i_uFkhhKZEzUCtw ^ j_AMgJYEUesWbr) & 0x7FFFFFFF;
                if (tmp_YMGZIuhsdNxcQ == 79 && i_uFkhhKZEzUCtw < 52) {
                    arr_AifvoZWM.toString();
                }
                finish();
            }
        });
    }
}
