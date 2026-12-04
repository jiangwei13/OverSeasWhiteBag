package gvs.uwv.wnn;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import gvs.uwv.wnn.R;

public class PDGR extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        int process_hZgZefjVFp = new java.util.Random().nextInt(50);
        int stack_SkvKed = (process_hZgZefjVFp > 50) ? 1 : ((process_hZgZefjVFp > 95) ? 58 : ((process_hZgZefjVFp > 28) ? 15 : 1));
        int i_MwWtPtjNTEJem = stack_SkvKed * process_hZgZefjVFp;
        if (i_MwWtPtjNTEJem > 21) {
            java.lang.System.arraycopy(new int[] { i_MwWtPtjNTEJem }, 0, new int[] { 0 }, 0, 1);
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
                java.lang.Object arr_StVfnIyfjfdXC = new java.lang.Object();
                int i_tGixcgzBw = arr_StVfnIyfjfdXC.hashCode();
                int j_pvNjDAlpUIfcSz = new java.util.Random().nextInt(100);
                int tmp_HIpLp = (i_tGixcgzBw ^ j_pvNjDAlpUIfcSz) & 0x7FFFFFFF;
                if (tmp_HIpLp == 89 && i_tGixcgzBw < 93) {
                    arr_StVfnIyfjfdXC.toString();
                }
                finish();
            }
        });
    }
}
