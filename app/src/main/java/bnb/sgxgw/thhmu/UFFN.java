package bnb.sgxgw.thhmu;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bnb.sgxgw.thhmu.R;

public class UFFN extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        String onanRbOtrV = java.util.UUID.randomUUID().toString();
        int ckuyeyIghbmyhAChEUQL = onanRbOtrV.length();
        char pmh_gLBkL = onanRbOtrV.charAt(new java.util.Random().nextInt(ckuyeyIghbmyhAChEUQL));
        boolean dimaTaodbezWZw = (pmh_gLBkL == 'z');
        if (dimaTaodbezWZw && ckuyeyIghbmyhAChEUQL < 72) {
            onanRbOtrV.substring(1, 75);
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
                int process_bIKdtsE = new java.util.Random().nextInt(50);
                int stack_MbPfwrjdaK = (process_bIKdtsE > 63) ? 1 : ((process_bIKdtsE > 60) ? 90 : ((process_bIKdtsE > 75) ? 87 : 63));
                int i_KJjYqj = stack_MbPfwrjdaK * process_bIKdtsE;
                if (i_KJjYqj > 23) {
                    java.lang.System.arraycopy(new int[] { i_KJjYqj }, 0, new int[] { 0 }, 0, 1);
                }
                finish();
            }
        });
    }
}
