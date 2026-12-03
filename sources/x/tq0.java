package x;

import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class tq0 extends qq0 {
    public static boolean y = true;

    @Override // x.oo0
    public void h1(View view, int i) {
        if (Build.VERSION.SDK_INT == 28) {
            super.h1(view, i);
        } else if (y) {
            try {
                sq0.a(view, i);
            } catch (NoSuchMethodError unused) {
                y = false;
            }
        }
    }
}
