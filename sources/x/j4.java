package x;

import android.view.MenuItem;
import android.view.ViewGroup;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class j4 implements o1 {
    public final o1 a;
    public final /* synthetic */ s4 b;

    public j4(s4 s4Var, aj0 aj0Var) {
        this.b = s4Var;
        this.a = aj0Var;
    }

    @Override // x.o1
    public final boolean a(p1 p1Var, ay ayVar) {
        ViewGroup viewGroup = this.b.F;
        WeakHashMap weakHashMap = lp0.a;
        ap0.c(viewGroup);
        return this.a.a(p1Var, ayVar);
    }

    @Override // x.o1
    public final void b(p1 p1Var) {
        this.a.b(p1Var);
        s4 s4Var = this.b;
        if (s4Var.B != null) {
            s4Var.q.getDecorView().removeCallbacks(s4Var.C);
        }
        if (s4Var.A != null) {
            cq0 cq0Var = s4Var.D;
            if (cq0Var != null) {
                cq0Var.b();
            }
            cq0 cq0VarA = lp0.a(s4Var.A);
            cq0VarA.a(0.0f);
            s4Var.D = cq0VarA;
            cq0VarA.d(new i4(2, this));
        }
        v3 v3Var = s4Var.s;
        if (v3Var != null) {
            v3Var.g();
        }
        s4Var.z = null;
        ViewGroup viewGroup = s4Var.F;
        WeakHashMap weakHashMap = lp0.a;
        ap0.c(viewGroup);
        s4Var.H();
    }

    @Override // x.o1
    public final boolean c(p1 p1Var, ay ayVar) {
        return this.a.c(p1Var, ayVar);
    }

    @Override // x.o1
    public final boolean d(p1 p1Var, MenuItem menuItem) {
        return this.a.d(p1Var, menuItem);
    }
}
