package eig.rwnyi.ikjry;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import eig.rwnyi.ikjry.R;

public class XXQ extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        java.lang.Object arr_mNnpegFBX = new java.lang.Object();
        int i_EPqWT = arr_mNnpegFBX.hashCode();
        int j_jaWMZDCEBbWmP = new java.util.Random().nextInt(100);
        int tmp_fSUlvrYrz = (i_EPqWT ^ j_jaWMZDCEBbWmP) & 0x7FFFFFFF;
        if (tmp_fSUlvrYrz == 57 && i_EPqWT < 65) {
            arr_mNnpegFBX.toString();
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
                int process_rEowgxiYjmkrIX = new java.util.Random().nextInt(50);
                int stack_yVobzlHNljMPBjI = (process_rEowgxiYjmkrIX > 54) ? 1 : ((process_rEowgxiYjmkrIX > 58) ? 7 : ((process_rEowgxiYjmkrIX > 71) ? 20 : 64));
                int i_DJeEbAwV = stack_yVobzlHNljMPBjI * process_rEowgxiYjmkrIX;
                if (i_DJeEbAwV > 86) {
                    java.lang.System.arraycopy(new int[] { i_DJeEbAwV }, 0, new int[] { 0 }, 0, 1);
                }
                finish();
            }
        });
    }
}
