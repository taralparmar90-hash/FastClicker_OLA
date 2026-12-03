package x;

import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import com.fastclicker.MainActivity;
import com.fastclicker.link.core.LinkWire;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jv implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ MainActivity g;
    public final /* synthetic */ String h;

    public /* synthetic */ jv(MainActivity mainActivity, String str, int i) {
        this.f = i;
        this.g = mainActivity;
        this.h = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        String str = this.h;
        MainActivity mainActivity = this.g;
        switch (i) {
            case 0:
                int i2 = MainActivity.Q3;
                mainActivity.getClass();
                Toast.makeText(mainActivity, "⏳ Payment " + str.toLowerCase(Locale.US), 0).show();
                break;
            case 1:
                int i3 = MainActivity.Q3;
                mainActivity.F0(str);
                break;
            case 2:
                int i4 = MainActivity.Q3;
                mainActivity.F0(str);
                break;
            case LinkWire.F_EXIT /* 3 */:
                int i5 = MainActivity.Q3;
                mainActivity.getClass();
                Toast.makeText(mainActivity, "✅ Account created. Login with your password.", 1).show();
                mainActivity.A1(false);
                mainActivity.a0.setText(str);
                mainActivity.b0.setText("");
                mainActivity.g0.setEnabled(true);
                mainActivity.g0.setText("⚡  Login");
                break;
            case LinkWire.F_ERROR /* 4 */:
                int i6 = MainActivity.Q3;
                mainActivity.getClass();
                Toast.makeText(mainActivity, str, 1).show();
                mainActivity.g0.setEnabled(true);
                mainActivity.g0.setText("⚡  Login");
                break;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                int i7 = MainActivity.Q3;
                mainActivity.getClass();
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                    intent.addCategory("android.intent.category.BROWSABLE");
                    mainActivity.startActivity(Intent.createChooser(intent, "Open secure payment with"));
                    mainActivity.K.postDelayed(new qv(mainActivity, 25), 3500L);
                } catch (Exception unused) {
                    Toast.makeText(mainActivity, "⚠ Payment page could not open. Enable any browser app and retry.", 1).show();
                    return;
                }
                break;
            default:
                int i8 = MainActivity.Q3;
                mainActivity.getClass();
                Toast.makeText(mainActivity, "✅ Password updated. Login now.", 1).show();
                mainActivity.a0.setText(str);
                mainActivity.b0.setText("");
                break;
        }
    }
}
