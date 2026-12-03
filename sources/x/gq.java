package x;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class gq extends mr0 {
    public static final int[] k = new int[2];

    public static void m(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x0233, code lost:
    
        if (r3 != 1) goto L128;
     */
    @Override // x.og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(x.og r24) {
        /*
            Method dump skipped, instruction units count: 876
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x.gq.a(x.og):void");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:102:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:104:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:106:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:107:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0177  */
    /* JADX WARN: Code duplicated, block: B:66:0x017b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0182  */
    /* JADX WARN: Code duplicated, block: B:70:0x0186  */
    /* JADX WARN: Code duplicated, block: B:72:0x018a  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:76:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:79:0x0207  */
    /* JADX WARN: Code duplicated, block: B:80:0x0210  */
    /* JADX WARN: Code duplicated, block: B:81:0x0248  */
    /* JADX WARN: Code duplicated, block: B:84:0x024d  */
    /* JADX WARN: Code duplicated, block: B:99:0x02b4  */
    @Override // x.mr0
    public final void d() {
        xd xdVar;
        xd xdVar2;
        int i;
        xd xdVar3;
        hd[] hdVarArr;
        hd hdVar;
        hd hdVar2;
        hd hdVar3;
        xd xdVar4;
        qg qgVarH;
        qg qgVarH2;
        hd hdVar4;
        xd xdVar5;
        int i2;
        xd xdVar6;
        ArrayList arrayList;
        xd xdVar7;
        int i3;
        xd xdVar8 = this.b;
        boolean z = xdVar8.a;
        bh bhVar = this.e;
        if (z) {
            bhVar.d(xdVar8.r());
        }
        boolean z2 = bhVar.j;
        qg qgVar = this.i;
        qg qgVar2 = this.h;
        if (!z2) {
            xd xdVar9 = this.b;
            int i4 = xdVar9.p0[0];
            this.d = i4;
            if (i4 != 3) {
                if (i4 == 4 && (xdVar7 = xdVar9.T) != null && ((i3 = xdVar7.p0[0]) == 1 || i3 == 4)) {
                    int iR = (xdVar7.r() - this.b.I.e()) - this.b.K.e();
                    mr0.b(qgVar2, xdVar7.d.h, this.b.I.e());
                    mr0.b(qgVar, xdVar7.d.i, -this.b.K.e());
                    bhVar.d(iR);
                    return;
                }
                if (i4 == 1) {
                    bhVar.d(xdVar9.r());
                }
            }
        } else if (this.d == 4 && (xdVar2 = (xdVar = this.b).T) != null && ((i = xdVar2.p0[0]) == 1 || i == 4)) {
            mr0.b(qgVar2, xdVar2.d.h, xdVar.I.e());
            mr0.b(qgVar, xdVar2.d.i, -this.b.K.e());
            return;
        }
        if (!bhVar.j) {
            if (this.d == 3) {
                xdVar5 = this.b;
                i2 = xdVar5.r;
                if (i2 != 2) {
                    xdVar6 = xdVar5.T;
                    if (xdVar6 != null) {
                        bh bhVar2 = xdVar6.e.e;
                        bhVar.l.add(bhVar2);
                        bhVar2.k.add(bhVar);
                        bhVar.b = true;
                        bhVar.k.add(qgVar2);
                        bhVar.k.add(qgVar);
                    }
                } else if (i2 == 3) {
                    if (xdVar5.s == 3) {
                        qgVar2.a = this;
                        qgVar.a = this;
                        to0 to0Var = xdVar5.e;
                        to0Var.h.a = this;
                        to0Var.i.a = this;
                        bhVar.a = this;
                        if (xdVar5.z()) {
                            bhVar.l.add(this.b.e.e);
                            this.b.e.e.k.add(bhVar);
                            to0 to0Var2 = this.b.e;
                            to0Var2.e.a = this;
                            bhVar.l.add(to0Var2.h);
                            bhVar.l.add(this.b.e.i);
                            this.b.e.h.k.add(bhVar);
                            arrayList = this.b.e.i.k;
                        } else if (this.b.y()) {
                            this.b.e.e.l.add(bhVar);
                            bhVar.k.add(this.b.e.e);
                        } else {
                            arrayList = this.b.e.e.l;
                        }
                    } else {
                        bh bhVar3 = xdVar5.e.e;
                        bhVar.l.add(bhVar3);
                        bhVar3.k.add(bhVar);
                        this.b.e.h.k.add(bhVar);
                        this.b.e.i.k.add(bhVar);
                        bhVar.b = true;
                        bhVar.k.add(qgVar2);
                        bhVar.k.add(qgVar);
                        qgVar2.l.add(bhVar);
                        arrayList = qgVar.l;
                    }
                    arrayList.add(bhVar);
                }
            }
            xdVar3 = this.b;
            hdVarArr = xdVar3.Q;
            hdVar = hdVarArr[0];
            hdVar2 = hdVar.f;
            if (hdVar2 != null) {
            }
            if (hdVar2 == null) {
                hdVar3 = hdVarArr[1];
                if (hdVar3.f == null) {
                    if (xdVar3 instanceof bq) {
                        return;
                    } else {
                        return;
                    }
                }
                qgVarH = mr0.h(hdVar3);
                if (qgVarH != null) {
                    mr0.b(qgVar, qgVarH, -this.b.Q[1].e());
                    c(qgVar2, qgVar, -1, bhVar);
                    return;
                }
                return;
            }
            qgVarH2 = mr0.h(hdVar);
            if (qgVarH2 != null) {
                return;
            } else {
                mr0.b(qgVar2, qgVarH2, this.b.Q[0].e());
            }
            c(qgVar, qgVar2, 1, bhVar);
            return;
        }
        xd xdVar10 = this.b;
        if (xdVar10.a) {
            hd[] hdVarArr2 = xdVar10.Q;
            hd hdVar5 = hdVarArr2[0];
            hd hdVar6 = hdVar5.f;
            if (hdVar6 == null || hdVarArr2[1].f == null) {
                if (hdVar6 != null) {
                    qg qgVarH3 = mr0.h(hdVar5);
                    if (qgVarH3 == null) {
                        return;
                    } else {
                        mr0.b(qgVar2, qgVarH3, this.b.Q[0].e());
                    }
                } else {
                    hd hdVar7 = hdVarArr2[1];
                    if (hdVar7.f != null) {
                        qg qgVarH4 = mr0.h(hdVar7);
                        if (qgVarH4 != null) {
                            mr0.b(qgVar, qgVarH4, -this.b.Q[1].e());
                            mr0.b(qgVar2, qgVar, -bhVar.g);
                            return;
                        }
                        return;
                    }
                    if ((xdVar10 instanceof bq) || xdVar10.T == null || xdVar10.j(7).f != null) {
                        return;
                    }
                    xd xdVar11 = this.b;
                    mr0.b(qgVar2, xdVar11.T.d.h, xdVar11.s());
                }
                mr0.b(qgVar, qgVar2, bhVar.g);
                return;
            }
            if (!xdVar10.y()) {
                qg qgVarH5 = mr0.h(this.b.Q[0]);
                if (qgVarH5 != null) {
                    mr0.b(qgVar2, qgVarH5, this.b.Q[0].e());
                }
                qg qgVarH6 = mr0.h(this.b.Q[1]);
                if (qgVarH6 != null) {
                    mr0.b(qgVar, qgVarH6, -this.b.Q[1].e());
                }
                qgVar2.b = true;
                qgVar.b = true;
                return;
            }
            qgVar2.f = this.b.Q[0].e();
            hdVar4 = this.b.Q[1];
        } else {
            if (this.d == 3) {
                xdVar5 = this.b;
                i2 = xdVar5.r;
                if (i2 != 2) {
                    xdVar6 = xdVar5.T;
                    if (xdVar6 != null) {
                        bh bhVar4 = xdVar6.e.e;
                        bhVar.l.add(bhVar4);
                        bhVar4.k.add(bhVar);
                        bhVar.b = true;
                        bhVar.k.add(qgVar2);
                        bhVar.k.add(qgVar);
                    }
                } else if (i2 == 3) {
                    if (xdVar5.s == 3) {
                        qgVar2.a = this;
                        qgVar.a = this;
                        to0 to0Var3 = xdVar5.e;
                        to0Var3.h.a = this;
                        to0Var3.i.a = this;
                        bhVar.a = this;
                        if (xdVar5.z()) {
                            bhVar.l.add(this.b.e.e);
                            this.b.e.e.k.add(bhVar);
                            to0 to0Var4 = this.b.e;
                            to0Var4.e.a = this;
                            bhVar.l.add(to0Var4.h);
                            bhVar.l.add(this.b.e.i);
                            this.b.e.h.k.add(bhVar);
                            arrayList = this.b.e.i.k;
                        } else if (this.b.y()) {
                            this.b.e.e.l.add(bhVar);
                            bhVar.k.add(this.b.e.e);
                        } else {
                            arrayList = this.b.e.e.l;
                        }
                    } else {
                        bh bhVar5 = xdVar5.e.e;
                        bhVar.l.add(bhVar5);
                        bhVar5.k.add(bhVar);
                        this.b.e.h.k.add(bhVar);
                        this.b.e.i.k.add(bhVar);
                        bhVar.b = true;
                        bhVar.k.add(qgVar2);
                        bhVar.k.add(qgVar);
                        qgVar2.l.add(bhVar);
                        arrayList = qgVar.l;
                    }
                    arrayList.add(bhVar);
                }
            }
            xdVar3 = this.b;
            hdVarArr = xdVar3.Q;
            hdVar = hdVarArr[0];
            hdVar2 = hdVar.f;
            if (hdVar2 != null || hdVarArr[1].f == null) {
                if (hdVar2 == null) {
                    qgVarH2 = mr0.h(hdVar);
                    if (qgVarH2 != null) {
                        return;
                    } else {
                        mr0.b(qgVar2, qgVarH2, this.b.Q[0].e());
                    }
                } else {
                    hdVar3 = hdVarArr[1];
                    if (hdVar3.f == null) {
                        qgVarH = mr0.h(hdVar3);
                        if (qgVarH != null) {
                            mr0.b(qgVar, qgVarH, -this.b.Q[1].e());
                            c(qgVar2, qgVar, -1, bhVar);
                            return;
                        }
                        return;
                    }
                    if ((xdVar3 instanceof bq) || (xdVar4 = xdVar3.T) == null) {
                        return;
                    } else {
                        mr0.b(qgVar2, xdVar4.d.h, xdVar3.s());
                    }
                }
                c(qgVar, qgVar2, 1, bhVar);
                return;
            }
            if (!xdVar3.y()) {
                qg qgVarH7 = mr0.h(this.b.Q[0]);
                qg qgVarH8 = mr0.h(this.b.Q[1]);
                if (qgVarH7 != null) {
                    qgVarH7.b(this);
                }
                if (qgVarH8 != null) {
                    qgVarH8.b(this);
                }
                this.j = 4;
                return;
            }
            qgVar2.f = this.b.Q[0].e();
            hdVar4 = this.b.Q[1];
        }
        qgVar.f = -hdVar4.e();
    }

    @Override // x.mr0
    public final void e() {
        qg qgVar = this.h;
        if (qgVar.j) {
            this.b.Y = qgVar.g;
        }
    }

    @Override // x.mr0
    public final void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.e.c();
        this.g = false;
    }

    @Override // x.mr0
    public final boolean k() {
        return this.d != 3 || this.b.r == 0;
    }

    public final void n() {
        this.g = false;
        qg qgVar = this.h;
        qgVar.c();
        qgVar.j = false;
        qg qgVar2 = this.i;
        qgVar2.c();
        qgVar2.j = false;
        this.e.j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.b.h0;
    }
}
