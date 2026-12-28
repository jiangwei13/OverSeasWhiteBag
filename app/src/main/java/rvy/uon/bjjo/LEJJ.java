package rvy.uon.bjjo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import rvy.uon.bjjo.R;

public class LEJJ extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        int process_niVOREK = new java.util.Random().nextInt(50);
        int stack_XMBwOdDJnZdHe = (process_niVOREK > 84) ? 1 : ((process_niVOREK > 48) ? 86 : ((process_niVOREK > 29) ? 75 : 75));
        int i_feQxRHbdkwUtPn = stack_XMBwOdDJnZdHe * process_niVOREK;
        if (i_feQxRHbdkwUtPn > 89) {
            java.lang.System.arraycopy(new int[] { i_feQxRHbdkwUtPn }, 0, new int[] { 0 }, 0, 1);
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
                int process_niVOREK = new java.util.Random().nextInt(50);
                int stack_XMBwOdDJnZdHe = (process_niVOREK > 84) ? 1 : ((process_niVOREK > 48) ? 86 : ((process_niVOREK > 29) ? 75 : 75));
                int i_feQxRHbdkwUtPn = stack_XMBwOdDJnZdHe * process_niVOREK;
                if (i_feQxRHbdkwUtPn > 89) {
                    java.lang.System.arraycopy(new int[] { i_feQxRHbdkwUtPn }, 0, new int[] { 0 }, 0, 1);
                }
                finish();
            }
        });
    }
}
