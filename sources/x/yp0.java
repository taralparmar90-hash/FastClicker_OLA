package x;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class yp0 extends le {
    public zp0 a;
    public int b;

    public yp0() {
        this.b = 0;
    }

    @Override // x.le
    public boolean g(CoordinatorLayout coordinatorLayout, View view, int i) {
        r(coordinatorLayout, view, i);
        if (this.a == null) {
            this.a = new zp0(view);
        }
        zp0 zp0Var = this.a;
        View view2 = zp0Var.a;
        zp0Var.b = view2.getTop();
        zp0Var.c = view2.getLeft();
        this.a.a();
        int i2 = this.b;
        if (i2 == 0) {
            return true;
        }
        zp0 zp0Var2 = this.a;
        if (zp0Var2.d != i2) {
            zp0Var2.d = i2;
            zp0Var2.a();
        }
        this.b = 0;
        return true;
    }

    public void r(CoordinatorLayout coordinatorLayout, View view, int i) {
        coordinatorLayout.p(view, i);
    }

    public yp0(int i) {
        super(0);
        this.b = 0;
    }
}
