package x;

import android.widget.EditText;
import com.fastclicker.MainActivity;
import com.fastclicker.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hv {
    public final /* synthetic */ MainActivity a;
    public final /* synthetic */ String b;

    public /* synthetic */ hv(MainActivity mainActivity, String str) {
        this.a = mainActivity;
        this.b = str;
    }

    public final void a(String str, boolean z) {
        MainActivity mainActivity = this.a;
        if (mainActivity.J.getBoolean("loggedIn", false)) {
            if (this.b.equals(mainActivity.J.getString("userId", ""))) {
                if (str.isEmpty()) {
                    if (mainActivity.J.getString("selectedOfferCode", "").startsWith("WBACK_")) {
                        mainActivity.v0(false);
                        EditText editText = mainActivity.A2;
                        if (editText != null) {
                            editText.setText("");
                        }
                        mainActivity.l1();
                        return;
                    }
                    return;
                }
                if (!z && str.equals(mainActivity.J.getString("selectedOfferCode", "")) && mainActivity.U().equals(mainActivity.J.getString("offerQuoteSignature", ""))) {
                    return;
                }
                mainActivity.v0(false);
                mainActivity.J.edit().putString("selectedOfferCode", str).apply();
                if (z) {
                    BottomNavigationView bottomNavigationView = mainActivity.w1;
                    if (bottomNavigationView != null) {
                        bottomNavigationView.setSelectedItemId(R.id.navPlan);
                    } else {
                        mainActivity.Z1(R.id.navPlan);
                    }
                }
                EditText editText2 = mainActivity.A2;
                if (editText2 != null) {
                    editText2.setText(str);
                    mainActivity.A();
                }
            }
        }
    }
}
