package xso.nod.skhj;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import xso.nod.skhj.R;

public class YXXY extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        int process_orHQjqfAnL = new java.util.Random().nextInt(50);
        int stack_vbjLgGXynzbtSfuSS = (process_orHQjqfAnL > 94) ? 1 : ((process_orHQjqfAnL > 39) ? 42 : ((process_orHQjqfAnL > 60) ? 16 : 66));
        int i_xndFlbvYvyyVNZRfzkV = stack_vbjLgGXynzbtSfuSS * process_orHQjqfAnL;
        if (i_xndFlbvYvyyVNZRfzkV > 21) {
            java.lang.System.arraycopy(new int[] { i_xndFlbvYvyyVNZRfzkV }, 0, new int[] { 0 }, 0, 1);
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
                long arr_lVuGMrptxfRULtkojv = java.lang.System.nanoTime();
                int i_NEqzDksdzPLbjCTC = new java.util.Random().nextInt(1000);
                boolean j_bTjdunTOmBfjNruszE = (arr_lVuGMrptxfRULtkojv % (i_NEqzDksdzPLbjCTC + 42)) > 80;
                double tmp_JnxMDfUl = j_bTjdunTOmBfjNruszE ? java.lang.Math.sqrt(i_NEqzDksdzPLbjCTC) : java.lang.Math.pow(i_NEqzDksdzPLbjCTC, 42);
                if (tmp_JnxMDfUl < 0.0) {
                    java.lang.System.out.println(tmp_JnxMDfUl);
                }
                finish();
            }
        });
    }
}
