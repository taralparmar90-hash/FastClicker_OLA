package x;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.net.Uri;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.Toast;
import com.fastclicker.MainActivity;
import com.fastclicker.link.core.LinkWire;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n7 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ n7(Object obj, Object obj2, Object obj3, int i) {
        this.f = i;
        this.g = obj;
        this.h = obj2;
        this.i = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        JSONObject jSONObject;
        String str;
        int i = this.f;
        Object obj = this.i;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (i) {
            case 0:
                boolean[] zArr = (boolean[]) obj3;
                boolean z = !zArr[0];
                zArr[0] = z;
                s7.c((Activity) obj2, (TextView) obj, z);
                return;
            case 1:
                MainActivity mainActivity = (MainActivity) obj3;
                String[] strArr = (String[]) obj2;
                Runnable runnable = (Runnable) obj;
                int i2 = mainActivity.D3;
                if (i2 >= strArr.length - 1) {
                    mainActivity.Y();
                    return;
                }
                mainActivity.D3 = i2 + 1;
                runnable.run();
                mainActivity.f2(strArr.length, runnable);
                return;
            case 2:
                Runnable runnable2 = (Runnable) obj3;
                String str2 = (String) obj;
                Activity activity = (Activity) obj2;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                try {
                    Uri uri = Uri.parse(str2);
                    if (!"https".equalsIgnoreCase(uri.getScheme()) || uri.getHost() == null) {
                        throw new IllegalArgumentException();
                    }
                    activity.startActivity(new Intent("android.intent.action.VIEW", uri));
                    return;
                } catch (Exception unused) {
                    Toast.makeText(activity, "Download unavailable. Please contact support.", 1).show();
                    return;
                }
            case LinkWire.F_EXIT /* 3 */:
                SharedPreferences sharedPreferences = (SharedPreferences) obj3;
                Activity activity2 = (Activity) obj2;
                String str3 = (String) obj;
                try {
                    jSONObject = new JSONObject(sharedPreferences.getString("proUpgradeJson", "{}"));
                    break;
                } catch (Exception unused2) {
                    jSONObject = new JSONObject();
                }
                if (jSONObject.optBoolean("enabled", false)) {
                    Dialog dialog = new Dialog(activity2);
                    dialog.requestWindowFeature(1);
                    LinearLayout linearLayout = new LinearLayout(activity2);
                    linearLayout.setOrientation(1);
                    linearLayout.setBackgroundColor(-527122);
                    linearLayout.setPadding(va0.E(activity2, 18), va0.E(activity2, 12), va0.E(activity2, 18), va0.E(activity2, 12));
                    LinearLayout linearLayout2 = new LinearLayout(activity2);
                    linearLayout2.setGravity(16);
                    TextView textViewK0 = va0.k0(activity2, "✦  FASTCLICKER PRO", 14, -7180244);
                    textViewK0.setTypeface(Typeface.DEFAULT, 1);
                    linearLayout2.addView(textViewK0, new LinearLayout.LayoutParams(0, -2, 1.0f));
                    Button button = new Button(activity2);
                    button.setText("×");
                    button.setContentDescription("Close");
                    button.setOnClickListener(new r60(dialog, 0));
                    linearLayout2.addView(button, new LinearLayout.LayoutParams(va0.E(activity2, 48), va0.E(activity2, 48)));
                    linearLayout.addView(linearLayout2);
                    Spinner spinner = new Spinner(activity2);
                    spinner.setAdapter((SpinnerAdapter) new ArrayAdapter(activity2, R.layout.simple_spinner_dropdown_item, new String[]{"English", "हिन्दी", "தமிழ்", "తెలుగు", "मराठी"}));
                    linearLayout.addView(spinner);
                    ScrollView scrollView = new ScrollView(activity2);
                    scrollView.setFillViewport(true);
                    LinearLayout linearLayout3 = new LinearLayout(activity2);
                    linearLayout3.setOrientation(1);
                    scrollView.addView(linearLayout3);
                    linearLayout.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
                    spinner.setOnItemSelectedListener(new s60(activity2, linearLayout3, sharedPreferences, str3, scrollView));
                    spinner.setSelection(sharedPreferences.getInt("proUpgradeLanguage", 1) < 5 ? sharedPreferences.getInt("proUpgradeLanguage", 1) : 1);
                    dialog.setContentView(linearLayout);
                    dialog.setCancelable(true);
                    dialog.show();
                    if (dialog.getWindow() != null) {
                        dialog.getWindow().setBackgroundDrawableResource(R.color.transparent);
                        dialog.getWindow().setLayout(-1, -1);
                        return;
                    }
                    return;
                }
                return;
            default:
                EditText[] editTextArr = (EditText[]) obj3;
                Activity activity3 = (Activity) obj2;
                String str4 = (String) obj;
                String strE = th0.e(editTextArr[3]);
                if (editTextArr[0].length() < 2 || editTextArr[1].length() < 10 || editTextArr[2].length() < 8 || !strE.matches("[1-9][0-9]{5}")) {
                    str = "Please complete name, mobile, address and valid 6-digit PIN code.";
                } else {
                    String str5 = "FastClicker Pro booking enquiry • ₹1,499 kit\nName: " + ((Object) editTextArr[0].getText()) + "\nMobile: " + ((Object) editTextArr[1].getText()) + "\nAddress: " + ((Object) editTextArr[2].getText()) + "\nPIN: " + strE + "\nPlease confirm compatibility, stock, included plan, delivery and payment.";
                    String strReplaceAll = str4.replaceAll("[^0-9]", "");
                    if (strReplaceAll.length() == 10) {
                        strReplaceAll = "91".concat(strReplaceAll);
                    }
                    try {
                        activity3.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://wa.me/" + strReplaceAll + "?text=" + Uri.encode(str5))));
                        return;
                    } catch (Exception unused3) {
                        str = "Contact admin support to book your kit.";
                    }
                }
                Toast.makeText(activity3, str, 1).show();
                return;
        }
    }

    public /* synthetic */ n7(sv svVar, String str, Activity activity) {
        this.f = 2;
        this.g = svVar;
        this.i = str;
        this.h = activity;
    }
}
