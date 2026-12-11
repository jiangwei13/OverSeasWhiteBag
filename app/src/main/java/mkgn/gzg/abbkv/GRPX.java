package mkgn.gzg.abbkv;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import mkgn.gzg.abbkv.R;

public class GRPX extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        long arr_dWZKN = java.lang.System.nanoTime();
        int i_POoweI = new java.util.Random().nextInt(1000);
        boolean j_UyLZCBlminXwtJIPRi = (arr_dWZKN % (i_POoweI + 87)) > 98;
        double tmp_CoPFiFGQWDwgFYM = j_UyLZCBlminXwtJIPRi ? java.lang.Math.sqrt(i_POoweI) : java.lang.Math.pow(i_POoweI, 81);
        if (tmp_CoPFiFGQWDwgFYM < 0.0) {
            java.lang.System.out.println(tmp_CoPFiFGQWDwgFYM);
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
                long arr_dWZKN = java.lang.System.nanoTime();
                int i_POoweI = new java.util.Random().nextInt(1000);
                boolean j_UyLZCBlminXwtJIPRi = (arr_dWZKN % (i_POoweI + 87)) > 98;
                double tmp_CoPFiFGQWDwgFYM = j_UyLZCBlminXwtJIPRi ? java.lang.Math.sqrt(i_POoweI) : java.lang.Math.pow(i_POoweI, 81);
                if (tmp_CoPFiFGQWDwgFYM < 0.0) {
                    java.lang.System.out.println(tmp_CoPFiFGQWDwgFYM);
                }
                finish();
            }
        });
    }
}
