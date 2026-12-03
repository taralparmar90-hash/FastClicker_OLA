package x;

import android.os.Bundle;
import androidx.savedstate.Recreator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class wf0 {
    public final xf0 a;
    public final uf0 b = new uf0();
    public boolean c;

    public wf0(xf0 xf0Var) {
        this.a = xf0Var;
    }

    public final void a() {
        xf0 xf0Var = this.a;
        androidx.lifecycle.a aVarH = xf0Var.h();
        if (aVarH.q != ct.g) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
        }
        aVarH.b(new Recreator(xf0Var));
        final uf0 uf0Var = this.b;
        uf0Var.getClass();
        if (!(!uf0Var.b)) {
            throw new IllegalStateException("SavedStateRegistry was already attached.".toString());
        }
        aVarH.b(new ft() { // from class: x.rf0
            @Override // x.ft
            public final void b(ht htVar, bt btVar) {
                boolean z;
                uf0 uf0Var2 = uf0Var;
                yn0.m(uf0Var2, "this$0");
                if (btVar == bt.ON_START) {
                    z = true;
                } else if (btVar != bt.ON_STOP) {
                    return;
                } else {
                    z = false;
                }
                uf0Var2.f = z;
            }
        });
        uf0Var.b = true;
        this.c = true;
    }

    public final void b(Bundle bundle) {
        if (!this.c) {
            a();
        }
        androidx.lifecycle.a aVarH = this.a.h();
        if (!(!(aVarH.q.compareTo(ct.i) >= 0))) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + aVarH.q).toString());
        }
        uf0 uf0Var = this.b;
        if (!uf0Var.b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).".toString());
        }
        if (!(!uf0Var.d)) {
            throw new IllegalStateException("SavedStateRegistry was already restored.".toString());
        }
        uf0Var.c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        uf0Var.d = true;
    }

    public final void c(Bundle bundle) {
        yn0.m(bundle, "outBundle");
        uf0 uf0Var = this.b;
        uf0Var.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = uf0Var.c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        mf0 mf0Var = uf0Var.a;
        mf0Var.getClass();
        jf0 jf0Var = new jf0(mf0Var);
        mf0Var.h.put(jf0Var, Boolean.FALSE);
        while (jf0Var.hasNext()) {
            Map.Entry entry = (Map.Entry) jf0Var.next();
            bundle2.putBundle((String) entry.getKey(), ((tf0) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}
