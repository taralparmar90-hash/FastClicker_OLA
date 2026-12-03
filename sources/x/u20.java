package x;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* JADX INFO: loaded from: classes.dex */
public final class u20 {
    public static final u20 a = new u20();

    public final OnBackInvokedCallback a(io ioVar) {
        yn0.m(ioVar, "onBackInvoked");
        return new t20(0, ioVar);
    }

    public final void b(Object obj, int i, Object obj2) {
        yn0.m(obj, "dispatcher");
        yn0.m(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i, (OnBackInvokedCallback) obj2);
    }

    public final void c(Object obj, Object obj2) {
        yn0.m(obj, "dispatcher");
        yn0.m(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
