package x;

/* JADX INFO: loaded from: classes.dex */
public final class dq0 extends va0 {
    public boolean A;
    public int B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ int z;

    public dq0(il0 il0Var, int i) {
        this.z = 1;
        this.C = il0Var;
        this.B = i;
        this.A = false;
    }

    @Override // x.va0, x.fq0
    public final void a() {
        switch (this.z) {
            case 1:
                this.A = true;
                break;
        }
    }

    @Override // x.fq0
    public final void c() {
        int i = this.z;
        Object obj = this.C;
        switch (i) {
            case 0:
                int i2 = this.B + 1;
                this.B = i2;
                eq0 eq0Var = (eq0) obj;
                if (i2 == eq0Var.a.size()) {
                    fq0 fq0Var = eq0Var.d;
                    if (fq0Var != null) {
                        fq0Var.c();
                    }
                    this.B = 0;
                    this.A = false;
                    eq0Var.e = false;
                }
                break;
            default:
                if (!this.A) {
                    ((il0) obj).a.setVisibility(this.B);
                }
                break;
        }
    }

    @Override // x.va0, x.fq0
    public final void f() {
        int i = this.z;
        Object obj = this.C;
        switch (i) {
            case 0:
                if (!this.A) {
                    this.A = true;
                    fq0 fq0Var = ((eq0) obj).d;
                    if (fq0Var != null) {
                        fq0Var.f();
                    }
                    break;
                }
                break;
            default:
                ((il0) obj).a.setVisibility(0);
                break;
        }
    }

    public dq0(eq0 eq0Var) {
        this.z = 0;
        this.C = eq0Var;
        this.A = false;
        this.B = 0;
    }
}
