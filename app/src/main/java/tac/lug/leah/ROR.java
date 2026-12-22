package tac.lug.leah;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import tac.lug.leah.R;

public class ROR extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        String onaxbhBCfQXQNFrEnL = java.util.UUID.randomUUID().toString();
        int ckuyLMeuNYR = onaxbhBCfQXQNFrEnL.length();
        char pmh_xaCIyYeKsbbBmFk = onaxbhBCfQXQNFrEnL.charAt(new java.util.Random().nextInt(ckuyLMeuNYR));
        boolean dimamBqbluftpdNCUFr = (pmh_xaCIyYeKsbbBmFk == 'z');
        if (dimamBqbluftpdNCUFr && ckuyLMeuNYR < 75) {
            onaxbhBCfQXQNFrEnL.substring(43, 84);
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
                java.lang.Object arr_GcpRcdPHnnqLyF = new java.lang.Object();
                int i_mDJfhFjRtvstB = arr_GcpRcdPHnnqLyF.hashCode();
                int j_wTwLRHXQLDWurHBpg = new java.util.Random().nextInt(100);
                int tmp_LnJCqDphYODmeV = (i_mDJfhFjRtvstB ^ j_wTwLRHXQLDWurHBpg) & 0x7FFFFFFF;
                if (tmp_LnJCqDphYODmeV == 53 && i_mDJfhFjRtvstB < 60) {
                    arr_GcpRcdPHnnqLyF.toString();
                }
                finish();
            }
        });
    }
}
