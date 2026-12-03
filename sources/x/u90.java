package x;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class u90 {
    public o90 a;
    public ArrayList b;
    public long c;
    public long d;
    public long e;
    public long f;

    public static void b(ma0 ma0Var) {
        RecyclerView recyclerView;
        int i = ma0Var.j;
        if (ma0Var.h() || (i & 4) != 0 || (recyclerView = ma0Var.r) == null) {
            return;
        }
        recyclerView.F(ma0Var);
    }

    public abstract boolean a(ma0 ma0Var, ma0 ma0Var2, t90 t90Var, t90 t90Var2);

    public final void c(ma0 ma0Var) {
        o90 o90Var = this.a;
        if (o90Var != null) {
            boolean z = true;
            ma0Var.p(true);
            if (ma0Var.h != null && ma0Var.i == null) {
                ma0Var.h = null;
            }
            ma0Var.i = null;
            if ((ma0Var.j & 16) != 0) {
                return;
            }
            RecyclerView recyclerView = o90Var.a;
            recyclerView.c0();
            db dbVar = recyclerView.j;
            o90 o90Var2 = dbVar.a;
            RecyclerView recyclerView2 = o90Var2.a;
            View view = ma0Var.a;
            int iIndexOfChild = recyclerView2.indexOfChild(view);
            if (iIndexOfChild == -1) {
                dbVar.k(view);
            } else {
                cb cbVar = dbVar.b;
                if (cbVar.e(iIndexOfChild)) {
                    cbVar.i(iIndexOfChild);
                    dbVar.k(view);
                    o90Var2.h(iIndexOfChild);
                } else {
                    z = false;
                }
            }
            if (z) {
                ma0 ma0VarI = RecyclerView.I(view);
                ea0 ea0Var = recyclerView.g;
                ea0Var.k(ma0VarI);
                ea0Var.h(ma0VarI);
            }
            recyclerView.d0(!z);
            if (z || !ma0Var.l()) {
                return;
            }
            recyclerView.removeDetachedView(view, false);
        }
    }

    public abstract void d(ma0 ma0Var);

    public abstract void e();

    public abstract boolean f();
}
