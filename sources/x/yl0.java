package x;

/* JADX INFO: loaded from: classes.dex */
public final class yl0 extends ul0 {
    public final /* synthetic */ int a;
    public final zl0 b;

    public yl0(zl0 zl0Var, int i) {
        this.a = i;
        if (i != 1) {
            this.b = zl0Var;
        } else {
            this.b = zl0Var;
        }
    }

    @Override // x.ul0, x.rl0
    public final void a(tl0 tl0Var) {
        switch (this.a) {
            case 0:
                this.b.G.remove(tl0Var);
                if (!this.b.t()) {
                    tl0 tl0Var2 = this.b;
                    tl0Var2.x(tl0Var2, sl0.c);
                    tl0 tl0Var3 = this.b;
                    tl0Var3.w = true;
                    tl0Var3.x(tl0Var3, sl0.b);
                }
                break;
        }
    }

    @Override // x.rl0
    public final void b(tl0 tl0Var) {
        switch (this.a) {
            case 1:
                zl0 zl0Var = this.b;
                int i = zl0Var.I - 1;
                zl0Var.I = i;
                if (i == 0) {
                    zl0Var.J = false;
                    zl0Var.n();
                }
                tl0Var.z(this);
                break;
        }
    }

    @Override // x.ul0, x.rl0
    public final void c(tl0 tl0Var) {
        switch (this.a) {
            case 1:
                zl0 zl0Var = this.b;
                if (!zl0Var.J) {
                    zl0Var.J();
                    this.b.J = true;
                }
                break;
        }
    }
}
