package x;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public final class c5 {
    public final /* synthetic */ int a;
    public int b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;

    public c5(ImageView imageView) {
        this.a = 0;
        this.b = 0;
        this.c = imageView;
    }

    public final void a() {
        Drawable drawable = ((ImageView) this.c).getDrawable();
        if (drawable != null) {
            uh.a(drawable);
        }
        if (drawable != null) {
            if (((vk0) this.d) != null) {
                if (((vk0) this.f) == null) {
                    this.f = new vk0(0);
                }
                vk0 vk0Var = (vk0) this.f;
                vk0Var.c = null;
                vk0Var.b = false;
                vk0Var.d = null;
                vk0Var.a = false;
                ColorStateList imageTintList = ((ImageView) this.c).getImageTintList();
                if (imageTintList != null) {
                    vk0Var.b = true;
                    vk0Var.c = imageTintList;
                }
                PorterDuff.Mode imageTintMode = ((ImageView) this.c).getImageTintMode();
                if (imageTintMode != null) {
                    vk0Var.a = true;
                    vk0Var.d = imageTintMode;
                }
                if (vk0Var.b || vk0Var.a) {
                    w4.d(drawable, vk0Var, ((ImageView) this.c).getDrawableState());
                    return;
                }
            }
            vk0 vk0Var2 = (vk0) this.e;
            if (vk0Var2 != null) {
                w4.d(drawable, vk0Var2, ((ImageView) this.c).getDrawableState());
                return;
            }
            vk0 vk0Var3 = (vk0) this.d;
            if (vk0Var3 != null) {
                w4.d(drawable, vk0Var3, ((ImageView) this.c).getDrawableState());
            }
        }
    }

    public final void b(AttributeSet attributeSet, int i) {
        int iQ;
        Context context = ((ImageView) this.c).getContext();
        int[] iArr = n70.f;
        z1 z1VarV = z1.v(context, attributeSet, iArr, i);
        ImageView imageView = (ImageView) this.c;
        lp0.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) z1VarV.h, i);
        try {
            Drawable drawable = ((ImageView) this.c).getDrawable();
            if (drawable == null && (iQ = z1VarV.q(1, -1)) != -1 && (drawable = eq.t(((ImageView) this.c).getContext(), iQ)) != null) {
                ((ImageView) this.c).setImageDrawable(drawable);
            }
            if (drawable != null) {
                uh.a(drawable);
            }
            if (z1VarV.t(2)) {
                ((ImageView) this.c).setImageTintList(z1VarV.h(2));
            }
            if (z1VarV.t(3)) {
                ((ImageView) this.c).setImageTintMode(uh.c(z1VarV.n(3, -1), null));
            }
        } finally {
            z1VarV.z();
        }
    }

    public final void c(int i) {
        if (i != 0) {
            Drawable drawableT = eq.t(((ImageView) this.c).getContext(), i);
            if (drawableT != null) {
                uh.a(drawableT);
            }
            ((ImageView) this.c).setImageDrawable(drawableT);
        } else {
            ((ImageView) this.c).setImageDrawable(null);
        }
        a();
    }

    public final void d(ColorStateList colorStateList) {
        if (((vk0) this.e) == null) {
            this.e = new vk0(0);
        }
        vk0 vk0Var = (vk0) this.e;
        vk0Var.c = colorStateList;
        vk0Var.b = true;
        a();
    }

    public final void e(PorterDuff.Mode mode) {
        if (((vk0) this.e) == null) {
            this.e = new vk0(0);
        }
        vk0 vk0Var = (vk0) this.e;
        vk0Var.d = mode;
        vk0Var.a = true;
        a();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                StringBuilder sb = new StringBuilder(200);
                sb.append("<<\n mode: ");
                sb.append((cz) this.c);
                sb.append("\n ecLevel: ");
                sb.append((dk) this.d);
                sb.append("\n version: ");
                sb.append((po0) this.e);
                sb.append("\n maskPattern: ");
                sb.append(this.b);
                if (((zi) this.f) == null) {
                    sb.append("\n matrix: null\n");
                } else {
                    sb.append("\n matrix:\n");
                    sb.append((zi) this.f);
                }
                sb.append(">>\n");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c5(we0 we0Var, Rect rect, Rect rect2, int i) {
        this(we0Var, rect, rect2, i, null);
        this.a = 1;
    }

    public c5(we0 we0Var, Rect rect, Rect rect2, int i, AccessibilityNodeInfo accessibilityNodeInfo) {
        this.a = 1;
        this.c = we0Var;
        this.d = new Rect(rect);
        this.e = new Rect(rect2);
        this.b = i;
        this.f = accessibilityNodeInfo;
    }
}
