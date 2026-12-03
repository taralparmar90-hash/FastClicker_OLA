package androidx.lifecycle;

import x.bt;
import x.ft;
import x.ht;

/* JADX INFO: loaded from: classes.dex */
public final class SavedStateHandleController implements ft {
    public boolean a;

    @Override // x.ft
    public final void b(ht htVar, bt btVar) {
        if (btVar == bt.ON_DESTROY) {
            this.a = false;
            htVar.h().K(this);
        }
    }
}
