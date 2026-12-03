package x;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class da0 {
    public SparseArray a;
    public int b;

    public final ca0 a(int i) {
        SparseArray sparseArray = this.a;
        ca0 ca0Var = (ca0) sparseArray.get(i);
        if (ca0Var != null) {
            return ca0Var;
        }
        ca0 ca0Var2 = new ca0();
        sparseArray.put(i, ca0Var2);
        return ca0Var2;
    }
}
