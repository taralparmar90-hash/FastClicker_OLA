package x;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class t3 {
    public int a;
    public final Object b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;

    public t3(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i, tg0 tg0Var, Rect rect) {
        eq.g(rect.left);
        eq.g(rect.top);
        eq.g(rect.right);
        eq.g(rect.bottom);
        this.b = rect;
        this.c = colorStateList2;
        this.d = colorStateList;
        this.e = colorStateList3;
        this.a = i;
        this.f = tg0Var;
    }

    public static t3 b(Context context, int i) {
        eq.f("Cannot create a CalendarItemStyle with a styleResId of 0", i != 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, m70.o);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
        ColorStateList colorStateListY = yn0.y(context, typedArrayObtainStyledAttributes, 4);
        ColorStateList colorStateListY2 = yn0.y(context, typedArrayObtainStyledAttributes, 9);
        ColorStateList colorStateListY3 = yn0.y(context, typedArrayObtainStyledAttributes, 7);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        tg0 tg0VarA = tg0.a(context, typedArrayObtainStyledAttributes.getResourceId(5, 0), typedArrayObtainStyledAttributes.getResourceId(6, 0), new f(0)).a();
        typedArrayObtainStyledAttributes.recycle();
        return new t3(colorStateListY, colorStateListY2, colorStateListY3, dimensionPixelSize, tg0VarA, rect);
    }

    public final void a() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((vk0) this.d) != null) {
                if (((vk0) this.f) == null) {
                    this.f = new vk0(0);
                }
                vk0 vk0Var = (vk0) this.f;
                vk0Var.c = null;
                vk0Var.b = false;
                vk0Var.d = null;
                vk0Var.a = false;
                WeakHashMap weakHashMap = lp0.a;
                ColorStateList colorStateListC = cp0.c(view);
                if (colorStateListC != null) {
                    vk0Var.b = true;
                    vk0Var.c = colorStateListC;
                }
                PorterDuff.Mode modeD = cp0.d(view);
                if (modeD != null) {
                    vk0Var.a = true;
                    vk0Var.d = modeD;
                }
                if (vk0Var.b || vk0Var.a) {
                    w4.d(background, vk0Var, view.getDrawableState());
                    return;
                }
            }
            vk0 vk0Var2 = (vk0) this.e;
            if (vk0Var2 != null) {
                w4.d(background, vk0Var2, view.getDrawableState());
                return;
            }
            vk0 vk0Var3 = (vk0) this.d;
            if (vk0Var3 != null) {
                w4.d(background, vk0Var3, view.getDrawableState());
            }
        }
    }

    public final ColorStateList c() {
        Object obj = this.e;
        if (((vk0) obj) != null) {
            return (ColorStateList) ((vk0) obj).c;
        }
        return null;
    }

    public final PorterDuff.Mode d() {
        Object obj = this.e;
        if (((vk0) obj) != null) {
            return (PorterDuff.Mode) ((vk0) obj).d;
        }
        return null;
    }

    public final void e(AttributeSet attributeSet, int i) {
        ColorStateList colorStateListH;
        Object obj = this.b;
        View view = (View) obj;
        Context context = view.getContext();
        int[] iArr = n70.z;
        z1 z1VarV = z1.v(context, attributeSet, iArr, i);
        lp0.k(view, view.getContext(), iArr, attributeSet, (TypedArray) z1VarV.h, i);
        try {
            if (z1VarV.t(0)) {
                this.a = z1VarV.q(0, -1);
                w4 w4Var = (w4) this.c;
                Context context2 = ((View) obj).getContext();
                int i2 = this.a;
                synchronized (w4Var) {
                    colorStateListH = w4Var.a.h(context2, i2);
                }
                if (colorStateListH != null) {
                    h(colorStateListH);
                }
            }
            if (z1VarV.t(1)) {
                cp0.i((View) obj, z1VarV.h(1));
            }
            if (z1VarV.t(2)) {
                cp0.j((View) obj, uh.c(z1VarV.n(2, -1), null));
            }
            z1VarV.z();
        } catch (Throwable th) {
            z1VarV.z();
            throw th;
        }
    }

    public final void f() {
        this.a = -1;
        h(null);
        a();
    }

    public final void g(int i) {
        ColorStateList colorStateListH;
        this.a = i;
        w4 w4Var = (w4) this.c;
        if (w4Var != null) {
            Context context = ((View) this.b).getContext();
            synchronized (w4Var) {
                colorStateListH = w4Var.a.h(context, i);
            }
        } else {
            colorStateListH = null;
        }
        h(colorStateListH);
        a();
    }

    public final void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((vk0) this.d) == null) {
                this.d = new vk0(0);
            }
            Object obj = this.d;
            ((vk0) obj).c = colorStateList;
            ((vk0) obj).b = true;
        } else {
            this.d = null;
        }
        a();
    }

    public final void i(ColorStateList colorStateList) {
        if (((vk0) this.e) == null) {
            this.e = new vk0(0);
        }
        vk0 vk0Var = (vk0) this.e;
        vk0Var.c = colorStateList;
        vk0Var.b = true;
        a();
    }

    public final void j(PorterDuff.Mode mode) {
        if (((vk0) this.e) == null) {
            this.e = new vk0(0);
        }
        vk0 vk0Var = (vk0) this.e;
        vk0Var.d = mode;
        vk0Var.a = true;
        a();
    }

    public t3(View view) {
        this.a = -1;
        this.b = view;
        this.c = w4.a();
    }
}
