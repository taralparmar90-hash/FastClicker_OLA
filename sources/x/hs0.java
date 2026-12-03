package x;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class hs0 extends gs0 {
    public fs m;

    public hs0(ns0 ns0Var, WindowInsets windowInsets) {
        super(ns0Var, windowInsets);
        this.m = null;
    }

    @Override // x.ls0
    public ns0 b() {
        return ns0.g(null, this.c.consumeStableInsets());
    }

    @Override // x.ls0
    public ns0 c() {
        return ns0.g(null, this.c.consumeSystemWindowInsets());
    }

    @Override // x.ls0
    public final fs h() {
        if (this.m == null) {
            WindowInsets windowInsets = this.c;
            this.m = fs.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.m;
    }

    @Override // x.ls0
    public boolean m() {
        return this.c.isConsumed();
    }

    @Override // x.ls0
    public void q(fs fsVar) {
        this.m = fsVar;
    }
}
