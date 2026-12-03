package x;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class ba extends oo0 {
    public final Typeface v;
    public final f0 w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f17x;

    public ba(f0 f0Var, Typeface typeface) {
        this.v = typeface;
        this.w = f0Var;
    }

    @Override // x.oo0
    public final void H0(int i) {
        if (this.f17x) {
            return;
        }
        bc bcVar = (bc) this.w.f;
        if (bcVar.j(this.v)) {
            bcVar.h(false);
        }
    }

    @Override // x.oo0
    public final void I0(Typeface typeface, boolean z) {
        if (this.f17x) {
            return;
        }
        bc bcVar = (bc) this.w.f;
        if (bcVar.j(typeface)) {
            bcVar.h(false);
        }
    }
}
