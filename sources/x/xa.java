package x;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class xa extends ul0 {
    public boolean a = false;
    public final ViewGroup b;

    public xa(ViewGroup viewGroup) {
        this.b = viewGroup;
    }

    @Override // x.ul0, x.rl0
    public final void a(tl0 tl0Var) {
        yn0.h0(this.b, false);
        this.a = true;
    }

    @Override // x.rl0
    public final void b(tl0 tl0Var) {
        if (!this.a) {
            yn0.h0(this.b, false);
        }
        tl0Var.z(this);
    }

    @Override // x.ul0, x.rl0
    public final void d() {
        yn0.h0(this.b, false);
    }

    @Override // x.ul0, x.rl0
    public final void f() {
        yn0.h0(this.b, true);
    }
}
