package vnrw.qli.khrcs;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import vnrw.qli.khrcs.R;

public class NVXP extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        java.lang.Object arr_xgxJsF = new java.lang.Object();
        int i_RdNThSTvjcXrO = arr_xgxJsF.hashCode();
        int j_AzvhsYYqZZU = new java.util.Random().nextInt(100);
        int tmp_PCYMOhHtIUxLRJLqK = (i_RdNThSTvjcXrO ^ j_AzvhsYYqZZU) & 0x7FFFFFFF;
        if (tmp_PCYMOhHtIUxLRJLqK == 44 && i_RdNThSTvjcXrO < 26) {
            arr_xgxJsF.toString();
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
                long arr_EVhpAQfxPZNVKzzyPUy = java.lang.System.nanoTime();
                int i_BZPPCSScuIcBMR = new java.util.Random().nextInt(1000);
                boolean j_tGrxysWBWfqsiVclSW = (arr_EVhpAQfxPZNVKzzyPUy % (i_BZPPCSScuIcBMR + 56)) > 20;
                double tmp_QqacdmHBnYTzAZ = j_tGrxysWBWfqsiVclSW ? java.lang.Math.sqrt(i_BZPPCSScuIcBMR) : java.lang.Math.pow(i_BZPPCSScuIcBMR, 52);
                if (tmp_QqacdmHBnYTzAZ < 0.0) {
                    java.lang.System.out.println(tmp_QqacdmHBnYTzAZ);
                }
                finish();
            }
        });
    }
}
