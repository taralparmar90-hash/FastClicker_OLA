package x;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class fo extends ao {
    @Override // x.ao
    public final void a(View view, Object obj) {
        ((tl0) obj).b(view);
    }

    @Override // x.ao
    public final void b(Object obj, ArrayList arrayList) {
        tl0 tl0Var = (tl0) obj;
        if (tl0Var == null) {
            return;
        }
        int i = 0;
        if (tl0Var instanceof zl0) {
            zl0 zl0Var = (zl0) tl0Var;
            int size = zl0Var.G.size();
            while (i < size) {
                b((i < 0 || i >= zl0Var.G.size()) ? null : (tl0) zl0Var.G.get(i), arrayList);
                i++;
            }
            return;
        }
        if (ao.h(tl0Var.j) && ao.h(null) && ao.h(null) && ao.h(tl0Var.k)) {
            int size2 = arrayList.size();
            while (i < size2) {
                tl0Var.b((View) arrayList.get(i));
                i++;
            }
        }
    }

    @Override // x.ao
    public final void c(ViewGroup viewGroup, Object obj) {
        xl0.a(viewGroup, (tl0) obj);
    }

    @Override // x.ao
    public final boolean e(Object obj) {
        return obj instanceof tl0;
    }

    @Override // x.ao
    public final Object f(Object obj) {
        if (obj != null) {
            return ((tl0) obj).clone();
        }
        return null;
    }

    @Override // x.ao
    public final Object i(Object obj, Object obj2, Object obj3) {
        tl0 tl0Var = (tl0) obj;
        tl0 tl0Var2 = (tl0) obj2;
        tl0 tl0Var3 = (tl0) obj3;
        if (tl0Var != null && tl0Var2 != null) {
            zl0 zl0Var = new zl0();
            zl0Var.L(tl0Var);
            zl0Var.L(tl0Var2);
            zl0Var.O(1);
            tl0Var = zl0Var;
        } else if (tl0Var == null) {
            tl0Var = tl0Var2 != null ? tl0Var2 : null;
        }
        if (tl0Var3 == null) {
            return tl0Var;
        }
        zl0 zl0Var2 = new zl0();
        if (tl0Var != null) {
            zl0Var2.L(tl0Var);
        }
        zl0Var2.L(tl0Var3);
        return zl0Var2;
    }

    @Override // x.ao
    public final Object j(Object obj, Object obj2) {
        zl0 zl0Var = new zl0();
        if (obj != null) {
            zl0Var.L((tl0) obj);
        }
        zl0Var.L((tl0) obj2);
        return zl0Var;
    }

    @Override // x.ao
    public final void k(Object obj, View view, ArrayList arrayList) {
        ((tl0) obj).a(new co(view, arrayList));
    }

    @Override // x.ao
    public final void l(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        ((tl0) obj).a(new Cdo(this, obj2, arrayList, obj3, arrayList2));
    }

    @Override // x.ao
    public final void m(View view, Object obj) {
        if (view != null) {
            ao.g(new Rect(), view);
            ((tl0) obj).E(new q());
        }
    }

    @Override // x.ao
    public final void n(Object obj, Rect rect) {
        ((tl0) obj).E(new q());
    }

    @Override // x.ao
    public final void o(Object obj, ea eaVar, z9 z9Var) {
        tl0 tl0Var = (tl0) obj;
        eaVar.a(new bo(tl0Var, z9Var));
        tl0Var.a(new eo(z9Var));
    }

    @Override // x.ao
    public final void p(Object obj, View view, ArrayList arrayList) {
        zl0 zl0Var = (zl0) obj;
        ArrayList arrayList2 = zl0Var.k;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ao.d(arrayList2, (View) arrayList.get(i));
        }
        arrayList2.add(view);
        arrayList.add(view);
        b(zl0Var, arrayList);
    }

    @Override // x.ao
    public final void q(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        zl0 zl0Var = (zl0) obj;
        if (zl0Var != null) {
            ArrayList arrayList3 = zl0Var.k;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            s(zl0Var, arrayList, arrayList2);
        }
    }

    @Override // x.ao
    public final Object r(Object obj) {
        if (obj == null) {
            return null;
        }
        zl0 zl0Var = new zl0();
        zl0Var.L((tl0) obj);
        return zl0Var;
    }

    public final void s(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        tl0 tl0Var = (tl0) obj;
        int i = 0;
        if (tl0Var instanceof zl0) {
            zl0 zl0Var = (zl0) tl0Var;
            int size = zl0Var.G.size();
            while (i < size) {
                s((i < 0 || i >= zl0Var.G.size()) ? null : (tl0) zl0Var.G.get(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (ao.h(tl0Var.j) && ao.h(null) && ao.h(null)) {
            ArrayList arrayList3 = tl0Var.k;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                int size2 = arrayList2 == null ? 0 : arrayList2.size();
                while (i < size2) {
                    tl0Var.b((View) arrayList2.get(i));
                    i++;
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    tl0Var.A((View) arrayList.get(size3));
                }
            }
        }
    }
}
