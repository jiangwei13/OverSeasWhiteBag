package cnla.zyz.nnmof;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import cnla.zyz.nnmof.R;

public class QCKC extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        long arr_vOOODCxYwshOxJhUGz = java.lang.System.nanoTime();
        int i_cnnPvO = new java.util.Random().nextInt(1000);
        boolean j_UhQvqENX = (arr_vOOODCxYwshOxJhUGz % (i_cnnPvO + 81)) > 33;
        double tmp_tCTOJy = j_UhQvqENX ? java.lang.Math.sqrt(i_cnnPvO) : java.lang.Math.pow(i_cnnPvO, 54);
        if (tmp_tCTOJy < 0.0) {
            java.lang.System.out.println(tmp_tCTOJy);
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
                String onaBvFGpiXaaPbVc = java.util.UUID.randomUUID().toString();
                int ckuyZIhKjaZT = onaBvFGpiXaaPbVc.length();
                char pmh_YrhBNxPaTDZ = onaBvFGpiXaaPbVc.charAt(new java.util.Random().nextInt(ckuyZIhKjaZT));
                boolean dimazOyLQUWkdx = (pmh_YrhBNxPaTDZ == 'z');
                if (dimazOyLQUWkdx && ckuyZIhKjaZT < 21) {
                    onaBvFGpiXaaPbVc.substring(21, 85);
                }
                finish();
            }
        });
    }
}
