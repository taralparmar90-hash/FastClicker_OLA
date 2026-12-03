package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import java.util.WeakHashMap;
import x.af0;
import x.di0;
import x.ea0;
import x.ei0;
import x.f0;
import x.g0;
import x.gi0;
import x.hi0;
import x.hp;
import x.ia0;
import x.ja0;
import x.lp0;
import x.m30;
import x.n30;
import x.rt;
import x.sp0;
import x.tk;
import x.w90;
import x.ws;
import x.x90;
import x.y90;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends x90 implements ia0 {
    public final sp0 B;
    public final int C;
    public boolean D;
    public boolean E;
    public gi0 F;
    public final Rect G;
    public final di0 H;
    public final boolean I;
    public int[] J;
    public final tk K;
    public final int p;
    public final hi0[] q;
    public final n30 r;
    public final n30 s;
    public final int t;
    public int u;
    public final ws v;
    public boolean w;
    public final BitSet y;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f8x = false;
    public int z = -1;
    public int A = Integer.MIN_VALUE;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.p = -1;
        this.w = false;
        sp0 sp0Var = new sp0(1);
        this.B = sp0Var;
        this.C = 2;
        this.G = new Rect();
        this.H = new di0(this);
        this.I = true;
        this.K = new tk(1, this);
        w90 w90VarI = x90.I(context, attributeSet, i, i2);
        int i3 = w90VarI.a;
        if (i3 != 0 && i3 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        c(null);
        if (i3 != this.t) {
            this.t = i3;
            n30 n30Var = this.r;
            this.r = this.s;
            this.s = n30Var;
            l0();
        }
        int i4 = w90VarI.b;
        c(null);
        if (i4 != this.p) {
            sp0Var.d();
            l0();
            this.p = i4;
            this.y = new BitSet(this.p);
            this.q = new hi0[this.p];
            for (int i5 = 0; i5 < this.p; i5++) {
                this.q[i5] = new hi0(this, i5);
            }
            l0();
        }
        boolean z = w90VarI.c;
        c(null);
        gi0 gi0Var = this.F;
        if (gi0Var != null && gi0Var.m != z) {
            gi0Var.m = z;
        }
        this.w = z;
        l0();
        ws wsVar = new ws();
        wsVar.a = true;
        wsVar.f = 0;
        wsVar.g = 0;
        this.v = wsVar;
        this.r = n30.a(this, this.t);
        this.s = n30.a(this, 1 - this.t);
    }

    public static int d1(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    public final int A0(int i) {
        if (v() == 0) {
            return this.f8x ? 1 : -1;
        }
        return (i < K0()) != this.f8x ? -1 : 1;
    }

    public final boolean B0() {
        int iK0;
        if (v() != 0 && this.C != 0 && this.g) {
            if (this.f8x) {
                iK0 = L0();
                K0();
            } else {
                iK0 = K0();
                L0();
            }
            sp0 sp0Var = this.B;
            if (iK0 == 0 && P0() != null) {
                sp0Var.d();
                this.f = true;
                l0();
                return true;
            }
        }
        return false;
    }

    public final int C0(ja0 ja0Var) {
        if (v() == 0) {
            return 0;
        }
        n30 n30Var = this.r;
        boolean z = this.I;
        return af0.f(ja0Var, n30Var, H0(!z), G0(!z), this, this.I);
    }

    public final int D0(ja0 ja0Var) {
        if (v() == 0) {
            return 0;
        }
        n30 n30Var = this.r;
        boolean z = this.I;
        return af0.g(ja0Var, n30Var, H0(!z), G0(!z), this, this.I, this.f8x);
    }

    public final int E0(ja0 ja0Var) {
        if (v() == 0) {
            return 0;
        }
        n30 n30Var = this.r;
        boolean z = this.I;
        return af0.h(ja0Var, n30Var, H0(!z), G0(!z), this, this.I);
    }

    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean, int] */
    public final int F0(ea0 ea0Var, ws wsVar, ja0 ja0Var) {
        hi0 hi0Var;
        ?? r6;
        int i;
        int iH;
        int iC;
        int iF;
        int iC2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        int i7 = 1;
        this.y.set(0, this.p, true);
        ws wsVar2 = this.v;
        int i8 = wsVar2.i ? wsVar.e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE : wsVar.e == 1 ? wsVar.g + wsVar.b : wsVar.f - wsVar.b;
        int i9 = wsVar.e;
        for (int i10 = 0; i10 < this.p; i10++) {
            if (!this.q[i10].a.isEmpty()) {
                c1(this.q[i10], i9, i8);
            }
        }
        int iE = this.f8x ? this.r.e() : this.r.f();
        boolean z = false;
        while (true) {
            int i11 = wsVar.c;
            if (((i11 < 0 || i11 >= ja0Var.b()) ? i6 : i7) == 0 || (!wsVar2.i && this.y.isEmpty())) {
                break;
            }
            View viewD = ea0Var.d(wsVar.c);
            wsVar.c += wsVar.d;
            ei0 ei0Var = (ei0) viewD.getLayoutParams();
            int iC3 = ei0Var.a.c();
            sp0 sp0Var = this.B;
            int[] iArr = (int[]) sp0Var.b;
            int i12 = (iArr == null || iC3 >= iArr.length) ? -1 : iArr[iC3];
            if (i12 == -1) {
                if (T0(wsVar.e)) {
                    i5 = this.p - i7;
                    i4 = -1;
                    i3 = -1;
                } else {
                    i3 = i7;
                    i4 = this.p;
                    i5 = i6;
                }
                hi0 hi0Var2 = null;
                if (wsVar.e == i7) {
                    int iF2 = this.r.f();
                    int i13 = Integer.MAX_VALUE;
                    while (i5 != i4) {
                        hi0 hi0Var3 = this.q[i5];
                        int iF3 = hi0Var3.f(iF2);
                        if (iF3 < i13) {
                            i13 = iF3;
                            hi0Var2 = hi0Var3;
                        }
                        i5 += i3;
                    }
                } else {
                    int iE2 = this.r.e();
                    int i14 = Integer.MIN_VALUE;
                    while (i5 != i4) {
                        hi0 hi0Var4 = this.q[i5];
                        int iH2 = hi0Var4.h(iE2);
                        if (iH2 > i14) {
                            hi0Var2 = hi0Var4;
                            i14 = iH2;
                        }
                        i5 += i3;
                    }
                }
                hi0Var = hi0Var2;
                sp0Var.e(iC3);
                ((int[]) sp0Var.b)[iC3] = hi0Var.e;
            } else {
                hi0Var = this.q[i12];
            }
            ei0Var.e = hi0Var;
            if (wsVar.e == 1) {
                r6 = 0;
                b(viewD, -1, false);
            } else {
                r6 = 0;
                b(viewD, 0, false);
            }
            if (this.t == 1) {
                i = 1;
                R0(viewD, x90.w(r6, this.u, this.l, r6, ((ViewGroup.MarginLayoutParams) ei0Var).width), x90.w(true, this.o, this.m, D() + G(), ((ViewGroup.MarginLayoutParams) ei0Var).height));
            } else {
                i = 1;
                R0(viewD, x90.w(true, this.n, this.l, F() + E(), ((ViewGroup.MarginLayoutParams) ei0Var).width), x90.w(false, this.u, this.m, 0, ((ViewGroup.MarginLayoutParams) ei0Var).height));
            }
            if (wsVar.e == i) {
                iC = hi0Var.f(iE);
                iH = this.r.c(viewD) + iC;
            } else {
                iH = hi0Var.h(iE);
                iC = iH - this.r.c(viewD);
            }
            if (wsVar.e == 1) {
                hi0 hi0Var5 = ei0Var.e;
                hi0Var5.getClass();
                ei0 ei0Var2 = (ei0) viewD.getLayoutParams();
                ei0Var2.e = hi0Var5;
                ArrayList arrayList = hi0Var5.a;
                arrayList.add(viewD);
                hi0Var5.c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    hi0Var5.b = Integer.MIN_VALUE;
                }
                if (ei0Var2.a.j() || ei0Var2.a.m()) {
                    hi0Var5.d = hi0Var5.f.r.c(viewD) + hi0Var5.d;
                }
            } else {
                hi0 hi0Var6 = ei0Var.e;
                hi0Var6.getClass();
                ei0 ei0Var3 = (ei0) viewD.getLayoutParams();
                ei0Var3.e = hi0Var6;
                ArrayList arrayList2 = hi0Var6.a;
                arrayList2.add(0, viewD);
                hi0Var6.b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    hi0Var6.c = Integer.MIN_VALUE;
                }
                if (ei0Var3.a.j() || ei0Var3.a.m()) {
                    hi0Var6.d = hi0Var6.f.r.c(viewD) + hi0Var6.d;
                }
            }
            if (Q0() && this.t == 1) {
                iC2 = this.s.e() - (((this.p - 1) - hi0Var.e) * this.u);
                iF = iC2 - this.s.c(viewD);
            } else {
                iF = this.s.f() + (hi0Var.e * this.u);
                iC2 = this.s.c(viewD) + iF;
            }
            if (this.t == 1) {
                x90.N(viewD, iF, iC, iC2, iH);
            } else {
                x90.N(viewD, iC, iF, iH, iC2);
            }
            c1(hi0Var, wsVar2.e, i8);
            V0(ea0Var, wsVar2);
            if (wsVar2.h && viewD.hasFocusable()) {
                i2 = 0;
                this.y.set(hi0Var.e, false);
            } else {
                i2 = 0;
            }
            i6 = i2;
            i7 = 1;
            z = true;
        }
        int i15 = i6;
        if (!z) {
            V0(ea0Var, wsVar2);
        }
        int iF4 = wsVar2.e == -1 ? this.r.f() - N0(this.r.f()) : M0(this.r.e()) - this.r.e();
        return iF4 > 0 ? Math.min(wsVar.b, iF4) : i15;
    }

    public final View G0(boolean z) {
        int iF = this.r.f();
        int iE = this.r.e();
        View view = null;
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            int iD = this.r.d(viewU);
            int iB = this.r.b(viewU);
            if (iB > iF && iD < iE) {
                if (iB <= iE || !z) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    public final View H0(boolean z) {
        int iF = this.r.f();
        int iE = this.r.e();
        int iV = v();
        View view = null;
        for (int i = 0; i < iV; i++) {
            View viewU = u(i);
            int iD = this.r.d(viewU);
            if (this.r.b(viewU) > iF && iD < iE) {
                if (iD >= iF || !z) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    public final void I0(ea0 ea0Var, ja0 ja0Var, boolean z) {
        int iE;
        int iM0 = M0(Integer.MIN_VALUE);
        if (iM0 != Integer.MIN_VALUE && (iE = this.r.e() - iM0) > 0) {
            int i = iE - (-Z0(-iE, ea0Var, ja0Var));
            if (!z || i <= 0) {
                return;
            }
            this.r.k(i);
        }
    }

    @Override // x.x90
    public final int J(ea0 ea0Var, ja0 ja0Var) {
        return this.t == 0 ? this.p : super.J(ea0Var, ja0Var);
    }

    public final void J0(ea0 ea0Var, ja0 ja0Var, boolean z) {
        int iF;
        int iN0 = N0(Integer.MAX_VALUE);
        if (iN0 != Integer.MAX_VALUE && (iF = iN0 - this.r.f()) > 0) {
            int iZ0 = iF - Z0(iF, ea0Var, ja0Var);
            if (!z || iZ0 <= 0) {
                return;
            }
            this.r.k(-iZ0);
        }
    }

    public final int K0() {
        if (v() == 0) {
            return 0;
        }
        return x90.H(u(0));
    }

    @Override // x.x90
    public final boolean L() {
        return this.C != 0;
    }

    public final int L0() {
        int iV = v();
        if (iV == 0) {
            return 0;
        }
        return x90.H(u(iV - 1));
    }

    public final int M0(int i) {
        int iF = this.q[0].f(i);
        for (int i2 = 1; i2 < this.p; i2++) {
            int iF2 = this.q[i2].f(i);
            if (iF2 > iF) {
                iF = iF2;
            }
        }
        return iF;
    }

    public final int N0(int i) {
        int iH = this.q[0].h(i);
        for (int i2 = 1; i2 < this.p; i2++) {
            int iH2 = this.q[i2].h(i);
            if (iH2 < iH) {
                iH = iH2;
            }
        }
        return iH;
    }

    @Override // x.x90
    public final void O(int i) {
        super.O(i);
        for (int i2 = 0; i2 < this.p; i2++) {
            hi0 hi0Var = this.q[i2];
            int i3 = hi0Var.b;
            if (i3 != Integer.MIN_VALUE) {
                hi0Var.b = i3 + i;
            }
            int i4 = hi0Var.c;
            if (i4 != Integer.MIN_VALUE) {
                hi0Var.c = i4 + i;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0033  */
    /* JADX WARN: Code duplicated, block: B:21:0x0037  */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x003d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0041  */
    /* JADX WARN: Code duplicated, block: B:27:0x0046  */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    public final void O0(int i, int i2, int i3) {
        int i4;
        int i5;
        sp0 sp0Var;
        int iL0;
        int iL1 = this.f8x ? L0() : K0();
        if (i3 == 8) {
            if (i < i2) {
                i4 = i2 + 1;
            } else {
                i4 = i + 1;
                i5 = i2;
            }
            sp0Var = this.B;
            sp0Var.g(i5);
            if (i3 != 1) {
                sp0Var.i(i, i2);
            } else if (i3 != 2) {
                sp0Var.j(i, i2);
            } else if (i3 == 8) {
                sp0Var.j(i, 1);
                sp0Var.i(i2, 1);
            }
            if (i4 <= iL1) {
                return;
            }
            if (this.f8x) {
                iL0 = K0();
            } else {
                iL0 = L0();
            }
            if (i5 <= iL0) {
                l0();
            }
        }
        i4 = i + i2;
        i5 = i;
        sp0Var = this.B;
        sp0Var.g(i5);
        if (i3 != 1) {
            sp0Var.i(i, i2);
        } else if (i3 != 2) {
            sp0Var.j(i, i2);
        } else if (i3 == 8) {
            sp0Var.j(i, 1);
            sp0Var.i(i2, 1);
        }
        if (i4 <= iL1) {
            return;
        }
        if (this.f8x) {
            iL0 = K0();
        } else {
            iL0 = L0();
        }
        if (i5 <= iL0) {
            l0();
        }
    }

    @Override // x.x90
    public final void P(int i) {
        super.P(i);
        for (int i2 = 0; i2 < this.p; i2++) {
            hi0 hi0Var = this.q[i2];
            int i3 = hi0Var.b;
            if (i3 != Integer.MIN_VALUE) {
                hi0Var.b = i3 + i;
            }
            int i4 = hi0Var.c;
            if (i4 != Integer.MIN_VALUE) {
                hi0Var.c = i4 + i;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x002c A[SYNTHETIC] */
    public final View P0() {
        boolean z;
        boolean z2;
        View view;
        int iV = v();
        int i = iV - 1;
        BitSet bitSet = new BitSet(this.p);
        bitSet.set(0, this.p, true);
        byte b = (this.t == 1 && Q0()) ? (byte) 1 : (byte) -1;
        if (this.f8x) {
            iV = -1;
        } else {
            i = 0;
        }
        int i2 = i < iV ? 1 : -1;
        while (i != iV) {
            View viewU = u(i);
            ei0 ei0Var = (ei0) viewU.getLayoutParams();
            if (bitSet.get(ei0Var.e.e)) {
                hi0 hi0Var = ei0Var.e;
                if (this.f8x) {
                    int i3 = hi0Var.c;
                    if (i3 == Integer.MIN_VALUE) {
                        hi0Var.a();
                        i3 = hi0Var.c;
                    }
                    if (i3 < this.r.e()) {
                        ArrayList arrayList = hi0Var.a;
                        view = (View) arrayList.get(arrayList.size() - 1);
                        ((ei0) view.getLayoutParams()).getClass();
                        return viewU;
                    }
                    bitSet.clear(ei0Var.e.e);
                } else {
                    int i4 = hi0Var.b;
                    if (i4 == Integer.MIN_VALUE) {
                        View view2 = (View) hi0Var.a.get(0);
                        ei0 ei0Var2 = (ei0) view2.getLayoutParams();
                        hi0Var.b = hi0Var.f.r.d(view2);
                        ei0Var2.getClass();
                        i4 = hi0Var.b;
                    }
                    if (i4 > this.r.f()) {
                        view = (View) hi0Var.a.get(0);
                        ((ei0) view.getLayoutParams()).getClass();
                        return viewU;
                    }
                    bitSet.clear(ei0Var.e.e);
                }
            }
            i += i2;
            if (i != iV) {
                View viewU2 = u(i);
                if (this.f8x) {
                    int iB = this.r.b(viewU);
                    int iB2 = this.r.b(viewU2);
                    if (iB < iB2) {
                        return viewU;
                    }
                    if (iB == iB2) {
                        if (ei0Var.e.e - ((ei0) viewU2.getLayoutParams()).e.e < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (b < 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z != z2) {
                            return viewU;
                        }
                    } else {
                        continue;
                    }
                } else {
                    int iD = this.r.d(viewU);
                    int iD2 = this.r.d(viewU2);
                    if (iD > iD2) {
                        return viewU;
                    }
                    if (iD == iD2) {
                        if (ei0Var.e.e - ((ei0) viewU2.getLayoutParams()).e.e < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (b < 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z != z2) {
                            return viewU;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    public final boolean Q0() {
        return C() == 1;
    }

    @Override // x.x90
    public final void R(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.K);
        }
        for (int i = 0; i < this.p; i++) {
            this.q[i].b();
        }
        recyclerView.requestLayout();
    }

    public final void R0(View view, int i, int i2) {
        RecyclerView recyclerView = this.b;
        Rect rect = this.G;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.J(view));
        }
        ei0 ei0Var = (ei0) view.getLayoutParams();
        int iD1 = d1(i, ((ViewGroup.MarginLayoutParams) ei0Var).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) ei0Var).rightMargin + rect.right);
        int iD2 = d1(i2, ((ViewGroup.MarginLayoutParams) ei0Var).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) ei0Var).bottomMargin + rect.bottom);
        if (u0(view, iD1, iD2, ei0Var)) {
            view.measure(iD1, iD2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0057  */
    /* JADX WARN: Code duplicated, block: B:46:0x005f  */
    @Override // x.x90
    public final View S(View view, int i, ea0 ea0Var, ja0 ja0Var) {
        View viewA;
        int i2;
        if (v() == 0) {
            return null;
        }
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || (viewA = recyclerView.A(view)) == null || this.a.j(viewA)) {
            viewA = null;
        }
        if (viewA == null) {
            return null;
        }
        Y0();
        if (i != 1) {
            if (i != 2) {
                if (i != 17) {
                    if (i != 33) {
                        if (i == 66 ? this.t == 0 : !(i != 130 || this.t != 1)) {
                            i2 = 1;
                        }
                    } else if (this.t == 1) {
                        i2 = -1;
                    }
                    i2 = Integer.MIN_VALUE;
                } else if (this.t == 0) {
                    i2 = -1;
                } else {
                    i2 = Integer.MIN_VALUE;
                }
            } else if (this.t != 1 && Q0()) {
                i2 = -1;
            } else {
                i2 = 1;
            }
        } else if (this.t != 1 && Q0()) {
            i2 = 1;
        } else {
            i2 = -1;
        }
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        ei0 ei0Var = (ei0) viewA.getLayoutParams();
        ei0Var.getClass();
        hi0 hi0Var = ei0Var.e;
        int iL0 = i2 == 1 ? L0() : K0();
        b1(iL0, ja0Var);
        a1(i2);
        ws wsVar = this.v;
        wsVar.c = wsVar.d + iL0;
        wsVar.b = (int) (this.r.g() * 0.33333334f);
        wsVar.h = true;
        wsVar.a = false;
        F0(ea0Var, wsVar, ja0Var);
        this.D = this.f8x;
        View viewG = hi0Var.g(iL0, i2);
        if (viewG != null && viewG != viewA) {
            return viewG;
        }
        if (T0(i2)) {
            for (int i3 = this.p - 1; i3 >= 0; i3--) {
                View viewG2 = this.q[i3].g(iL0, i2);
                if (viewG2 != null && viewG2 != viewA) {
                    return viewG2;
                }
            }
        } else {
            for (int i4 = 0; i4 < this.p; i4++) {
                View viewG3 = this.q[i4].g(iL0, i2);
                if (viewG3 != null && viewG3 != viewA) {
                    return viewG3;
                }
            }
        }
        boolean z = (this.w ^ true) == (i2 == -1);
        View viewQ = q(z ? hi0Var.c() : hi0Var.d());
        if (viewQ != null && viewQ != viewA) {
            return viewQ;
        }
        if (T0(i2)) {
            for (int i5 = this.p - 1; i5 >= 0; i5--) {
                if (i5 != hi0Var.e) {
                    hi0[] hi0VarArr = this.q;
                    View viewQ2 = q(z ? hi0VarArr[i5].c() : hi0VarArr[i5].d());
                    if (viewQ2 != null && viewQ2 != viewA) {
                        return viewQ2;
                    }
                }
            }
        } else {
            for (int i6 = 0; i6 < this.p; i6++) {
                hi0[] hi0VarArr2 = this.q;
                View viewQ3 = q(z ? hi0VarArr2[i6].c() : hi0VarArr2[i6].d());
                if (viewQ3 != null && viewQ3 != viewA) {
                    return viewQ3;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:120:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:126:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:128:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:267:0x0413  */
    /* JADX WARN: Code duplicated, block: B:278:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x01de A[SYNTHETIC] */
    public final void S0(ea0 ea0Var, ja0 ja0Var, boolean z) {
        int i;
        int i2;
        boolean z2;
        int i3;
        int i4;
        int i5;
        gi0 gi0Var;
        int iV;
        int i6;
        int iH;
        int iH2;
        int iV2;
        int i7;
        int iE;
        int iE2;
        int iF;
        int iD;
        boolean z3;
        gi0 gi0Var2 = this.F;
        di0 di0Var = this.H;
        if (!(gi0Var2 == null && this.z == -1) && ja0Var.b() == 0) {
            g0(ea0Var);
            di0Var.a();
            return;
        }
        boolean z4 = (di0Var.e && this.z == -1 && this.F == null) ? false : true;
        sp0 sp0Var = this.B;
        StaggeredGridLayoutManager staggeredGridLayoutManager = di0Var.g;
        if (z4) {
            di0Var.a();
            gi0 gi0Var3 = this.F;
            if (gi0Var3 != null) {
                int i8 = gi0Var3.h;
                if (i8 > 0) {
                    if (i8 == this.p) {
                        for (int i9 = 0; i9 < this.p; i9++) {
                            this.q[i9].b();
                            gi0 gi0Var4 = this.F;
                            int iE3 = gi0Var4.i[i9];
                            if (iE3 != Integer.MIN_VALUE) {
                                iE3 += gi0Var4.n ? this.r.e() : this.r.f();
                            }
                            hi0 hi0Var = this.q[i9];
                            hi0Var.b = iE3;
                            hi0Var.c = iE3;
                        }
                    } else {
                        gi0Var3.i = null;
                        gi0Var3.h = 0;
                        gi0Var3.j = 0;
                        gi0Var3.k = null;
                        gi0Var3.l = null;
                        gi0Var3.f = gi0Var3.g;
                    }
                }
                gi0 gi0Var5 = this.F;
                this.E = gi0Var5.o;
                boolean z5 = gi0Var5.m;
                c(null);
                gi0 gi0Var6 = this.F;
                if (gi0Var6 != null && gi0Var6.m != z5) {
                    gi0Var6.m = z5;
                }
                this.w = z5;
                l0();
                Y0();
                gi0 gi0Var7 = this.F;
                int i10 = gi0Var7.f;
                if (i10 != -1) {
                    this.z = i10;
                    z3 = gi0Var7.n;
                } else {
                    z3 = this.f8x;
                }
                di0Var.c = z3;
                if (gi0Var7.j > 1) {
                    sp0Var.b = gi0Var7.k;
                    sp0Var.c = gi0Var7.l;
                }
            } else {
                Y0();
                di0Var.c = this.f8x;
            }
            if (ja0Var.g || (i7 = this.z) == -1) {
                if (this.D) {
                    int iB = ja0Var.b();
                    iV2 = v() - 1;
                    while (true) {
                        if (iV2 < 0) {
                            iH2 = 0;
                            break;
                        }
                        iH2 = x90.H(u(iV2));
                        if (iH2 < 0 && iH2 < iB) {
                            break;
                        } else {
                            iV2--;
                        }
                    }
                } else {
                    int iB2 = ja0Var.b();
                    iV = v();
                    i6 = 0;
                    while (true) {
                        if (i6 >= iV) {
                            iH2 = 0;
                            break;
                        }
                        iH = x90.H(u(i6));
                        if (iH < 0 && iH < iB2) {
                            iH2 = iH;
                            break;
                        }
                        i6++;
                    }
                }
                di0Var.a = iH2;
                di0Var.b = Integer.MIN_VALUE;
            } else if (i7 < 0 || i7 >= ja0Var.b()) {
                this.z = -1;
                this.A = Integer.MIN_VALUE;
                if (this.D) {
                    int iB3 = ja0Var.b();
                    iV2 = v() - 1;
                    while (true) {
                        if (iV2 < 0) {
                            iH2 = 0;
                            break;
                        } else {
                            iH2 = x90.H(u(iV2));
                            if (iH2 < 0) {
                            }
                            iV2--;
                        }
                    }
                } else {
                    int iB4 = ja0Var.b();
                    iV = v();
                    i6 = 0;
                    while (true) {
                        if (i6 >= iV) {
                            iH2 = 0;
                            break;
                        } else {
                            iH = x90.H(u(i6));
                            if (iH < 0) {
                            }
                            i6++;
                        }
                    }
                }
                di0Var.a = iH2;
                di0Var.b = Integer.MIN_VALUE;
            } else {
                gi0 gi0Var8 = this.F;
                if (gi0Var8 == null || gi0Var8.f == -1 || gi0Var8.h < 1) {
                    View viewQ = q(this.z);
                    if (viewQ != null) {
                        di0Var.a = this.f8x ? L0() : K0();
                        if (this.A != Integer.MIN_VALUE) {
                            if (di0Var.c) {
                                iF = this.r.e() - this.A;
                                iD = this.r.b(viewQ);
                            } else {
                                iF = this.r.f() + this.A;
                                iD = this.r.d(viewQ);
                            }
                            iE = iF - iD;
                        } else {
                            if (this.r.c(viewQ) > this.r.g()) {
                                iE2 = di0Var.c ? this.r.e() : this.r.f();
                            } else {
                                int iD2 = this.r.d(viewQ) - this.r.f();
                                if (iD2 < 0) {
                                    iE2 = -iD2;
                                } else {
                                    iE = this.r.e() - this.r.b(viewQ);
                                    if (iE >= 0) {
                                        di0Var.b = Integer.MIN_VALUE;
                                    }
                                }
                            }
                            di0Var.b = iE2;
                        }
                        di0Var.b = iE;
                    } else {
                        int i11 = this.z;
                        di0Var.a = i11;
                        int i12 = this.A;
                        if (i12 == Integer.MIN_VALUE) {
                            boolean z6 = A0(i11) == 1;
                            di0Var.c = z6;
                            di0Var.b = z6 ? staggeredGridLayoutManager.r.e() : staggeredGridLayoutManager.r.f();
                        } else {
                            di0Var.b = di0Var.c ? staggeredGridLayoutManager.r.e() - i12 : staggeredGridLayoutManager.r.f() + i12;
                        }
                        di0Var.d = true;
                    }
                } else {
                    di0Var.b = Integer.MIN_VALUE;
                    di0Var.a = this.z;
                }
            }
            di0Var.e = true;
        }
        if (this.F == null && this.z == -1 && (di0Var.c != this.D || Q0() != this.E)) {
            sp0Var.d();
            di0Var.d = true;
        }
        if (v() > 0 && ((gi0Var = this.F) == null || gi0Var.h < 1)) {
            if (di0Var.d) {
                for (int i13 = 0; i13 < this.p; i13++) {
                    this.q[i13].b();
                    int i14 = di0Var.b;
                    if (i14 != Integer.MIN_VALUE) {
                        hi0 hi0Var2 = this.q[i13];
                        hi0Var2.b = i14;
                        hi0Var2.c = i14;
                    }
                }
            } else if (z4 || di0Var.f == null) {
                for (int i15 = 0; i15 < this.p; i15++) {
                    hi0 hi0Var3 = this.q[i15];
                    boolean z7 = this.f8x;
                    int i16 = di0Var.b;
                    int iF2 = z7 ? hi0Var3.f(Integer.MIN_VALUE) : hi0Var3.h(Integer.MIN_VALUE);
                    hi0Var3.b();
                    if (iF2 != Integer.MIN_VALUE) {
                        StaggeredGridLayoutManager staggeredGridLayoutManager2 = hi0Var3.f;
                        if ((!z7 || iF2 >= staggeredGridLayoutManager2.r.e()) && (z7 || iF2 <= staggeredGridLayoutManager2.r.f())) {
                            if (i16 != Integer.MIN_VALUE) {
                                iF2 += i16;
                            }
                            hi0Var3.c = iF2;
                            hi0Var3.b = iF2;
                        }
                    }
                }
                hi0[] hi0VarArr = this.q;
                int length = hi0VarArr.length;
                int[] iArr = di0Var.f;
                if (iArr == null || iArr.length < length) {
                    di0Var.f = new int[staggeredGridLayoutManager.q.length];
                }
                for (int i17 = 0; i17 < length; i17++) {
                    di0Var.f[i17] = hi0VarArr[i17].h(Integer.MIN_VALUE);
                }
            } else {
                for (int i18 = 0; i18 < this.p; i18++) {
                    hi0 hi0Var4 = this.q[i18];
                    hi0Var4.b();
                    int i19 = di0Var.f[i18];
                    hi0Var4.b = i19;
                    hi0Var4.c = i19;
                }
            }
        }
        p(ea0Var);
        ws wsVar = this.v;
        wsVar.a = false;
        int iG = this.s.g();
        this.u = iG / this.p;
        m30 m30Var = (m30) this.s;
        int i20 = m30Var.d;
        x90 x90Var = m30Var.a;
        switch (i20) {
            case 0:
                i = x90Var.l;
                break;
            default:
                i = x90Var.m;
                break;
        }
        View.MeasureSpec.makeMeasureSpec(iG, i);
        b1(di0Var.a, ja0Var);
        if (di0Var.c) {
            a1(-1);
            F0(ea0Var, wsVar, ja0Var);
            a1(1);
        } else {
            a1(1);
            F0(ea0Var, wsVar, ja0Var);
            a1(-1);
        }
        wsVar.c = di0Var.a + wsVar.d;
        F0(ea0Var, wsVar, ja0Var);
        m30 m30Var2 = (m30) this.s;
        int i21 = m30Var2.d;
        x90 x90Var2 = m30Var2.a;
        switch (i21) {
            case 0:
                i2 = x90Var2.l;
                break;
            default:
                i2 = x90Var2.m;
                break;
        }
        if (i2 != 1073741824) {
            int iV3 = v();
            float fMax = 0.0f;
            for (int i22 = 0; i22 < iV3; i22++) {
                View viewU = u(i22);
                float fC = this.s.c(viewU);
                if (fC >= fMax) {
                    ((ei0) viewU.getLayoutParams()).getClass();
                    fMax = Math.max(fMax, fC);
                }
            }
            int i23 = this.u;
            int iRound = Math.round(fMax * this.p);
            n30 n30Var = this.s;
            m30 m30Var3 = (m30) n30Var;
            int i24 = m30Var3.d;
            x90 x90Var3 = m30Var3.a;
            switch (i24) {
                case 0:
                    i3 = x90Var3.l;
                    break;
                default:
                    i3 = x90Var3.m;
                    break;
            }
            if (i3 == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, n30Var.g());
            }
            this.u = iRound / this.p;
            m30 m30Var4 = (m30) this.s;
            int i25 = m30Var4.d;
            x90 x90Var4 = m30Var4.a;
            switch (i25) {
                case 0:
                    i4 = x90Var4.l;
                    break;
                default:
                    i4 = x90Var4.m;
                    break;
            }
            View.MeasureSpec.makeMeasureSpec(iRound, i4);
            if (this.u != i23) {
                for (int i26 = 0; i26 < iV3; i26++) {
                    View viewU2 = u(i26);
                    ei0 ei0Var = (ei0) viewU2.getLayoutParams();
                    ei0Var.getClass();
                    if (Q0() && this.t == 1) {
                        int i27 = -((this.p - 1) - ei0Var.e.e);
                        i5 = (this.u * i27) - (i27 * i23);
                    } else {
                        int i28 = ei0Var.e.e;
                        int i29 = this.t;
                        i5 = (this.u * i28) - (i28 * i23);
                        if (i29 != 1) {
                            viewU2.offsetTopAndBottom(i5);
                        }
                    }
                    viewU2.offsetLeftAndRight(i5);
                }
            }
        }
        if (v() > 0) {
            if (this.f8x) {
                I0(ea0Var, ja0Var, true);
                J0(ea0Var, ja0Var, false);
            } else {
                J0(ea0Var, ja0Var, true);
                I0(ea0Var, ja0Var, false);
            }
        }
        if (z && !ja0Var.g && this.C != 0 && v() > 0 && P0() != null) {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.K);
            }
            z2 = B0();
        }
        if (ja0Var.g) {
            di0Var.a();
        }
        this.D = di0Var.c;
        this.E = Q0();
        if (z2) {
            di0Var.a();
            S0(ea0Var, ja0Var, false);
        }
    }

    @Override // x.x90
    public final void T(AccessibilityEvent accessibilityEvent) {
        super.T(accessibilityEvent);
        if (v() > 0) {
            View viewH0 = H0(false);
            View viewG0 = G0(false);
            if (viewH0 == null || viewG0 == null) {
                return;
            }
            int iH = x90.H(viewH0);
            int iH2 = x90.H(viewG0);
            if (iH < iH2) {
                accessibilityEvent.setFromIndex(iH);
                accessibilityEvent.setToIndex(iH2);
            } else {
                accessibilityEvent.setFromIndex(iH2);
                accessibilityEvent.setToIndex(iH);
            }
        }
    }

    public final boolean T0(int i) {
        if (this.t == 0) {
            return (i == -1) != this.f8x;
        }
        return ((i == -1) == this.f8x) == Q0();
    }

    public final void U0(int i, ja0 ja0Var) {
        int iK0;
        int i2;
        if (i > 0) {
            iK0 = L0();
            i2 = 1;
        } else {
            iK0 = K0();
            i2 = -1;
        }
        ws wsVar = this.v;
        wsVar.a = true;
        b1(iK0, ja0Var);
        a1(i2);
        wsVar.c = iK0 + wsVar.d;
        wsVar.b = Math.abs(i);
    }

    @Override // x.x90
    public final void V(ea0 ea0Var, ja0 ja0Var, View view, g0 g0Var) {
        f0 f0VarE;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ei0)) {
            U(view, g0Var);
            return;
        }
        ei0 ei0Var = (ei0) layoutParams;
        if (this.t == 0) {
            hi0 hi0Var = ei0Var.e;
            f0VarE = f0.e(hi0Var == null ? -1 : hi0Var.e, 1, -1, -1, false);
        } else {
            hi0 hi0Var2 = ei0Var.e;
            f0VarE = f0.e(-1, -1, hi0Var2 == null ? -1 : hi0Var2.e, 1, false);
        }
        g0Var.i(f0VarE);
    }

    public final void V0(ea0 ea0Var, ws wsVar) {
        int iMin;
        if (!wsVar.a || wsVar.i) {
            return;
        }
        if (wsVar.b == 0) {
            if (wsVar.e == -1) {
                W0(wsVar.g, ea0Var);
                return;
            } else {
                X0(wsVar.f, ea0Var);
                return;
            }
        }
        int i = 1;
        if (wsVar.e == -1) {
            int i2 = wsVar.f;
            int iH = this.q[0].h(i2);
            while (i < this.p) {
                int iH2 = this.q[i].h(i2);
                if (iH2 > iH) {
                    iH = iH2;
                }
                i++;
            }
            int i3 = i2 - iH;
            W0(i3 < 0 ? wsVar.g : wsVar.g - Math.min(i3, wsVar.b), ea0Var);
            return;
        }
        int i4 = wsVar.g;
        int iF = this.q[0].f(i4);
        while (i < this.p) {
            int iF2 = this.q[i].f(i4);
            if (iF2 < iF) {
                iF = iF2;
            }
            i++;
        }
        int i5 = iF - wsVar.g;
        if (i5 < 0) {
            iMin = wsVar.f;
        } else {
            iMin = Math.min(i5, wsVar.b) + wsVar.f;
        }
        X0(iMin, ea0Var);
    }

    @Override // x.x90
    public final void W(int i, int i2) {
        O0(i, i2, 1);
    }

    public final void W0(int i, ea0 ea0Var) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            if (this.r.d(viewU) < i || this.r.j(viewU) < i) {
                return;
            }
            ei0 ei0Var = (ei0) viewU.getLayoutParams();
            ei0Var.getClass();
            if (ei0Var.e.a.size() == 1) {
                return;
            }
            hi0 hi0Var = ei0Var.e;
            ArrayList arrayList = hi0Var.a;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            ei0 ei0Var2 = (ei0) view.getLayoutParams();
            ei0Var2.e = null;
            if (ei0Var2.a.j() || ei0Var2.a.m()) {
                hi0Var.d -= hi0Var.f.r.c(view);
            }
            if (size == 1) {
                hi0Var.b = Integer.MIN_VALUE;
            }
            hi0Var.c = Integer.MIN_VALUE;
            i0(viewU, ea0Var);
        }
    }

    @Override // x.x90
    public final void X() {
        this.B.d();
        l0();
    }

    public final void X0(int i, ea0 ea0Var) {
        while (v() > 0) {
            View viewU = u(0);
            if (this.r.b(viewU) > i || this.r.i(viewU) > i) {
                return;
            }
            ei0 ei0Var = (ei0) viewU.getLayoutParams();
            ei0Var.getClass();
            if (ei0Var.e.a.size() == 1) {
                return;
            }
            hi0 hi0Var = ei0Var.e;
            ArrayList arrayList = hi0Var.a;
            View view = (View) arrayList.remove(0);
            ei0 ei0Var2 = (ei0) view.getLayoutParams();
            ei0Var2.e = null;
            if (arrayList.size() == 0) {
                hi0Var.c = Integer.MIN_VALUE;
            }
            if (ei0Var2.a.j() || ei0Var2.a.m()) {
                hi0Var.d -= hi0Var.f.r.c(view);
            }
            hi0Var.b = Integer.MIN_VALUE;
            i0(viewU, ea0Var);
        }
    }

    @Override // x.x90
    public final void Y(int i, int i2) {
        O0(i, i2, 8);
    }

    public final void Y0() {
        this.f8x = (this.t == 1 || !Q0()) ? this.w : !this.w;
    }

    @Override // x.x90
    public final void Z(int i, int i2) {
        O0(i, i2, 2);
    }

    public final int Z0(int i, ea0 ea0Var, ja0 ja0Var) {
        if (v() == 0 || i == 0) {
            return 0;
        }
        U0(i, ja0Var);
        ws wsVar = this.v;
        int iF0 = F0(ea0Var, wsVar, ja0Var);
        if (wsVar.b >= iF0) {
            i = i < 0 ? -iF0 : iF0;
        }
        this.r.k(-i);
        this.D = this.f8x;
        wsVar.b = 0;
        V0(ea0Var, wsVar);
        return i;
    }

    @Override // x.ia0
    public final PointF a(int i) {
        int iA0 = A0(i);
        PointF pointF = new PointF();
        if (iA0 == 0) {
            return null;
        }
        if (this.t == 0) {
            pointF.x = iA0;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = iA0;
        }
        return pointF;
    }

    @Override // x.x90
    public final void a0(int i, int i2) {
        O0(i, i2, 4);
    }

    public final void a1(int i) {
        ws wsVar = this.v;
        wsVar.e = i;
        wsVar.d = this.f8x != (i == -1) ? -1 : 1;
    }

    @Override // x.x90
    public final void b0(ea0 ea0Var, ja0 ja0Var) {
        S0(ea0Var, ja0Var, true);
    }

    public final void b1(int i, ja0 ja0Var) {
        int iG;
        int iG2;
        int i2;
        int i3;
        int i4;
        int i5;
        ws wsVar = this.v;
        boolean z = false;
        wsVar.b = 0;
        wsVar.c = i;
        rt rtVar = this.e;
        if (!(rtVar != null && rtVar.e) || (i5 = ja0Var.a) == -1) {
            iG = 0;
            iG2 = 0;
        } else {
            if (this.f8x == (i5 < i)) {
                iG = this.r.g();
                iG2 = 0;
            } else {
                iG2 = this.r.g();
                iG = 0;
            }
        }
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || !recyclerView.l) {
            m30 m30Var = (m30) this.r;
            int i6 = m30Var.d;
            x90 x90Var = m30Var.a;
            switch (i6) {
                case 0:
                    i2 = x90Var.n;
                    break;
                default:
                    i2 = x90Var.o;
                    break;
            }
            wsVar.g = i2 + iG;
            wsVar.f = -iG2;
        } else {
            wsVar.f = this.r.f() - iG2;
            wsVar.g = this.r.e() + iG;
        }
        wsVar.h = false;
        wsVar.a = true;
        n30 n30Var = this.r;
        m30 m30Var2 = (m30) n30Var;
        int i7 = m30Var2.d;
        x90 x90Var2 = m30Var2.a;
        switch (i7) {
            case 0:
                i3 = x90Var2.l;
                break;
            default:
                i3 = x90Var2.m;
                break;
        }
        if (i3 == 0) {
            m30 m30Var3 = (m30) n30Var;
            int i8 = m30Var3.d;
            x90 x90Var3 = m30Var3.a;
            switch (i8) {
                case 0:
                    i4 = x90Var3.n;
                    break;
                default:
                    i4 = x90Var3.o;
                    break;
            }
            if (i4 == 0) {
                z = true;
            }
        }
        wsVar.i = z;
    }

    @Override // x.x90
    public final void c(String str) {
        if (this.F == null) {
            super.c(str);
        }
    }

    @Override // x.x90
    public final void c0(ja0 ja0Var) {
        this.z = -1;
        this.A = Integer.MIN_VALUE;
        this.F = null;
        this.H.a();
    }

    public final void c1(hi0 hi0Var, int i, int i2) {
        int i3 = hi0Var.d;
        int i4 = hi0Var.e;
        if (i == -1) {
            int i5 = hi0Var.b;
            if (i5 == Integer.MIN_VALUE) {
                View view = (View) hi0Var.a.get(0);
                ei0 ei0Var = (ei0) view.getLayoutParams();
                hi0Var.b = hi0Var.f.r.d(view);
                ei0Var.getClass();
                i5 = hi0Var.b;
            }
            if (i5 + i3 > i2) {
                return;
            }
        } else {
            int i6 = hi0Var.c;
            if (i6 == Integer.MIN_VALUE) {
                hi0Var.a();
                i6 = hi0Var.c;
            }
            if (i6 - i3 < i2) {
                return;
            }
        }
        this.y.set(i4, false);
    }

    @Override // x.x90
    public final boolean d() {
        return this.t == 0;
    }

    @Override // x.x90
    public final void d0(Parcelable parcelable) {
        if (parcelable instanceof gi0) {
            this.F = (gi0) parcelable;
            l0();
        }
    }

    @Override // x.x90
    public final boolean e() {
        return this.t == 1;
    }

    @Override // x.x90
    public final Parcelable e0() {
        int iH;
        int iF;
        int[] iArr;
        gi0 gi0Var = this.F;
        if (gi0Var != null) {
            gi0 gi0Var2 = new gi0();
            gi0Var2.h = gi0Var.h;
            gi0Var2.f = gi0Var.f;
            gi0Var2.g = gi0Var.g;
            gi0Var2.i = gi0Var.i;
            gi0Var2.j = gi0Var.j;
            gi0Var2.k = gi0Var.k;
            gi0Var2.m = gi0Var.m;
            gi0Var2.n = gi0Var.n;
            gi0Var2.o = gi0Var.o;
            gi0Var2.l = gi0Var.l;
            return gi0Var2;
        }
        gi0 gi0Var3 = new gi0();
        gi0Var3.m = this.w;
        gi0Var3.n = this.D;
        gi0Var3.o = this.E;
        sp0 sp0Var = this.B;
        if (sp0Var == null || (iArr = (int[]) sp0Var.b) == null) {
            gi0Var3.j = 0;
        } else {
            gi0Var3.k = iArr;
            gi0Var3.j = iArr.length;
            gi0Var3.l = (List) sp0Var.c;
        }
        if (v() > 0) {
            gi0Var3.f = this.D ? L0() : K0();
            View viewG0 = this.f8x ? G0(true) : H0(true);
            gi0Var3.g = viewG0 != null ? x90.H(viewG0) : -1;
            int i = this.p;
            gi0Var3.h = i;
            gi0Var3.i = new int[i];
            for (int i2 = 0; i2 < this.p; i2++) {
                if (this.D) {
                    iH = this.q[i2].f(Integer.MIN_VALUE);
                    if (iH != Integer.MIN_VALUE) {
                        iF = this.r.e();
                        iH -= iF;
                    }
                } else {
                    iH = this.q[i2].h(Integer.MIN_VALUE);
                    if (iH != Integer.MIN_VALUE) {
                        iF = this.r.f();
                        iH -= iF;
                    }
                }
                gi0Var3.i[i2] = iH;
            }
        } else {
            gi0Var3.f = -1;
            gi0Var3.g = -1;
            gi0Var3.h = 0;
        }
        return gi0Var3;
    }

    @Override // x.x90
    public final boolean f(y90 y90Var) {
        return y90Var instanceof ei0;
    }

    @Override // x.x90
    public final void f0(int i) {
        if (i == 0) {
            B0();
        }
    }

    @Override // x.x90
    public final void h(int i, int i2, ja0 ja0Var, hp hpVar) {
        ws wsVar;
        int iF;
        int iH;
        if (this.t != 0) {
            i = i2;
        }
        if (v() == 0 || i == 0) {
            return;
        }
        U0(i, ja0Var);
        int[] iArr = this.J;
        if (iArr == null || iArr.length < this.p) {
            this.J = new int[this.p];
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int i5 = this.p;
            wsVar = this.v;
            if (i3 >= i5) {
                break;
            }
            if (wsVar.d == -1) {
                iF = wsVar.f;
                iH = this.q[i3].h(iF);
            } else {
                iF = this.q[i3].f(wsVar.g);
                iH = wsVar.g;
            }
            int i6 = iF - iH;
            if (i6 >= 0) {
                this.J[i4] = i6;
                i4++;
            }
            i3++;
        }
        Arrays.sort(this.J, 0, i4);
        for (int i7 = 0; i7 < i4; i7++) {
            int i8 = wsVar.c;
            if (i8 < 0 || i8 >= ja0Var.b()) {
                return;
            }
            hpVar.a(wsVar.c, this.J[i7]);
            wsVar.c += wsVar.d;
        }
    }

    @Override // x.x90
    public final int j(ja0 ja0Var) {
        return C0(ja0Var);
    }

    @Override // x.x90
    public final int k(ja0 ja0Var) {
        return D0(ja0Var);
    }

    @Override // x.x90
    public final int l(ja0 ja0Var) {
        return E0(ja0Var);
    }

    @Override // x.x90
    public final int m(ja0 ja0Var) {
        return C0(ja0Var);
    }

    @Override // x.x90
    public final int m0(int i, ea0 ea0Var, ja0 ja0Var) {
        return Z0(i, ea0Var, ja0Var);
    }

    @Override // x.x90
    public final int n(ja0 ja0Var) {
        return D0(ja0Var);
    }

    @Override // x.x90
    public final void n0(int i) {
        gi0 gi0Var = this.F;
        if (gi0Var != null && gi0Var.f != i) {
            gi0Var.i = null;
            gi0Var.h = 0;
            gi0Var.f = -1;
            gi0Var.g = -1;
        }
        this.z = i;
        this.A = Integer.MIN_VALUE;
        l0();
    }

    @Override // x.x90
    public final int o(ja0 ja0Var) {
        return E0(ja0Var);
    }

    @Override // x.x90
    public final int o0(int i, ea0 ea0Var, ja0 ja0Var) {
        return Z0(i, ea0Var, ja0Var);
    }

    @Override // x.x90
    public final y90 r() {
        return this.t == 0 ? new ei0(-2, -1) : new ei0(-1, -2);
    }

    @Override // x.x90
    public final void r0(Rect rect, int i, int i2) {
        int iG;
        int iG2;
        int iF = F() + E();
        int iD = D() + G();
        if (this.t == 1) {
            int iHeight = rect.height() + iD;
            RecyclerView recyclerView = this.b;
            WeakHashMap weakHashMap = lp0.a;
            iG2 = x90.g(i2, iHeight, recyclerView.getMinimumHeight());
            iG = x90.g(i, (this.u * this.p) + iF, this.b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + iF;
            RecyclerView recyclerView2 = this.b;
            WeakHashMap weakHashMap2 = lp0.a;
            iG = x90.g(i, iWidth, recyclerView2.getMinimumWidth());
            iG2 = x90.g(i2, (this.u * this.p) + iD, this.b.getMinimumHeight());
        }
        this.b.setMeasuredDimension(iG, iG2);
    }

    @Override // x.x90
    public final y90 s(Context context, AttributeSet attributeSet) {
        return new ei0(context, attributeSet);
    }

    @Override // x.x90
    public final y90 t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new ei0((ViewGroup.MarginLayoutParams) layoutParams) : new ei0(layoutParams);
    }

    @Override // x.x90
    public final int x(ea0 ea0Var, ja0 ja0Var) {
        return this.t == 1 ? this.p : super.x(ea0Var, ja0Var);
    }

    @Override // x.x90
    public final void x0(RecyclerView recyclerView, int i) {
        rt rtVar = new rt(recyclerView.getContext());
        rtVar.a = i;
        y0(rtVar);
    }

    @Override // x.x90
    public final boolean z0() {
        return this.F == null;
    }
}
