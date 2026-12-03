package x;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.fastclicker.R;

/* JADX INFO: loaded from: classes.dex */
public class ny {
    public final Context a;
    public final ay b;
    public final boolean c;
    public final int d;
    public final int e;
    public View f;
    public boolean h;
    public sy i;
    public ly j;
    public PopupWindow.OnDismissListener k;
    public int g = 8388611;
    public final my l = new my(this);

    public ny(int i, int i2, Context context, View view, ay ayVar, boolean z) {
        this.a = context;
        this.b = ayVar;
        this.f = view;
        this.c = z;
        this.d = i;
        this.e = i2;
    }

    public final ly a() {
        ly ki0Var;
        if (this.j == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                ki0Var = new ra(this.a, this.f, this.d, this.e, this.c);
            } else {
                Context context2 = this.a;
                ay ayVar = this.b;
                ki0Var = new ki0(this.d, this.e, context2, this.f, ayVar, this.c);
            }
            ki0Var.o(this.b);
            ki0Var.u(this.l);
            ki0Var.q(this.f);
            ki0Var.k(this.i);
            ki0Var.r(this.h);
            ki0Var.s(this.g);
            this.j = ki0Var;
        }
        return this.j;
    }

    public final boolean b() {
        ly lyVar = this.j;
        return lyVar != null && lyVar.a();
    }

    public void c() {
        this.j = null;
        PopupWindow.OnDismissListener onDismissListener = this.k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        ly lyVarA = a();
        lyVarA.v(z2);
        if (z) {
            if ((Gravity.getAbsoluteGravity(this.g, this.f.getLayoutDirection()) & 7) == 5) {
                i -= this.f.getWidth();
            }
            lyVarA.t(i);
            lyVarA.w(i2);
            int i3 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            lyVarA.f = new Rect(i - i3, i2 - i3, i + i3, i2 + i3);
        }
        lyVarA.g();
    }
}
