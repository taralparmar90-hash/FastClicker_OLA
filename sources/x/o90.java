package x;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class o90 {
    public final /* synthetic */ RecyclerView a;

    public /* synthetic */ o90(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    public final void a(c2 c2Var) {
        int i = c2Var.a;
        RecyclerView recyclerView = this.a;
        if (i == 1) {
            recyclerView.q.W(c2Var.b, c2Var.d);
            return;
        }
        if (i == 2) {
            recyclerView.q.Z(c2Var.b, c2Var.d);
        } else if (i == 4) {
            recyclerView.q.a0(c2Var.b, c2Var.d);
        } else {
            if (i != 8) {
                return;
            }
            recyclerView.q.Y(c2Var.b, c2Var.d);
        }
    }

    public final ma0 b(int i) {
        RecyclerView recyclerView = this.a;
        int iH = recyclerView.j.h();
        ma0 ma0Var = null;
        for (int i2 = 0; i2 < iH; i2++) {
            ma0 ma0VarI = RecyclerView.I(recyclerView.j.g(i2));
            if (ma0VarI != null && !ma0VarI.j() && ma0VarI.c == i) {
                if (!recyclerView.j.j(ma0VarI.a)) {
                    ma0Var = ma0VarI;
                    break;
                }
                ma0Var = ma0VarI;
            }
        }
        if (ma0Var == null || recyclerView.j.j(ma0Var.a)) {
            return null;
        }
        return ma0Var;
    }

    public final void c(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = this.a;
        int iH = recyclerView.j.h();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < iH; i6++) {
            View viewG = recyclerView.j.g(i6);
            ma0 ma0VarI = RecyclerView.I(viewG);
            if (ma0VarI != null && !ma0VarI.q() && (i4 = ma0VarI.c) >= i && i4 < i5) {
                ma0VarI.b(2);
                ma0VarI.a(obj);
                ((y90) viewG.getLayoutParams()).c = true;
            }
        }
        ea0 ea0Var = recyclerView.g;
        ArrayList arrayList = ea0Var.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ma0 ma0Var = (ma0) arrayList.get(size);
            if (ma0Var != null && (i3 = ma0Var.c) >= i && i3 < i5) {
                ma0Var.b(2);
                ea0Var.f(size);
            }
        }
        recyclerView.l0 = true;
    }

    public final void d(int i, int i2) {
        RecyclerView recyclerView = this.a;
        int iH = recyclerView.j.h();
        for (int i3 = 0; i3 < iH; i3++) {
            ma0 ma0VarI = RecyclerView.I(recyclerView.j.g(i3));
            if (ma0VarI != null && !ma0VarI.q() && ma0VarI.c >= i) {
                ma0VarI.n(i2, false);
                recyclerView.h0.f = true;
            }
        }
        ArrayList arrayList = recyclerView.g.c;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ma0 ma0Var = (ma0) arrayList.get(i4);
            if (ma0Var != null && ma0Var.c >= i) {
                ma0Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.k0 = true;
    }

    public final void e(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = this.a;
        int iH = recyclerView.j.h();
        int i10 = -1;
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i11 = 0; i11 < iH; i11++) {
            ma0 ma0VarI = RecyclerView.I(recyclerView.j.g(i11));
            if (ma0VarI != null && (i9 = ma0VarI.c) >= i4 && i9 <= i3) {
                if (i9 == i) {
                    ma0VarI.n(i2 - i, false);
                } else {
                    ma0VarI.n(i5, false);
                }
                recyclerView.h0.f = true;
            }
        }
        ea0 ea0Var = recyclerView.g;
        ea0Var.getClass();
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i7 = i2;
            i10 = 1;
        }
        ArrayList arrayList = ea0Var.c;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            ma0 ma0Var = (ma0) arrayList.get(i12);
            if (ma0Var != null && (i8 = ma0Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    ma0Var.n(i2 - i, false);
                } else {
                    ma0Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.k0 = true;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    public final void f(ma0 ma0Var, t90 t90Var, t90 t90Var2) {
        RecyclerView recyclerView = this.a;
        recyclerView.getClass();
        ma0Var.p(false);
        xf xfVar = (xf) recyclerView.M;
        if (t90Var != null) {
            xfVar.getClass();
            int i = t90Var.a;
            int i2 = t90Var2.a;
            if (i == i2 && t90Var.b == t90Var2.b) {
                xfVar.l(ma0Var);
                ma0Var.a.setAlpha(0.0f);
                xfVar.i.add(ma0Var);
            } else if (!xfVar.g(ma0Var, i, t90Var.b, i2, t90Var2.b)) {
                return;
            }
        } else {
            xfVar.l(ma0Var);
            ma0Var.a.setAlpha(0.0f);
            xfVar.i.add(ma0Var);
        }
        recyclerView.S();
    }

    public final void g(ma0 ma0Var, t90 t90Var, t90 t90Var2) {
        RecyclerView recyclerView = this.a;
        recyclerView.g.k(ma0Var);
        recyclerView.f(ma0Var);
        ma0Var.p(false);
        xf xfVar = (xf) recyclerView.M;
        xfVar.getClass();
        int i = t90Var.a;
        int i2 = t90Var.b;
        View view = ma0Var.a;
        int left = t90Var2 == null ? view.getLeft() : t90Var2.a;
        int top = t90Var2 == null ? view.getTop() : t90Var2.b;
        if (ma0Var.j() || (i == left && i2 == top)) {
            xfVar.l(ma0Var);
            xfVar.h.add(ma0Var);
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            if (!xfVar.g(ma0Var, i, i2, left, top)) {
                return;
            }
        }
        recyclerView.S();
    }

    public final void h(int i) {
        RecyclerView recyclerView = this.a;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            RecyclerView.I(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }
}
