package x;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class kr0 extends xd {
    public ArrayList q0;

    @Override // x.xd
    public void D() {
        this.q0.clear();
        super.D();
    }

    @Override // x.xd
    public final void G(aj0 aj0Var) {
        super.G(aj0Var);
        int size = this.q0.size();
        for (int i = 0; i < size; i++) {
            ((xd) this.q0.get(i)).G(aj0Var);
        }
    }

    public abstract void S();
}
