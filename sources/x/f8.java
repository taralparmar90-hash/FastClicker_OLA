package x;

/* JADX INFO: loaded from: classes.dex */
public final class f8 extends dq {
    public int s0;
    public boolean t0;
    public int u0;
    public boolean v0;

    @Override // x.xd
    public final boolean B() {
        return this.v0;
    }

    @Override // x.xd
    public final boolean C() {
        return this.v0;
    }

    public final boolean T() {
        int i;
        hd hdVarJ;
        hd hdVarJ2;
        hd hdVarJ3;
        int i2;
        int i3;
        boolean z = true;
        int i4 = 0;
        while (true) {
            i = this.r0;
            if (i4 >= i) {
                break;
            }
            xd xdVar = this.q0[i4];
            if ((this.t0 || xdVar.d()) && ((((i2 = this.s0) == 0 || i2 == 1) && !xdVar.B()) || (((i3 = this.s0) == 2 || i3 == 3) && !xdVar.C()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z2 = false;
        for (int i5 = 0; i5 < this.r0; i5++) {
            xd xdVar2 = this.q0[i5];
            if (this.t0 || xdVar2.d()) {
                if (!z2) {
                    int i6 = this.s0;
                    if (i6 == 0) {
                        hdVarJ3 = xdVar2.j(2);
                    } else if (i6 == 1) {
                        hdVarJ3 = xdVar2.j(4);
                    } else if (i6 == 2) {
                        hdVarJ3 = xdVar2.j(3);
                    } else {
                        if (i6 == 3) {
                            hdVarJ3 = xdVar2.j(5);
                        }
                        z2 = true;
                    }
                    iMax = hdVarJ3.d();
                    z2 = true;
                }
                int i7 = this.s0;
                if (i7 == 0) {
                    hdVarJ2 = xdVar2.j(2);
                } else {
                    if (i7 == 1) {
                        hdVarJ = xdVar2.j(4);
                    } else if (i7 == 2) {
                        hdVarJ2 = xdVar2.j(3);
                    } else if (i7 == 3) {
                        hdVarJ = xdVar2.j(5);
                    }
                    iMax = Math.max(iMax, hdVarJ.d());
                }
                iMax = Math.min(iMax, hdVarJ2.d());
            }
        }
        int i8 = iMax + this.u0;
        int i9 = this.s0;
        if (i9 == 0 || i9 == 1) {
            K(i8, i8);
        } else {
            L(i8, i8);
        }
        this.v0 = true;
        return true;
    }

    public final int U() {
        int i = this.s0;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    @Override // x.xd
    public final void c(st stVar, boolean z) {
        boolean z2;
        uh0 uh0Var;
        hd hdVar;
        int i;
        int i2;
        uh0 uh0Var2;
        int i3;
        hd[] hdVarArr = this.Q;
        hd hdVar2 = this.I;
        hdVarArr[0] = hdVar2;
        hd hdVar3 = this.J;
        int i4 = 2;
        hdVarArr[2] = hdVar3;
        hd hdVar4 = this.K;
        hdVarArr[1] = hdVar4;
        hd hdVar5 = this.L;
        hdVarArr[3] = hdVar5;
        for (hd hdVar6 : hdVarArr) {
            hdVar6.i = stVar.k(hdVar6);
        }
        int i5 = this.s0;
        if (i5 < 0 || i5 >= 4) {
            return;
        }
        hd hdVar7 = hdVarArr[i5];
        if (!this.v0) {
            T();
        }
        if (this.v0) {
            this.v0 = false;
            int i6 = this.s0;
            if (i6 == 0 || i6 == 1) {
                stVar.d(hdVar2.i, this.Y);
                uh0Var2 = hdVar4.i;
                i3 = this.Y;
            } else {
                if (i6 != 2 && i6 != 3) {
                    return;
                }
                stVar.d(hdVar3.i, this.Z);
                uh0Var2 = hdVar5.i;
                i3 = this.Z;
            }
            stVar.d(uh0Var2, i3);
            return;
        }
        int i7 = 0;
        while (true) {
            if (i7 >= this.r0) {
                z2 = false;
                break;
            }
            xd xdVar = this.q0[i7];
            if ((this.t0 || xdVar.d()) && ((((i2 = this.s0) == 0 || i2 == 1) && xdVar.p0[0] == 3 && xdVar.I.f != null && xdVar.K.f != null) || ((i2 == 2 || i2 == 3) && xdVar.p0[1] == 3 && xdVar.J.f != null && xdVar.L.f != null))) {
                z2 = true;
                break;
            }
            i7++;
        }
        boolean z3 = hdVar2.g() || hdVar4.g();
        boolean z4 = hdVar3.g() || hdVar5.g();
        int i8 = (z2 || !(((i = this.s0) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4))))) ? 4 : 5;
        int i9 = 0;
        while (i9 < this.r0) {
            xd xdVar2 = this.q0[i9];
            if (this.t0 || xdVar2.d()) {
                uh0 uh0VarK = stVar.k(xdVar2.Q[this.s0]);
                int i10 = this.s0;
                hd hdVar8 = xdVar2.Q[i10];
                hdVar8.i = uh0VarK;
                hd hdVar9 = hdVar8.f;
                int i11 = (hdVar9 == null || hdVar9.d != this) ? 0 : hdVar8.g;
                if (i10 == 0 || i10 == i4) {
                    uh0 uh0Var3 = hdVar7.i;
                    int i12 = this.u0 - i11;
                    g7 g7VarL = stVar.l();
                    uh0 uh0VarM = stVar.m();
                    uh0VarM.i = 0;
                    g7VarL.c(uh0Var3, uh0VarK, uh0VarM, i12);
                    stVar.c(g7VarL);
                } else {
                    uh0 uh0Var4 = hdVar7.i;
                    int i13 = this.u0 + i11;
                    g7 g7VarL2 = stVar.l();
                    uh0 uh0VarM2 = stVar.m();
                    uh0VarM2.i = 0;
                    g7VarL2.b(uh0Var4, uh0VarK, uh0VarM2, i13);
                    stVar.c(g7VarL2);
                }
                stVar.e(hdVar7.i, uh0VarK, this.u0 + i11, i8);
            }
            i9++;
            i4 = 2;
        }
        int i14 = this.s0;
        if (i14 == 0) {
            stVar.e(hdVar4.i, hdVar2.i, 0, 8);
            stVar.e(hdVar2.i, this.T.K.i, 0, 4);
            uh0Var = hdVar2.i;
            hdVar = this.T.I;
        } else if (i14 == 1) {
            stVar.e(hdVar2.i, hdVar4.i, 0, 8);
            stVar.e(hdVar2.i, this.T.I.i, 0, 4);
            uh0Var = hdVar2.i;
            hdVar = this.T.K;
        } else if (i14 == 2) {
            stVar.e(hdVar5.i, hdVar3.i, 0, 8);
            stVar.e(hdVar3.i, this.T.L.i, 0, 4);
            uh0Var = hdVar3.i;
            hdVar = this.T.J;
        } else {
            if (i14 != 3) {
                return;
            }
            stVar.e(hdVar3.i, hdVar5.i, 0, 8);
            stVar.e(hdVar3.i, this.T.J.i, 0, 4);
            uh0Var = hdVar3.i;
            hdVar = this.T.L;
        }
        stVar.e(uh0Var, hdVar.i, 0, 0);
    }

    @Override // x.xd
    public final boolean d() {
        return true;
    }

    @Override // x.xd
    public final String toString() {
        String strJ = th0.j(new StringBuilder("[Barrier] "), this.h0, " {");
        for (int i = 0; i < this.r0; i++) {
            xd xdVar = this.q0[i];
            if (i > 0) {
                strJ = th0.h(strJ, ", ");
            }
            strJ = strJ + xdVar.h0;
        }
        return th0.h(strJ, "}");
    }
}
