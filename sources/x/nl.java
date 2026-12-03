package x;

/* JADX INFO: loaded from: classes.dex */
public final class nl {
    public int a;
    public hd d;
    public hd e;
    public hd f;
    public hd g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int q;
    public final /* synthetic */ ol r;
    public xd b = null;
    public int c = 0;
    public int l = 0;
    public int m = 0;
    public int n = 0;
    public int o = 0;
    public int p = 0;

    public nl(ol olVar, int i, hd hdVar, hd hdVar2, hd hdVar3, hd hdVar4, int i2) {
        this.r = olVar;
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.q = 0;
        this.a = i;
        this.d = hdVar;
        this.e = hdVar2;
        this.f = hdVar3;
        this.g = hdVar4;
        this.h = olVar.w0;
        this.i = olVar.s0;
        this.j = olVar.x0;
        this.k = olVar.t0;
        this.q = i2;
    }

    public final void a(xd xdVar) {
        int i = this.a;
        ol olVar = this.r;
        if (i == 0) {
            int iU = olVar.U(this.q, xdVar);
            if (xdVar.p0[0] == 3) {
                this.p++;
                iU = 0;
            }
            this.l = iU + (xdVar.g0 != 8 ? olVar.P0 : 0) + this.l;
            int iT = olVar.T(this.q, xdVar);
            if (this.b == null || this.c < iT) {
                this.b = xdVar;
                this.c = iT;
                this.m = iT;
            }
        } else {
            int iU2 = olVar.U(this.q, xdVar);
            int iT2 = olVar.T(this.q, xdVar);
            if (xdVar.p0[1] == 3) {
                this.p++;
                iT2 = 0;
            }
            this.m = iT2 + (xdVar.g0 != 8 ? olVar.Q0 : 0) + this.m;
            if (this.b == null || this.c < iU2) {
                this.b = xdVar;
                this.c = iU2;
                this.l = iU2;
            }
        }
        this.o++;
    }

