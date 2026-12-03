package x;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class wl0 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    public tl0 f;
    public ViewGroup g;

    /* JADX WARN: Code duplicated, block: B:100:0x020a  */
    /* JADX WARN: Code duplicated, block: B:102:0x0218  */
    /* JADX WARN: Code duplicated, block: B:103:0x0224  */
    /* JADX WARN: Code duplicated, block: B:107:0x0236  */
    /* JADX WARN: Code duplicated, block: B:134:0x01e3 A[EDGE_INSN: B:134:0x01e3->B:90:0x01e3 BREAK  A[LOOP:1: B:19:0x0087->B:89:0x01da], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x004e  */
    /* JADX WARN: Code duplicated, block: B:166:0x0202 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0058 A[LOOP:0: B:15:0x0052->B:17:0x0058, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x008c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0090  */
    /* JADX WARN: Code duplicated, block: B:25:0x0093  */
    /* JADX WARN: Code duplicated, block: B:27:0x0096  */
    /* JADX WARN: Code duplicated, block: B:30:0x009c  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:49:0x010e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0151  */
    /* JADX WARN: Code duplicated, block: B:64:0x015f  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f7  */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ArrayList arrayList;
        tl0 tl0Var;
        int i;
        aj0 aj0Var;
        aj0 aj0Var2;
        e7 e7Var;
        e7 e7Var2;
        int i2;
        int[] iArr;
        e7 e7Var3;
        int i3;
        int i4;
        e7 e7VarQ;
        int i5;
        Animator animator;
        ql0 ql0Var;
        View view;
        cm0 cm0Var;
        cm0 cm0Var2;
        int i6;
        e7 e7Var4;
        int i7;
        View view2;
        cm0 cm0Var3;
        e7 e7Var5;
        int i8;
        int i9;
        View view3;
        View view4;
        SparseArray sparseArray;
        int size;
        int i10;
        View view5;
        View view6;
        wu wuVar;
        int iF;
        int i11;
        View view7;
        e7 e7Var6;
        Iterator it;
        ViewGroup viewGroup = this.g;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        ArrayList arrayList2 = xl0.c;
        ViewGroup viewGroup2 = this.g;
        int i12 = 1;
        if (!arrayList2.remove(viewGroup2)) {
            return true;
        }
        e7 e7VarB = xl0.b();
        ArrayList arrayList3 = (ArrayList) e7VarB.get(viewGroup2);
        if (arrayList3 != null) {
            arrayList = arrayList3.size() > 0 ? new ArrayList(arrayList3) : null;
            tl0Var = this.f;
            arrayList3.add(tl0Var);
            i = 0;
            tl0Var.a(new vl0(this, 0, e7VarB));
            tl0Var.i(viewGroup2, false);
            if (arrayList != null) {
                it = arrayList.iterator();
                while (it.hasNext()) {
                    ((tl0) it.next()).B(viewGroup2);
                }
            }
            tl0Var.p = new ArrayList();
            tl0Var.q = new ArrayList();
            aj0Var = tl0Var.l;
            aj0Var2 = tl0Var.m;
            e7Var = new e7((e7) aj0Var.a);
            e7Var2 = new e7((e7) aj0Var2.a);
            i2 = 0;
            while (true) {
                iArr = tl0Var.o;
                if (i2 < iArr.length) {
                    break;
                }
                i6 = iArr[i2];
                if (i6 != i12) {
                    e7Var4 = e7Var2;
                    for (i7 = e7Var.h - 1; i7 >= 0; i7--) {
                        view2 = (View) e7Var.f(i7);
                        if (view2 == null && tl0Var.v(view2) && (cm0Var3 = (cm0) e7Var4.remove(view2)) != null && tl0Var.v(cm0Var3.b)) {
                            tl0Var.p.add((cm0) e7Var.g(i7));
                            tl0Var.q.add(cm0Var3);
                        }
                    }
                } else if (i6 != 2) {
                    e7Var4 = e7Var2;
                    e7Var5 = (e7) aj0Var.d;
                    e7 e7Var7 = (e7) aj0Var2.d;
                    i8 = e7Var5.h;
                    for (i9 = 0; i9 < i8; i9++) {
                        view3 = (View) e7Var5.i(i9);
                        if (view3 == null && tl0Var.v(view3) && (view4 = (View) e7Var7.get(e7Var5.f(i9))) != null && tl0Var.v(view4)) {
                            cm0 cm0Var4 = (cm0) e7Var.get(view3);
                            cm0 cm0Var5 = (cm0) e7Var4.get(view4);
                            if (cm0Var4 != null && cm0Var5 != null) {
                                tl0Var.p.add(cm0Var4);
                                tl0Var.q.add(cm0Var5);
                                e7Var.remove(view3);
                                e7Var4.remove(view4);
                            }
                        }
                    }
                } else if (i6 != 3) {
                    if (i6 == 4) {
                        wuVar = (wu) aj0Var.c;
                        wu wuVar2 = (wu) aj0Var2.c;
                        iF = wuVar.f();
                        i11 = i;
                        while (i11 < iF) {
                            view7 = (View) wuVar.g(i11);
                            if (view7 == null && tl0Var.v(view7)) {
                                e7 e7Var8 = e7Var2;
                                View view8 = (View) wuVar2.c(wuVar.d(i11));
                                if (view8 == null || !tl0Var.v(view8)) {
                                    e7Var6 = e7Var8;
                                } else {
                                    cm0 cm0Var6 = (cm0) e7Var.get(view7);
                                    e7Var6 = e7Var8;
                                    cm0 cm0Var7 = (cm0) e7Var6.get(view8);
                                    if (cm0Var6 != null && cm0Var7 != null) {
                                        tl0Var.p.add(cm0Var6);
                                        tl0Var.q.add(cm0Var7);
                                        e7Var.remove(view7);
                                        e7Var6.remove(view8);
                                    }
                                }
                            } else {
                                e7Var6 = e7Var2;
                            }
                            i11++;
                            e7Var2 = e7Var6;
                        }
                    }
                    e7Var4 = e7Var2;
                } else {
                    e7Var4 = e7Var2;
                    sparseArray = (SparseArray) aj0Var.b;
                    SparseArray sparseArray2 = (SparseArray) aj0Var2.b;
                    size = sparseArray.size();
                    for (i10 = 0; i10 < size; i10++) {
                        view5 = (View) sparseArray.valueAt(i10);
                        if (view5 == null && tl0Var.v(view5) && (view6 = (View) sparseArray2.get(sparseArray.keyAt(i10))) != null && tl0Var.v(view6)) {
                            cm0 cm0Var8 = (cm0) e7Var.get(view5);
                            cm0 cm0Var9 = (cm0) e7Var4.get(view6);
                            if (cm0Var8 != null && cm0Var9 != null) {
                                tl0Var.p.add(cm0Var8);
                                tl0Var.q.add(cm0Var9);
                                e7Var.remove(view5);
                                e7Var4.remove(view6);
                            }
                        }
                    }
                }
                i2++;
                e7Var2 = e7Var4;
                i = 0;
                i12 = 1;
            }
            e7Var3 = e7Var2;
            for (i3 = 0; i3 < e7Var.h; i3++) {
                cm0Var2 = (cm0) e7Var.i(i3);
                if (tl0Var.v(cm0Var2.b)) {
                    tl0Var.p.add(cm0Var2);
                    tl0Var.q.add(null);
                }
            }
            for (i4 = 0; i4 < e7Var3.h; i4++) {
                cm0Var = (cm0) e7Var3.i(i4);
                if (tl0Var.v(cm0Var.b)) {
                    tl0Var.q.add(cm0Var);
                    tl0Var.p.add(null);
                }
            }
            e7VarQ = tl0.q();
            int i13 = e7VarQ.h;
            WindowId windowId = viewGroup2.getWindowId();
            for (i5 = i13 - 1; i5 >= 0; i5--) {
                animator = (Animator) e7VarQ.f(i5);
                if (animator == null && (ql0Var = (ql0) e7VarQ.get(animator)) != null && (view = ql0Var.a) != null && windowId.equals(ql0Var.d)) {
                    cm0 cm0VarS = tl0Var.s(view, true);
                    cm0 cm0VarO = tl0Var.o(view, true);
                    if (cm0VarS == null && cm0VarO == null) {
                        cm0VarO = (cm0) ((e7) tl0Var.m.a).get(view);
                    }
                    if (cm0VarS != null || cm0VarO != null) {
                        cm0 cm0Var10 = ql0Var.c;
                        tl0 tl0Var2 = ql0Var.e;
                        if (tl0Var2.u(cm0Var10, cm0VarO)) {
                            tl0Var2.p().getClass();
                            if (animator.isRunning() || animator.isStarted()) {
                                animator.cancel();
                            } else {
                                e7VarQ.remove(animator);
                            }
                        }
                    }
                }
            }
            tl0Var.m(viewGroup2, tl0Var.l, tl0Var.m, tl0Var.p, tl0Var.q);
            tl0Var.C();
            return true;
        }
        arrayList3 = new ArrayList();
        e7VarB.put(viewGroup2, arrayList3);
        tl0Var = this.f;
        arrayList3.add(tl0Var);
        i = 0;
        tl0Var.a(new vl0(this, 0, e7VarB));
        tl0Var.i(viewGroup2, false);
        if (arrayList != null) {
            it = arrayList.iterator();
            while (it.hasNext()) {
                ((tl0) it.next()).B(viewGroup2);
            }
        }
        tl0Var.p = new ArrayList();
        tl0Var.q = new ArrayList();
        aj0Var = tl0Var.l;
        aj0Var2 = tl0Var.m;
        e7Var = new e7((e7) aj0Var.a);
        e7Var2 = new e7((e7) aj0Var2.a);
        i2 = 0;
        while (true) {
            iArr = tl0Var.o;
            if (i2 < iArr.length) {
                break;
                break;
            }
            i6 = iArr[i2];
            if (i6 != i12) {
                e7Var4 = e7Var2;
                while (i7 >= 0) {
                    view2 = (View) e7Var.f(i7);
                    if (view2 == null) {
                    }
                }
            } else if (i6 != 2) {
                e7Var4 = e7Var2;
                e7Var5 = (e7) aj0Var.d;
                e7 e7Var9 = (e7) aj0Var2.d;
                i8 = e7Var5.h;
                while (i9 < i8) {
                    view3 = (View) e7Var5.i(i9);
                    if (view3 == null) {
                    }
                }
            } else if (i6 != 3) {
                if (i6 == 4) {
                    wuVar = (wu) aj0Var.c;
                    wu wuVar3 = (wu) aj0Var2.c;
                    iF = wuVar.f();
                    i11 = i;
                    while (i11 < iF) {
                        view7 = (View) wuVar.g(i11);
                        if (view7 == null) {
                            e7Var6 = e7Var2;
                        } else {
                            e7Var6 = e7Var2;
                        }
                        i11++;
                        e7Var2 = e7Var6;
                    }
                }
                e7Var4 = e7Var2;
            } else {
                e7Var4 = e7Var2;
                sparseArray = (SparseArray) aj0Var.b;
                SparseArray sparseArray3 = (SparseArray) aj0Var2.b;
                size = sparseArray.size();
                while (i10 < size) {
                    view5 = (View) sparseArray.valueAt(i10);
                    if (view5 == null) {
                    }
                }
            }
            i2++;
            e7Var2 = e7Var4;
            i = 0;
            i12 = 1;
        }
        e7Var3 = e7Var2;
        while (i3 < e7Var.h) {
            cm0Var2 = (cm0) e7Var.i(i3);
            if (tl0Var.v(cm0Var2.b)) {
                tl0Var.p.add(cm0Var2);
                tl0Var.q.add(null);
            }
        }
        while (i4 < e7Var3.h) {
            cm0Var = (cm0) e7Var3.i(i4);
            if (tl0Var.v(cm0Var.b)) {
                tl0Var.q.add(cm0Var);
                tl0Var.p.add(null);
            }
        }
        e7VarQ = tl0.q();
        int i14 = e7VarQ.h;
        WindowId windowId2 = viewGroup2.getWindowId();
        while (i5 >= 0) {
            animator = (Animator) e7VarQ.f(i5);
            if (animator == null) {
            }
        }
        tl0Var.m(viewGroup2, tl0Var.l, tl0Var.m, tl0Var.p, tl0Var.q);
        tl0Var.C();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewGroup viewGroup = this.g;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        ArrayList arrayList = xl0.c;
        ViewGroup viewGroup2 = this.g;
        arrayList.remove(viewGroup2);
        ArrayList arrayList2 = (ArrayList) xl0.b().get(viewGroup2);
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((tl0) it.next()).B(viewGroup2);
            }
        }
        this.f.j(true);
    }
}
