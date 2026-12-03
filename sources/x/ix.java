package x;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class ix extends LinearLayoutManager {
    public final /* synthetic */ int E;
    public final /* synthetic */ lx F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ix(lx lxVar, int i, int i2) {
        super(i);
        this.F = lxVar;
        this.E = i2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void A0(ja0 ja0Var, int[] iArr) {
        int i = this.E;
        lx lxVar = this.F;
        if (i == 0) {
            iArr[0] = lxVar.f0.getWidth();
            iArr[1] = lxVar.f0.getWidth();
        } else {
            iArr[0] = lxVar.f0.getHeight();
            iArr[1] = lxVar.f0.getHeight();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, x.x90
    public final void x0(RecyclerView recyclerView, int i) {
        r30 r30Var = new r30(this, recyclerView.getContext(), 2);
        r30Var.a = i;
        y0(r30Var);
    }
}
