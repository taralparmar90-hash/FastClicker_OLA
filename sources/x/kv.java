package x;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.fastclicker.MainActivity;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kv implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Activity g;
    public final /* synthetic */ Object h;

    public /* synthetic */ kv(int i, Activity activity, Object obj) {
        this.f = i;
        this.g = activity;
        this.h = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f;
        Object obj = this.h;
        Activity activity = this.g;
        switch (i) {
            case 0:
                MainActivity mainActivity = (MainActivity) activity;
                String str = (String) obj;
                ArrayList arrayListS0 = MainActivity.S0(mainActivity.j3.getText().toString());
                Iterator it = arrayListS0.iterator();
                while (it.hasNext()) {
                    if (((String) it.next()).equalsIgnoreCase(str)) {
                        it.remove();
                        mainActivity.j3.setText(TextUtils.join(", ", arrayListS0));
                        mainActivity.v1();
                        mainActivity.r1();
                        break;
                    }
                }
                mainActivity.j3.setText(TextUtils.join(", ", arrayListS0));
                mainActivity.v1();
                mainActivity.r1();
                break;
            case 1:
                MainActivity mainActivity2 = (MainActivity) activity;
                mainActivity2.J.edit().putBoolean("fastModeEnabled", false).apply();
                ((Runnable) obj).run();
                mainActivity2.y2(true);
                break;
            default:
                String str2 = (String) obj;
                ng0 ng0Var = og0.a;
                try {
                    activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str2)));
                } catch (Exception unused) {
                    return;
                }
                break;
        }
    }
}
