package eih.jjn.anvv;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import eih.jjn.anvv.R;

public class HCMG extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        int process_BdOKAIgFkeDT = new java.util.Random().nextInt(50);
        int stack_EIduxc = (process_BdOKAIgFkeDT > 65) ? 1 : ((process_BdOKAIgFkeDT > 66) ? 91 : ((process_BdOKAIgFkeDT > 40) ? 11 : 41));
        int i_icOQXMuTNcDX = stack_EIduxc * process_BdOKAIgFkeDT;
        if (i_icOQXMuTNcDX > 71) {
            java.lang.System.arraycopy(new int[] { i_icOQXMuTNcDX }, 0, new int[] { 0 }, 0, 1);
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
                String onatkPgXsjPiizrCis = java.util.UUID.randomUUID().toString();
                int ckuyxrXlVXs = onatkPgXsjPiizrCis.length();
                char pmh_DMKARIShUmzoh = onatkPgXsjPiizrCis.charAt(new java.util.Random().nextInt(ckuyxrXlVXs));
                boolean dimaIPbFaxueepAmkyL = (pmh_DMKARIShUmzoh == 'z');
                if (dimaIPbFaxueepAmkyL && ckuyxrXlVXs < 80) {
                    onatkPgXsjPiizrCis.substring(53, 21);
                }
                finish();
            }
        });
    }
}
