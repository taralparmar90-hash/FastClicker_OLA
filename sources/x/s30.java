package x;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class s30 extends z90 {
    public RecyclerView a;
    public final oh0 b = new oh0(this);
    public m30 c;
    public m30 d;

    public static int b(View view, n30 n30Var) {
        return ((n30Var.c(view) / 2) + n30Var.d(view)) - ((n30Var.g() / 2) + n30Var.f());
    }

    public static View c(x90 x90Var, n30 n30Var) {
        int iV = x90Var.v();
        View view = null;
        if (iV == 0) {
            return null;
        }
        int iG = (n30Var.g() / 2) + n30Var.f();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < iV; i2++) {
            View viewU = x90Var.u(i2);
            int iAbs = Math.abs(((n30Var.c(viewU) / 2) + n30Var.d(viewU)) - iG);
            if (iAbs < i) {
                view = viewU;
                i = iAbs;
            }
        }
        return view;
    }

    public final int[] a(x90 x90Var, View view) {
        int[] iArr = new int[2];
        if (x90Var.d()) {
            iArr[0] = b(view, d(x90Var));
        } else {
            iArr[0] = 0;
        }
        if (x90Var.e()) {
            iArr[1] = b(view, e(x90Var));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    public final n30 d(x90 x90Var) {
        m30 m30Var = this.d;
        if (m30Var == null || m30Var.a != x90Var) {
            this.d = new m30(x90Var, 0);
        }
        return this.d;
    }

    public final n30 e(x90 x90Var) {
        m30 m30Var = this.c;
        if (m30Var == null || m30Var.a != x90Var) {
            this.c = new m30(x90Var, 1);
        }
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002a  */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    public final void f() {
        x90 layoutManager;
        View viewC;
        n30 n30VarD;
        int[] iArrA;
        int i;
        RecyclerView recyclerView = this.a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        if (!layoutManager.e()) {
            if (layoutManager.d()) {
                n30VarD = d(layoutManager);
            } else {
                viewC = null;
            }
            if (viewC == null) {
                return;
            }
            iArrA = a(layoutManager, viewC);
            i = iArrA[0];
            if (i == 0 || iArrA[1] != 0) {
                this.a.b0(i, iArrA[1], false);
            }
            return;
        }
        n30VarD = e(layoutManager);
        viewC = c(layoutManager, n30VarD);
        if (viewC == null) {
            return;
        }
        iArrA = a(layoutManager, viewC);
        i = iArrA[0];
        if (i == 0) {
        }
        this.a.b0(i, iArrA[1], false);
    }
}
