package x;

import android.view.LayoutInflater;

/* JADX INFO: loaded from: classes.dex */
public final class q3 implements b30 {
    public final /* synthetic */ r3 a;

    public q3(r3 r3Var) {
        this.a = r3Var;
    }

    @Override // x.b30
    public final void a() {
        r3 r3Var = this.a;
        f4 f4VarR = r3Var.r();
        s4 s4Var = (s4) f4VarR;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(s4Var.p);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(s4Var);
        } else {
            boolean z = layoutInflaterFrom.getFactory2() instanceof s4;
        }
        r3Var.j.b.a("androidx:appcompat");
        f4VarR.b();
    }
}
