package x;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* JADX INFO: loaded from: classes.dex */
public final class w4 {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static w4 c;
    public gb0 a;

    public static synchronized w4 a() {
        try {
            if (c == null) {
                c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }

    public static synchronized void c() {
        if (c == null) {
            w4 w4Var = new w4();
            c = w4Var;
            w4Var.a = gb0.c();
            gb0 gb0Var = c.a;
            v4 v4Var = new v4();
            synchronized (gb0Var) {
                gb0Var.e = v4Var;
            }
        }
    }

    public static void d(Drawable drawable, vk0 vk0Var, int[] iArr) {
        PorterDuff.Mode mode = gb0.f;
        int[] state = drawable.getState();
        if (drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            boolean z = vk0Var.b;
            if (!z && !vk0Var.a) {
                drawable.clearColorFilter();
                return;
            }
            PorterDuffColorFilter porterDuffColorFilterG = null;
            ColorStateList colorStateList = z ? (ColorStateList) vk0Var.c : null;
            PorterDuff.Mode mode2 = vk0Var.a ? (PorterDuff.Mode) vk0Var.d : gb0.f;
            if (colorStateList != null && mode2 != null) {
                porterDuffColorFilterG = gb0.g(colorStateList.getColorForState(iArr, 0), mode2);
            }
            drawable.setColorFilter(porterDuffColorFilterG);
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.e(context, i);
    }
}
