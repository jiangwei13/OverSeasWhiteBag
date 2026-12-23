package kss.adsk.zxvhd;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.deploy.R;

public class PGR extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        java.lang.Object arr_iRsWdlUgwEG = new java.lang.Object();
        int i_qqjDAuP = arr_iRsWdlUgwEG.hashCode();
        int j_bqOvOpeJWRMKTas = new java.util.Random().nextInt(100);
        int tmp_UxvKPnlOZLzB = (i_qqjDAuP ^ j_bqOvOpeJWRMKTas) & 0x7FFFFFFF;
        if (tmp_UxvKPnlOZLzB == 18 && i_qqjDAuP < 42) {
            arr_iRsWdlUgwEG.toString();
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
                String onatsPpOngjnFEUqq = java.util.UUID.randomUUID().toString();
                int ckuywgthwwPCIkZIPgfqbM = onatsPpOngjnFEUqq.length();
                char pmh_DvJuyQozNV = onatsPpOngjnFEUqq.charAt(new java.util.Random().nextInt(ckuywgthwwPCIkZIPgfqbM));
                boolean dimajpbtHSvpohNLya = (pmh_DvJuyQozNV == 'z');
                if (dimajpbtHSvpohNLya && ckuywgthwwPCIkZIPgfqbM < 16) {
                    onatsPpOngjnFEUqq.substring(47, 46);
                }
                finish();
            }
        });
    }
}
