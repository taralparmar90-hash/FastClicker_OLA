package androidx.lifecycle;

import android.os.Bundle;
import x.bt;
import x.ft;
import x.ht;
import x.pf0;

/* JADX INFO: loaded from: classes.dex */
public final class SavedStateHandleAttacher implements ft {
    public final pf0 a;

    public SavedStateHandleAttacher(pf0 pf0Var) {
        this.a = pf0Var;
    }

    @Override // x.ft
    public final void b(ht htVar, bt btVar) {
        if (btVar != bt.ON_CREATE) {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + btVar).toString());
        }
        htVar.h().K(this);
        pf0 pf0Var = this.a;
        if (pf0Var.b) {
            return;
        }
        Bundle bundleA = pf0Var.a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = pf0Var.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (bundleA != null) {
            bundle.putAll(bundleA);
        }
        pf0Var.c = bundle;
        pf0Var.b = true;
    }
}
