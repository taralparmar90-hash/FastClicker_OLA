package androidx.activity;

import android.view.inputmethod.InputMethodManager;
import x.bt;
import x.ft;
import x.ht;

/* JADX INFO: loaded from: classes.dex */
final class ImmLeaksCleaner implements ft {
    public static int a;

    @Override // x.ft
    public final void b(ht htVar, bt btVar) {
        if (btVar != bt.ON_DESTROY) {
            return;
        }
        if (a == 0) {
            try {
                a = 2;
                InputMethodManager.class.getDeclaredField("mServedView").setAccessible(true);
                InputMethodManager.class.getDeclaredField("mNextServedView").setAccessible(true);
                InputMethodManager.class.getDeclaredField("mH").setAccessible(true);
                a = 1;
            } catch (NoSuchFieldException unused) {
            }
        }
        if (a == 1) {
            throw null;
        }
    }
}
