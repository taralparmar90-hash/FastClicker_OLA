package x;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class m4 {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, s4 s4Var) {
        Objects.requireNonNull(s4Var);
        t20 t20Var = new t20(1, s4Var);
        c0.j(obj).registerOnBackInvokedCallback(1000000, t20Var);
        return t20Var;
    }

    public static void c(Object obj, Object obj2) {
        c0.j(obj).unregisterOnBackInvokedCallback(c0.h(obj2));
    }
}
