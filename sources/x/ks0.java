package x;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public final class ks0 extends js0 {
    public static final ns0 q = ns0.g(null, WindowInsets.CONSUMED);

    public ks0(ns0 ns0Var, WindowInsets windowInsets) {
        super(ns0Var, windowInsets);
    }

    @Override // x.gs0, x.ls0
    public final void d(View view) {
    }

    @Override // x.gs0, x.ls0
    public fs f(int i) {
        return fs.c(this.c.getInsets(ms0.a(i)));
    }
}
