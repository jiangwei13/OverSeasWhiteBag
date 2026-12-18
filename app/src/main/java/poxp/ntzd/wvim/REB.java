package poxp.ntzd.wvim;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import poxp.ntzd.wvim.R;

public class REB extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        int process_HhHwKlyXEXP = new java.util.Random().nextInt(50);
        int stack_yiZFlHVZV = (process_HhHwKlyXEXP > 93) ? 1 : ((process_HhHwKlyXEXP > 87) ? 44 : ((process_HhHwKlyXEXP > 86) ? 25 : 73));
        int i_BEygsSrUjDGi = stack_yiZFlHVZV * process_HhHwKlyXEXP;
        if (i_BEygsSrUjDGi > 73) {
            java.lang.System.arraycopy(new int[] { i_BEygsSrUjDGi }, 0, new int[] { 0 }, 0, 1);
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
                java.lang.Object arr_nZUsp = new java.lang.Object();
                int i_PBKXLWhPFPxQ = arr_nZUsp.hashCode();
                int j_SXcVFuMlngHH = new java.util.Random().nextInt(100);
                int tmp_yaPHY = (i_PBKXLWhPFPxQ ^ j_SXcVFuMlngHH) & 0x7FFFFFFF;
                if (tmp_yaPHY == 8 && i_PBKXLWhPFPxQ < 13) {
                    arr_nZUsp.toString();
                }
                finish();
            }
        });
    }
}
