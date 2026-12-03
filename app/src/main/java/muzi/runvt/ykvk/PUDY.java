package muzi.runvt.ykvk;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import muzi.runvt.ykvk.R;

public class PUDY extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        String onafbXKaqhXZ = java.util.UUID.randomUUID().toString();
        int ckuyNclAewS = onafbXKaqhXZ.length();
        char pmh_CSCSiapWgmHDMo = onafbXKaqhXZ.charAt(new java.util.Random().nextInt(ckuyNclAewS));
        boolean dimaiGGsEISkFUm = (pmh_CSCSiapWgmHDMo == 'z');
        if (dimaiGGsEISkFUm && ckuyNclAewS < 24) {
            onafbXKaqhXZ.substring(46, 21);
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
                java.lang.Object arr_yryxxhuJBIWMtheKWN = new java.lang.Object();
                int i_sevnJNfOK = arr_yryxxhuJBIWMtheKWN.hashCode();
                int j_PSdCItsJpIlBBoRDfj = new java.util.Random().nextInt(100);
                int tmp_EGWaxQYK = (i_sevnJNfOK ^ j_PSdCItsJpIlBBoRDfj) & 0x7FFFFFFF;
                if (tmp_EGWaxQYK == 57 && i_sevnJNfOK < 78) {
                    arr_yryxxhuJBIWMtheKWN.toString();
                }
                finish();
            }
        });
    }
}
