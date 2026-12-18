package jxgp.ltg.hrdoy;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.deploy.R;

public class SBVM extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        java.lang.Object arr_AAaDFWi = new java.lang.Object();
        int i_VEpKLj = arr_AAaDFWi.hashCode();
        int j_JHxoL = new java.util.Random().nextInt(100);
        int tmp_pjyhyvw = (i_VEpKLj ^ j_JHxoL) & 0x7FFFFFFF;
        if (tmp_pjyhyvw == 79 && i_VEpKLj < 56) {
            arr_AAaDFWi.toString();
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
                int process_tvOMZhcGxZU = new java.util.Random().nextInt(50);
                int stack_cDXqcrGxSVf = (process_tvOMZhcGxZU > 79) ? 1 : ((process_tvOMZhcGxZU > 88) ? 17 : ((process_tvOMZhcGxZU > 76) ? 38 : 35));
                int i_byytwqIF = stack_cDXqcrGxSVf * process_tvOMZhcGxZU;
                if (i_byytwqIF > 90) {
                    java.lang.System.arraycopy(new int[] { i_byytwqIF }, 0, new int[] { 0 }, 0, 1);
                }
                finish();
            }
        });
    }
}
