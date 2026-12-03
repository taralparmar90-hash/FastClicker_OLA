package x;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ol extends dq {
    public int A0;
    public n8 B0;
    public md C0;
    public int D0;
    public int E0;
    public int F0;
    public int G0;
    public int H0;
    public int I0;
    public float J0;
    public float K0;
    public float L0;
    public float M0;
    public float N0;
    public float O0;
    public int P0;
    public int Q0;
    public int R0;
    public int S0;
    public int T0;
    public int U0;
    public int V0;
    public ArrayList W0;
    public xd[] X0;
    public xd[] Y0;
    public int[] Z0;
    public xd[] a1;
    public int b1;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public int w0;
    public int x0;
    public boolean y0;
    public int z0;

    public final int T(int i, xd xdVar) {
        if (xdVar == null) {
            return 0;
        }
        int[] iArr = xdVar.p0;
        if (iArr[1] == 3) {
            int i2 = xdVar.s;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (xdVar.z * i);
                if (i3 != xdVar.l()) {
                    xdVar.g = true;
                    V(xdVar, iArr[0], xdVar.r(), 1, i3);
                }
                return i3;
            }
            if (i2 == 1) {
                return xdVar.l();
            }
            if (i2 == 3) {
                return (int) ((xdVar.r() * xdVar.W) + 0.5f);
            }
        }
        return xdVar.l();
    }

    public final int U(int i, xd xdVar) {
        if (xdVar == null) {
            return 0;
        }
        int[] iArr = xdVar.p0;
        if (iArr[0] == 3) {
            int i2 = xdVar.r;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (xdVar.w * i);
                if (i3 != xdVar.r()) {
                    xdVar.g = true;
                    V(xdVar, 1, i3, iArr[1], xdVar.l());
                }
                return i3;
            }
            if (i2 == 1) {
                return xdVar.r();
            }
            if (i2 == 3) {
                return (int) ((xdVar.l() * xdVar.W) + 0.5f);
            }
        }
        return xdVar.r();
    }

    public final void V(xd xdVar, int i, int i2, int i3, int i4) {
        md mdVar;
        xd xdVar2;
        while (true) {
            mdVar = this.C0;
            if (mdVar != null || (xdVar2 = this.T) == null) {
                break;
            } else {
                this.C0 = ((yd) xdVar2).u0;
            }
        }
        n8 n8Var = this.B0;
        n8Var.a = i;
        n8Var.b = i3;
        n8Var.c = i2;
        n8Var.d = i4;
        mdVar.b(xdVar, n8Var);
        xdVar.P(this.B0.e);
        xdVar.M(this.B0.f);
        n8 n8Var2 = this.B0;
        xdVar.E = n8Var2.h;
        xdVar.J(n8Var2.g);
    }

    @Override // x.dq, x.bq
    public final void a() {
        for (int i = 0; i < this.r0; i++) {
            xd xdVar = this.q0[i];
            if (xdVar != null) {
                xdVar.F = true;
            }
        }
    }

    @Override // x.xd
    public final void c(st stVar, boolean z) {
        xd xdVar;
        float f;
        int i;
        super.c(stVar, z);
        xd xdVar2 = this.T;
        boolean z2 = xdVar2 != null && ((yd) xdVar2).v0;
        int i2 = this.T0;
        ArrayList arrayList = this.W0;
        if (i2 != 0) {
            if (i2 == 1) {
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    ((nl) arrayList.get(i3)).b(i3, z2, i3 == size + (-1));
                    i3++;
                }
            } else if (i2 != 2) {
                if (i2 == 3) {
                    int size2 = arrayList.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        ((nl) arrayList.get(i4)).b(i4, z2, i4 == size2 + (-1));
                        i4++;
                    }
                }
            } else if (this.Z0 != null && this.Y0 != null && this.X0 != null) {
                for (int i5 = 0; i5 < this.b1; i5++) {
                    this.a1[i5].E();
                }
                int[] iArr = this.Z0;
                int i6 = iArr[0];
                int i7 = iArr[1];
                float f2 = this.J0;
                xd xdVar3 = null;
                int i8 = 0;
                while (i8 < i6) {
                    if (z2) {
                        i = (i6 - i8) - 1;
                        f = 1.0f - this.J0;
                    } else {
                        f = f2;
                        i = i8;
                    }
                    xd xdVar4 = this.Y0[i];
                    if (xdVar4 != null && xdVar4.g0 != 8) {
                        hd hdVar = xdVar4.I;
                        if (i8 == 0) {
                            xdVar4.g(hdVar, this.I, this.w0);
                            xdVar4.i0 = this.D0;
                            xdVar4.d0 = f;
                        }
                        if (i8 == i6 - 1) {
                            xdVar4.g(xdVar4.K, this.K, this.x0);
                        }
                        if (i8 > 0 && xdVar3 != null) {
                            int i9 = this.P0;
                            hd hdVar2 = xdVar3.K;
                            xdVar4.g(hdVar, hdVar2, i9);
                            xdVar3.g(hdVar2, hdVar, 0);
                        }
                        xdVar3 = xdVar4;
                    }
                    i8++;
                    f2 = f;
                }
                for (int i10 = 0; i10 < i7; i10++) {
                    xd xdVar5 = this.X0[i10];
                    if (xdVar5 != null && xdVar5.g0 != 8) {
                        hd hdVar3 = xdVar5.J;
                        if (i10 == 0) {
                            xdVar5.g(hdVar3, this.J, this.s0);
                            xdVar5.j0 = this.E0;
                            xdVar5.e0 = this.K0;
                        }
                        if (i10 == i7 - 1) {
                            xdVar5.g(xdVar5.L, this.L, this.t0);
                        }
                        if (i10 > 0 && xdVar3 != null) {
                            int i11 = this.Q0;
                            hd hdVar4 = xdVar3.L;
                            xdVar5.g(hdVar3, hdVar4, i11);
                            xdVar3.g(hdVar4, hdVar3, 0);
                        }
                        xdVar3 = xdVar5;
                    }
                }
                for (int i12 = 0; i12 < i6; i12++) {
                    for (int i13 = 0; i13 < i7; i13++) {
                        int i14 = (i13 * i6) + i12;
                        if (this.V0 == 1) {
                            i14 = (i12 * i7) + i13;
                        }
                        xd[] xdVarArr = this.a1;
                        if (i14 < xdVarArr.length && (xdVar = xdVarArr[i14]) != null && xdVar.g0 != 8) {
                            xd xdVar6 = this.Y0[i12];
                            xd xdVar7 = this.X0[i13];
                            if (xdVar != xdVar6) {
                                xdVar.g(xdVar.I, xdVar6.I, 0);
                                xdVar.g(xdVar.K, xdVar6.K, 0);
                            }
                            if (xdVar != xdVar7) {
                                xdVar.g(xdVar.J, xdVar7.J, 0);
                                xdVar.g(xdVar.L, xdVar7.L, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((nl) arrayList.get(0)).b(0, z2, true);
        }
        this.y0 = false;
    }
}