    public final void b(int i, boolean z, boolean z2) {
        ol olVar;
        int i2;
        int i3;
        int i4;
        int i5;
        xd xdVar;
        char c;
        int i6;
        int i7;
        float f;
        int i8;
        int i9;
        int i10 = this.o;
        int i11 = 0;
        while (true) {
            olVar = this.r;
            if (i11 >= i10 || (i9 = this.n + i11) >= olVar.b1) {
                break;
            }
            xd xdVar2 = olVar.a1[i9];
            if (xdVar2 != null) {
                xdVar2.E();
            }
            i11++;
        }
        if (i10 == 0 || this.b == null) {
            return;
        }
        boolean z3 = z2 && i == 0;
        int i12 = -1;
        int i13 = -1;
        for (int i14 = 0; i14 < i10; i14++) {
            int i15 = this.n + (z ? (i10 - 1) - i14 : i14);
            if (i15 >= olVar.b1) {
                break;
            }
            xd xdVar3 = olVar.a1[i15];
            if (xdVar3 != null && xdVar3.g0 == 0) {
                if (i12 == -1) {
                    i12 = i14;
                }
                i13 = i14;
            }
        }
        if (this.a != 0) {
            xd xdVar4 = this.b;
            xdVar4.i0 = olVar.D0;
            int i16 = this.h;
            if (i > 0) {
                i16 += olVar.P0;
            }
            hd hdVar = xdVar4.I;
            hd hdVar2 = xdVar4.K;
            if (z) {
                hdVar2.a(this.f, i16);
                if (z2) {
                    hdVar.a(this.d, this.j);
                }
                if (i > 0) {
                    this.f.d.I.a(hdVar2, 0);
                }
            } else {
                hdVar.a(this.d, i16);
                if (z2) {
                    hdVar2.a(this.f, this.j);
                }
                if (i > 0) {
                    this.d.d.K.a(hdVar, 0);
                }
            }
            xd xdVar5 = null;
            for (int i17 = 0; i17 < i10; i17++) {
                int i18 = this.n + i17;
                if (i18 >= olVar.b1) {
                    return;
                }
                xd xdVar6 = olVar.a1[i18];
                if (xdVar6 != null) {
                    hd hdVar3 = xdVar6.J;
                    if (i17 == 0) {
                        xdVar6.g(hdVar3, this.e, this.i);
                        int i19 = olVar.E0;
                        float f2 = olVar.K0;
                        if (this.n == 0) {
                            i5 = olVar.G0;
                            i4 = -1;
                            if (i5 != -1) {
                                f2 = olVar.M0;
                            }
                            xdVar6.j0 = i5;
                            xdVar6.e0 = f2;
                        } else {
                            i4 = -1;
                        }
                        if (!z2 || (i5 = olVar.I0) == i4) {
                            i5 = i19;
                        } else {
                            f2 = olVar.O0;
                        }
                        xdVar6.j0 = i5;
                        xdVar6.e0 = f2;
                    }
                    if (i17 == i10 - 1) {
                        xdVar6.g(xdVar6.L, this.g, this.k);
                    }
                    if (xdVar5 != null) {
                        int i20 = olVar.Q0;
                        hd hdVar4 = xdVar5.L;
                        hdVar3.a(hdVar4, i20);
                        if (i17 == i12) {
                            int i21 = this.i;
                            if (hdVar3.h()) {
                                hdVar3.h = i21;
                            }
                        }
                        hdVar4.a(hdVar3, 0);
                        if (i17 == i13 + 1) {
                            int i22 = this.k;
                            if (hdVar4.h()) {
                                hdVar4.h = i22;
                            }
                        }
                    }
                    if (xdVar6 != xdVar4) {
                        hd hdVar5 = xdVar6.K;
                        hd hdVar6 = xdVar6.I;
                        if (z) {
                            int i23 = olVar.R0;
                            if (i23 == 0) {
                                i3 = 0;
                            } else if (i23 == 1) {
                                hdVar6.a(hdVar, 0);
                            } else if (i23 == 2) {
                                i3 = 0;
                                hdVar6.a(hdVar, 0);
                            }
                            hdVar5.a(hdVar2, i3);
                        } else {
                            int i24 = olVar.R0;
                            if (i24 != 0) {
                                if (i24 == 1) {
                                    i2 = 0;
                                } else if (i24 == 2) {
                                    if (z3) {
                                        hdVar6.a(this.d, this.h);
                                        hdVar5.a(this.f, this.j);
                                    } else {
                                        i2 = 0;
                                        hdVar6.a(hdVar, 0);
                                    }
                                }
                                hdVar5.a(hdVar2, i2);
                            } else {
                                hdVar6.a(hdVar, 0);
                            }
                        }
                    }
                    xdVar5 = xdVar6;
                }
            }
            return;
        }
        xd xdVar7 = this.b;
        xdVar7.j0 = olVar.E0;
        int i25 = this.i;
        if (i > 0) {
            i25 += olVar.Q0;
        }
        hd hdVar7 = this.e;
        hd hdVar8 = xdVar7.J;
        hdVar8.a(hdVar7, i25);
        hd hdVar9 = xdVar7.L;
        if (z2) {
            hdVar9.a(this.g, this.k);
        }
        if (i > 0) {
            this.e.d.L.a(hdVar8, 0);
        }
        if (olVar.S0 != 3 || xdVar7.E) {
            xdVar = xdVar7;
            break;
        }
        int i26 = 0;
        while (true) {
            if (i26 < i10) {
                int i27 = this.n + (z ? (i10 - 1) - i26 : i26);
                if (i27 < olVar.b1) {
                    xdVar = olVar.a1[i27];
                    if (xdVar.E) {
                        break;
                    } else {
                        i26++;
                    }
                }
            }
            xdVar = xdVar7;
            break;
        }
        int i28 = 0;
        xd xdVar8 = null;
        while (i28 < i10) {
            int i29 = z ? (i10 - 1) - i28 : i28;
            int i30 = this.n + i29;
            if (i30 >= olVar.b1) {
                return;
            }
            xd xdVar9 = olVar.a1[i30];
            if (xdVar9 == null) {
                i10 = i10;
                c = 3;
            } else {
                hd hdVar10 = xdVar9.I;
                if (i28 == 0) {
                    xdVar9.g(hdVar10, this.d, this.h);
                }
                if (i29 == 0) {
                    int i31 = olVar.D0;
                    float f3 = z ? 1.0f - olVar.J0 : olVar.J0;
                    if (this.n == 0 && (i8 = olVar.F0) != -1) {
                        f = z ? 1.0f - olVar.L0 : olVar.L0;
                        i7 = i8;
                    } else if (!z2 || (i7 = olVar.H0) == -1) {
                        i7 = i31;
                        f = f3;
                    } else {
                        f = z ? 1.0f - olVar.N0 : olVar.N0;
                    }
                    xdVar9.i0 = i7;
                    xdVar9.d0 = f;
                }
                if (i28 == i10 - 1) {
                    xdVar9.g(xdVar9.K, this.f, this.j);
                }
                if (xdVar8 != null) {
                    int i32 = olVar.P0;
                    hd hdVar11 = xdVar8.K;
                    hdVar10.a(hdVar11, i32);
                    if (i28 == i12) {
                        int i33 = this.h;
                        if (hdVar10.h()) {
                            hdVar10.h = i33;
                        }
                    }
                    hdVar11.a(hdVar10, 0);
                    if (i28 == i13 + 1) {
                        int i34 = this.j;
                        if (hdVar11.h()) {
                            hdVar11.h = i34;
                        }
                    }
                }
                if (xdVar9 != xdVar7) {
                    int i35 = olVar.S0;
                    c = 3;
                    if (i35 == 3 && xdVar.E && xdVar9 != xdVar && xdVar9.E) {
                        xdVar9.M.a(xdVar.M, 0);
                    } else {
                        hd hdVar12 = xdVar9.J;
                        if (i35 != 0) {
                            hd hdVar13 = xdVar9.L;
                            if (i35 == 1) {
                                i6 = 0;
                            } else if (z3) {
                                hdVar12.a(this.e, this.i);
                                hdVar13.a(this.g, this.k);
                            } else {
                                i6 = 0;
                                hdVar12.a(hdVar8, 0);
                            }
                            hdVar13.a(hdVar9, i6);
                        } else {
                            hdVar12.a(hdVar8, 0);
                        }
                    }
                } else {
                    c = 3;
                }
                xdVar8 = xdVar9;
            }
            i28++;
            i10 = i10;
        }
    }

