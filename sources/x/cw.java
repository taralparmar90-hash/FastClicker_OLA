package x;

import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.fastclicker.MainActivity;
import com.fastclicker.R;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Locale;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cw implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ MainActivity g;
    public final /* synthetic */ Exception h;

    public /* synthetic */ cw(MainActivity mainActivity, Exception exc, int i) {
        this.f = i;
        this.g = mainActivity;
        this.h = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        int i = this.f;
        String message = "";
        Throwable cause = this.h;
        MainActivity mainActivity = this.g;
        switch (i) {
            case 0:
                int i2 = MainActivity.Q3;
                mainActivity.getClass();
                String message2 = cause.getMessage();
                String string = mainActivity.J.getString("selectedOfferCode", "");
                message = string.startsWith("WBACK_") ? string : "";
                mainActivity.v0(false);
                if (!message.isEmpty()) {
                    mainActivity.J.edit().putString("selectedOfferCode", message).apply();
                }
                EditText editText = mainActivity.A2;
                if (editText != null) {
                    editText.setText(message);
                }
                mainActivity.l1();
                TextView textView = mainActivity.a2;
                if (textView != null) {
                    textView.setTextColor(mainActivity.getColor(R.color.colorRed));
                    TextView textView2 = mainActivity.a2;
                    if (message2 == null || message2.trim().isEmpty()) {
                        message2 = "Offer could not be applied.";
                    }
                    textView2.setText("❌ ".concat(message2));
                }
                break;
            case 1:
                int i3 = MainActivity.Q3;
                mainActivity.getClass();
                Toast.makeText(mainActivity, cause.getMessage(), 1).show();
                mainActivity.g0.setEnabled(true);
                mainActivity.g0.setText("⚡  Register");
                break;
            case 2:
                int i4 = MainActivity.Q3;
                mainActivity.getClass();
                while (cause != null) {
                    if (cause instanceof UnknownHostException) {
                        str = "Server se connection nahi ho pa raha. Internet check karke dobara try karein. Yeh password galat hone ka message nahi hai.";
                    } else if (cause instanceof SocketTimeoutException) {
                        str = "Server ka response der se aa raha hai. Thodi der baad dobara try karein.";
                    } else if (cause instanceof SSLException) {
                        str = "Secure connection nahi ban pa raha. Phone ki date/time aur internet check karein; problem rahe to support se sampark karein.";
                    } else {
                        cause = cause.getCause();
                    }
                    Toast.makeText(mainActivity, str, 1).show();
                    mainActivity.g0.setEnabled(true);
                    mainActivity.g0.setText("⚡  Login");
                    break;
                }
                str = "Connection poora nahi ho paya. Internet check karke dobara try karein; problem rahe to support se sampark karein.";
                Toast.makeText(mainActivity, str, 1).show();
                mainActivity.g0.setEnabled(true);
                mainActivity.g0.setText("⚡  Login");
                break;
            default:
                int i5 = MainActivity.Q3;
                if (cause != null) {
                    mainActivity.getClass();
                    message = cause.getMessage();
                }
                mainActivity.getClass();
                String strQ = MainActivity.Q(message, "Password reset failed");
                Locale locale = Locale.US;
                if (strQ.toLowerCase(locale).contains("jsonobject") || strQ.toLowerCase(locale).contains("value error of type") || strQ.toLowerCase(locale).contains("cannot be converted")) {
                    strQ = "Password reset failed. Please retry.";
                }
                Toast.makeText(mainActivity, strQ, 1).show();
                break;
        }
    }
}
