package x;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class dq extends xd implements bq {
    public xd[] q0 = new xd[4];
    public int r0 = 0;

    public final void S(int i, lr0 lr0Var, ArrayList arrayList) {
        for (int i2 = 0; i2 < this.r0; i2++) {
            xd xdVar = this.q0[i2];
            ArrayList arrayList2 = lr0Var.a;
            if (!arrayList2.contains(xdVar)) {
                arrayList2.add(xdVar);
            }
        }
        for (int i3 = 0; i3 < this.r0; i3++) {
            eq.q(this.q0[i3], i, arrayList, lr0Var);
        }
    }

    @Override // x.bq
    public void a() {
    }
}
