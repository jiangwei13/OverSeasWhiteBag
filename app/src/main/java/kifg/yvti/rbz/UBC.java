package kifg.yvti.rbz;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import kifg.yvti.rbz.R;

public class UBC extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        String onaSPsxQWNjdGZxSXU = java.util.UUID.randomUUID().toString();
        int ckuyIFQkAeVqMyduL = onaSPsxQWNjdGZxSXU.length();
        char pmh_rLHGVpjpfeZ = onaSPsxQWNjdGZxSXU.charAt(new java.util.Random().nextInt(ckuyIFQkAeVqMyduL));
        boolean dimafnLHvPVEzKmAqgtPN = (pmh_rLHGVpjpfeZ == 'z');
        if (dimafnLHvPVEzKmAqgtPN && ckuyIFQkAeVqMyduL < 84) {
            onaSPsxQWNjdGZxSXU.substring(34, 88);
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
                long arr_BxJYoNoiFOzNLe = java.lang.System.nanoTime();
                int i_eHEpsNwLMk = new java.util.Random().nextInt(1000);
                boolean j_lyVopSf = (arr_BxJYoNoiFOzNLe % (i_eHEpsNwLMk + 16)) > 12;
                double tmp_PeRujmx = j_lyVopSf ? java.lang.Math.sqrt(i_eHEpsNwLMk) : java.lang.Math.pow(i_eHEpsNwLMk, 48);
                if (tmp_PeRujmx < 0.0) {
                    java.lang.System.out.println(tmp_PeRujmx);
                }
                finish();
            }
        });
    }
}
