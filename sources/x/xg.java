package x;

import android.app.Dialog;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class xg extends va0 {
    public final /* synthetic */ yg A;
    public final /* synthetic */ va0 z;

    public xg(yg ygVar, om omVar) {
        this.A = ygVar;
        this.z = omVar;
    }

    @Override // x.va0
    public final View Y(int i) {
        va0 va0Var = this.z;
        if (va0Var.b0()) {
            return va0Var.Y(i);
        }
        Dialog dialog = this.A.j0;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    @Override // x.va0
    public final boolean b0() {
        return this.z.b0() || this.A.m0;
    }
}
