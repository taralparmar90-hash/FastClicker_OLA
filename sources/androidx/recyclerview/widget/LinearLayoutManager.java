package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.List;
import x.af0;
import x.b70;
import x.ea0;
import x.hp;
import x.ia0;
import x.ja0;
import x.m30;
import x.ma0;
import x.n30;
import x.nt;
import x.ot;
import x.pt;
import x.rt;
import x.th0;
import x.w90;
import x.x90;
import x.y90;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends x90 implements ia0 {
    public final nt A;
    public final b70 B;
    public final int C;
    public final int[] D;
    public int p;
    public ot q;
    public m30 r;
    public boolean s;
    public final boolean t;
    public boolean u;
    public boolean v;
    public final boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f6x;
    public int y;
    public pt z;

    public LinearLayoutManager(int i) {
        this.p = 1;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.f6x = -1;
        this.y = Integer.MIN_VALUE;
        this.z = null;
        this.A = new nt();
        this.B = new b70();
        this.C = 2;
        this.D = new int[2];
        Z0(i);
        c(null);
        if (this.t) {
            this.t = false;
            l0();
        }
    }

    public void A0(ja0 ja0Var, int[] iArr) {
        int i;
        int iG = ja0Var.a != -1 ? this.r.g() : 0;
        if (this.q.f == -1) {
            i = 0;
        } else {
            i = iG;
            iG = 0;
        }
        iArr[0] = iG;
        iArr[1] = i;
    }

    public void B0(ja0 ja0Var, ot otVar, hp hpVar) {
        int i = otVar.d;
        if (i < 0 || i >= ja0Var.b()) {
            return;
        }
        hpVar.a(i, Math.max(0, otVar.g));
    }

    public final int C0(ja0 ja0Var) {
        if (v() == 0) {
            return 0;
        }
        G0();
        m30 m30Var = this.r;
        boolean z = !this.w;
        return af0.f(ja0Var, m30Var, J0(z), I0(z), this, this.w);
    }

    public final int D0(ja0 ja0Var) {
        if (v() == 0) {
            return 0;
        }
        G0();
        m30 m30Var = this.r;
        boolean z = !this.w;
        return af0.g(ja0Var, m30Var, J0(z), I0(z), this, this.w, this.u);
    }

    public final int E0(ja0 ja0Var) {
        if (v() == 0) {
            return 0;
        }
        G0();
        m30 m30Var = this.r;
        boolean z = !this.w;
        return af0.h(ja0Var, m30Var, J0(z), I0(z), this, this.w);
    }

    public final int F0(int i) {
        if (i == 1) {
            return (this.p != 1 && S0()) ? 1 : -1;
        }
        if (i == 2) {
            return (this.p != 1 && S0()) ? -1 : 1;
        }
        if (i == 17) {
            return this.p == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 33) {
            return this.p == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i != 66) {
            return (i == 130 && this.p == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.p == 0 ? 1 : Integer.MIN_VALUE;
    }

    public final void G0() {
        if (this.q == null) {
            ot otVar = new ot();
            otVar.a = true;
            otVar.h = 0;
            otVar.i = 0;
            otVar.k = null;
            this.q = otVar;
        }
    }

    public final int H0(ea0 ea0Var, ot otVar, ja0 ja0Var, boolean z) {
        int i;
        int i2 = otVar.c;
        int i3 = otVar.g;
        if (i3 != Integer.MIN_VALUE) {
            if (i2 < 0) {
                otVar.g = i3 + i2;
            }
            V0(ea0Var, otVar);
        }
        int i4 = otVar.c + otVar.h;
        while (true) {
            if ((!otVar.l && i4 <= 0) || (i = otVar.d) < 0 || i >= ja0Var.b()) {
                break;
            }
            b70 b70Var = this.B;
            b70Var.a = 0;
            b70Var.b = false;
            b70Var.c = false;
            b70Var.d = false;
            T0(ea0Var, ja0Var, otVar, b70Var);
            if (!b70Var.b) {
                int i5 = otVar.b;
                int i6 = b70Var.a;
                otVar.b = (otVar.f * i6) + i5;
                if (!b70Var.c || otVar.k != null || !ja0Var.g) {
                    otVar.c -= i6;
                    i4 -= i6;
                }
                int i7 = otVar.g;
                if (i7 != Integer.MIN_VALUE) {
                    int i8 = i7 + i6;
                    otVar.g = i8;
                    int i9 = otVar.c;
                    if (i9 < 0) {
                        otVar.g = i8 + i9;
                    }
                    V0(ea0Var, otVar);
                }
                if (z && b70Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i2 - otVar.c;
    }

    public final View I0(boolean z) {
        int iV;
        int iV2;
        if (this.u) {
            iV = 0;
            iV2 = v();
        } else {
            iV = v() - 1;
            iV2 = -1;
        }
        return M0(iV, iV2, z);
    }

    public final View J0(boolean z) {
        int iV;
        int iV2;
        if (this.u) {
            iV = v() - 1;
            iV2 = -1;
        } else {
            iV = 0;
            iV2 = v();
        }
        return M0(iV, iV2, z);
    }

    public final int K0() {
        View viewM0 = M0(v() - 1, -1, false);
        if (viewM0 == null) {
            return -1;
        }
        return x90.H(viewM0);
    }

    @Override // x.x90
    public final boolean L() {
        return true;
    }

    public final View L0(int i, int i2) {
        int i3;
        int i4;
        G0();
        if (i2 <= i && i2 >= i) {
            return u(i);
        }
        if (this.r.d(u(i)) < this.r.f()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return (this.p == 0 ? this.c : this.d).f(i, i2, i3, i4);
    }

    public final View M0(int i, int i2, boolean z) {
        G0();
        return (this.p == 0 ? this.c : this.d).f(i, i2, z ? 24579 : 320, 320);
    }

    public View N0(ea0 ea0Var, ja0 ja0Var, int i, int i2, int i3) {
        G0();
        int iF = this.r.f();
        int iE = this.r.e();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View viewU = u(i);
            int iH = x90.H(viewU);
            if (iH >= 0 && iH < i3) {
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

    public final int O0(int i, ea0 ea0Var, ja0 ja0Var, boolean z) {
        int iE;
        int iE2 = this.r.e() - i;
        if (iE2 <= 0) {
            return 0;
        }
        int i2 = -Y0(-iE2, ea0Var, ja0Var);
        int i3 = i + i2;
        if (!z || (iE = this.r.e() - i3) <= 0) {
            return i2;
        }
        this.r.k(iE);
        return iE + i2;
    }

    public final int P0(int i, ea0 ea0Var, ja0 ja0Var, boolean z) {
        int iF;
        int iF2 = i - this.r.f();
        if (iF2 <= 0) {
            return 0;
        }
        int i2 = -Y0(iF2, ea0Var, ja0Var);
        int i3 = i + i2;
        if (!z || (iF = i3 - this.r.f()) <= 0) {
            return i2;
        }
        this.r.k(-iF);
        return i2 - iF;
    }

    public final View Q0() {
        return u(this.u ? 0 : v() - 1);
    }

    @Override // x.x90
    public final void R(RecyclerView recyclerView) {
    }

    public final View R0() {
        return u(this.u ? v() - 1 : 0);
    }

    @Override // x.x90
    public View S(View view, int i, ea0 ea0Var, ja0 ja0Var) {
        int iF0;
        View viewL0;
        X0();
        if (v() == 0 || (iF0 = F0(i)) == Integer.MIN_VALUE) {
            return null;
        }
        G0();
        b1(iF0, (int) (this.r.g() * 0.33333334f), false, ja0Var);
        ot otVar = this.q;
        otVar.g = Integer.MIN_VALUE;
        otVar.a = false;
        H0(ea0Var, otVar, ja0Var, true);
        if (iF0 == -1) {
            viewL0 = this.u ? L0(v() - 1, -1) : L0(0, v());
        } else {
            viewL0 = this.u ? L0(0, v()) : L0(v() - 1, -1);
        }
        View viewR0 = iF0 == -1 ? R0() : Q0();
        if (!viewR0.hasFocusable()) {
            return viewL0;
        }
        if (viewL0 == null) {
            return null;
        }
        return viewR0;
    }

    public final boolean S0() {
        return C() == 1;
    }

    @Override // x.x90
    public final void T(AccessibilityEvent accessibilityEvent) {
        super.T(accessibilityEvent);
        if (v() > 0) {
            View viewM0 = M0(0, v(), false);
            accessibilityEvent.setFromIndex(viewM0 == null ? -1 : x90.H(viewM0));
            accessibilityEvent.setToIndex(K0());
        }
    }

    public void T0(ea0 ea0Var, ja0 ja0Var, ot otVar, b70 b70Var) {
        int iE;
        int i;
        int i2;
        int iL;
        View viewB = otVar.b(ea0Var);
        if (viewB == null) {
            b70Var.b = true;
            return;
        }
        y90 y90Var = (y90) viewB.getLayoutParams();
        if (otVar.k == null) {
            if (this.u == (otVar.f == -1)) {
                b(viewB, -1, false);
            } else {
                b(viewB, 0, false);
            }
        } else {
            if (this.u == (otVar.f == -1)) {
                b(viewB, -1, true);
            } else {
                b(viewB, 0, true);
            }
        }
        y90 y90Var2 = (y90) viewB.getLayoutParams();
        Rect rectJ = this.b.J(viewB);
        int i3 = rectJ.left + rectJ.right;
        int i4 = rectJ.top + rectJ.bottom;
        int iW = x90.w(d(), this.n, this.l, F() + E() + ((ViewGroup.MarginLayoutParams) y90Var2).leftMargin + ((ViewGroup.MarginLayoutParams) y90Var2).rightMargin + i3, ((ViewGroup.MarginLayoutParams) y90Var2).width);
        int iW2 = x90.w(e(), this.o, this.m, D() + G() + ((ViewGroup.MarginLayoutParams) y90Var2).topMargin + ((ViewGroup.MarginLayoutParams) y90Var2).bottomMargin + i4, ((ViewGroup.MarginLayoutParams) y90Var2).height);
        if (u0(viewB, iW, iW2, y90Var2)) {
            viewB.measure(iW, iW2);
        }
        b70Var.a = this.r.c(viewB);
        if (this.p == 1) {
            if (S0()) {
                iL = this.n - F();
                iE = iL - this.r.l(viewB);
            } else {
                iE = E();
                iL = this.r.l(viewB) + iE;
            }
            if (otVar.f == -1) {
                i = otVar.b;
                i2 = i - b70Var.a;
            } else {
                i2 = otVar.b;
                i = b70Var.a + i2;
            }
        } else {
            int iG = G();
            int iL2 = this.r.l(viewB) + iG;
            int i5 = otVar.f;
            int i6 = otVar.b;
            if (i5 == -1) {
                int i7 = i6 - b70Var.a;
                iL = i6;
                i = iL2;
                iE = i7;
                i2 = iG;
            } else {
                int i8 = b70Var.a + i6;
                iE = i6;
                i = iL2;
                i2 = iG;
                iL = i8;
            }
        }
        x90.N(viewB, iE, i2, iL, i);
        if (y90Var.a.j() || y90Var.a.m()) {
            b70Var.c = true;
        }
        b70Var.d = viewB.hasFocusable();
    }

    public void U0(ea0 ea0Var, ja0 ja0Var, nt ntVar, int i) {
    }

    public final void V0(ea0 ea0Var, ot otVar) {
        int i;
        if (!otVar.a || otVar.l) {
            return;
        }
        int i2 = otVar.g;
        int i3 = otVar.i;
        if (otVar.f != -1) {
            if (i2 < 0) {
                return;
            }
            int i4 = i2 - i3;
            int iV = v();
            if (!this.u) {
                for (int i5 = 0; i5 < iV; i5++) {
                    View viewU = u(i5);
                    if (this.r.b(viewU) > i4 || this.r.i(viewU) > i4) {
                        W0(ea0Var, 0, i5);
                        return;
                    }
                }
                return;
            }
            int i6 = iV - 1;
            for (int i7 = i6; i7 >= 0; i7--) {
                View viewU2 = u(i7);
                if (this.r.b(viewU2) > i4 || this.r.i(viewU2) > i4) {
                    W0(ea0Var, i6, i7);
                    return;
                }
            }
            return;
        }
        int iV2 = v();
        if (i2 < 0) {
            return;
        }
        m30 m30Var = this.r;
        int i8 = m30Var.d;
        x90 x90Var = m30Var.a;
        switch (i8) {
            case 0:
                i = x90Var.n;
                break;
            default:
                i = x90Var.o;
                break;
        }
        int i9 = (i - i2) + i3;
        if (this.u) {
            for (int i10 = 0; i10 < iV2; i10++) {
                View viewU3 = u(i10);
                if (this.r.d(viewU3) < i9 || this.r.j(viewU3) < i9) {
                    W0(ea0Var, 0, i10);
                    return;
                }
            }
            return;
        }
        int i11 = iV2 - 1;
        for (int i12 = i11; i12 >= 0; i12--) {
            View viewU4 = u(i12);
            if (this.r.d(viewU4) < i9 || this.r.j(viewU4) < i9) {
                W0(ea0Var, i11, i12);
                return;
            }
        }
    }

    public final void W0(ea0 ea0Var, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                View viewU = u(i);
                j0(i);
                ea0Var.g(viewU);
                i--;
            }
            return;
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            View viewU2 = u(i3);
            j0(i3);
            ea0Var.g(viewU2);
        }
    }

    public final void X0() {
        this.u = (this.p == 1 || !S0()) ? this.t : !this.t;
    }

    public final int Y0(int i, ea0 ea0Var, ja0 ja0Var) {
        if (v() == 0 || i == 0) {
            return 0;
        }
        G0();
        this.q.a = true;
        int i2 = i > 0 ? 1 : -1;
        int iAbs = Math.abs(i);
        b1(i2, iAbs, true, ja0Var);
        ot otVar = this.q;
        int iH0 = H0(ea0Var, otVar, ja0Var, false) + otVar.g;
        if (iH0 < 0) {
            return 0;
        }
        if (iAbs > iH0) {
            i = i2 * iH0;
        }
        this.r.k(-i);
        this.q.j = i;
        return i;
    }

    public final void Z0(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException(th0.f("invalid orientation:", i));
        }
        c(null);
        if (i != this.p || this.r == null) {
            m30 m30VarA = n30.a(this, i);
            this.r = m30VarA;
            this.A.a = m30VarA;
            this.p = i;
            l0();
        }
    }

    @Override // x.ia0
    public final PointF a(int i) {
        if (v() == 0) {
            return null;
        }
        int i2 = (i < x90.H(u(0))) != this.u ? -1 : 1;
        return this.p == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    public void a1(boolean z) {
        c(null);
        if (this.v == z) {
            return;
        }
        this.v = z;
        l0();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0193  */
    /* JADX WARN: Code duplicated, block: B:110:0x01be  */
    /* JADX WARN: Code duplicated, block: B:113:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:115:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:117:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:118:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:119:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:121:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:122:0x0212  */
    /* JADX WARN: Code duplicated, block: B:124:0x0227  */
    /* JADX WARN: Code duplicated, block: B:126:0x0232  */
    /* JADX WARN: Code duplicated, block: B:134:0x0258  */
    /* JADX WARN: Code duplicated, block: B:135:0x025f  */
    /* JADX WARN: Code duplicated, block: B:137:0x0268  */
    /* JADX WARN: Code duplicated, block: B:139:0x026f  */
    /* JADX WARN: Code duplicated, block: B:140:0x0275  */
    /* JADX WARN: Code duplicated, block: B:184:0x0322  */
    /* JADX WARN: Code duplicated, block: B:94:0x017c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0180  */
    @Override // x.x90
    public void b0(ea0 ea0Var, ja0 ja0Var) {
        View focusedChild;
        int iB;
        RecyclerView recyclerView;
        View focusedChild2;
        View viewN0;
        int iF;
        y90 y90Var;
        int i;
        int iF2;
        int i2;
        int iE;
        int i3;
        int i4;
        int iF3;
        int i5;
        boolean z;
        int i6;
        int i7;
        List list;
        int i8;
        int i9;
        int iO0;
        int i10;
        int i11;
        View viewQ;
        int iD;
        int iE2;
        int i12;
        int i13 = -1;
        if (!(this.z == null && this.f6x == -1) && ja0Var.b() == 0) {
            g0(ea0Var);
            return;
        }
        pt ptVar = this.z;
        if (ptVar != null && (i12 = ptVar.f) >= 0) {
            this.f6x = i12;
        }
        G0();
        this.q.a = false;
        X0();
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 == null || (focusedChild = recyclerView2.getFocusedChild()) == null || this.a.j(focusedChild)) {
            focusedChild = null;
        }
        nt ntVar = this.A;
        if (!ntVar.e || this.f6x != -1 || this.z != null) {
            ntVar.d();
            ntVar.d = this.u ^ this.v;
            if (ja0Var.g || (i = this.f6x) == -1) {
                if (v() != 0) {
                    recyclerView = this.b;
                    if (recyclerView != null || (focusedChild2 = recyclerView.getFocusedChild()) == null || this.a.j(focusedChild2)) {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        y90Var = (y90) focusedChild2.getLayoutParams();
                        if (y90Var.a.j() && y90Var.a.c() >= 0 && y90Var.a.c() < ja0Var.b()) {
                            ntVar.c(focusedChild2, x90.H(focusedChild2));
                        } else if (this.s == this.v) {
                            if (ntVar.d) {
                                if (this.u) {
                                    viewN0 = N0(ea0Var, ja0Var, 0, v(), ja0Var.b());
                                } else {
                                    viewN0 = N0(ea0Var, ja0Var, v() - 1, -1, ja0Var.b());
                                }
                            } else if (this.u) {
                                viewN0 = N0(ea0Var, ja0Var, v() - 1, -1, ja0Var.b());
                            } else {
                                viewN0 = N0(ea0Var, ja0Var, 0, v(), ja0Var.b());
                            }
                            if (viewN0 != null) {
                                ntVar.b(viewN0, x90.H(viewN0));
                                if (!ja0Var.g && z0() && (this.r.d(viewN0) >= this.r.e() || this.r.b(viewN0) < this.r.f())) {
                                    if (ntVar.d) {
                                        iF = this.r.e();
                                    } else {
                                        iF = this.r.f();
                                    }
                                    ntVar.c = iF;
                                }
                            } else {
                                ntVar.a();
                                if (this.v) {
                                    iB = ja0Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                ntVar.b = iB;
                            }
                        } else {
                            ntVar.a();
                            if (this.v) {
                                iB = ja0Var.b() - 1;
                            } else {
                                iB = 0;
                            }
                            ntVar.b = iB;
                        }
                    } else if (this.s == this.v) {
                        if (ntVar.d) {
                            if (this.u) {
                                viewN0 = N0(ea0Var, ja0Var, 0, v(), ja0Var.b());
                            } else {
                                viewN0 = N0(ea0Var, ja0Var, v() - 1, -1, ja0Var.b());
                            }
                        } else if (this.u) {
                            viewN0 = N0(ea0Var, ja0Var, v() - 1, -1, ja0Var.b());
                        } else {
                            viewN0 = N0(ea0Var, ja0Var, 0, v(), ja0Var.b());
                        }
                        if (viewN0 != null) {
                            ntVar.b(viewN0, x90.H(viewN0));
                            if (!ja0Var.g) {
                                if (ntVar.d) {
                                    iF = this.r.e();
                                } else {
                                    iF = this.r.f();
                                }
                                ntVar.c = iF;
                            }
                        } else {
                            ntVar.a();
                            if (this.v) {
                                iB = ja0Var.b() - 1;
                            } else {
                                iB = 0;
                            }
                            ntVar.b = iB;
                        }
                    } else {
                        ntVar.a();
                        if (this.v) {
                            iB = ja0Var.b() - 1;
                        } else {
                            iB = 0;
                        }
                        ntVar.b = iB;
                    }
                } else {
                    ntVar.a();
                    if (this.v) {
                        iB = ja0Var.b() - 1;
                    } else {
                        iB = 0;
                    }
                    ntVar.b = iB;
                }
            } else if (i < 0 || i >= ja0Var.b()) {
                this.f6x = -1;
                this.y = Integer.MIN_VALUE;
                if (v() != 0) {
                    recyclerView = this.b;
                    if (recyclerView != null) {
                        focusedChild2 = null;
                    } else {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        y90Var = (y90) focusedChild2.getLayoutParams();
                        if (y90Var.a.j()) {
                            if (this.s == this.v) {
                                if (ntVar.d) {
                                    if (this.u) {
                                        viewN0 = N0(ea0Var, ja0Var, 0, v(), ja0Var.b());
                                    } else {
                                        viewN0 = N0(ea0Var, ja0Var, v() - 1, -1, ja0Var.b());
                                    }
                                } else if (this.u) {
                                    viewN0 = N0(ea0Var, ja0Var, v() - 1, -1, ja0Var.b());
                                } else {
                                    viewN0 = N0(ea0Var, ja0Var, 0, v(), ja0Var.b());
                                }
                                if (viewN0 != null) {
                                    ntVar.b(viewN0, x90.H(viewN0));
                                    if (!ja0Var.g) {
                                        if (ntVar.d) {
                                            iF = this.r.e();
                                        } else {
                                            iF = this.r.f();
                                        }
                                        ntVar.c = iF;
                                    }
                                } else {
                                    ntVar.a();
                                    if (this.v) {
                                        iB = ja0Var.b() - 1;
                                    } else {
                                        iB = 0;
                                    }
                                    ntVar.b = iB;
                                }
                            } else {
                                ntVar.a();
                                if (this.v) {
                                    iB = ja0Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                ntVar.b = iB;
                            }
                        } else if (this.s == this.v) {
                            if (ntVar.d) {
                                if (this.u) {
                                    viewN0 = N0(ea0Var, ja0Var, 0, v(), ja0Var.b());
                                } else {
                                    viewN0 = N0(ea0Var, ja0Var, v() - 1, -1, ja0Var.b());
                                }
                            } else if (this.u) {
                                viewN0 = N0(ea0Var, ja0Var, v() - 1, -1, ja0Var.b());
                            } else {
                                viewN0 = N0(ea0Var, ja0Var, 0, v(), ja0Var.b());
                            }
                            if (viewN0 != null) {
                                ntVar.b(viewN0, x90.H(viewN0));
                                if (!ja0Var.g) {
                                    if (ntVar.d) {
                                        iF = this.r.e();
                                    } else {
                                        iF = this.r.f();
                                    }
                                    ntVar.c = iF;
                                }
                            } else {
                                ntVar.a();
                                if (this.v) {
                                    iB = ja0Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                ntVar.b = iB;
                            }
                        } else {
                            ntVar.a();
                            if (this.v) {
                                iB = ja0Var.b() - 1;
                            } else {
                                iB = 0;
                            }
                            ntVar.b = iB;
                        }
                    } else if (this.s == this.v) {
                        if (ntVar.d) {
                            if (this.u) {
                                viewN0 = N0(ea0Var, ja0Var, 0, v(), ja0Var.b());
                            } else {
                                viewN0 = N0(ea0Var, ja0Var, v() - 1, -1, ja0Var.b());
                            }
                        } else if (this.u) {
                            viewN0 = N0(ea0Var, ja0Var, v() - 1, -1, ja0Var.b());
                        } else {
                            viewN0 = N0(ea0Var, ja0Var, 0, v(), ja0Var.b());
                        }
                        if (viewN0 != null) {
                            ntVar.b(viewN0, x90.H(viewN0));
                            if (!ja0Var.g) {
                                if (ntVar.d) {
                                    iF = this.r.e();
                                } else {
                                    iF = this.r.f();
                                }
                                ntVar.c = iF;
                            }
                        } else {
                            ntVar.a();
                            if (this.v) {
                                iB = ja0Var.b() - 1;
                            } else {
                                iB = 0;
                            }
                            ntVar.b = iB;
                        }
                    } else {
                        ntVar.a();
                        if (this.v) {
                            iB = ja0Var.b() - 1;
                        } else {
                            iB = 0;
                        }
                        ntVar.b = iB;
                    }
                } else {
                    ntVar.a();
                    if (this.v) {
                        iB = ja0Var.b() - 1;
                    } else {
                        iB = 0;
                    }
                    ntVar.b = iB;
                }
            } else {
                int i14 = this.f6x;
                ntVar.b = i14;
                pt ptVar2 = this.z;
                if (ptVar2 != null && ptVar2.f >= 0) {
                    boolean z2 = ptVar2.h;
                    ntVar.d = z2;
                    if (z2) {
                        iE = this.r.e();
                        i3 = this.z.g;
                        i4 = iE - i3;
                        ntVar.c = i4;
                    } else {
                        iF2 = this.r.f();
                        i2 = this.z.g;
                        i4 = iF2 + i2;
                        ntVar.c = i4;
                    }
                } else if (this.y == Integer.MIN_VALUE) {
                    View viewQ2 = q(i14);
                    if (viewQ2 != null) {
                        if (this.r.c(viewQ2) <= this.r.g()) {
                            if (this.r.d(viewQ2) - this.r.f() < 0) {
                                ntVar.c = this.r.f();
                                ntVar.d = false;
                            } else if (this.r.e() - this.r.b(viewQ2) < 0) {
                                ntVar.c = this.r.e();
                                ntVar.d = true;
                            } else {
                                ntVar.c = ntVar.d ? this.r.h() + this.r.b(viewQ2) : this.r.d(viewQ2);
                            }
                        }
                    } else if (v() > 0) {
                        ntVar.d = (this.f6x < x90.H(u(0))) == this.u;
                    }
                    ntVar.a();
                } else {
                    boolean z3 = this.u;
                    ntVar.d = z3;
                    if (z3) {
                        iE = this.r.e();
                        i3 = this.y;
                        i4 = iE - i3;
                        ntVar.c = i4;
                    } else {
                        iF2 = this.r.f();
                        i2 = this.y;
                        i4 = iF2 + i2;
                        ntVar.c = i4;
                    }
                }
            }
            ntVar.e = true;
        } else if (focusedChild != null && (this.r.d(focusedChild) >= this.r.e() || this.r.b(focusedChild) <= this.r.f())) {
            ntVar.c(focusedChild, x90.H(focusedChild));
        }
        ot otVar = this.q;
        otVar.f = otVar.j >= 0 ? 1 : -1;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        A0(ja0Var, iArr);
        int iF4 = this.r.f() + Math.max(0, iArr[0]);
        int iMax = Math.max(0, iArr[1]);
        m30 m30Var = this.r;
        int i15 = m30Var.d;
        x90 x90Var = m30Var.a;
        switch (i15) {
            case 0:
                iF3 = x90Var.F();
                break;
            default:
                iF3 = x90Var.D();
                break;
        }
        int i16 = iF3 + iMax;
        if (ja0Var.g && (i11 = this.f6x) != -1 && this.y != Integer.MIN_VALUE && (viewQ = q(i11)) != null) {
            if (this.u) {
                iE2 = this.r.e() - this.r.b(viewQ);
                iD = this.y;
            } else {
                iD = this.r.d(viewQ) - this.r.f();
                iE2 = this.y;
            }
            int i17 = iE2 - iD;
            if (i17 > 0) {
                iF4 += i17;
            } else {
                i16 -= i17;
            }
        }
        if (!ntVar.d ? !this.u : this.u) {
            i13 = 1;
        }
        U0(ea0Var, ja0Var, ntVar, i13);
        p(ea0Var);
        ot otVar2 = this.q;
        m30 m30Var2 = this.r;
        int i18 = m30Var2.d;
        x90 x90Var2 = m30Var2.a;
        switch (i18) {
            case 0:
                i5 = x90Var2.l;
                break;
            default:
                i5 = x90Var2.m;
                break;
        }
        if (i5 == 0) {
            switch (i18) {
                case 0:
                    i10 = x90Var2.n;
                    break;
                default:
                    i10 = x90Var2.o;
                    break;
            }
            if (i10 == 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        otVar2.l = z;
        otVar2.getClass();
        this.q.i = 0;
        if (ntVar.d) {
            d1(ntVar.b, ntVar.c);
            ot otVar3 = this.q;
            otVar3.h = iF4;
            H0(ea0Var, otVar3, ja0Var, false);
            ot otVar4 = this.q;
            i7 = otVar4.b;
            int i19 = otVar4.d;
            int i20 = otVar4.c;
            if (i20 > 0) {
                i16 += i20;
            }
            c1(ntVar.b, ntVar.c);
            ot otVar5 = this.q;
            otVar5.h = i16;
            otVar5.d += otVar5.e;
            H0(ea0Var, otVar5, ja0Var, false);
            ot otVar6 = this.q;
            i6 = otVar6.b;
            int i21 = otVar6.c;
            if (i21 > 0) {
                d1(i19, i7);
                ot otVar7 = this.q;
                otVar7.h = i21;
                H0(ea0Var, otVar7, ja0Var, false);
                i7 = this.q.b;
            }
        } else {
            c1(ntVar.b, ntVar.c);
            ot otVar8 = this.q;
            otVar8.h = i16;
            H0(ea0Var, otVar8, ja0Var, false);
            ot otVar9 = this.q;
            i6 = otVar9.b;
            int i22 = otVar9.d;
            int i23 = otVar9.c;
            if (i23 > 0) {
                iF4 += i23;
            }
            d1(ntVar.b, ntVar.c);
            ot otVar10 = this.q;
            otVar10.h = iF4;
            otVar10.d += otVar10.e;
            H0(ea0Var, otVar10, ja0Var, false);
            ot otVar11 = this.q;
            i7 = otVar11.b;
            int i24 = otVar11.c;
            if (i24 > 0) {
                c1(i22, i6);
                ot otVar12 = this.q;
                otVar12.h = i24;
                H0(ea0Var, otVar12, ja0Var, false);
                i6 = this.q.b;
            }
        }
        if (v() > 0) {
            if (this.u ^ this.v) {
                int iO1 = O0(i6, ea0Var, ja0Var, true);
                i8 = i7 + iO1;
                i9 = i6 + iO1;
                iO0 = P0(i8, ea0Var, ja0Var, false);
            } else {
                int iP0 = P0(i7, ea0Var, ja0Var, true);
                i8 = i7 + iP0;
                i9 = i6 + iP0;
                iO0 = O0(i9, ea0Var, ja0Var, false);
            }
            i7 = i8 + iO0;
            i6 = i9 + iO0;
        }
        if (ja0Var.k && v() != 0 && !ja0Var.g && z0()) {
            List list2 = ea0Var.d;
            int size = list2.size();
            int iH = x90.H(u(0));
            int iC = 0;
            int iC2 = 0;
            for (int i25 = 0; i25 < size; i25++) {
                ma0 ma0Var = (ma0) list2.get(i25);
                if (!ma0Var.j()) {
                    boolean z4 = ma0Var.c() < iH;
                    boolean z5 = this.u;
                    View view = ma0Var.a;
                    if (z4 != z5) {
                        iC += this.r.c(view);
                    } else {
                        iC2 += this.r.c(view);
                    }
                }
            }
            this.q.k = list2;
            if (iC > 0) {
                d1(x90.H(R0()), i7);
                ot otVar13 = this.q;
                otVar13.h = iC;
                otVar13.c = 0;
                otVar13.a(null);
                H0(ea0Var, this.q, ja0Var, false);
            }
            if (iC2 > 0) {
                c1(x90.H(Q0()), i6);
                ot otVar14 = this.q;
                otVar14.h = iC2;
                otVar14.c = 0;
                list = null;
                otVar14.a(null);
                H0(ea0Var, this.q, ja0Var, false);
            } else {
                list = null;
            }
            this.q.k = list;
        }
        if (ja0Var.g) {
            ntVar.d();
        } else {
            m30 m30Var3 = this.r;
            m30Var3.b = m30Var3.g();
        }
        this.s = this.v;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    public final void b1(int i, int i2, boolean z, ja0 ja0Var) {
        int i3;
        boolean z2;
        int iF;
        int iF2;
        int i4;
        ot otVar = this.q;
        m30 m30Var = this.r;
        int i5 = m30Var.d;
        x90 x90Var = m30Var.a;
        switch (i5) {
            case 0:
                i3 = x90Var.l;
                break;
            default:
                i3 = x90Var.m;
                break;
        }
        if (i3 == 0) {
            switch (i5) {
                case 0:
                    i4 = x90Var.n;
                    break;
                default:
                    i4 = x90Var.o;
                    break;
            }
            if (i4 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        otVar.l = z2;
        otVar.f = i;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        A0(ja0Var, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z3 = i == 1;
        ot otVar2 = this.q;
        int i6 = z3 ? iMax2 : iMax;
        otVar2.h = i6;
        if (!z3) {
            iMax = iMax2;
        }
        otVar2.i = iMax;
        if (z3) {
            m30 m30Var2 = this.r;
            int i7 = m30Var2.d;
            x90 x90Var2 = m30Var2.a;
            switch (i7) {
                case 0:
                    iF2 = x90Var2.F();
                    break;
                default:
                    iF2 = x90Var2.D();
                    break;
            }
            otVar2.h = iF2 + i6;
            View viewQ0 = Q0();
            ot otVar3 = this.q;
            otVar3.e = this.u ? -1 : 1;
            int iH = x90.H(viewQ0);
            ot otVar4 = this.q;
            otVar3.d = iH + otVar4.e;
            otVar4.b = this.r.b(viewQ0);
            iF = this.r.b(viewQ0) - this.r.e();
        } else {
            View viewR0 = R0();
            ot otVar5 = this.q;
            otVar5.h = this.r.f() + otVar5.h;
            ot otVar6 = this.q;
            otVar6.e = this.u ? 1 : -1;
            int iH2 = x90.H(viewR0);
            ot otVar7 = this.q;
            otVar6.d = iH2 + otVar7.e;
            otVar7.b = this.r.d(viewR0);
            iF = (-this.r.d(viewR0)) + this.r.f();
        }
        ot otVar8 = this.q;
        otVar8.c = i2;
        if (z) {
            otVar8.c = i2 - iF;
        }
        otVar8.g = iF;
    }

    @Override // x.x90
    public final void c(String str) {
        if (this.z == null) {
            super.c(str);
        }
    }

    @Override // x.x90
    public void c0(ja0 ja0Var) {
        this.z = null;
        this.f6x = -1;
        this.y = Integer.MIN_VALUE;
        this.A.d();
    }

    public final void c1(int i, int i2) {
        this.q.c = this.r.e() - i2;
        ot otVar = this.q;
        otVar.e = this.u ? -1 : 1;
        otVar.d = i;
        otVar.f = 1;
        otVar.b = i2;
        otVar.g = Integer.MIN_VALUE;
    }

    @Override // x.x90
    public final boolean d() {
        return this.p == 0;
    }

    @Override // x.x90
    public final void d0(Parcelable parcelable) {
        if (parcelable instanceof pt) {
            this.z = (pt) parcelable;
            l0();
        }
    }

    public final void d1(int i, int i2) {
        this.q.c = i2 - this.r.f();
        ot otVar = this.q;
        otVar.d = i;
        otVar.e = this.u ? 1 : -1;
        otVar.f = -1;
        otVar.b = i2;
        otVar.g = Integer.MIN_VALUE;
    }

    @Override // x.x90
    public final boolean e() {
        return this.p == 1;
    }

    @Override // x.x90
    public final Parcelable e0() {
        pt ptVar = this.z;
        if (ptVar != null) {
            pt ptVar2 = new pt();
            ptVar2.f = ptVar.f;
            ptVar2.g = ptVar.g;
            ptVar2.h = ptVar.h;
            return ptVar2;
        }
        pt ptVar3 = new pt();
        if (v() > 0) {
            G0();
            boolean z = this.s ^ this.u;
            ptVar3.h = z;
            if (z) {
                View viewQ0 = Q0();
                ptVar3.g = this.r.e() - this.r.b(viewQ0);
                ptVar3.f = x90.H(viewQ0);
            } else {
                View viewR0 = R0();
                ptVar3.f = x90.H(viewR0);
                ptVar3.g = this.r.d(viewR0) - this.r.f();
            }
        } else {
            ptVar3.f = -1;
        }
        return ptVar3;
    }

    @Override // x.x90
    public final void h(int i, int i2, ja0 ja0Var, hp hpVar) {
        if (this.p != 0) {
            i = i2;
        }
        if (v() == 0 || i == 0) {
            return;
        }
        G0();
        b1(i > 0 ? 1 : -1, Math.abs(i), true, ja0Var);
        B0(ja0Var, this.q, hpVar);
    }

    @Override // x.x90
    public final void i(int i, hp hpVar) {
        boolean z;
        int i2;
        pt ptVar = this.z;
        if (ptVar == null || (i2 = ptVar.f) < 0) {
            X0();
            z = this.u;
            i2 = this.f6x;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            z = ptVar.h;
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.C && i2 >= 0 && i2 < i; i4++) {
            hpVar.a(i2, 0);
            i2 += i3;
        }
    }

    @Override // x.x90
    public final int j(ja0 ja0Var) {
        return C0(ja0Var);
    }

    @Override // x.x90
    public int k(ja0 ja0Var) {
        return D0(ja0Var);
    }

    @Override // x.x90
    public int l(ja0 ja0Var) {
        return E0(ja0Var);
    }

    @Override // x.x90
    public final int m(ja0 ja0Var) {
        return C0(ja0Var);
    }

    @Override // x.x90
    public int m0(int i, ea0 ea0Var, ja0 ja0Var) {
        if (this.p == 1) {
            return 0;
        }
        return Y0(i, ea0Var, ja0Var);
    }

    @Override // x.x90
    public int n(ja0 ja0Var) {
        return D0(ja0Var);
    }

    @Override // x.x90
    public final void n0(int i) {
        this.f6x = i;
        this.y = Integer.MIN_VALUE;
        pt ptVar = this.z;
        if (ptVar != null) {
            ptVar.f = -1;
        }
        l0();
    }

    @Override // x.x90
    public int o(ja0 ja0Var) {
        return E0(ja0Var);
    }

    @Override // x.x90
    public int o0(int i, ea0 ea0Var, ja0 ja0Var) {
        if (this.p == 0) {
            return 0;
        }
        return Y0(i, ea0Var, ja0Var);
    }

    @Override // x.x90
    public final View q(int i) {
        int iV = v();
        if (iV == 0) {
            return null;
        }
        int iH = i - x90.H(u(0));
        if (iH >= 0 && iH < iV) {
            View viewU = u(iH);
            if (x90.H(viewU) == i) {
                return viewU;
            }
        }
        return super.q(i);
    }

    @Override // x.x90
    public y90 r() {
        return new y90(-2, -2);
    }

    @Override // x.x90
    public final boolean v0() {
        if (this.m == 1073741824 || this.l == 1073741824) {
            return false;
        }
        int iV = v();
        for (int i = 0; i < iV; i++) {
            ViewGroup.LayoutParams layoutParams = u(i).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                return true;
            }
        }
        return false;
    }

    @Override // x.x90
    public void x0(RecyclerView recyclerView, int i) {
        rt rtVar = new rt(recyclerView.getContext());
        rtVar.a = i;
        y0(rtVar);
    }

    @Override // x.x90
    public boolean z0() {
        return this.z == null && this.s == this.v;
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.p = 1;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.f6x = -1;
        this.y = Integer.MIN_VALUE;
        this.z = null;
        this.A = new nt();
        this.B = new b70();
        this.C = 2;
        this.D = new int[2];
        w90 w90VarI = x90.I(context, attributeSet, i, i2);
        Z0(w90VarI.a);
        boolean z = w90VarI.c;
        c(null);
        if (z != this.t) {
            this.t = z;
            l0();
        }
        a1(w90VarI.d);
    }
}
