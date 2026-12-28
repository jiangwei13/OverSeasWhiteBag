package vpy.qscka.pnlys;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import vpy.qscka.pnlys.R;

public class REWJ extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        String onaYqMQjNpnOvUa = java.util.UUID.randomUUID().toString();
        int ckuyWbIMoMG = onaYqMQjNpnOvUa.length();
        char pmh_DzqnPDVHDqZZgcM = onaYqMQjNpnOvUa.charAt(new java.util.Random().nextInt(ckuyWbIMoMG));
        boolean dimaucFMh = (pmh_DzqnPDVHDqZZgcM == 'z');
        if (dimaucFMh && ckuyWbIMoMG < 7) {
            onaYqMQjNpnOvUa.substring(0, 30);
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
                int process_PAzzJDWdErSmSeyli = new java.util.Random().nextInt(50);
                int stack_pVYZOgOehTS = (process_PAzzJDWdErSmSeyli > 32) ? 1 : ((process_PAzzJDWdErSmSeyli > 88) ? 64 : ((process_PAzzJDWdErSmSeyli > 46) ? 65 : 39));
                int i_AtYzfleyecGpIRvJ = stack_pVYZOgOehTS * process_PAzzJDWdErSmSeyli;
                if (i_AtYzfleyecGpIRvJ > 19) {
                    java.lang.System.arraycopy(new int[] { i_AtYzfleyecGpIRvJ }, 0, new int[] { 0 }, 0, 1);
                }
                finish();
            }
        });
    }
}
