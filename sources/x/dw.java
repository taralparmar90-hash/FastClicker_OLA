package x;

import android.text.TextUtils;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.fastclicker.MainActivity;
import com.fastclicker.R;
import com.google.android.material.switchmaterial.SwitchMaterial;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dw implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ MainActivity g;
    public final /* synthetic */ EditText h;
    public final /* synthetic */ LinearLayout i;
    public final /* synthetic */ TextView j;
    public final /* synthetic */ ScrollView k;

    public /* synthetic */ dw(MainActivity mainActivity, EditText editText, LinearLayout linearLayout, TextView textView, ScrollView scrollView, int i) {
        this.f = i;
        this.g = mainActivity;
        this.h = editText;
        this.i = linearLayout;
        this.j = textView;
        this.k = scrollView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        ScrollView scrollView = this.k;
        TextView textView = this.j;
        LinearLayout linearLayout = this.i;
        EditText editText = this.h;
        MainActivity mainActivity = this.g;
        switch (i) {
            case 0:
                int i2 = MainActivity.Q3;
                mainActivity.getClass();
                String strE = editText.getText() == null ? "" : th0.e(editText);
                if (strE.length() < 2) {
                    Toast.makeText(mainActivity, "Enter a home area", 0).show();
                    break;
                } else {
                    EditText editText2 = mainActivity.j3;
                    if (editText2 != null) {
                        ArrayList arrayListS0 = MainActivity.S0(editText2.getText().toString());
                        Iterator it = arrayListS0.iterator();
                        while (it.hasNext()) {
                            if (((String) it.next()).equalsIgnoreCase(strE)) {
                                Toast.makeText(mainActivity, "Already added", 0).show();
                                editText.setText("");
                                break;
                            }
                        }
                        arrayListS0.add(strE);
                        mainActivity.j3.setText(TextUtils.join(", ", arrayListS0));
                        editText.setText("");
                        mainActivity.v1();
                        SwitchMaterial switchMaterial = (SwitchMaterial) mainActivity.findViewById(R.id.switchGoHome);
                        if (switchMaterial != null && !switchMaterial.isChecked()) {
                            switchMaterial.setChecked(true);
                        }
                        mainActivity.s1(linearLayout, textView);
                        mainActivity.w2();
                        scrollView.post(new jw(scrollView, 1));
                        break;
                    }
                }
                break;
            default:
                int i3 = MainActivity.Q3;
                mainActivity.getClass();
                String strE2 = editText.getText() == null ? "" : th0.e(editText);
                if (strE2.length() >= 2) {
                    ArrayList arrayListC0 = mainActivity.C0();
                    Iterator it2 = arrayListC0.iterator();
                    while (it2.hasNext()) {
                        if (((String) it2.next()).equalsIgnoreCase(strE2)) {
                            Toast.makeText(mainActivity, "Already added", 0).show();
                            editText.setText("");
                            break;
                        }
                    }
                    arrayListC0.add(strE2);
                    mainActivity.u1(arrayListC0);
                    editText.setText("");
                    SwitchMaterial switchMaterial2 = (SwitchMaterial) mainActivity.findViewById(R.id.switchAreaBlock);
                    if (switchMaterial2 != null && !switchMaterial2.isChecked()) {
                        switchMaterial2.setChecked(true);
                    }
                    mainActivity.q1(linearLayout, textView, true);
                    mainActivity.r2();
                    scrollView.post(new jw(scrollView, 0));
                } else {
                    Toast.makeText(mainActivity, "Enter an area name", 0).show();
                }
                break;
        }
    }
}
