package androidx.activity;

import x.bn;
import x.bt;
import x.ca;
import x.eq;
import x.ft;
import x.ht;
import x.x20;
import x.y20;
import x.yn0;

/* JADX INFO: loaded from: classes.dex */
final class OnBackPressedDispatcher$LifecycleOnBackPressedCancellable implements ft, ca {
    public final eq a;
    public final bn b;
    public x20 c;
    public final /* synthetic */ b d;

    public OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(b bVar, eq eqVar, bn bnVar) {
        yn0.m(bnVar, "onBackPressedCallback");
        this.d = bVar;
        this.a = eqVar;
        this.b = bnVar;
        eqVar.b(this);
    }

    @Override // x.ft
    public final void b(ht htVar, bt btVar) {
        if (btVar != bt.ON_START) {
            if (btVar != bt.ON_STOP) {
                if (btVar == bt.ON_DESTROY) {
                    cancel();
                    return;
                }
                return;
            } else {
                x20 x20Var = this.c;
                if (x20Var != null) {
                    x20Var.cancel();
                    return;
                }
                return;
            }
        }
        b bVar = this.d;
        bVar.getClass();
        bn bnVar = this.b;
        yn0.m(bnVar, "onBackPressedCallback");
        bVar.b.addLast(bnVar);
        x20 x20Var2 = new x20(bVar, bnVar);
        bnVar.b.add(x20Var2);
        bVar.d();
        bnVar.c = new y20(1, bVar);
        this.c = x20Var2;
    }

    @Override // x.ca
    public final void cancel() {
        this.a.K(this);
        bn bnVar = this.b;
        bnVar.getClass();
        bnVar.b.remove(this);
        x20 x20Var = this.c;
        if (x20Var != null) {
            x20Var.cancel();
        }
        this.c = null;
    }
}
