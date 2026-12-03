package androidx.activity.result;

import x.bt;
import x.ft;
import x.ht;

/* JADX INFO: loaded from: classes.dex */
class ActivityResultRegistry$1 implements ft {
    @Override // x.ft
    public final void b(ht htVar, bt btVar) {
        if (bt.ON_START.equals(btVar) || bt.ON_STOP.equals(btVar) || bt.ON_DESTROY.equals(btVar)) {
            throw null;
        }
    }
}
