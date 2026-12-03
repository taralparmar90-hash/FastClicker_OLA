package x;

import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public final class e8 extends jd {
    public int m;
    public int n;
    public f8 o;

    @Override // x.jd
    public final void g(AttributeSet attributeSet) {
        f8 f8Var = new f8();
        f8Var.s0 = 0;
        f8Var.t0 = true;
        f8Var.u0 = 0;
        f8Var.v0 = false;
        this.o = f8Var;
        this.i = f8Var;
        i();
    }

    public boolean getAllowsGoneWidget() {
        return this.o.t0;
    }

    public int getMargin() {
        return this.o.u0;
    }

    public int getType() {
        return this.m;
    }

    /* JADX WARN: Code duplicated, block: B:5:0x000c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0011  */
    @Override // x.jd
    public final void h(xd xdVar, boolean z) {
        int i = this.m;
        this.n = i;
        if (z) {
            if (i == 5) {
                this.n = 1;
            } else if (i == 6) {
                this.n = 0;
            }
        } else if (i == 5) {
            this.n = 0;
        } else if (i == 6) {
            this.n = 1;
        }
        if (xdVar instanceof f8) {
            ((f8) xdVar).s0 = this.n;
        }
    }

    public void setAllowsGoneWidget(boolean z) {
        this.o.t0 = z;
    }

    public void setDpMargin(int i) {
        this.o.u0 = (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i) {
        this.o.u0 = i;
    }

    public void setType(int i) {
        this.m = i;
    }
}
