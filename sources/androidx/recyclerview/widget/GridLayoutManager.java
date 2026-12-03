package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;
import java.util.WeakHashMap;
import x.b70;
import x.ea0;
import x.f0;
import x.g0;
import x.hp;
import x.ja0;
import x.lp0;
import x.m30;
import x.nt;
import x.ot;
import x.pp;
import x.th0;
import x.vk0;
import x.x90;
import x.y90;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public boolean E;
    public int F;
    public int[] G;
    public View[] H;
    public final SparseIntArray I;
    public final SparseIntArray J;
    public final vk0 K;
    public final Rect L;

    public GridLayoutManager(int i) {
        super(1);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new vk0(1);
        this.L = new Rect();
        l1(i);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void B0(ja0 ja0Var, ot otVar, hp hpVar) {
        int i;
        int i2 = this.F;
        for (int i3 = 0; i3 < this.F && (i = otVar.d) >= 0 && i < ja0Var.b() && i2 > 0; i3++) {
            hpVar.a(otVar.d, Math.max(0, otVar.g));
            this.K.getClass();
            i2--;
            otVar.d += otVar.e;
        }
    }

    @Override // x.x90
    public final int J(ea0 ea0Var, ja0 ja0Var) {
        if (this.p == 0) {
            return this.F;
        }
        if (ja0Var.b() < 1) {
            return 0;
        }
        return h1(ja0Var.b() - 1, ea0Var, ja0Var) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View N0(ea0 ea0Var, ja0 ja0Var, int i, int i2, int i3) {
        G0();
        int iF = this.r.f();
        int iE = this.r.e();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View viewU = u(i);
            int iH = x90.H(viewU);
            if (iH >= 0 && iH < i3 && i1(iH, ea0Var, ja0Var) == 0) {
                if (((y90) viewU.getLayoutParams()).a.j()) {
                    if (view2 == null) {
                        view2 = viewU;
                    }
                } else {
                    if (this.r.d(viewU) < iE && this.r.b(viewU) >= iF) {
                        return viewU;
                    }
                    if (view == null) {
                        view = viewU;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    /* JADX WARN: Code duplicated, block: B:83:0x0111  */
    /* JADX WARN: Code duplicated, block: B:84:0x0124  */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00dd, code lost:
    
        if (r13 == (r2 > r15)) goto L54;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, x.x90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View S(android.view.View r23, int r24, x.ea0 r25, x.ja0 r26) {
        /*
            Method dump skipped, instruction units count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.S(android.view.View, int, x.ea0, x.ja0):android.view.View");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:103:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:106:0x0202  */
    /* JADX WARN: Code duplicated, block: B:108:0x0211  */
    /* JADX WARN: Code duplicated, block: B:110:0x0217  */
    /* JADX WARN: Code duplicated, block: B:111:0x0233  */
    /* JADX WARN: Code duplicated, block: B:112:0x0246  */
    /* JADX WARN: Code duplicated, block: B:117:0x0270  */
    /* JADX WARN: Code duplicated, block: B:133:0x0130 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x015b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x01cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b7 A[LOOP:1: B:49:0x00b5->B:50:0x00b7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:64:0x0100  */
    /* JADX WARN: Code duplicated, block: B:65:0x0104  */
    /* JADX WARN: Code duplicated, block: B:68:0x0116  */
    /* JADX WARN: Code duplicated, block: B:71:0x012f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0135  */
    /* JADX WARN: Code duplicated, block: B:76:0x0148  */
    /* JADX WARN: Code duplicated, block: B:78:0x015a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0161  */
    /* JADX WARN: Code duplicated, block: B:84:0x016d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0198  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:97:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:98:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ec  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v36 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void T0(ea0 ea0Var, ja0 ja0Var, ot otVar, b70 b70Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int iL;
        int iE;
        int iL2;
        int i11;
        int i12;
        View view;
        pp ppVar;
        int i13;
        View view2;
        pp ppVar2;
        int i14;
        int i15;
        int iG1;
        int iW;
        int iW2;
        int i16;
        int iC;
        View view3;
        ?? r8;
        RecyclerView recyclerView;
        Rect rect;
        int iC2;
        float fL;
        int i17;
        View viewB;
        m30 m30Var = this.r;
        int i18 = m30Var.d;
        x90 x90Var = m30Var.a;
        switch (i18) {
            case 0:
                i = x90Var.m;
                break;
            default:
                i = x90Var.l;
                break;
        }
        boolean z = i != 1073741824;
        int i19 = v() > 0 ? this.G[this.F] : 0;
        if (z) {
            m1();
        }
        boolean z2 = otVar.e == 1;
        int iI1 = this.F;
        if (!z2) {
            iI1 = i1(otVar.d, ea0Var, ja0Var) + j1(otVar.d, ea0Var, ja0Var);
        }
        for (int i20 = 0; i20 < this.F && (i17 = otVar.d) >= 0 && i17 < ja0Var.b() && iI1 > 0; i20++) {
            int i21 = otVar.d;
            int iJ1 = j1(i21, ea0Var, ja0Var);
            if (iJ1 > this.F) {
                throw new IllegalArgumentException("Item at position " + i21 + " requires " + iJ1 + " spans but GridLayoutManager has only " + this.F + " spans.");
            }
            iI1 -= iJ1;
            if (iI1 < 0 || (viewB = otVar.b(ea0Var)) == null) {
                if (i20 == 0) {
                    b70Var.b = true;
                    return;
                }
                if (z2) {
                    i4 = 1;
                    i3 = i20;
                    i2 = 0;
                } else {
                    i2 = i20 - 1;
                    i3 = -1;
                    i4 = -1;
                }
                i5 = 0;
                while (i2 != i3) {
                    View view4 = this.H[i2];
                    pp ppVar3 = (pp) view4.getLayoutParams();
                    int iJ2 = j1(x90.H(view4), ea0Var, ja0Var);
                    ppVar3.f = iJ2;
                    ppVar3.e = i5;
                    i5 += iJ2;
                    i2 += i4;
                }
                f = 0.0f;
                i7 = 0;
                for (i6 = 0; i6 < i20; i6++) {
                    view3 = this.H[i6];
                    if (otVar.k == null) {
                        r8 = 0;
                        r8 = 0;
                        if (z2) {
                            b(view3, -1, true);
                        } else {
                            b(view3, 0, true);
                        }
                    } else if (z2) {
                        r8 = 0;
                        b(view3, -1, false);
                    } else {
                        r8 = 0;
                        b(view3, 0, false);
                    }
                    recyclerView = this.b;
                    rect = this.L;
                    if (recyclerView == null) {
                        rect.set(r8, r8, r8, r8);
                    } else {
                        rect.set(recyclerView.J(view3));
                    }
                    k1(view3, i, r8);
                    iC2 = this.r.c(view3);
                    if (iC2 > i7) {
                        i7 = iC2;
                    }
                    fL = (this.r.l(view3) * 1.0f) / ((pp) view3.getLayoutParams()).f;
                    if (fL > f) {
                        f = fL;
                    }
                }
                if (z) {
                    e1(Math.max(Math.round(f * this.F), i19));
                    i7 = 0;
                    for (i16 = 0; i16 < i20; i16++) {
                        View view5 = this.H[i16];
                        k1(view5, 1073741824, true);
                        iC = this.r.c(view5);
                        if (iC > i7) {
                            i7 = iC;
                        }
                    }
                }
                for (i8 = 0; i8 < i20; i8++) {
                    view2 = this.H[i8];
                    if (this.r.c(view2) != i7) {
                        ppVar2 = (pp) view2.getLayoutParams();
                        Rect rect2 = ppVar2.b;
                        i14 = rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) ppVar2).topMargin + ((ViewGroup.MarginLayoutParams) ppVar2).bottomMargin;
                        i15 = rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) ppVar2).leftMargin + ((ViewGroup.MarginLayoutParams) ppVar2).rightMargin;
                        iG1 = g1(ppVar2.e, ppVar2.f);
                        if (this.p == 1) {
                            iW2 = x90.w(false, iG1, 1073741824, i15, ((ViewGroup.MarginLayoutParams) ppVar2).width);
                            iW = View.MeasureSpec.makeMeasureSpec(i7 - i14, 1073741824);
                        } else {
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7 - i15, 1073741824);
                            iW = x90.w(false, iG1, 1073741824, i14, ((ViewGroup.MarginLayoutParams) ppVar2).height);
                            iW2 = iMakeMeasureSpec;
                        }
                        if (w0(view2, iW2, iW, (y90) view2.getLayoutParams())) {
                            view2.measure(iW2, iW);
                        }
                    }
                }
                b70Var.a = i7;
                if (this.p == 1) {
                    i13 = otVar.f;
                    i11 = otVar.b;
                    if (i13 == -1) {
                        iE = 0;
                        iL = 0;
                        i11 -= i7;
                        iL2 = i11;
                    } else {
                        iL2 = i11 + i7;
                        iE = 0;
                        iL = 0;
                    }
                } else {
                    i9 = otVar.f;
                    i10 = otVar.b;
                    if (i9 == -1) {
                        iE = i10 - i7;
                        iL = i10;
                    } else {
                        iL = i10 + i7;
                        iE = i10;
                    }
                    iL2 = 0;
                    i11 = 0;
                }
                for (i12 = 0; i12 < i20; i12++) {
                    view = this.H[i12];
                    ppVar = (pp) view.getLayoutParams();
                    if (this.p == 1) {
                        int iG = G() + this.G[ppVar.e];
                        i11 = iG;
                        iL2 = this.r.l(view) + iG;
                    } else if (S0()) {
                        int iE2 = E() + this.G[this.F - ppVar.e];
                        iL = iE2;
                        iE = iE2 - this.r.l(view);
                    } else {
                        iE = E() + this.G[ppVar.e];
                        iL = this.r.l(view) + iE;
                    }
                    x90.N(view, iE, i11, iL, iL2);
                    if (ppVar.a.j() || ppVar.a.m()) {
                        b70Var.c = true;
                    }
                    b70Var.d = view.hasFocusable() | b70Var.d;
                }
                Arrays.fill(this.H, (Object) null);
            }
            this.H[i20] = viewB;
        }
        if (i20 == 0) {
            b70Var.b = true;
            return;
        }
        if (z2) {
            i4 = 1;
            i3 = i20;
            i2 = 0;
        } else {
            i2 = i20 - 1;
            i3 = -1;
            i4 = -1;
        }
        i5 = 0;
        while (i2 != i3) {
            View view6 = this.H[i2];
            pp ppVar4 = (pp) view6.getLayoutParams();
            int iJ3 = j1(x90.H(view6), ea0Var, ja0Var);
            ppVar4.f = iJ3;
            ppVar4.e = i5;
            i5 += iJ3;
            i2 += i4;
        }
        f = 0.0f;
        i7 = 0;
        while (i6 < i20) {
            view3 = this.H[i6];
            if (otVar.k == null) {
                r8 = 0;
                r8 = 0;
                if (z2) {
                    b(view3, -1, true);
                } else {
                    b(view3, 0, true);
                }
            } else if (z2) {
                r8 = 0;
                b(view3, -1, false);
            } else {
                r8 = 0;
                b(view3, 0, false);
            }
            recyclerView = this.b;
            rect = this.L;
            if (recyclerView == null) {
                rect.set(r8, r8, r8, r8);
            } else {
                rect.set(recyclerView.J(view3));
            }
            k1(view3, i, r8);
            iC2 = this.r.c(view3);
            if (iC2 > i7) {
                i7 = iC2;
            }
            fL = (this.r.l(view3) * 1.0f) / ((pp) view3.getLayoutParams()).f;
            if (fL > f) {
                f = fL;
            }
        }
        if (z) {
            e1(Math.max(Math.round(f * this.F), i19));
            i7 = 0;
            while (i16 < i20) {
                View view7 = this.H[i16];
                k1(view7, 1073741824, true);
                iC = this.r.c(view7);
                if (iC > i7) {
                    i7 = iC;
                }
            }
        }
        while (i8 < i20) {
            view2 = this.H[i8];
            if (this.r.c(view2) != i7) {
                ppVar2 = (pp) view2.getLayoutParams();
                Rect rect3 = ppVar2.b;
                i14 = rect3.top + rect3.bottom + ((ViewGroup.MarginLayoutParams) ppVar2).topMargin + ((ViewGroup.MarginLayoutParams) ppVar2).bottomMargin;
                i15 = rect3.left + rect3.right + ((ViewGroup.MarginLayoutParams) ppVar2).leftMargin + ((ViewGroup.MarginLayoutParams) ppVar2).rightMargin;
                iG1 = g1(ppVar2.e, ppVar2.f);
                if (this.p == 1) {
                    iW2 = x90.w(false, iG1, 1073741824, i15, ((ViewGroup.MarginLayoutParams) ppVar2).width);
                    iW = View.MeasureSpec.makeMeasureSpec(i7 - i14, 1073741824);
                } else {
                    int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7 - i15, 1073741824);
                    iW = x90.w(false, iG1, 1073741824, i14, ((ViewGroup.MarginLayoutParams) ppVar2).height);
                    iW2 = iMakeMeasureSpec2;
                }
                if (w0(view2, iW2, iW, (y90) view2.getLayoutParams())) {
                    view2.measure(iW2, iW);
                }
            }
        }
        b70Var.a = i7;
        if (this.p == 1) {
            i13 = otVar.f;
            i11 = otVar.b;
            if (i13 == -1) {
                iE = 0;
                iL = 0;
                i11 -= i7;
                iL2 = i11;
            } else {
                iL2 = i11 + i7;
                iE = 0;
                iL = 0;
            }
        } else {
            i9 = otVar.f;
            i10 = otVar.b;
            if (i9 == -1) {
                iE = i10 - i7;
                iL = i10;
            } else {
                iL = i10 + i7;
                iE = i10;
            }
            iL2 = 0;
            i11 = 0;
        }
        while (i12 < i20) {
            view = this.H[i12];
            ppVar = (pp) view.getLayoutParams();
            if (this.p == 1) {
                int iG2 = G() + this.G[ppVar.e];
                i11 = iG2;
                iL2 = this.r.l(view) + iG2;
            } else if (S0()) {
                int iE3 = E() + this.G[this.F - ppVar.e];
                iL = iE3;
                iE = iE3 - this.r.l(view);
            } else {
                iE = E() + this.G[ppVar.e];
                iL = this.r.l(view) + iE;
            }
            x90.N(view, iE, i11, iL, iL2);
            if (ppVar.a.j()) {
                b70Var.c = true;
            } else {
                b70Var.c = true;
            }
            b70Var.d = view.hasFocusable() | b70Var.d;
        }
        Arrays.fill(this.H, (Object) null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void U0(ea0 ea0Var, ja0 ja0Var, nt ntVar, int i) {
        m1();
        if (ja0Var.b() > 0 && !ja0Var.g) {
            boolean z = i == 1;
            int iI1 = i1(ntVar.b, ea0Var, ja0Var);
            if (z) {
                while (iI1 > 0) {
                    int i2 = ntVar.b;
                    if (i2 <= 0) {
                        break;
                    }
                    int i3 = i2 - 1;
                    ntVar.b = i3;
                    iI1 = i1(i3, ea0Var, ja0Var);
                }
            } else {
                int iB = ja0Var.b() - 1;
                int i4 = ntVar.b;
                while (i4 < iB) {
                    int i5 = i4 + 1;
                    int iI2 = i1(i5, ea0Var, ja0Var);
                    if (iI2 <= iI1) {
                        break;
                    }
                    i4 = i5;
                    iI1 = iI2;
                }
                ntVar.b = i4;
            }
        }
        f1();
    }

    @Override // x.x90
    public final void V(ea0 ea0Var, ja0 ja0Var, View view, g0 g0Var) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof pp)) {
            U(view, g0Var);
            return;
        }
        pp ppVar = (pp) layoutParams;
        int iH1 = h1(ppVar.a.c(), ea0Var, ja0Var);
        g0Var.i(this.p == 0 ? f0.e(ppVar.e, ppVar.f, iH1, 1, false) : f0.e(iH1, 1, ppVar.e, ppVar.f, false));
    }

    @Override // x.x90
    public final void W(int i, int i2) {
        vk0 vk0Var = this.K;
        vk0Var.d();
        ((SparseIntArray) vk0Var.d).clear();
    }

    @Override // x.x90
    public final void X() {
        vk0 vk0Var = this.K;
        vk0Var.d();
        ((SparseIntArray) vk0Var.d).clear();
    }

    @Override // x.x90
    public final void Y(int i, int i2) {
        vk0 vk0Var = this.K;
        vk0Var.d();
        ((SparseIntArray) vk0Var.d).clear();
    }

    @Override // x.x90
    public final void Z(int i, int i2) {
        vk0 vk0Var = this.K;
        vk0Var.d();
        ((SparseIntArray) vk0Var.d).clear();
    }

    @Override // x.x90
    public final void a0(int i, int i2) {
        vk0 vk0Var = this.K;
        vk0Var.d();
        ((SparseIntArray) vk0Var.d).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void a1(boolean z) {
        if (z) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.a1(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, x.x90
    public final void b0(ea0 ea0Var, ja0 ja0Var) {
        boolean z = ja0Var.g;
        SparseIntArray sparseIntArray = this.J;
        SparseIntArray sparseIntArray2 = this.I;
        if (z) {
            int iV = v();
            for (int i = 0; i < iV; i++) {
                pp ppVar = (pp) u(i).getLayoutParams();
                int iC = ppVar.a.c();
                sparseIntArray2.put(iC, ppVar.f);
                sparseIntArray.put(iC, ppVar.e);
            }
        }
        super.b0(ea0Var, ja0Var);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, x.x90
    public final void c0(ja0 ja0Var) {
        super.c0(ja0Var);
        this.E = false;
    }

    public final void e1(int i) {
        int i2;
        int[] iArr = this.G;
        int i3 = this.F;
        if (iArr == null || iArr.length != i3 + 1 || iArr[iArr.length - 1] != i) {
            iArr = new int[i3 + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i / i3;
        int i6 = i % i3;
        int i7 = 0;
        for (int i8 = 1; i8 <= i3; i8++) {
            i4 += i6;
            if (i4 <= 0 || i3 - i4 >= i6) {
                i2 = i5;
            } else {
                i2 = i5 + 1;
                i4 -= i3;
            }
            i7 += i2;
            iArr[i8] = i7;
        }
        this.G = iArr;
    }

    @Override // x.x90
    public final boolean f(y90 y90Var) {
        return y90Var instanceof pp;
    }

    public final void f1() {
        View[] viewArr = this.H;
        if (viewArr == null || viewArr.length != this.F) {
            this.H = new View[this.F];
        }
    }

    public final int g1(int i, int i2) {
        if (this.p != 1 || !S0()) {
            int[] iArr = this.G;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.G;
        int i3 = this.F;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    public final int h1(int i, ea0 ea0Var, ja0 ja0Var) {
        boolean z = ja0Var.g;
        vk0 vk0Var = this.K;
        if (z && (i = ea0Var.b(i)) == -1) {
            return 0;
        }
        return vk0Var.a(i, this.F);
    }

    public final int i1(int i, ea0 ea0Var, ja0 ja0Var) {
        boolean z = ja0Var.g;
        vk0 vk0Var = this.K;
        if (z) {
            int i2 = this.J.get(i, -1);
            if (i2 != -1) {
                return i2;
            }
            i = ea0Var.b(i);
            if (i == -1) {
                return 0;
            }
        }
        return vk0Var.b(i, this.F);
    }

    public final int j1(int i, ea0 ea0Var, ja0 ja0Var) {
        boolean z = ja0Var.g;
        vk0 vk0Var = this.K;
        if (!z) {
            vk0Var.getClass();
            return 1;
        }
        int i2 = this.I.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        if (ea0Var.b(i) == -1) {
            return 1;
        }
        vk0Var.getClass();
        return 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, x.x90
    public final int k(ja0 ja0Var) {
        return D0(ja0Var);
    }

    public final void k1(View view, int i, boolean z) {
        int iW;
        int iW2;
        pp ppVar = (pp) view.getLayoutParams();
        Rect rect = ppVar.b;
        int i2 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) ppVar).topMargin + ((ViewGroup.MarginLayoutParams) ppVar).bottomMargin;
        int i3 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) ppVar).leftMargin + ((ViewGroup.MarginLayoutParams) ppVar).rightMargin;
        int iG1 = g1(ppVar.e, ppVar.f);
        if (this.p == 1) {
            iW2 = x90.w(false, iG1, i, i3, ((ViewGroup.MarginLayoutParams) ppVar).width);
            iW = x90.w(true, this.r.g(), this.m, i2, ((ViewGroup.MarginLayoutParams) ppVar).height);
        } else {
            int iW3 = x90.w(false, iG1, i, i2, ((ViewGroup.MarginLayoutParams) ppVar).height);
            int iW4 = x90.w(true, this.r.g(), this.l, i3, ((ViewGroup.MarginLayoutParams) ppVar).width);
            iW = iW3;
            iW2 = iW4;
        }
        y90 y90Var = (y90) view.getLayoutParams();
        if (z ? w0(view, iW2, iW, y90Var) : u0(view, iW2, iW, y90Var)) {
            view.measure(iW2, iW);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, x.x90
    public final int l(ja0 ja0Var) {
        return E0(ja0Var);
    }

    public final void l1(int i) {
        if (i == this.F) {
            return;
        }
        this.E = true;
        if (i < 1) {
            throw new IllegalArgumentException(th0.f("Span count should be at least 1. Provided ", i));
        }
        this.F = i;
        this.K.d();
        l0();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, x.x90
    public final int m0(int i, ea0 ea0Var, ja0 ja0Var) {
        m1();
        f1();
        return super.m0(i, ea0Var, ja0Var);
    }

    public final void m1() {
        int iD;
        int iG;
        if (this.p == 1) {
            iD = this.n - F();
            iG = E();
        } else {
            iD = this.o - D();
            iG = G();
        }
        e1(iD - iG);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, x.x90
    public final int n(ja0 ja0Var) {
        return D0(ja0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, x.x90
    public final int o(ja0 ja0Var) {
        return E0(ja0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, x.x90
    public final int o0(int i, ea0 ea0Var, ja0 ja0Var) {
        m1();
        f1();
        return super.o0(i, ea0Var, ja0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, x.x90
    public final y90 r() {
        return this.p == 0 ? new pp(-2, -1) : new pp(-1, -2);
    }

    @Override // x.x90
    public final void r0(Rect rect, int i, int i2) {
        int iG;
        int iG2;
        if (this.G == null) {
            super.r0(rect, i, i2);
        }
        int iF = F() + E();
        int iD = D() + G();
        if (this.p == 1) {
            int iHeight = rect.height() + iD;
            RecyclerView recyclerView = this.b;
            WeakHashMap weakHashMap = lp0.a;
            iG2 = x90.g(i2, iHeight, recyclerView.getMinimumHeight());
            int[] iArr = this.G;
            iG = x90.g(i, iArr[iArr.length - 1] + iF, this.b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + iF;
            RecyclerView recyclerView2 = this.b;
            WeakHashMap weakHashMap2 = lp0.a;
            iG = x90.g(i, iWidth, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.G;
            iG2 = x90.g(i2, iArr2[iArr2.length - 1] + iD, this.b.getMinimumHeight());
        }
        this.b.setMeasuredDimension(iG, iG2);
    }

    @Override // x.x90
    public final y90 s(Context context, AttributeSet attributeSet) {
        pp ppVar = new pp(context, attributeSet);
        ppVar.e = -1;
        ppVar.f = 0;
        return ppVar;
    }

    @Override // x.x90
    public final y90 t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            pp ppVar = new pp((ViewGroup.MarginLayoutParams) layoutParams);
            ppVar.e = -1;
            ppVar.f = 0;
            return ppVar;
        }
        pp ppVar2 = new pp(layoutParams);
        ppVar2.e = -1;
        ppVar2.f = 0;
        return ppVar2;
    }

    @Override // x.x90
    public final int x(ea0 ea0Var, ja0 ja0Var) {
        if (this.p == 1) {
            return this.F;
        }
        if (ja0Var.b() < 1) {
            return 0;
        }
        return h1(ja0Var.b() - 1, ea0Var, ja0Var) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, x.x90
    public final boolean z0() {
        return this.z == null && !this.E;
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new vk0(1);
        this.L = new Rect();
        l1(x90.I(context, attributeSet, i, i2).b);
    }
}
