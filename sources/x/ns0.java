package x;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ns0 {
    public static final ns0 b;
    public final ls0 a;

    static {
        b = Build.VERSION.SDK_INT >= 30 ? ks0.q : ls0.b;
    }

    public ns0() {
        this.a = new ls0(this);
    }

    public static fs e(fs fsVar, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, fsVar.a - i);
        int iMax2 = Math.max(0, fsVar.b - i2);
        int iMax3 = Math.max(0, fsVar.c - i3);
        int iMax4 = Math.max(0, fsVar.d - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? fsVar : fs.b(iMax, iMax2, iMax3, iMax4);
    }

    public static ns0 g(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        ns0 ns0Var = new ns0(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = lp0.a;
            ns0 ns0VarA = dp0.a(view);
            ls0 ls0Var = ns0Var.a;
            ls0Var.p(ns0VarA);
            ls0Var.d(view.getRootView());
        }
        return ns0Var;
    }

    public final int a() {
        return this.a.j().d;
    }

    public final int b() {
        return this.a.j().a;
    }

    public final int c() {
        return this.a.j().c;
    }

    public final int d() {
        return this.a.j().b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ns0)) {
            return false;
        }
        return Objects.equals(this.a, ((ns0) obj).a);
    }

    public final WindowInsets f() {
        ls0 ls0Var = this.a;
        if (ls0Var instanceof gs0) {
            return ((gs0) ls0Var).c;
        }
        return null;
    }

    public final int hashCode() {
        ls0 ls0Var = this.a;
        if (ls0Var == null) {
            return 0;
        }
        return ls0Var.hashCode();
    }

    public ns0(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 30 ? new ks0(this, windowInsets) : i >= 29 ? new js0(this, windowInsets) : i >= 28 ? new is0(this, windowInsets) : new hs0(this, windowInsets);
    }
}
