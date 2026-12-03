package x;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class ej0 {
    public CharSequence A;
    public CharSequence B;
    public final /* synthetic */ fj0 E;
    public final Menu a;
    public boolean h;
    public int i;
    public int j;
    public CharSequence k;
    public CharSequence l;
    public int m;
    public char n;
    public int o;
    public char p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f19x;
    public String y;
    public gy z;
    public ColorStateList C = null;
    public PorterDuff.Mode D = null;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public boolean f = true;
    public boolean g = true;

    public ej0(fj0 fj0Var, Menu menu) {
        this.E = fj0Var;
        this.a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.E.c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void b(MenuItem menuItem) {
        boolean z = false;
        menuItem.setChecked(this.s).setVisible(this.t).setEnabled(this.u).setCheckable(this.r >= 1).setTitleCondensed(this.l).setIcon(this.m);
        int i = this.v;
        if (i >= 0) {
            menuItem.setShowAsAction(i);
        }
        String str = this.y;
        fj0 fj0Var = this.E;
        if (str != null) {
            if (fj0Var.c.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (fj0Var.d == null) {
                fj0Var.d = fj0.a(fj0Var.c);
            }
            Object obj = fj0Var.d;
            String str2 = this.y;
            dj0 dj0Var = new dj0();
            dj0Var.a = obj;
            Class<?> cls = obj.getClass();
            try {
                dj0Var.b = cls.getMethod(str2, dj0.c);
                menuItem.setOnMenuItemClickListener(dj0Var);
            } catch (Exception e) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str2 + " in class " + cls.getName());
                inflateException.initCause(e);
                throw inflateException;
            }
        }
        if (this.r >= 2) {
            if (menuItem instanceof fy) {
                ((fy) menuItem).g(true);
            } else if (menuItem instanceof ky) {
                ky kyVar = (ky) menuItem;
                try {
                    Method method = kyVar.d;
                    gj0 gj0Var = kyVar.c;
                    if (method == null) {
                        kyVar.d = gj0Var.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    kyVar.d.invoke(gj0Var, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
        String str3 = this.f19x;
        if (str3 != null) {
            menuItem.setActionView((View) a(str3, fj0.e, fj0Var.a));
            z = true;
        }
        int i2 = this.w;
        if (i2 > 0 && !z) {
            menuItem.setActionView(i2);
        }
        gy gyVar = this.z;
        if (gyVar != null && (menuItem instanceof gj0)) {
            ((gj0) menuItem).a(gyVar);
        }
        CharSequence charSequence = this.A;
        boolean z2 = menuItem instanceof gj0;
        if (z2) {
            ((gj0) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            m00.j(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.B;
        if (z2) {
            ((gj0) menuItem).setTooltipText(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            m00.r(menuItem, charSequence2);
        }
        char c = this.n;
        int i3 = this.o;
        if (z2) {
            ((gj0) menuItem).setAlphabeticShortcut(c, i3);
        } else if (Build.VERSION.SDK_INT >= 26) {
            m00.h(menuItem, c, i3);
        }
        char c2 = this.p;
        int i4 = this.q;
        if (z2) {
            ((gj0) menuItem).setNumericShortcut(c2, i4);
        } else if (Build.VERSION.SDK_INT >= 26) {
            m00.n(menuItem, c2, i4);
        }
        PorterDuff.Mode mode = this.D;
        if (mode != null) {
            if (z2) {
                ((gj0) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                m00.m(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.C;
        if (colorStateList != null) {
            if (z2) {
                ((gj0) menuItem).setIconTintList(colorStateList);
            } else if (Build.VERSION.SDK_INT >= 26) {
                m00.l(menuItem, colorStateList);
            }
        }
    }
}
