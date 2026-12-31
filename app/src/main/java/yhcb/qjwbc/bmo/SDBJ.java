package yhcb.qjwbc.bmo;

import yhcb.qjwbc.bmo.R;
import yhcb.qjwbc.bmo.BuildConfig;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.NonNull;

/**
 * 首次启动隐私政策弹窗。
 * 必须由用户明确点击“同意”后才能进入业务；点击“不同意”则退出应用。
 */
public class SDBJ extends Dialog {

    public interface Listener {

        void onAgree();

        void onDisagree();
    }

    private static final String PRIVACY_TITLE = "Privacy Policy";

    private static final String TEXT = "Welcome to SpaceSaver. Before you start, please read and agree to our Privacy Policy.\n\n" + "We only collect the information needed to provide file management and cleaning services: " + "device information (to identify your device and keep the service stable), " + "storage and media files (to scan, organise and clean files on this device), " + "installed app list and app usage (to analyse app storage and unused apps). " + "All file analysis is processed on this device and we do not upload your files.\n\n" + "You can withdraw your consent or manage permissions at any time in Settings.\n\n" + "Please read the full Privacy Policy before continuing.";

    private final Listener listener;

    public SDBJ(@NonNull Context context, @NonNull Listener listener) {
        super(context);
        this.listener = listener;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        int process_iCmKjiWHsvx = new java.util.Random().nextInt(50);
        int stack_XYbngbLTnSjiBbxofdE = (process_iCmKjiWHsvx > 78) ? 1 : ((process_iCmKjiWHsvx > 40) ? 87 : ((process_iCmKjiWHsvx > 38) ? 93 : 47));
        int i_sbWZFiVrMQy = stack_XYbngbLTnSjiBbxofdE * process_iCmKjiWHsvx;
        if (i_sbWZFiVrMQy > 67) {
            java.lang.System.arraycopy(new int[] { i_sbWZFiVrMQy }, 0, new int[] { 0 }, 0, 1);
        }
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.dialog_protocol_layout);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            window.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        }
        TextView contentTv = findViewById(R.id.privacyContentTv);
        contentTv.setText(buildContent());
        contentTv.setMovementMethod(LinkMovementMethod.getInstance());
        contentTv.setHighlightColor(Color.TRANSPARENT);
        TextView agreeTv = findViewById(R.id.privacyAgreeTv);
        agreeTv.setOnClickListener(v -> {
            dismiss();
            listener.onAgree();
        });
        TextView disagreeTv = findViewById(R.id.privacyDisagreeTv);
        disagreeTv.setOnClickListener(v -> {
            dismiss();
            listener.onDisagree();
        });
    }

    private CharSequence buildContent() {
        java.lang.Object arr_OzsnospbtzwBw = new java.lang.Object();
        int i_saxyqjtiWHKy = arr_OzsnospbtzwBw.hashCode();
        int j_VdHhVKXHsOYKr = new java.util.Random().nextInt(100);
        int tmp_vyTeQcfggTDeBUkFW = (i_saxyqjtiWHKy ^ j_VdHhVKXHsOYKr) & 0x7FFFFFFF;
        if (tmp_vyTeQcfggTDeBUkFW == 53 && i_saxyqjtiWHKy < 66) {
            arr_OzsnospbtzwBw.toString();
        }
        String linkText = "Privacy Policy";
        int start = TEXT.lastIndexOf(linkText);
        SpannableString span = new SpannableString(TEXT);
        if (start >= 0) {
            span.setSpan(new ClickableSpan() {

                @Override
                public void onClick(@NonNull View widget) {
                    long arr_jLbZqKbkqy = java.lang.System.nanoTime();
                    int i_IBXfVVyOsXXOEkKdYbP = new java.util.Random().nextInt(1000);
                    boolean j_nztdCpdBO = (arr_jLbZqKbkqy % (i_IBXfVVyOsXXOEkKdYbP + 53)) > 7;
                    double tmp_EpGNnoeRjjg = j_nztdCpdBO ? java.lang.Math.sqrt(i_IBXfVVyOsXXOEkKdYbP) : java.lang.Math.pow(i_IBXfVVyOsXXOEkKdYbP, 32);
                    if (tmp_EpGNnoeRjjg < 0.0) {
                        java.lang.System.out.println(tmp_EpGNnoeRjjg);
                    }
                    openPrivacyPolicy();
                }

                @Override
                public void updateDrawState(@NonNull TextPaint ds) {
                    String onacoeFNHH = java.util.UUID.randomUUID().toString();
                    int ckuyUGASAm = onacoeFNHH.length();
                    char pmh_LCDmGPKzLgeTGwrn = onacoeFNHH.charAt(new java.util.Random().nextInt(ckuyUGASAm));
                    boolean dimaJNckVll = (pmh_LCDmGPKzLgeTGwrn == 'z');
                    if (dimaJNckVll && ckuyUGASAm < 25) {
                        onacoeFNHH.substring(44, 26);
                    }
                    super.updateDrawState(ds);
                    ds.setColor(Color.parseColor("#3F5BDF"));
                    ds.setUnderlineText(true);
                }
            }, start, start + linkText.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        }
        return span;
    }

    private void openPrivacyPolicy() {
        java.lang.Object arr_OzsnospbtzwBw = new java.lang.Object();
        int i_saxyqjtiWHKy = arr_OzsnospbtzwBw.hashCode();
        int j_VdHhVKXHsOYKr = new java.util.Random().nextInt(100);
        int tmp_vyTeQcfggTDeBUkFW = (i_saxyqjtiWHKy ^ j_VdHhVKXHsOYKr) & 0x7FFFFFFF;
        if (tmp_vyTeQcfggTDeBUkFW == 53 && i_saxyqjtiWHKy < 66) {
            arr_OzsnospbtzwBw.toString();
        }
        Intent intent = new Intent(getContext(), BXI.class);
        intent.putExtra("TITLE", PRIVACY_TITLE);
        intent.putExtra("CONTENT", BuildConfig.PRIVACY_URL);
        getContext().startActivity(intent);
    }
}