    public final int c() {
        return this.a == 1 ? this.m - this.r.Q0 : this.m;
    }

    public final int d() {
        return this.a == 0 ? this.l - this.r.P0 : this.l;
    }

    public final void e(int i) {
        ol olVar;
        int i2;
        int i3;
        int iR;
        int iL;
        int i4 = this.p;
        if (i4 == 0) {
            return;
        }
        int i5 = this.o;
        int i6 = i / i4;
        int i7 = 0;
        while (true) {
            olVar = this.r;
            if (i7 >= i5 || (i2 = this.n + i7) >= olVar.b1) {
                break;
            }
            xd xdVar = olVar.a1[i2];
            int i8 = 1;
            if (this.a == 0) {
                if (xdVar != null) {
                    int[] iArr = xdVar.p0;
                    if (iArr[0] == 3 && xdVar.r == 0) {
                        int i9 = iArr[1];
                        i3 = 1;
                        iR = i6;
                        i8 = i9;
                        iL = xdVar.l();
                        olVar.V(xdVar, i3, iR, i8, iL);
                    }
                }
            } else if (xdVar != null) {
                int[] iArr2 = xdVar.p0;
                if (iArr2[1] == 3 && xdVar.s == 0) {
                    i3 = iArr2[0];
                    iR = xdVar.r();
                    iL = i6;
                    olVar.V(xdVar, i3, iR, i8, iL);
                }
            }
            i7++;
        }
        this.l = 0;
        this.m = 0;
        this.b = null;
        this.c = 0;
        int i10 = this.o;
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = this.n + i11;
            if (i12 >= olVar.b1) {
                return;
            }
            xd xdVar2 = olVar.a1[i12];
            if (this.a == 0) {
                int iR2 = xdVar2.r();
                int i13 = olVar.P0;
                if (xdVar2.g0 == 8) {
                    i13 = 0;
                }
                this.l = iR2 + i13 + this.l;
                int iT = olVar.T(this.q, xdVar2);
                if (this.b == null || this.c < iT) {
                    this.b = xdVar2;
                    this.c = iT;
                    this.m = iT;
                }
            } else {
                int iU = olVar.U(this.q, xdVar2);
                int iT2 = olVar.T(this.q, xdVar2);
                int i14 = olVar.Q0;
                if (xdVar2.g0 == 8) {
                    i14 = 0;
                }
                this.m = iT2 + i14 + this.m;
                if (this.b == null || this.c < iU) {
                    this.b = xdVar2;
                    this.c = iU;
                    this.l = iU;
                }
            }
        }
    }

    public final void f(int i, hd hdVar, hd hdVar2, hd hdVar3, hd hdVar4, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.d = hdVar;
        this.e = hdVar2;
        this.f = hdVar3;
        this.g = hdVar4;
        this.h = i2;
        this.i = i3;
        this.j = i4;
        this.k = i5;
        this.q = i6;
    }
}
