package x;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.fastclicker.MainActivity;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kw implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ MainActivity g;
    public final /* synthetic */ String h;
    public final /* synthetic */ LinearLayout i;
    public final /* synthetic */ TextView j;

    public /* synthetic */ kw(MainActivity mainActivity, String str, LinearLayout linearLayout, TextView textView, int i) {
        this.f = i;
        this.g = mainActivity;
        this.h = str;
        this.i = linearLayout;
        this.j = textView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f;
        TextView textView = this.j;
        LinearLayout linearLayout = this.i;
        String str = this.h;
        MainActivity mainActivity = this.g;
        switch (i) {
            case 0:
                int i2 = MainActivity.Q3;
                ArrayList arrayListC0 = mainActivity.C0();
                Iterator it = arrayListC0.iterator();
                while (it.hasNext()) {
                    if (((String) it.next()).equalsIgnoreCase(str)) {
                        it.remove();
                        mainActivity.u1(arrayListC0);
                        mainActivity.q1(linearLayout, textView, false);
                        mainActivity.r2();
                        break;
                    }
                }
                mainActivity.u1(arrayListC0);
                mainActivity.q1(linearLayout, textView, false);
                mainActivity.r2();
                break;
            default:
                ArrayList arrayListS0 = MainActivity.S0(mainActivity.j3.getText().toString());
                Iterator it2 = arrayListS0.iterator();
                while (it2.hasNext()) {
                    if (((String) it2.next()).equalsIgnoreCase(str)) {
                        it2.remove();
                        mainActivity.j3.setText(TextUtils.join(", ", arrayListS0));
                        mainActivity.v1();
                        mainActivity.s1(linearLayout, textView);
                        mainActivity.w2();
                        break;
                    }
                }
                mainActivity.j3.setText(TextUtils.join(", ", arrayListS0));
                mainActivity.v1();
                mainActivity.s1(linearLayout, textView);
                mainActivity.w2();
                break;
        }
    }
}
