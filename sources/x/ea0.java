package x;

import android.os.Trace;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ea0 {
    public final ArrayList a;
    public ArrayList b;
    public final ArrayList c;
    public final List d;
    public int e;
    public int f;
    public da0 g;
    public final /* synthetic */ RecyclerView h;

    public ea0(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.b = null;
        this.c = new ArrayList();
        this.d = Collections.unmodifiableList(arrayList);
        this.e = 2;
        this.f = 2;
    }

    public final void a(ma0 ma0Var, boolean z) {
        RecyclerView.j(ma0Var);
        RecyclerView recyclerView = this.h;
        oa0 oa0Var = recyclerView.o0;
        if (oa0Var != null) {
            na0 na0Var = oa0Var.e;
            boolean z2 = na0Var instanceof na0;
            View view = ma0Var.a;
            lp0.l(view, z2 ? (v) na0Var.e.remove(view) : null);
        }
        if (z && recyclerView.h0 != null) {
            recyclerView.k.m(ma0Var);
        }
        ma0Var.r = null;
        da0 da0VarC = c();
        da0VarC.getClass();
        int i = ma0Var.f;
        ArrayList arrayList = da0VarC.a(i).a;
        if (((ca0) da0VarC.a.get(i)).b <= arrayList.size()) {
            return;
        }
        ma0Var.o();
        arrayList.add(ma0Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = this.h;
        if (i >= 0 && i < recyclerView.h0.b()) {
            return !recyclerView.h0.g ? i : recyclerView.i.f(i, 0);
        }
        throw new IndexOutOfBoundsException("invalid position " + i + ". State item count is " + recyclerView.h0.b() + recyclerView.y());
    }

    public final da0 c() {
        if (this.g == null) {
            da0 da0Var = new da0();
            da0Var.a = new SparseArray();
            da0Var.b = 0;
            this.g = da0Var;
        }
        return this.g;
    }

    public final View d(int i) {
        return j(i, Long.MAX_VALUE).a;
    }

    public final void e() {
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            f(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.x0;
        hp hpVar = this.h.g0;
        int[] iArr2 = (int[]) hpVar.d;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        hpVar.c = 0;
    }

    public final void f(int i) {
        ArrayList arrayList = this.c;
        a((ma0) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void g(View view) {
        ma0 ma0VarI = RecyclerView.I(view);
        boolean zL = ma0VarI.l();
        RecyclerView recyclerView = this.h;
        if (zL) {
            recyclerView.removeDetachedView(view, false);
        }
        if (ma0VarI.k()) {
            ma0VarI.n.k(ma0VarI);
        } else if (ma0VarI.r()) {
            ma0VarI.j &= -33;
        }
        h(ma0VarI);
        if (recyclerView.M == null || ma0VarI.i()) {
            return;
        }
        recyclerView.M.d(ma0VarI);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    public final void h(ma0 ma0Var) {
        boolean z;
        boolean z2;
        boolean zK = ma0Var.k();
        boolean z3 = false;
        boolean z4 = true;
        RecyclerView recyclerView = this.h;
        View view = ma0Var.a;
        if (zK || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(ma0Var.k());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.y());
            throw new IllegalArgumentException(sb.toString());
        }
        if (ma0Var.l()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + ma0Var + recyclerView.y());
        }
        if (ma0Var.q()) {
            throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + recyclerView.y());
        }
        if ((ma0Var.j & 16) == 0) {
            WeakHashMap weakHashMap = lp0.a;
            if (view.hasTransientState()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        p90 p90Var = recyclerView.p;
        if (ma0Var.i()) {
            if (this.f <= 0 || ma0Var.e(526)) {
                z2 = false;
            } else {
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                if (size >= this.f && size > 0) {
                    f(0);
                    size--;
                }
                int[] iArr = RecyclerView.x0;
                if (size > 0 && !recyclerView.g0.e(ma0Var.c)) {
                    int i = size - 1;
                    while (i >= 0) {
                        if (!recyclerView.g0.e(((ma0) arrayList.get(i)).c)) {
                            break;
                        } else {
                            i--;
                        }
                    }
                    size = i + 1;
                }
                arrayList.add(size, ma0Var);
                z2 = true;
            }
            if (z2) {
                z4 = false;
            } else {
                a(ma0Var, true);
            }
            z3 = z2;
        } else {
            z4 = false;
        }
        recyclerView.k.m(ma0Var);
        if (z3 || z4 || !z) {
            return;
        }
        ma0Var.r = null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0045  */
    public final void i(View view) {
        ArrayList arrayList;
        u90 u90Var;
        ma0 ma0VarI = RecyclerView.I(view);
        boolean zE = ma0VarI.e(12);
        RecyclerView recyclerView = this.h;
        if (!zE && ma0VarI.m() && (u90Var = recyclerView.M) != null) {
            xf xfVar = (xf) u90Var;
            if (ma0VarI.d().isEmpty() && xfVar.g && !ma0VarI.h()) {
                if (this.b == null) {
                    this.b = new ArrayList();
                }
                ma0VarI.n = this;
                ma0VarI.o = true;
                arrayList = this.b;
            } else {
                if (!ma0VarI.h()) {
                }
                ma0VarI.n = this;
                ma0VarI.o = false;
                arrayList = this.a;
            }
        } else {
            if (!ma0VarI.h() && !ma0VarI.j() && !recyclerView.p.b) {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + recyclerView.y());
            }
            ma0VarI.n = this;
            ma0VarI.o = false;
            arrayList = this.a;
        }
        arrayList.add(ma0VarI);
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:120:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:121:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:123:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:125:0x020a  */
    /* JADX WARN: Code duplicated, block: B:177:0x030a A[EDGE_INSN: B:177:0x030a->B:178:0x030b BREAK  A[LOOP:6: B:172:0x02f1->B:176:0x0307]] */
    /* JADX WARN: Code duplicated, block: B:209:0x038e A[PHI: r4 r10
  0x038e: PHI (r4v5 boolean) = (r4v4 boolean), (r4v8 boolean) binds: [B:129:0x022e, B:181:0x0313] A[DONT_GENERATE, DONT_INLINE]
  0x038e: PHI (r10v3 x.ma0) = (r10v2 x.ma0), (r10v6 x.ma0) binds: [B:129:0x022e, B:181:0x0313] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:282:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:284:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:286:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:287:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:290:0x0506 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:35:0x007e A[EDGE_INSN: B:35:0x007e->B:36:0x007f BREAK  A[LOOP:0: B:14:0x0026->B:20:0x0040]] */
    /* JADX WARN: Code duplicated, block: B:74:0x011f  */
    public final ma0 j(int i, long j) {
        boolean z;
        ma0 ma0VarD;
        v vVar;
        boolean z2;
        ViewGroup.LayoutParams layoutParams;
        y90 y90Var;
        ViewGroup.LayoutParams layoutParamsGenerateLayoutParams;
        ma0 ma0Var;
        View view;
        int iC;
        p90 p90Var;
        int size;
        int iF;
        RecyclerView recyclerView = this.h;
        if (i < 0 || i >= recyclerView.h0.b()) {
            throw new IndexOutOfBoundsException("Invalid item position " + i + "(" + i + "). Item count:" + recyclerView.h0.b() + recyclerView.y());
        }
        ja0 ja0Var = recyclerView.h0;
        boolean z3 = false;
        if (ja0Var.g) {
            ArrayList arrayList = this.b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        if (recyclerView.p.b && (iF = recyclerView.i.f(i, 0)) > 0 && iF < recyclerView.p.a()) {
                            long jB = recyclerView.p.b(iF);
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size) {
                                    ma0VarD = null;
                                    break;
                                }
                                ma0 ma0Var2 = (ma0) this.b.get(i3);
                                if (!ma0Var2.r() && ma0Var2.e == jB) {
                                    ma0Var2.b(32);
                                    ma0VarD = ma0Var2;
                                    break;
                                }
                                i3++;
                            }
                        } else {
                            ma0VarD = null;
                            break;
                        }
                    } else {
                        ma0VarD = (ma0) this.b.get(i2);
                        if (!ma0VarD.r() && ma0VarD.c() == i) {
                            ma0VarD.b(32);
                            break;
                        }
                        i2++;
                    }
                }
            } else {
                ma0VarD = null;
                break;
            }
            z = ma0VarD != null;
        } else {
            z = false;
            ma0VarD = null;
        }
        ArrayList arrayList2 = this.c;
        ArrayList arrayList3 = this.a;
        if (ma0VarD == null) {
            int size2 = arrayList3.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size2) {
                    db dbVar = recyclerView.j;
                    ArrayList arrayList4 = dbVar.c;
                    int size3 = arrayList4.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 >= size3) {
                            view = null;
                            break;
                        }
                        view = (View) arrayList4.get(i5);
                        dbVar.a.getClass();
                        ma0 ma0VarI = RecyclerView.I(view);
                        if (ma0VarI.c() == i && !ma0VarI.h() && !ma0VarI.j()) {
                            break;
                        }
                        i5++;
                    }
                    if (view == null) {
                        int size4 = arrayList2.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size4) {
                                ma0VarD = null;
                                break;
                            }
                            ma0VarD = (ma0) arrayList2.get(i6);
                            if (!ma0VarD.h() && ma0VarD.c() == i && !ma0VarD.f()) {
                                arrayList2.remove(i6);
                                break;
                            }
                            i6++;
                        }
                    } else {
                        ma0 ma0VarI2 = RecyclerView.I(view);
                        db dbVar2 = recyclerView.j;
                        int iIndexOfChild = dbVar2.a.a.indexOfChild(view);
                        if (iIndexOfChild < 0) {
                            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
                        }
                        cb cbVar = dbVar2.b;
                        if (!cbVar.e(iIndexOfChild)) {
                            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
                        }
                        cbVar.b(iIndexOfChild);
                        dbVar2.k(view);
                        db dbVar3 = recyclerView.j;
                        int iIndexOfChild2 = dbVar3.a.a.indexOfChild(view);
                        if (iIndexOfChild2 == -1) {
                            iC = -1;
                        } else {
                            cb cbVar2 = dbVar3.b;
                            if (cbVar2.e(iIndexOfChild2)) {
                                iC = -1;
                            } else {
                                iC = iIndexOfChild2 - cbVar2.c(iIndexOfChild2);
                            }
                        }
                        if (iC == -1) {
                            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + ma0VarI2 + recyclerView.y());
                        }
                        recyclerView.j.c(iC);
                        i(view);
                        ma0VarI2.b(8224);
                        ma0VarD = ma0VarI2;
                        break;
                    }
                } else {
                    ma0 ma0Var3 = (ma0) arrayList3.get(i4);
                    if (!ma0Var3.r() && ma0Var3.c() == i && !ma0Var3.h() && (ja0Var.g || !ma0Var3.j())) {
                        ma0Var3.b(32);
                        ma0VarD = ma0Var3;
                        break;
                    }
                    i4++;
                }
            }
            if (ma0VarD != null) {
                if (!ma0VarD.j()) {
                    int i7 = ma0VarD.c;
                    if (i7 < 0 || i7 >= recyclerView.p.a()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + ma0VarD + recyclerView.y());
                    }
                    if (ja0Var.g) {
                        p90Var = recyclerView.p;
                        if (p90Var.b) {
                        }
                        z = true;
                    } else {
                        recyclerView.p.getClass();
                        if (ma0VarD.f == 0) {
                            p90Var = recyclerView.p;
                            if (p90Var.b || ma0VarD.e == p90Var.b(ma0VarD.c)) {
                                z = true;
                            }
                        }
                        ma0VarD.b(4);
                        if (ma0VarD.k()) {
                            recyclerView.removeDetachedView(ma0VarD.a, false);
                            ma0VarD.n.k(ma0VarD);
                        } else if (ma0VarD.r()) {
                            ma0VarD.j &= -33;
                        }
                        h(ma0VarD);
                        ma0VarD = null;
                    }
                } else if (ja0Var.g) {
                    z = true;
                } else {
                    ma0VarD.b(4);
                    if (ma0VarD.k()) {
                        recyclerView.removeDetachedView(ma0VarD.a, false);
                        ma0VarD.n.k(ma0VarD);
                    } else if (ma0VarD.r()) {
                        ma0VarD.j &= -33;
                    }
                    h(ma0VarD);
                    ma0VarD = null;
                }
            }
        }
        if (ma0VarD != null) {
            vVar = null;
        } else {
            int iF2 = recyclerView.i.f(i, 0);
            if (iF2 < 0 || iF2 >= recyclerView.p.a()) {
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + iF2 + ").state:" + ja0Var.b() + recyclerView.y());
            }
            recyclerView.p.getClass();
            p90 p90Var2 = recyclerView.p;
            if (p90Var2.b) {
                long jB2 = p90Var2.b(iF2);
                int size5 = arrayList3.size() - 1;
                while (true) {
                    if (size5 < 0) {
                        int size6 = arrayList2.size() - 1;
                        while (true) {
                            if (size6 >= 0) {
                                ma0VarD = (ma0) arrayList2.get(size6);
                                if (ma0VarD.e != jB2 || ma0VarD.f()) {
                                    size6--;
                                } else {
                                    if (ma0VarD.f == 0) {
                                        arrayList2.remove(size6);
                                        break;
                                    }
                                    f(size6);
                                }
                            }
                            ma0VarD = null;
                            break;
                        }
                    }
                    ma0VarD = (ma0) arrayList3.get(size5);
                    if (ma0VarD.e == jB2 && !ma0VarD.r()) {
                        if (ma0VarD.f == 0) {
                            ma0VarD.b(32);
                            if (!ma0VarD.j() || ja0Var.g) {
                                break;
                                break;
                            }
                            ma0VarD.j = (ma0VarD.j & (-15)) | 2;
                            break;
                        }
                        arrayList3.remove(size5);
                        View view2 = ma0VarD.a;
                        recyclerView.removeDetachedView(view2, false);
                        ma0 ma0VarI3 = RecyclerView.I(view2);
                        ma0VarI3.n = null;
                        ma0VarI3.o = false;
                        ma0VarI3.j &= -33;
                        h(ma0VarI3);
                    }
                    size5--;
                }
                if (ma0VarD != null) {
                    ma0VarD.c = iF2;
                    z = true;
                }
            }
            if (ma0VarD == null) {
                ca0 ca0Var = (ca0) c().a.get(0);
                if (ca0Var == null) {
                    ma0Var = null;
                    break;
                }
                ArrayList arrayList5 = ca0Var.a;
                if (!arrayList5.isEmpty()) {
                    int size7 = arrayList5.size() - 1;
                    while (true) {
                        if (size7 < 0) {
                            ma0Var = null;
                            break;
                        }
                        if (!((ma0) arrayList5.get(size7)).f()) {
                            ma0Var = (ma0) arrayList5.remove(size7);
                            break;
                        }
                        size7--;
                    }
                } else {
                    ma0Var = null;
                    break;
                }
                if (ma0Var != null) {
                    ma0Var.o();
                    int[] iArr = RecyclerView.x0;
                }
                ma0VarD = ma0Var;
            }
            if (ma0VarD == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j2 = this.g.a(0).c;
                    if (j2 != 0 && j2 + nanoTime >= j) {
                        return null;
                    }
                }
                vVar = null;
                p90 p90Var3 = recyclerView.p;
                p90Var3.getClass();
                try {
                    int i8 = ol0.a;
                    Trace.beginSection("RV CreateView");
                    ma0VarD = p90Var3.d(recyclerView);
                    if (ma0VarD.a.getParent() != null) {
                        throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                    }
                    ma0VarD.f = 0;
                    Trace.endSection();
                    int[] iArr2 = RecyclerView.x0;
                    RecyclerView recyclerViewD = RecyclerView.D(ma0VarD.a);
                    if (recyclerViewD != null) {
                        ma0VarD.b = new WeakReference(recyclerViewD);
                    }
                    long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                    ca0 ca0VarA = this.g.a(0);
                    long j3 = ca0VarA.c;
                    if (j3 != 0) {
                        nanoTime2 = (nanoTime2 / 4) + ((j3 / 4) * 3);
                    }
                    ca0VarA.c = nanoTime2;
                } catch (Throwable th) {
                    int i9 = ol0.a;
                    Trace.endSection();
                    throw th;
                }
            } else {
                vVar = null;
            }
        }
        if (z && !ja0Var.g && ma0VarD.e(8192)) {
            ma0VarD.j &= -8193;
            if (ja0Var.j) {
                u90.b(ma0VarD);
                u90 u90Var = recyclerView.M;
                ma0VarD.d();
                u90Var.getClass();
                t90 t90Var = new t90();
                t90Var.a(ma0VarD);
                recyclerView.V(ma0VarD, t90Var);
            }
        }
        boolean z4 = ja0Var.g;
        View view3 = ma0VarD.a;
        if (!z4 || !ma0VarD.g()) {
            if (!ma0VarD.g() || (ma0VarD.j & 2) != 0 || ma0VarD.h()) {
                int iF3 = recyclerView.i.f(i, 0);
                ma0VarD.r = recyclerView;
                int i10 = ma0VarD.f;
                long nanoTime3 = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j4 = this.g.a(i10).d;
                    if (j4 == 0 || j4 + nanoTime3 < j) {
                    }
                }
                p90 p90Var4 = recyclerView.p;
                p90Var4.getClass();
                ma0VarD.c = iF3;
                if (p90Var4.b) {
                    ma0VarD.e = p90Var4.b(iF3);
                }
                ma0VarD.j = (ma0VarD.j & (-520)) | 1;
                int i11 = ol0.a;
                Trace.beginSection("RV OnBindView");
                ma0VarD.d();
                p90Var4.c(ma0VarD, iF3);
                ArrayList arrayList6 = ma0VarD.k;
                if (arrayList6 != null) {
                    arrayList6.clear();
                }
                ma0VarD.j &= -1025;
                ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
                if (layoutParams2 instanceof y90) {
                    ((y90) layoutParams2).c = true;
                }
                Trace.endSection();
                long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
                ca0 ca0VarA2 = this.g.a(ma0VarD.f);
                long j5 = ca0VarA2.d;
                if (j5 != 0) {
                    nanoTime4 = (nanoTime4 / 4) + ((j5 / 4) * 3);
                }
                ca0VarA2.d = nanoTime4;
                AccessibilityManager accessibilityManager = recyclerView.C;
                if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                    WeakHashMap weakHashMap = lp0.a;
                    if (view3.getImportantForAccessibility() == 0) {
                        view3.setImportantForAccessibility(1);
                    }
                    oa0 oa0Var = recyclerView.o0;
                    if (oa0Var != null) {
                        na0 na0Var = oa0Var.e;
                        if (na0Var instanceof na0) {
                            na0Var.getClass();
                            View.AccessibilityDelegate accessibilityDelegateC = lp0.c(view3);
                            if (accessibilityDelegateC != null) {
                                vVar = accessibilityDelegateC instanceof u ? ((u) accessibilityDelegateC).a : new v(accessibilityDelegateC);
                            }
                            if (vVar != null && vVar != na0Var) {
                                na0Var.e.put(view3, vVar);
                            }
                        }
                        lp0.l(view3, na0Var);
                    }
                }
                if (ja0Var.g) {
                    ma0VarD.g = i;
                }
                z2 = true;
            }
            layoutParams = view3.getLayoutParams();
            if (layoutParams == null) {
                if (recyclerView.checkLayoutParams(layoutParams)) {
                    y90Var = (y90) layoutParams;
                } else {
                    layoutParamsGenerateLayoutParams = recyclerView.generateLayoutParams(layoutParams);
                }
                y90Var.a = ma0VarD;
                if (z && z2) {
                    z3 = true;
                }
                y90Var.d = z3;
                return ma0VarD;
            }
            layoutParamsGenerateLayoutParams = recyclerView.generateDefaultLayoutParams();
            y90Var = (y90) layoutParamsGenerateLayoutParams;
            view3.setLayoutParams(y90Var);
            y90Var.a = ma0VarD;
            if (z) {
                z3 = true;
            }
            y90Var.d = z3;
            return ma0VarD;
        }
        ma0VarD.g = i;
        z2 = false;
        layoutParams = view3.getLayoutParams();
        if (layoutParams == null) {
            if (recyclerView.checkLayoutParams(layoutParams)) {
                layoutParamsGenerateLayoutParams = recyclerView.generateLayoutParams(layoutParams);
            } else {
                y90Var = (y90) layoutParams;
            }
            y90Var.a = ma0VarD;
            if (z) {
                z3 = true;
            }
            y90Var.d = z3;
            return ma0VarD;
        }
        layoutParamsGenerateLayoutParams = recyclerView.generateDefaultLayoutParams();
        y90Var = (y90) layoutParamsGenerateLayoutParams;
        view3.setLayoutParams(y90Var);
        y90Var.a = ma0VarD;
        if (z) {
            z3 = true;
        }
        y90Var.d = z3;
        return ma0VarD;
    }

    public final void k(ma0 ma0Var) {
        (ma0Var.o ? this.b : this.a).remove(ma0Var);
        ma0Var.n = null;
        ma0Var.o = false;
        ma0Var.j &= -33;
    }

    public final void l() {
        x90 x90Var = this.h.q;
        this.f = this.e + (x90Var != null ? x90Var.j : 0);
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f; size--) {
            f(size);
        }
    }
}
