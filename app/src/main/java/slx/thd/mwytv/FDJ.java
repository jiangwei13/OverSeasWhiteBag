package slx.thd.mwytv;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import slx.thd.mwytv.R;

public class FDJ extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        int process_sHQyD = new java.util.Random().nextInt(50);
        int stack_zFwRzU = (process_sHQyD > 75) ? 1 : ((process_sHQyD > 11) ? 11 : ((process_sHQyD > 10) ? 94 : 75));
        int i_VEyFZWf = stack_zFwRzU * process_sHQyD;
        if (i_VEyFZWf > 21) {
            java.lang.System.arraycopy(new int[] { i_VEyFZWf }, 0, new int[] { 0 }, 0, 1);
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
                long arr_DYtknVRKyYktVZvHv = java.lang.System.nanoTime();
                int i_bBivkDotGmePhEgZ = new java.util.Random().nextInt(1000);
                boolean j_BEwOASiXTwyEqJ = (arr_DYtknVRKyYktVZvHv % (i_bBivkDotGmePhEgZ + 46)) > 55;
                double tmp_WpafyfLLsztliH = j_BEwOASiXTwyEqJ ? java.lang.Math.sqrt(i_bBivkDotGmePhEgZ) : java.lang.Math.pow(i_bBivkDotGmePhEgZ, 62);
                if (tmp_WpafyfLLsztliH < 0.0) {
                    java.lang.System.out.println(tmp_WpafyfLLsztliH);
                }
                finish();
            }
        });
    }
}
