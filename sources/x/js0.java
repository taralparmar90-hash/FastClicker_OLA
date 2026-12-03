package x;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class js0 extends is0 {
    public fs n;
    public fs o;
    public fs p;

    public js0(ns0 ns0Var, WindowInsets windowInsets) {
        super(ns0Var, windowInsets);
        this.n = null;
        this.o = null;
        this.p = null;
    }

    @Override // x.ls0
    public fs g() {
        if (this.o == null) {
            this.o = fs.c(this.c.getMandatorySystemGestureInsets());
        }
        return this.o;
    }

    @Override // x.ls0
    public fs i() {
        if (this.n == null) {
            this.n = fs.c(this.c.getSystemGestureInsets());
        }
        return this.n;
    }

    @Override // x.ls0
    public fs k() {
        if (this.p == null) {
            this.p = fs.c(this.c.getTappableElementInsets());
        }
        return this.p;
    }

    @Override // x.gs0, x.ls0
    public ns0 l(int i, int i2, int i3, int i4) {
        return ns0.g(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // x.hs0, x.ls0
    public void q(fs fsVar) {
    }
}
