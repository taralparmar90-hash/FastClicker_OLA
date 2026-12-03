package x;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class vj0 extends va0 {
    public final /* synthetic */ xj0 A;
    public final /* synthetic */ oo0 z;

    public vj0(xj0 xj0Var, oo0 oo0Var) {
        this.A = xj0Var;
        this.z = oo0Var;
    }

    @Override // x.va0
    public final void Z(int i) {
        this.A.m = true;
        this.z.H0(i);
    }

    @Override // x.va0
    public final void a0(Typeface typeface) {
        xj0 xj0Var = this.A;
        xj0Var.n = Typeface.create(typeface, xj0Var.c);
        xj0Var.m = true;
        this.z.I0(xj0Var.n, false);
    }
}
