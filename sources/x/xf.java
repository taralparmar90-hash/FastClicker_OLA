package x;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class xf extends u90 {
    public static TimeInterpolator s;
    public boolean g;
    public ArrayList h;
    public ArrayList i;
    public ArrayList j;
    public ArrayList k;
    public ArrayList l;
    public ArrayList m;
    public ArrayList n;
    public ArrayList o;
    public ArrayList p;
    public ArrayList q;
    public ArrayList r;

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((ma0) arrayList.get(size)).a.animate().cancel();
        }
    }

    @Override // x.u90
    public final boolean a(ma0 ma0Var, ma0 ma0Var2, t90 t90Var, t90 t90Var2) {
        int i;
        int i2;
        int i3 = t90Var.a;
        int i4 = t90Var.b;
        if (ma0Var2.q()) {
            int i5 = t90Var.a;
            i2 = t90Var.b;
            i = i5;
        } else {
            i = t90Var2.a;
            i2 = t90Var2.b;
        }
        if (ma0Var == ma0Var2) {
            return g(ma0Var, i3, i4, i, i2);
        }
        View view = ma0Var.a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        l(ma0Var);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        l(ma0Var2);
        float f = -((int) ((i - i3) - translationX));
        View view2 = ma0Var2.a;
        view2.setTranslationX(f);
        view2.setTranslationY(-((int) ((i2 - i4) - translationY)));
        view2.setAlpha(0.0f);
        ArrayList arrayList = this.k;
        vf vfVar = new vf();
        vfVar.a = ma0Var;
        vfVar.b = ma0Var2;
        vfVar.c = i3;
        vfVar.d = i4;
        vfVar.e = i;
        vfVar.f = i2;
        arrayList.add(vfVar);
        return true;
    }

    @Override // x.u90
    public final void d(ma0 ma0Var) {
        View view = ma0Var.a;
        view.animate().cancel();
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((wf) arrayList.get(size)).a == ma0Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(ma0Var);
                arrayList.remove(size);
            }
        }
        j(ma0Var, this.k);
        if (this.h.remove(ma0Var)) {
            view.setAlpha(1.0f);
            c(ma0Var);
        }
        if (this.i.remove(ma0Var)) {
            view.setAlpha(1.0f);
            c(ma0Var);
        }
        ArrayList arrayList2 = this.n;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            j(ma0Var, arrayList3);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.m;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            for (int size4 = arrayList5.size() - 1; size4 >= 0; size4--) {
                if (((wf) arrayList5.get(size4)).a == ma0Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(ma0Var);
                    arrayList5.remove(size4);
                    if (!arrayList5.isEmpty()) {
                        break;
                    }
                    arrayList4.remove(size3);
                    break;
                }
            }
        }
        ArrayList arrayList6 = this.l;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(ma0Var)) {
                view.setAlpha(1.0f);
                c(ma0Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.q.remove(ma0Var);
        this.o.remove(ma0Var);
        this.r.remove(ma0Var);
        this.p.remove(ma0Var);
        i();
    }

    @Override // x.u90
    public final void e() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            wf wfVar = (wf) arrayList.get(size);
            View view = wfVar.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(wfVar.a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.h;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            c((ma0) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.i;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            ma0 ma0Var = (ma0) arrayList3.get(size3);
            ma0Var.a.setAlpha(1.0f);
            c(ma0Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.k;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            vf vfVar = (vf) arrayList4.get(size4);
            ma0 ma0Var2 = vfVar.a;
            if (ma0Var2 != null) {
                k(vfVar, ma0Var2);
            }
            ma0 ma0Var3 = vfVar.b;
            if (ma0Var3 != null) {
                k(vfVar, ma0Var3);
            }
        }
        arrayList4.clear();
        if (f()) {
            ArrayList arrayList5 = this.m;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    wf wfVar2 = (wf) arrayList6.get(size6);
                    View view2 = wfVar2.a.a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(wfVar2.a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList arrayList7 = this.l;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    ma0 ma0Var4 = (ma0) arrayList8.get(size8);
                    ma0Var4.a.setAlpha(1.0f);
                    c(ma0Var4);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList arrayList9 = this.n;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    vf vfVar2 = (vf) arrayList10.get(size10);
                    ma0 ma0Var5 = vfVar2.a;
                    if (ma0Var5 != null) {
                        k(vfVar2, ma0Var5);
                    }
                    ma0 ma0Var6 = vfVar2.b;
                    if (ma0Var6 != null) {
                        k(vfVar2, ma0Var6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            h(this.q);
            h(this.p);
            h(this.o);
            h(this.r);
            ArrayList arrayList11 = this.b;
            if (arrayList11.size() > 0) {
                th0.n(arrayList11.get(0));
                throw null;
            }
            arrayList11.clear();
        }
    }

    @Override // x.u90
    public final boolean f() {
        return (this.i.isEmpty() && this.k.isEmpty() && this.j.isEmpty() && this.h.isEmpty() && this.p.isEmpty() && this.q.isEmpty() && this.o.isEmpty() && this.r.isEmpty() && this.m.isEmpty() && this.l.isEmpty() && this.n.isEmpty()) ? false : true;
    }

    public final boolean g(ma0 ma0Var, int i, int i2, int i3, int i4) {
        View view = ma0Var.a;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) ma0Var.a.getTranslationY());
        l(ma0Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            c(ma0Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        ArrayList arrayList = this.j;
        wf wfVar = new wf();
        wfVar.a = ma0Var;
        wfVar.b = translationX;
        wfVar.c = translationY;
        wfVar.d = i3;
        wfVar.e = i4;
        arrayList.add(wfVar);
        return true;
    }

    public final void i() {
        if (f()) {
            return;
        }
        ArrayList arrayList = this.b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            th0.n(arrayList.get(0));
            throw null;
        }
    }

    public final void j(ma0 ma0Var, ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            vf vfVar = (vf) arrayList.get(size);
            if (k(vfVar, ma0Var) && vfVar.a == null && vfVar.b == null) {
                arrayList.remove(vfVar);
            }
        }
    }

    public final boolean k(vf vfVar, ma0 ma0Var) {
        if (vfVar.b == ma0Var) {
            vfVar.b = null;
        } else {
            if (vfVar.a != ma0Var) {
                return false;
            }
            vfVar.a = null;
        }
        ma0Var.a.setAlpha(1.0f);
        View view = ma0Var.a;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        c(ma0Var);
        return true;
    }

    public final void l(ma0 ma0Var) {
        if (s == null) {
            s = new ValueAnimator().getInterpolator();
        }
        ma0Var.a.animate().setInterpolator(s);
        d(ma0Var);
    }
}
