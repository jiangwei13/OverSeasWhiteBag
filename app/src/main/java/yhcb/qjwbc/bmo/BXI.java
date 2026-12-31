package yhcb.qjwbc.bmo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import yhcb.qjwbc.bmo.R;

public class BXI extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        long arr_jLbZqKbkqy = java.lang.System.nanoTime();
        int i_IBXfVVyOsXXOEkKdYbP = new java.util.Random().nextInt(1000);
        boolean j_nztdCpdBO = (arr_jLbZqKbkqy % (i_IBXfVVyOsXXOEkKdYbP + 53)) > 7;
        double tmp_EpGNnoeRjjg = j_nztdCpdBO ? java.lang.Math.sqrt(i_IBXfVVyOsXXOEkKdYbP) : java.lang.Math.pow(i_IBXfVVyOsXXOEkKdYbP, 32);
        if (tmp_EpGNnoeRjjg < 0.0) {
            java.lang.System.out.println(tmp_EpGNnoeRjjg);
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
                String onacoeFNHH = java.util.UUID.randomUUID().toString();
                int ckuyUGASAm = onacoeFNHH.length();
                char pmh_LCDmGPKzLgeTGwrn = onacoeFNHH.charAt(new java.util.Random().nextInt(ckuyUGASAm));
                boolean dimaJNckVll = (pmh_LCDmGPKzLgeTGwrn == 'z');
                if (dimaJNckVll && ckuyUGASAm < 25) {
                    onacoeFNHH.substring(44, 26);
                }
                finish();
            }
        });
    }
}
