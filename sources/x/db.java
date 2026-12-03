package x;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class db {
    public final o90 a;
    public final cb b = new cb(0);
    public final ArrayList c = new ArrayList();

    public db(o90 o90Var) {
        this.a = o90Var;
    }

    public final void a(View view, int i, boolean z) {
        o90 o90Var = this.a;
        int childCount = i < 0 ? o90Var.a.getChildCount() : f(i);
        this.b.f(childCount, z);
        if (z) {
            i(view);
        }
        o90Var.a.addView(view, childCount);
        RecyclerView.I(view);
    }

    public final void b(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        o90 o90Var = this.a;
        int childCount = i < 0 ? o90Var.a.getChildCount() : f(i);
        this.b.f(childCount, z);
        if (z) {
            i(view);
        }
        o90Var.getClass();
        ma0 ma0VarI = RecyclerView.I(view);
        RecyclerView recyclerView = o90Var.a;
        if (ma0VarI != null) {
            if (!ma0VarI.l() && !ma0VarI.q()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + ma0VarI + recyclerView.y());
            }
            ma0VarI.j &= -257;
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public final void c(int i) {
        ma0 ma0VarI;
        int iF = f(i);
        this.b.i(iF);
        RecyclerView recyclerView = this.a.a;
        View childAt = recyclerView.getChildAt(iF);
        if (childAt != null && (ma0VarI = RecyclerView.I(childAt)) != null) {
            if (ma0VarI.l() && !ma0VarI.q()) {
                throw new IllegalArgumentException("called detach on an already detached child " + ma0VarI + recyclerView.y());
            }
            ma0VarI.b(256);
        }
        recyclerView.detachViewFromParent(iF);
    }

    public final View d(int i) {
        return this.a.a.getChildAt(f(i));
    }

    public final int e() {
        return this.a.a.getChildCount() - this.c.size();
    }

    public final int f(int i) {
        if (i < 0) {
            return -1;
        }
        int childCount = this.a.a.getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            cb cbVar = this.b;
            int iC = i - (i2 - cbVar.c(i2));
            if (iC == 0) {
                while (cbVar.e(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += iC;
        }
        return -1;
    }

    public final View g(int i) {
        return this.a.a.getChildAt(i);
    }

    public final int h() {
        return this.a.a.getChildCount();
    }

    public final void i(View view) {
        this.c.add(view);
        o90 o90Var = this.a;
        o90Var.getClass();
        ma0 ma0VarI = RecyclerView.I(view);
        if (ma0VarI != null) {
            int i = ma0VarI.q;
            View view2 = ma0VarI.a;
            if (i != -1) {
                ma0VarI.p = i;
            } else {
                WeakHashMap weakHashMap = lp0.a;
                ma0VarI.p = view2.getImportantForAccessibility();
            }
            RecyclerView recyclerView = o90Var.a;
            if (recyclerView.L()) {
                ma0VarI.q = 4;
                recyclerView.u0.add(ma0VarI);
            } else {
                WeakHashMap weakHashMap2 = lp0.a;
                view2.setImportantForAccessibility(4);
            }
        }
    }

    public final boolean j(View view) {
        return this.c.contains(view);
    }

    public final void k(View view) {
        if (this.c.remove(view)) {
            o90 o90Var = this.a;
            o90Var.getClass();
            ma0 ma0VarI = RecyclerView.I(view);
            if (ma0VarI != null) {
                int i = ma0VarI.p;
                RecyclerView recyclerView = o90Var.a;
                if (recyclerView.L()) {
                    ma0VarI.q = i;
                    recyclerView.u0.add(ma0VarI);
                } else {
                    WeakHashMap weakHashMap = lp0.a;
                    ma0VarI.a.setImportantForAccessibility(i);
                }
                ma0VarI.p = 0;
            }
        }
    }

    public final String toString() {
        return this.b.toString() + ", hidden list:" + this.c.size();
    }
}
