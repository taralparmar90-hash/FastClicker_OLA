package x;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class zl0 extends tl0 {
    public int I;
    public ArrayList G = new ArrayList();
    public boolean H = true;
    public boolean J = false;
    public int K = 0;

    @Override // x.tl0
    public final void A(View view) {
        for (int i = 0; i < this.G.size(); i++) {
            ((tl0) this.G.get(i)).A(view);
        }
        this.k.remove(view);
    }

    @Override // x.tl0
    public final void B(ViewGroup viewGroup) {
        super.B(viewGroup);
        int size = this.G.size();
        for (int i = 0; i < size; i++) {
            ((tl0) this.G.get(i)).B(viewGroup);
        }
    }

    @Override // x.tl0
    public final void C() {
        if (this.G.isEmpty()) {
            J();
            n();
            return;
        }
        int i = 1;
        yl0 yl0Var = new yl0(this, 1);
        Iterator it = this.G.iterator();
        while (it.hasNext()) {
            ((tl0) it.next()).a(yl0Var);
        }
        this.I = this.G.size();
        if (this.H) {
            Iterator it2 = this.G.iterator();
            while (it2.hasNext()) {
                ((tl0) it2.next()).C();
            }
            return;
        }
        for (int i2 = 1; i2 < this.G.size(); i2++) {
            ((tl0) this.G.get(i2 - 1)).a(new vl0(this, i, (tl0) this.G.get(i2)));
        }
        tl0 tl0Var = (tl0) this.G.get(0);
        if (tl0Var != null) {
            tl0Var.C();
        }
    }

    @Override // x.tl0
    public final void E(oo0 oo0Var) {
        this.A = oo0Var;
        this.K |= 8;
        int size = this.G.size();
        for (int i = 0; i < size; i++) {
            ((tl0) this.G.get(i)).E(oo0Var);
        }
    }

    @Override // x.tl0
    public final void G(vf0 vf0Var) {
        super.G(vf0Var);
        this.K |= 4;
        if (this.G != null) {
            for (int i = 0; i < this.G.size(); i++) {
                ((tl0) this.G.get(i)).G(vf0Var);
            }
        }
    }

    @Override // x.tl0
    public final void H() {
        this.K |= 2;
        int size = this.G.size();
        for (int i = 0; i < size; i++) {
            ((tl0) this.G.get(i)).H();
        }
    }

    @Override // x.tl0
    public final void I(long j) {
        this.g = j;
    }

    @Override // x.tl0
    public final String K(String str) {
        String strK = super.K(str);
        for (int i = 0; i < this.G.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strK);
            sb.append("\n");
            sb.append(((tl0) this.G.get(i)).K(str + "  "));
            strK = sb.toString();
        }
        return strK;
    }

    public final void L(tl0 tl0Var) {
        this.G.add(tl0Var);
        tl0Var.n = this;
        long j = this.h;
        if (j >= 0) {
            tl0Var.D(j);
        }
        if ((this.K & 1) != 0) {
            tl0Var.F(this.i);
        }
        if ((this.K & 2) != 0) {
            tl0Var.H();
        }
        if ((this.K & 4) != 0) {
            tl0Var.G(this.B);
        }
        if ((this.K & 8) != 0) {
            tl0Var.E(this.A);
        }
    }

    @Override // x.tl0
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final void D(long j) {
        ArrayList arrayList;
        this.h = j;
        if (j < 0 || (arrayList = this.G) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((tl0) this.G.get(i)).D(j);
        }
    }

    @Override // x.tl0
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public final void F(TimeInterpolator timeInterpolator) {
        this.K |= 1;
        ArrayList arrayList = this.G;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((tl0) this.G.get(i)).F(timeInterpolator);
            }
        }
        this.i = timeInterpolator;
    }

    public final void O(int i) {
        if (i == 0) {
            this.H = true;
        } else {
            if (i != 1) {
                throw new AndroidRuntimeException(th0.f("Invalid parameter for TransitionSet ordering: ", i));
            }
            this.H = false;
        }
    }

    @Override // x.tl0
    public final void a(rl0 rl0Var) {
        super.a(rl0Var);
    }

    @Override // x.tl0
    public final void b(View view) {
        for (int i = 0; i < this.G.size(); i++) {
            ((tl0) this.G.get(i)).b(view);
        }
        this.k.add(view);
    }

    @Override // x.tl0
    public final void d() {
        super.d();
        int size = this.G.size();
        for (int i = 0; i < size; i++) {
            ((tl0) this.G.get(i)).d();
        }
    }

    @Override // x.tl0
    public final void e(cm0 cm0Var) {
        if (v(cm0Var.b)) {
            for (tl0 tl0Var : this.G) {
                if (tl0Var.v(cm0Var.b)) {
                    tl0Var.e(cm0Var);
                    cm0Var.c.add(tl0Var);
                }
            }
        }
    }

    @Override // x.tl0
    public final void g(cm0 cm0Var) {
        int size = this.G.size();
        for (int i = 0; i < size; i++) {
            ((tl0) this.G.get(i)).g(cm0Var);
        }
    }

    @Override // x.tl0
    public final void h(cm0 cm0Var) {
        if (v(cm0Var.b)) {
            for (tl0 tl0Var : this.G) {
                if (tl0Var.v(cm0Var.b)) {
                    tl0Var.h(cm0Var);
                    cm0Var.c.add(tl0Var);
                }
            }
        }
    }

    @Override // x.tl0
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final tl0 clone() {
        zl0 zl0Var = (zl0) super.clone();
        zl0Var.G = new ArrayList();
        int size = this.G.size();
        for (int i = 0; i < size; i++) {
            tl0 tl0VarClone = ((tl0) this.G.get(i)).clone();
            zl0Var.G.add(tl0VarClone);
            tl0VarClone.n = zl0Var;
        }
        return zl0Var;
    }

    @Override // x.tl0
    public final void m(ViewGroup viewGroup, aj0 aj0Var, aj0 aj0Var2, ArrayList arrayList, ArrayList arrayList2) {
        long j = this.g;
        int size = this.G.size();
        for (int i = 0; i < size; i++) {
            tl0 tl0Var = (tl0) this.G.get(i);
            if (j > 0 && (this.H || i == 0)) {
                long j2 = tl0Var.g;
                if (j2 > 0) {
                    tl0Var.I(j2 + j);
                } else {
                    tl0Var.I(j);
                }
            }
            tl0Var.m(viewGroup, aj0Var, aj0Var2, arrayList, arrayList2);
        }
    }

    @Override // x.tl0
    public final boolean t() {
        for (int i = 0; i < this.G.size(); i++) {
            if (((tl0) this.G.get(i)).t()) {
                return true;
            }
        }
        return false;
    }

    @Override // x.tl0
    public final void y(View view) {
        super.y(view);
        int size = this.G.size();
        for (int i = 0; i < size; i++) {
            ((tl0) this.G.get(i)).y(view);
        }
    }

    @Override // x.tl0
    public final tl0 z(rl0 rl0Var) {
        super.z(rl0Var);
        return this;
    }
}
