package x;

/* JADX INFO: loaded from: classes.dex */
public final class to0 extends mr0 {
    public qg k;
    public l8 l;

    @Override // x.og
    public final void a(og ogVar) {
        float f;
        int i;
        float f2;
        if (th0.u(this.j) == 3) {
            xd xdVar = this.b;
            l(xdVar.J, xdVar.L, 1);
            return;
        }
        bh bhVar = this.e;
        if (bhVar.c && !bhVar.j && this.d == 3) {
            xd xdVar2 = this.b;
            int i2 = xdVar2.s;
            if (i2 == 2) {
                xd xdVar3 = xdVar2.T;
                if (xdVar3 != null) {
                    bh bhVar2 = xdVar3.e.e;
                    if (bhVar2.j) {
                        f = bhVar2.g * xdVar2.z;
                        i = (int) (f + 0.5f);
                        bhVar.d(i);
                    }
                }
            } else if (i2 == 3) {
                bh bhVar3 = xdVar2.d.e;
                if (bhVar3.j) {
                    int i3 = xdVar2.X;
                    if (i3 != -1) {
                        if (i3 == 0) {
                            f = bhVar3.g * xdVar2.W;
                            i = (int) (f + 0.5f);
                        } else if (i3 != 1) {
                            i = 0;
                        } else {
                            f2 = bhVar3.g;
                        }
                        bhVar.d(i);
                    } else {
                        f2 = bhVar3.g;
                    }
                    f = f2 / xdVar2.W;
                    i = (int) (f + 0.5f);
                    bhVar.d(i);
                }
            }
        }
        qg qgVar = this.h;
        if (qgVar.c) {
            qg qgVar2 = this.i;
            if (qgVar2.c) {
                if (qgVar.j && qgVar2.j && bhVar.j) {
                    return;
                }
                if (!bhVar.j && this.d == 3) {
                    xd xdVar4 = this.b;
                    if (xdVar4.r == 0 && !xdVar4.z()) {
                        qg qgVar3 = (qg) qgVar.l.get(0);
                        qg qgVar4 = (qg) qgVar2.l.get(0);
                        int i4 = qgVar3.g + qgVar.f;
                        int i5 = qgVar4.g + qgVar2.f;
                        qgVar.d(i4);
                        qgVar2.d(i5);
                        bhVar.d(i5 - i4);
                        return;
                    }
                }
                if (!bhVar.j && this.d == 3 && this.a == 1 && qgVar.l.size() > 0 && qgVar2.l.size() > 0) {
                    qg qgVar5 = (qg) qgVar.l.get(0);
                    int i6 = (((qg) qgVar2.l.get(0)).g + qgVar2.f) - (qgVar5.g + qgVar.f);
                    int i7 = bhVar.m;
                    if (i6 < i7) {
                        bhVar.d(i6);
                    } else {
                        bhVar.d(i7);
                    }
                }
                if (bhVar.j && qgVar.l.size() > 0 && qgVar2.l.size() > 0) {
                    qg qgVar6 = (qg) qgVar.l.get(0);
                    qg qgVar7 = (qg) qgVar2.l.get(0);
                    int i8 = qgVar6.g;
                    int i9 = qgVar.f + i8;
                    int i10 = qgVar7.g;
                    int i11 = qgVar2.f + i10;
                    float f3 = this.b.e0;
                    if (qgVar6 == qgVar7) {
                        f3 = 0.5f;
                    } else {
                        i8 = i9;
                        i10 = i11;
                    }
                    qgVar.d((int) ((((i10 - i8) - bhVar.g) * f3) + i8 + 0.5f));
                    qgVar2.d(qgVar.g + bhVar.g);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x025d  */
    /* JADX WARN: Code duplicated, block: B:152:0x030c A[PHI: r0
  0x030c: PHI (r0v22 x.gq) = (r0v15 x.gq), (r0v31 x.gq) binds: [B:151:0x030a, B:125:0x0298] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // x.mr0
    public final void d() {
        xd xdVar;
        xd xdVar2;
        xd xdVar3;
        gq gqVar;
        mr0 mr0Var;
        xd xdVar4;
        xd xdVar5;
        xd xdVar6 = this.b;
        boolean z = xdVar6.a;
        bh bhVar = this.e;
        if (z) {
            bhVar.d(xdVar6.l());
        }
        boolean z2 = bhVar.j;
        qg qgVar = this.i;
        qg qgVar2 = this.h;
        if (!z2) {
            xd xdVar7 = this.b;
            this.d = xdVar7.p0[1];
            if (xdVar7.E) {
                this.l = new l8(this);
            }
            int i = this.d;
            if (i != 3) {
                if (i == 4 && (xdVar5 = this.b.T) != null && xdVar5.p0[1] == 1) {
                    int iL = (xdVar5.l() - this.b.J.e()) - this.b.L.e();
                    mr0.b(qgVar2, xdVar5.e.h, this.b.J.e());
                    mr0.b(qgVar, xdVar5.e.i, -this.b.L.e());
                    bhVar.d(iL);
                    return;
                }
                if (i == 1) {
                    bhVar.d(this.b.l());
                }
            }
        } else if (this.d == 4 && (xdVar2 = (xdVar = this.b).T) != null && xdVar2.p0[1] == 1) {
            mr0.b(qgVar2, xdVar2.e.h, xdVar.J.e());
            mr0.b(qgVar, xdVar2.e.i, -this.b.L.e());
            return;
        }
        boolean z3 = bhVar.j;
        qg qgVar3 = this.k;
        if (z3) {
            xd xdVar8 = this.b;
            if (xdVar8.a) {
                hd[] hdVarArr = xdVar8.Q;
                hd hdVar = hdVarArr[2];
                hd hdVar2 = hdVar.f;
                if (hdVar2 != null && hdVarArr[3].f != null) {
                    if (xdVar8.z()) {
                        qgVar2.f = this.b.Q[2].e();
                        qgVar.f = -this.b.Q[3].e();
                    } else {
                        qg qgVarH = mr0.h(this.b.Q[2]);
                        if (qgVarH != null) {
                            mr0.b(qgVar2, qgVarH, this.b.Q[2].e());
                        }
                        qg qgVarH2 = mr0.h(this.b.Q[3]);
                        if (qgVarH2 != null) {
                            mr0.b(qgVar, qgVarH2, -this.b.Q[3].e());
                        }
                        qgVar2.b = true;
                        qgVar.b = true;
                    }
                    xdVar4 = this.b;
                    if (!xdVar4.E) {
                        return;
                    }
                } else if (hdVar2 != null) {
                    qg qgVarH3 = mr0.h(hdVar);
                    if (qgVarH3 == null) {
                        return;
                    }
                    mr0.b(qgVar2, qgVarH3, this.b.Q[2].e());
                    mr0.b(qgVar, qgVar2, bhVar.g);
                    xdVar4 = this.b;
                    if (!xdVar4.E) {
                        return;
                    }
                } else {
                    hd hdVar3 = hdVarArr[3];
                    if (hdVar3.f != null) {
                        qg qgVarH4 = mr0.h(hdVar3);
                        if (qgVarH4 != null) {
                            mr0.b(qgVar, qgVarH4, -this.b.Q[3].e());
                            mr0.b(qgVar2, qgVar, -bhVar.g);
                        }
                        xdVar4 = this.b;
                        if (!xdVar4.E) {
                            return;
                        }
                    } else {
                        hd hdVar4 = hdVarArr[4];
                        if (hdVar4.f != null) {
                            qg qgVarH5 = mr0.h(hdVar4);
                            if (qgVarH5 != null) {
                                mr0.b(qgVar3, qgVarH5, 0);
                                mr0.b(qgVar2, qgVar3, -this.b.a0);
                                mr0.b(qgVar, qgVar2, bhVar.g);
                                return;
                            }
                            return;
                        }
                        if ((xdVar8 instanceof bq) || xdVar8.T == null || xdVar8.j(7).f != null) {
                            return;
                        }
                        xd xdVar9 = this.b;
                        mr0.b(qgVar2, xdVar9.T.e.h, xdVar9.t());
                        mr0.b(qgVar, qgVar2, bhVar.g);
                        xdVar4 = this.b;
                        if (!xdVar4.E) {
                            return;
                        }
                    }
                }
                mr0.b(qgVar3, qgVar2, xdVar4.a0);
                return;
            }
        }
        if (z3 || this.d != 3) {
            bhVar.b(this);
        } else {
            xd xdVar10 = this.b;
            int i2 = xdVar10.s;
            if (i2 == 2) {
                xd xdVar11 = xdVar10.T;
                if (xdVar11 != null) {
                    mr0Var = xdVar11.e;
                    bh bhVar2 = mr0Var.e;
                    bhVar.l.add(bhVar2);
                    bhVar2.k.add(bhVar);
                    bhVar.b = true;
                    bhVar.k.add(qgVar2);
                    bhVar.k.add(qgVar);
                }
            } else if (i2 == 3 && !xdVar10.z()) {
                xd xdVar12 = this.b;
                if (xdVar12.r != 3) {
                    mr0Var = xdVar12.d;
                    bh bhVar3 = mr0Var.e;
                    bhVar.l.add(bhVar3);
                    bhVar3.k.add(bhVar);
                    bhVar.b = true;
                    bhVar.k.add(qgVar2);
                    bhVar.k.add(qgVar);
                }
            }
        }
        xd xdVar13 = this.b;
        hd[] hdVarArr2 = xdVar13.Q;
        hd hdVar5 = hdVarArr2[2];
        hd hdVar6 = hdVar5.f;
        if (hdVar6 != null && hdVarArr2[3].f != null) {
            if (xdVar13.z()) {
                qgVar2.f = this.b.Q[2].e();
                qgVar.f = -this.b.Q[3].e();
            } else {
                qg qgVarH6 = mr0.h(this.b.Q[2]);
                qg qgVarH7 = mr0.h(this.b.Q[3]);
                if (qgVarH6 != null) {
                    qgVarH6.b(this);
                }
                if (qgVarH7 != null) {
                    qgVarH7.b(this);
                }
                this.j = 4;
            }
            if (this.b.E) {
                c(qgVar3, qgVar2, 1, this.l);
            }
        } else if (hdVar6 != null) {
            qg qgVarH8 = mr0.h(hdVar5);
            if (qgVarH8 != null) {
                mr0.b(qgVar2, qgVarH8, this.b.Q[2].e());
                c(qgVar, qgVar2, 1, bhVar);
                if (this.b.E) {
                    c(qgVar3, qgVar2, 1, this.l);
                }
                if (this.d == 3) {
                    xd xdVar14 = this.b;
                    if (xdVar14.W > 0.0f) {
                        gqVar = xdVar14.d;
                        if (gqVar.d == 3) {
                            gqVar.e.k.add(bhVar);
                            bhVar.l.add(this.b.d.e);
                            bhVar.a = this;
                        }
                    }
                }
            }
        } else {
            hd hdVar7 = hdVarArr2[3];
            if (hdVar7.f != null) {
                qg qgVarH9 = mr0.h(hdVar7);
                if (qgVarH9 != null) {
                    mr0.b(qgVar, qgVarH9, -this.b.Q[3].e());
                    c(qgVar2, qgVar, -1, bhVar);
                    if (this.b.E) {
                        c(qgVar3, qgVar2, 1, this.l);
                    }
                }
            } else {
                hd hdVar8 = hdVarArr2[4];
                if (hdVar8.f != null) {
                    qg qgVarH10 = mr0.h(hdVar8);
                    if (qgVarH10 != null) {
                        mr0.b(qgVar3, qgVarH10, 0);
                        c(qgVar2, qgVar3, -1, this.l);
                        c(qgVar, qgVar2, 1, bhVar);
                    }
                } else if (!(xdVar13 instanceof bq) && (xdVar3 = xdVar13.T) != null) {
                    mr0.b(qgVar2, xdVar3.e.h, xdVar13.t());
                    c(qgVar, qgVar2, 1, bhVar);
                    if (this.b.E) {
                        c(qgVar3, qgVar2, 1, this.l);
                    }
                    if (this.d == 3) {
                        xd xdVar15 = this.b;
                        if (xdVar15.W > 0.0f) {
                            gqVar = xdVar15.d;
                            if (gqVar.d == 3) {
                                gqVar.e.k.add(bhVar);
                                bhVar.l.add(this.b.d.e);
                                bhVar.a = this;
                            }
                        }
                    }
                }
            }
        }
        if (bhVar.l.size() == 0) {
            bhVar.c = true;
        }
    }

    @Override // x.mr0
    public final void e() {
        qg qgVar = this.h;
        if (qgVar.j) {
            this.b.Z = qgVar.g;
        }
    }

    @Override // x.mr0
    public final void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.k.c();
        this.e.c();
        this.g = false;
    }

    @Override // x.mr0
    public final boolean k() {
        return this.d != 3 || this.b.s == 0;
    }

    public final void m() {
        this.g = false;
        qg qgVar = this.h;
        qgVar.c();
        qgVar.j = false;
        qg qgVar2 = this.i;
        qgVar2.c();
        qgVar2.j = false;
        qg qgVar3 = this.k;
        qgVar3.c();
        qgVar3.j = false;
        this.e.j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.b.h0;
    }
}
