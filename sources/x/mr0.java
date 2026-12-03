package x;

/* JADX INFO: loaded from: classes.dex */
public abstract class mr0 implements og {
    public int a;
    public xd b;
    public gf0 c;
    public int d;
    public final bh e = new bh(this);
    public int f = 0;
    public boolean g = false;
    public final qg h = new qg(this);
    public final qg i = new qg(this);
    public int j = 1;

    public mr0(xd xdVar) {
        this.b = xdVar;
    }

    public static void b(qg qgVar, qg qgVar2, int i) {
        qgVar.l.add(qgVar2);
        qgVar.f = i;
        qgVar2.k.add(qgVar);
    }

    public static qg h(hd hdVar) {
        mr0 mr0Var;
        mr0 mr0Var2;
        hd hdVar2 = hdVar.f;
        if (hdVar2 == null) {
            return null;
        }
        int iU = th0.u(hdVar2.e);
        xd xdVar = hdVar2.d;
        if (iU == 1) {
            mr0Var = xdVar.d;
        } else {
            if (iU != 2) {
                if (iU == 3) {
                    mr0Var2 = xdVar.d;
                } else {
                    if (iU != 4) {
                        if (iU != 5) {
                            return null;
                        }
                        return xdVar.e.k;
                    }
                    mr0Var2 = xdVar.e;
                }
                return mr0Var2.i;
            }
            mr0Var = xdVar.e;
        }
        return mr0Var.h;
    }

    public static qg i(hd hdVar, int i) {
        hd hdVar2 = hdVar.f;
        if (hdVar2 == null) {
            return null;
        }
        xd xdVar = hdVar2.d;
        mr0 mr0Var = i == 0 ? xdVar.d : xdVar.e;
        int iU = th0.u(hdVar2.e);
        if (iU == 1 || iU == 2) {
            return mr0Var.h;
        }
        if (iU == 3 || iU == 4) {
            return mr0Var.i;
        }
        return null;
    }

    public final void c(qg qgVar, qg qgVar2, int i, bh bhVar) {
        qgVar.l.add(qgVar2);
        qgVar.l.add(this.e);
        qgVar.h = i;
        qgVar.i = bhVar;
        qgVar2.k.add(qgVar);
        bhVar.k.add(qgVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i, int i2) {
        int iMax;
        if (i2 == 0) {
            xd xdVar = this.b;
            int i3 = xdVar.v;
            iMax = Math.max(xdVar.u, i);
            if (i3 > 0) {
                iMax = Math.min(i3, i);
            }
            if (iMax == i) {
                return i;
            }
        } else {
            xd xdVar2 = this.b;
            int i4 = xdVar2.y;
            iMax = Math.max(xdVar2.f59x, i);
            if (i4 > 0) {
                iMax = Math.min(i4, i);
            }
            if (iMax == i) {
                return i;
            }
        }
        return iMax;
    }

    public long j() {
        bh bhVar = this.e;
        if (bhVar.j) {
            return bhVar.g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Code duplicated, block: B:28:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    public final void l(hd hdVar, hd hdVar2, int i) {
        int iG;
        bh bhVar;
        float f;
        float f2;
        qg qgVarH = h(hdVar);
        qg qgVarH2 = h(hdVar2);
        if (qgVarH.j && qgVarH2.j) {
            int iE = hdVar.e() + qgVarH.g;
            int iE2 = qgVarH2.g - hdVar2.e();
            int i2 = iE2 - iE;
            bh bhVar2 = this.e;
            if (!bhVar2.j && this.d == 3) {
                int i3 = this.a;
                if (i3 == 0) {
                    iG = g(i2, i);
                } else if (i3 == 1) {
                    iG = Math.min(g(bhVar2.m, i), i2);
                } else if (i3 == 2) {
                    xd xdVar = this.b;
                    xd xdVar2 = xdVar.T;
                    if (xdVar2 != null) {
                        bh bhVar3 = (i == 0 ? xdVar2.d : xdVar2.e).e;
                        if (bhVar3.j) {
                            iG = g((int) ((bhVar3.g * (i == 0 ? xdVar.w : xdVar.z)) + 0.5f), i);
                        }
                    }
                } else if (i3 == 3) {
                    xd xdVar3 = this.b;
                    mr0 mr0Var = xdVar3.d;
                    if (mr0Var.d == 3 && mr0Var.a == 3) {
                        to0 to0Var = xdVar3.e;
                        if (to0Var.d != 3 || to0Var.a != 3) {
                            if (i == 0) {
                                mr0Var = xdVar3.e;
                            }
                            bhVar = mr0Var.e;
                            if (bhVar.j) {
                                f = xdVar3.W;
                                f2 = bhVar.g;
                                if (i == 1) {
                                    iG = (int) ((f2 / f) + 0.5f);
                                } else {
                                    iG = (int) ((f * f2) + 0.5f);
                                }
                            }
                        }
                    } else {
                        if (i == 0) {
                            mr0Var = xdVar3.e;
                        }
                        bhVar = mr0Var.e;
                        if (bhVar.j) {
                            f = xdVar3.W;
                            f2 = bhVar.g;
                            if (i == 1) {
                                iG = (int) ((f2 / f) + 0.5f);
                            } else {
                                iG = (int) ((f * f2) + 0.5f);
                            }
                        }
                    }
                }
                bhVar2.d(iG);
            }
            if (bhVar2.j) {
                int i4 = bhVar2.g;
                qg qgVar = this.i;
                qg qgVar2 = this.h;
                if (i4 == i2) {
                    qgVar2.d(iE);
                    qgVar.d(iE2);
                    return;
                }
                xd xdVar4 = this.b;
                float f3 = i == 0 ? xdVar4.d0 : xdVar4.e0;
                if (qgVarH == qgVarH2) {
                    iE = qgVarH.g;
                    iE2 = qgVarH2.g;
                    f3 = 0.5f;
                }
                qgVar2.d((int) ((((iE2 - iE) - i4) * f3) + iE + 0.5f));
                qgVar.d(qgVar2.g + bhVar2.g);
            }
        }
    }
}
