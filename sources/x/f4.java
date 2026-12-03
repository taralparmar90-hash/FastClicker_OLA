package x;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class f4 {
    public static final d4 f = new d4(new e4());
    public static int g = -100;
    public static su h = null;
    public static su i = null;
    public static Boolean j = null;
    public static boolean k = false;
    public static final h7 l = new h7(0);
    public static final Object m = new Object();
    public static final Object n = new Object();

    public static boolean a(Context context) {
        if (j == null) {
            try {
                int i2 = q6.f;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) q6.class), p6.a() | 128).metaData;
                if (bundle != null) {
                    j = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                j = Boolean.FALSE;
            }
        }
        return j.booleanValue();
    }

    public static void d(f4 f4Var) {
        synchronized (m) {
            try {
                h7 h7Var = l;
                h7Var.getClass();
                a7 a7Var = new a7(h7Var);
                while (a7Var.hasNext()) {
                    f4 f4Var2 = (f4) ((WeakReference) a7Var.next()).get();
                    if (f4Var2 == f4Var || f4Var2 == null) {
                        a7Var.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void i(int i2) {
        if ((i2 == -1 || i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3) && g != i2) {
            g = i2;
            synchronized (m) {
                try {
                    h7 h7Var = l;
                    h7Var.getClass();
                    a7 a7Var = new a7(h7Var);
                    while (a7Var.hasNext()) {
                        f4 f4Var = (f4) ((WeakReference) a7Var.next()).get();
                        if (f4Var != null) {
                            ((s4) f4Var).l(true, true);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public abstract void b();

    public abstract void c();

    public abstract boolean e(int i2);

    public abstract void f(int i2);

    public abstract void g(View view);

    public abstract void h(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void k(CharSequence charSequence);
}
