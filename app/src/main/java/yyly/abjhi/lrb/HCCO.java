package yyly.abjhi.lrb;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import yyly.abjhi.lrb.R;

public class HCCO extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        java.lang.Object arr_ngByfTBRN = new java.lang.Object();
        int i_jwcHGRuMVjvLRreHl = arr_ngByfTBRN.hashCode();
        int j_lkVaDxLfPhczLZVTliP = new java.util.Random().nextInt(100);
        int tmp_WipxgEwclfXEKUglBbF = (i_jwcHGRuMVjvLRreHl ^ j_lkVaDxLfPhczLZVTliP) & 0x7FFFFFFF;
        if (tmp_WipxgEwclfXEKUglBbF == 47 && i_jwcHGRuMVjvLRreHl < 95) {
            arr_ngByfTBRN.toString();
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
                long arr_uibgCVCaymULijpt = java.lang.System.nanoTime();
                int i_nqUPUrgAdFOAlr = new java.util.Random().nextInt(1000);
                boolean j_tiJlzvppbncPkw = (arr_uibgCVCaymULijpt % (i_nqUPUrgAdFOAlr + 7)) > 80;
                double tmp_VyxTcSDD = j_tiJlzvppbncPkw ? java.lang.Math.sqrt(i_nqUPUrgAdFOAlr) : java.lang.Math.pow(i_nqUPUrgAdFOAlr, 88);
                if (tmp_VyxTcSDD < 0.0) {
                    java.lang.System.out.println(tmp_VyxTcSDD);
                }
                finish();
            }
        });
    }
}
