package x;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class az {
    public final SparseArray a;
    public sm0 b;

    public az(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(sm0 sm0Var, int i, int i2) {
        int iA = sm0Var.a(i);
        SparseArray sparseArray = this.a;
        az azVar = sparseArray == null ? null : (az) sparseArray.get(iA);
        if (azVar == null) {
            azVar = new az(1);
            sparseArray.put(sm0Var.a(i), azVar);
        }
        if (i2 > i) {
            azVar.a(sm0Var, i + 1, i2);
        } else {
            azVar.b = sm0Var;
        }
    }
}
