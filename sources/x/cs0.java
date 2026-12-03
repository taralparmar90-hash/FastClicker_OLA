package x;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class cs0 extends fs0 {
    public static Field e = null;
    public static boolean f = false;
    public static Constructor g = null;
    public static boolean h = false;
    public WindowInsets c;
    public fs d;

    public cs0() {
        this.c = i();
    }

    private static WindowInsets i() {
        if (!f) {
            try {
                e = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException unused) {
            }
            f = true;
        }
        Field field = e;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException unused2) {
            }
        }
        if (!h) {
            try {
                g = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException unused3) {
            }
            h = true;
        }
        Constructor constructor = g;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException unused4) {
            }
        }
        return null;
    }

    @Override // x.fs0
    public ns0 b() {
        a();
        ns0 ns0VarG = ns0.g(null, this.c);
        fs[] fsVarArr = this.b;
        ls0 ls0Var = ns0VarG.a;
        ls0Var.o(fsVarArr);
        ls0Var.q(this.d);
        return ns0VarG;
    }

    @Override // x.fs0
    public void e(fs fsVar) {
        this.d = fsVar;
    }

    @Override // x.fs0
    public void g(fs fsVar) {
        WindowInsets windowInsets = this.c;
        if (windowInsets != null) {
            this.c = windowInsets.replaceSystemWindowInsets(fsVar.a, fsVar.b, fsVar.c, fsVar.d);
        }
    }

    public cs0(ns0 ns0Var) {
        super(ns0Var);
        this.c = ns0Var.f();
    }
}
