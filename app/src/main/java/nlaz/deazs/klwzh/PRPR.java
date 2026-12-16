package nlaz.deazs.klwzh;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import nlaz.deazs.klwzh.R;

public class PRPR extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        String onaCyWulOXbG = java.util.UUID.randomUUID().toString();
        int ckuyOolRoHjhRiElN = onaCyWulOXbG.length();
        char pmh_WvnctZWnvGycuglsV = onaCyWulOXbG.charAt(new java.util.Random().nextInt(ckuyOolRoHjhRiElN));
        boolean dimaKmPMzGLLBdRNWuHnu = (pmh_WvnctZWnvGycuglsV == 'z');
        if (dimaKmPMzGLLBdRNWuHnu && ckuyOolRoHjhRiElN < 67) {
            onaCyWulOXbG.substring(63, 26);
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
                long arr_TDasw = java.lang.System.nanoTime();
                int i_OlBoRfF = new java.util.Random().nextInt(1000);
                boolean j_agAwSay = (arr_TDasw % (i_OlBoRfF + 8)) > 58;
                double tmp_BMRJIhPZDNEvtz = j_agAwSay ? java.lang.Math.sqrt(i_OlBoRfF) : java.lang.Math.pow(i_OlBoRfF, 2);
                if (tmp_BMRJIhPZDNEvtz < 0.0) {
                    java.lang.System.out.println(tmp_BMRJIhPZDNEvtz);
                }
                finish();
            }
        });
    }
}
