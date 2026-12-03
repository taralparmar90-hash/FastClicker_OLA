package x;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class ds0 extends fs0 {
    public final WindowInsets.Builder c;

    public ds0() {
        this.c = rq0.b();
    }

    @Override // x.fs0
    public ns0 b() {
        a();
        ns0 ns0VarG = ns0.g(null, this.c.build());
        ns0VarG.a.o(this.b);
        return ns0VarG;
    }

    @Override // x.fs0
    public void d(fs fsVar) {
        this.c.setMandatorySystemGestureInsets(fsVar.d());
    }

    @Override // x.fs0
    public void e(fs fsVar) {
        this.c.setStableInsets(fsVar.d());
    }

    @Override // x.fs0
    public void f(fs fsVar) {
        this.c.setSystemGestureInsets(fsVar.d());
    }

    @Override // x.fs0
    public void g(fs fsVar) {
        this.c.setSystemWindowInsets(fsVar.d());
    }

    @Override // x.fs0
    public void h(fs fsVar) {
        this.c.setTappableElementInsets(fsVar.d());
    }

    public ds0(ns0 ns0Var) {
        super(ns0Var);
        WindowInsets windowInsetsF = ns0Var.f();
        this.c = windowInsetsF != null ? rq0.c(windowInsetsF) : rq0.b();
    }
}
