package x;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class gs0 extends ls0 {
    public static boolean h = false;
    public static Method i;
    public static Class j;
    public static Field k;
    public static Field l;
    public final WindowInsets c;
    public fs[] d;
    public fs e;
    public ns0 f;
    public fs g;

    public gs0(ns0 ns0Var, WindowInsets windowInsets) {
        super(ns0Var);
        this.e = null;
        this.c = windowInsets;
    }

    @SuppressLint({"WrongConstant"})
    private fs r(int i2, boolean z) {
        fs fsVarA = fs.e;
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                fsVarA = fs.a(fsVarA, s(i3, z));
            }
        }
        return fsVarA;
    }

    private fs t() {
        ns0 ns0Var = this.f;
        return ns0Var != null ? ns0Var.a.h() : fs.e;
    }

    private fs u(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!h) {
            v();
        }
        Method method = i;
        if (method != null && j != null && k != null) {
            try {
                Object objInvoke = method.invoke(view, new Object[0]);
                if (objInvoke == null) {
                    return null;
                }
                Rect rect = (Rect) k.get(l.get(objInvoke));
                if (rect != null) {
                    return fs.b(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e) {
                e.getMessage();
            }
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    private static void v() {
        try {
            i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            j = cls;
            k = cls.getDeclaredField("mVisibleInsets");
            l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            k.setAccessible(true);
            l.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            e.getMessage();
        }
        h = true;
    }

    @Override // x.ls0
    public void d(View view) {
        fs fsVarU = u(view);
        if (fsVarU == null) {
            fsVarU = fs.e;
        }
        w(fsVarU);
    }

    @Override // x.ls0
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.g, ((gs0) obj).g);
        }
        return false;
    }

    @Override // x.ls0
    public fs f(int i2) {
        return r(i2, false);
    }

    @Override // x.ls0
    public final fs j() {
        if (this.e == null) {
            WindowInsets windowInsets = this.c;
            this.e = fs.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.e;
    }

    @Override // x.ls0
    public ns0 l(int i2, int i3, int i4, int i5) {
        fs0 ds0Var;
        ns0 ns0VarG = ns0.g(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30) {
            ds0Var = new es0(ns0VarG);
        } else {
            ds0Var = i6 >= 29 ? new ds0(ns0VarG) : new cs0(ns0VarG);
        }
        ds0Var.g(ns0.e(j(), i2, i3, i4, i5));
        ds0Var.e(ns0.e(h(), i2, i3, i4, i5));
        return ds0Var.b();
    }

    @Override // x.ls0
    public boolean n() {
        return this.c.isRound();
    }

    @Override // x.ls0
    public void o(fs[] fsVarArr) {
        this.d = fsVarArr;
    }

    @Override // x.ls0
    public void p(ns0 ns0Var) {
        this.f = ns0Var;
    }

    public fs s(int i2, boolean z) {
        fs fsVarH;
        int i3;
        if (i2 == 1) {
            return z ? fs.b(0, Math.max(t().b, j().b), 0, 0) : fs.b(0, j().b, 0, 0);
        }
        if (i2 == 2) {
            if (z) {
                fs fsVarT = t();
                fs fsVarH2 = h();
                return fs.b(Math.max(fsVarT.a, fsVarH2.a), 0, Math.max(fsVarT.c, fsVarH2.c), Math.max(fsVarT.d, fsVarH2.d));
            }
            fs fsVarJ = j();
            ns0 ns0Var = this.f;
            fsVarH = ns0Var != null ? ns0Var.a.h() : null;
            int iMin = fsVarJ.d;
            if (fsVarH != null) {
                iMin = Math.min(iMin, fsVarH.d);
            }
            return fs.b(fsVarJ.a, 0, fsVarJ.c, iMin);
        }
        fs fsVar = fs.e;
        if (i2 == 8) {
            fs[] fsVarArr = this.d;
            fsVarH = fsVarArr != null ? fsVarArr[eq.v(8)] : null;
            if (fsVarH != null) {
                return fsVarH;
            }
            fs fsVarJ2 = j();
            fs fsVarT2 = t();
            int i4 = fsVarJ2.d;
            if (i4 > fsVarT2.d) {
                return fs.b(0, 0, 0, i4);
            }
            fs fsVar2 = this.g;
            return (fsVar2 == null || fsVar2.equals(fsVar) || (i3 = this.g.d) <= fsVarT2.d) ? fsVar : fs.b(0, 0, 0, i3);
        }
        if (i2 == 16) {
            return i();
        }
        if (i2 == 32) {
            return g();
        }
        if (i2 == 64) {
            return k();
        }
        if (i2 != 128) {
            return fsVar;
        }
        ns0 ns0Var2 = this.f;
        dh dhVarE = ns0Var2 != null ? ns0Var2.a.e() : e();
        if (dhVarE == null) {
            return fsVar;
        }
        int i5 = Build.VERSION.SDK_INT;
        DisplayCutout displayCutout = dhVarE.a;
        return fs.b(i5 >= 28 ? ig.e(displayCutout) : 0, i5 >= 28 ? ig.g(displayCutout) : 0, i5 >= 28 ? ig.f(displayCutout) : 0, i5 >= 28 ? ig.d(displayCutout) : 0);
    }

    public void w(fs fsVar) {
        this.g = fsVar;
    }
}
