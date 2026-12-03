package x;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class pg {
    public yd a;
    public boolean b;
    public boolean c;
    public yd d;
    public ArrayList e;
    public md f;
    public n8 g;
    public ArrayList h;

    public final void a(qg qgVar, int i, ArrayList arrayList, gf0 gf0Var) {
        mr0 mr0Var = qgVar.d;
        if (mr0Var.c == null) {
            yd ydVar = this.a;
            if (mr0Var == ydVar.d || mr0Var == ydVar.e) {
                return;
            }
            if (gf0Var == null) {
                gf0Var = new gf0();
                gf0Var.a = null;
                gf0Var.b = new ArrayList();
                gf0Var.a = mr0Var;
                arrayList.add(gf0Var);
            }
            mr0Var.c = gf0Var;
            gf0Var.b.add(mr0Var);
            qg qgVar2 = mr0Var.h;
            for (og ogVar : qgVar2.k) {
                if (ogVar instanceof qg) {
                    a((qg) ogVar, i, arrayList, gf0Var);
                }
            }
            qg qgVar3 = mr0Var.i;
            for (og ogVar2 : qgVar3.k) {
                if (ogVar2 instanceof qg) {
                    a((qg) ogVar2, i, arrayList, gf0Var);
                }
            }
            if (i == 1 && (mr0Var instanceof to0)) {
                for (og ogVar3 : ((to0) mr0Var).k.k) {
                    if (ogVar3 instanceof qg) {
                        a((qg) ogVar3, i, arrayList, gf0Var);
                    }
                }
            }
            Iterator it = qgVar2.l.iterator();
            while (it.hasNext()) {
                a((qg) it.next(), i, arrayList, gf0Var);
            }
            Iterator it2 = qgVar3.l.iterator();
            while (it2.hasNext()) {
                a((qg) it2.next(), i, arrayList, gf0Var);
            }
            if (i == 1 && (mr0Var instanceof to0)) {
                Iterator it3 = ((to0) mr0Var).k.l.iterator();
                while (it3.hasNext()) {
                    a((qg) it3.next(), i, arrayList, gf0Var);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:108:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:110:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:115:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:117:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:161:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x01b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x01fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0055  */
    /* JADX WARN: Code duplicated, block: B:90:0x0184  */
    /* JADX WARN: Code duplicated, block: B:97:0x0192  */
    public final void b(yd ydVar) {
        int iR;
        int iL;
        int iR2;
        int i;
        bh bhVar;
        int iL2;
        int i2;
        int i3;
        int i4;
        float f;
        int i5;
        for (xd xdVar : ydVar.q0) {
            int[] iArr = xdVar.p0;
            int i6 = iArr[0];
            int i7 = iArr[1];
            if (xdVar.g0 == 8) {
                xdVar.a = true;
            } else {
                float f2 = xdVar.w;
                if (f2 < 1.0f && i6 == 3) {
                    xdVar.r = 2;
                }
                float f3 = xdVar.z;
                if (f3 < 1.0f && i7 == 3) {
                    xdVar.s = 2;
                }
                int i8 = 1;
                if (xdVar.W > 0.0f) {
                    if (i6 == 3 && (i7 == 2 || i7 == 1)) {
                        xdVar.r = 3;
                    } else if (i7 == 3 && (i6 == 2 || i6 == 1)) {
                        xdVar.s = 3;
                    } else if (i6 == 3 && i7 == 3) {
                        if (xdVar.r == 0) {
                            xdVar.r = 3;
                        }
                        if (xdVar.s == 0) {
                            xdVar.s = 3;
                        }
                    }
                }
                hd hdVar = xdVar.K;
                hd hdVar2 = xdVar.I;
                if (i6 == 3 && xdVar.r == 1 && (hdVar2.f == null || hdVar.f == null)) {
                    i6 = 2;
                }
                hd hdVar3 = xdVar.L;
                hd hdVar4 = xdVar.J;
                int i9 = (i7 == 3 && xdVar.s == 1 && (hdVar4.f == null || hdVar3.f == null)) ? 2 : i7;
                gq gqVar = xdVar.d;
                gqVar.d = i6;
                int i10 = xdVar.r;
                gqVar.a = i10;
                to0 to0Var = xdVar.e;
                to0Var.d = i9;
                int i11 = xdVar.s;
                to0Var.a = i11;
                if ((i6 == 4 || i6 == 1 || i6 == 2) && (i9 == 4 || i9 == 1 || i9 == 2)) {
                    int iR3 = xdVar.r();
                    if (i6 == 4) {
                        iR = (ydVar.r() - hdVar2.g) - hdVar.g;
                        i6 = 1;
                    } else {
                        iR = iR3;
                    }
                    int iL3 = xdVar.l();
                    if (i9 == 4) {
                        iL = (ydVar.l() - hdVar4.g) - hdVar3.g;
                    } else {
                        iL = iL3;
                        i8 = i9;
                    }
                    iR2 = iR;
                    i = i8;
                    this.f(xdVar, i6, iR2, i, iL);
                    xdVar.d.e.d(xdVar.r());
                    xdVar.e.e.d(xdVar.l());
                    xdVar.a = true;
                } else {
                    int[] iArr2 = ydVar.p0;
                    hd[] hdVarArr = xdVar.Q;
                    if (i6 != 3 || (i9 != 2 && i9 != 1)) {
                        i2 = 3;
                        if (i9 != i2) {
                            i3 = 1;
                            i4 = 3;
                            if (i6 != i4 && i9 == i4) {
                                if (i10 == i3 || i11 == i3) {
                                    f(xdVar, 2, 0, 2, 0);
                                    xdVar.d.e.m = xdVar.r();
                                    bhVar = xdVar.e.e;
                                    iL2 = xdVar.l();
                                    bhVar.m = iL2;
                                } else if (i11 == 2 && i10 == 2 && iArr2[0] == 1 && iArr2[i3] == 1) {
                                    iR2 = (int) ((f2 * ydVar.r()) + 0.5f);
                                    iL = (int) ((f3 * ydVar.l()) + 0.5f);
                                    i6 = 1;
                                    i = i8;
                                    this.f(xdVar, i6, iR2, i, iL);
                                    xdVar.d.e.d(xdVar.r());
                                    xdVar.e.e.d(xdVar.l());
                                    xdVar.a = true;
                                }
                            }
                        } else if (i6 != 2 || i6 == 1) {
                            if (i11 == i2) {
                                if (i6 == 2) {
                                    f(xdVar, 2, 0, 2, 0);
                                }
                                iR2 = xdVar.r();
                                f = xdVar.W;
                                if (xdVar.X == -1) {
                                    f = 1.0f / f;
                                }
                                iL = (int) ((iR2 * f) + 0.5f);
                                i6 = 1;
                            } else {
                                if (i11 == 1) {
                                    f(xdVar, i6, 0, 2, 0);
                                } else {
                                    if (i11 == 2) {
                                        i5 = iArr2[1];
                                        if (i5 != 1 || i5 == 4) {
                                            iR2 = xdVar.r();
                                            iL = (int) ((f3 * ydVar.l()) + 0.5f);
                                        }
                                    } else if (hdVarArr[2].f != null || hdVarArr[3].f == null) {
                                        iR2 = 0;
                                        iL = 0;
                                        this = this;
                                        xdVar = xdVar;
                                        i6 = 2;
                                        i = i9;
                                        this.f(xdVar, i6, iR2, i, iL);
                                        xdVar.d.e.d(xdVar.r());
                                        xdVar.e.e.d(xdVar.l());
                                        xdVar.a = true;
                                    }
                                    i3 = 1;
                                    i4 = 3;
                                    if (i6 != i4) {
                                    }
                                }
                                bhVar = xdVar.e.e;
                                iL2 = xdVar.l();
                                bhVar.m = iL2;
                            }
                            i = i8;
                            this.f(xdVar, i6, iR2, i, iL);
                            xdVar.d.e.d(xdVar.r());
                            xdVar.e.e.d(xdVar.l());
                            xdVar.a = true;
                        } else {
                            i4 = i2;
                            i3 = 1;
                            if (i6 != i4) {
                            }
                        }
                    } else if (i10 == 3) {
                        if (i9 == 2) {
                            f(xdVar, 2, 0, 2, 0);
                        }
                        int iL4 = xdVar.l();
                        f(xdVar, 1, (int) ((iL4 * xdVar.W) + 0.5f), 1, iL4);
                        xdVar.d.e.d(xdVar.r());
                        xdVar.e.e.d(xdVar.l());
                        xdVar.a = true;
                    } else if (i10 == 1) {
                        f(xdVar, 2, 0, i9, 0);
                        bhVar = xdVar.d.e;
                        iL2 = xdVar.r();
                        bhVar.m = iL2;
                    } else {
                        if (i10 == 2) {
                            int i12 = iArr2[0];
                            if (i12 == 1 || i12 == 4) {
                                f(xdVar, 1, (int) ((f2 * ydVar.r()) + 0.5f), i9, xdVar.l());
                                xdVar.d.e.d(xdVar.r());
                                xdVar.e.e.d(xdVar.l());
                                xdVar.a = true;
                            }
                        } else {
                            if (hdVarArr[0].f == null || hdVarArr[1].f == null) {
                            }
                            iR2 = 0;
                            iL = 0;
                            this = this;
                            xdVar = xdVar;
                            i6 = 2;
                            i = i9;
                            this.f(xdVar, i6, iR2, i, iL);
                            xdVar.d.e.d(xdVar.r());
                            xdVar.e.e.d(xdVar.l());
                            xdVar.a = true;
                        }
                        i2 = 3;
                        if (i9 != i2) {
                            i3 = 1;
                            i4 = 3;
                            if (i6 != i4) {
                            }
                        } else {
                            if (i6 != 2) {
                            }
                            if (i11 == i2) {
                                if (i6 == 2) {
                                    f(xdVar, 2, 0, 2, 0);
                                }
                                iR2 = xdVar.r();
                                f = xdVar.W;
                                if (xdVar.X == -1) {
                                    f = 1.0f / f;
                                }
                                iL = (int) ((iR2 * f) + 0.5f);
                                i6 = 1;
                            } else {
                                if (i11 == 1) {
                                    f(xdVar, i6, 0, 2, 0);
                                } else {
                                    if (i11 == 2) {
                                        i5 = iArr2[1];
                                        if (i5 != 1) {
                                        }
                                        iR2 = xdVar.r();
                                        iL = (int) ((f3 * ydVar.l()) + 0.5f);
                                    } else {
                                        if (hdVarArr[2].f != null) {
                                        }
                                        iR2 = 0;
                                        iL = 0;
                                        this = this;
                                        xdVar = xdVar;
                                        i6 = 2;
                                        i = i9;
                                        this.f(xdVar, i6, iR2, i, iL);
                                        xdVar.d.e.d(xdVar.r());
                                        xdVar.e.e.d(xdVar.l());
                                        xdVar.a = true;
                                    }
                                    i3 = 1;
                                    i4 = 3;
                                    if (i6 != i4) {
                                    }
                                }
                                bhVar = xdVar.e.e;
                                iL2 = xdVar.l();
                                bhVar.m = iL2;
                            }
                            i = i8;
                            this.f(xdVar, i6, iR2, i, iL);
                            xdVar.d.e.d(xdVar.r());
                            xdVar.e.e.d(xdVar.l());
                            xdVar.a = true;
                        }
                    }
                }
            }
        }
    }

    public final void c() {
        mr0 spVar;
        ArrayList<mr0> arrayList = this.e;
        arrayList.clear();
        yd ydVar = this.d;
        ydVar.d.f();
        ydVar.e.f();
        arrayList.add(ydVar.d);
        arrayList.add(ydVar.e);
        HashSet hashSet = null;
        for (xd xdVar : ydVar.q0) {
            if (xdVar instanceof rp) {
                spVar = new sp(xdVar);
                xdVar.d.f();
                xdVar.e.f();
                spVar.f = ((rp) xdVar).u0;
            } else {
                if (xdVar.y()) {
                    if (xdVar.b == null) {
                        xdVar.b = new va(0, xdVar);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(xdVar.b);
                } else {
                    arrayList.add(xdVar.d);
                }
                if (xdVar.z()) {
                    if (xdVar.c == null) {
                        xdVar.c = new va(1, xdVar);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(xdVar.c);
                } else {
                    arrayList.add(xdVar.e);
                }
                if (xdVar instanceof dq) {
                    spVar = new cq(xdVar);
                }
            }
            arrayList.add(spVar);
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((mr0) it.next()).f();
        }
        for (mr0 mr0Var : arrayList) {
            if (mr0Var.b != ydVar) {
                mr0Var.d();
            }
        }
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        yd ydVar2 = this.a;
        e(ydVar2.d, 0, arrayList2);
        e(ydVar2.e, 1, arrayList2);
        this.b = false;
    }

    public final int d(yd ydVar, int i) {
        ArrayList arrayList;
        int i2;
        int i3;
        long j;
        long j2;
        long jB;
        float f;
        long j3;
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        int i4 = 0;
        long jMax = 0;
        while (i4 < size) {
            mr0 mr0Var = ((gf0) arrayList2.get(i4)).a;
            if (!(mr0Var instanceof va) ? !(i != 0 ? (mr0Var instanceof to0) : (mr0Var instanceof gq)) : ((va) mr0Var).f != i) {
                qg qgVar = (i == 0 ? ydVar.d : ydVar.e).h;
                qg qgVar2 = (i == 0 ? ydVar.d : ydVar.e).i;
                boolean zContains = mr0Var.h.l.contains(qgVar);
                qg qgVar3 = mr0Var.i;
                boolean zContains2 = qgVar3.l.contains(qgVar2);
                long j4 = mr0Var.j();
                qg qgVar4 = mr0Var.h;
                if (zContains && zContains2) {
                    long jB2 = gf0.b(qgVar4, 0L);
                    ArrayList arrayList3 = arrayList2;
                    i2 = size;
                    long jA = gf0.a(qgVar3, 0L);
                    long j5 = jB2 - j4;
                    int i5 = qgVar3.f;
                    arrayList = arrayList3;
                    i3 = i4;
                    if (j5 >= (-i5)) {
                        j5 += (long) i5;
                    }
                    long j6 = (-jA) - j4;
                    long j7 = qgVar4.f;
                    long j8 = j6 - j7;
                    if (j8 >= j7) {
                        j8 -= j7;
                    }
                    xd xdVar = mr0Var.b;
                    if (i == 0) {
                        f = xdVar.d0;
                    } else if (i == 1) {
                        f = xdVar.e0;
                    } else {
                        xdVar.getClass();
                        f = -1.0f;
                    }
                    if (f > 0.0f) {
                        j3 = (long) ((j5 / (1.0f - f)) + (j8 / f));
                    } else {
                        j3 = 0;
                    }
                    float f2 = j3;
                    j = (((long) qgVar4.f) + ((((long) ((f2 * f) + 0.5f)) + j4) + ((long) (((1.0f - f) * f2) + 0.5f)))) - ((long) qgVar3.f);
                } else {
                    arrayList = arrayList2;
                    i2 = size;
                    i3 = i4;
                    if (zContains) {
                        jB = gf0.b(qgVar4, qgVar4.f);
                        j2 = ((long) qgVar4.f) + j4;
                    } else if (zContains2) {
                        long jA2 = gf0.a(qgVar3, qgVar3.f);
                        j2 = ((long) (-qgVar3.f)) + j4;
                        jB = -jA2;
                    } else {
                        j = (mr0Var.j() + ((long) qgVar4.f)) - ((long) qgVar3.f);
                    }
                    j = Math.max(jB, j2);
                }
            } else {
                arrayList = arrayList2;
                i2 = size;
                i3 = i4;
                j = 0;
            }
            jMax = Math.max(jMax, j);
            i4 = i3 + 1;
            size = i2;
            arrayList2 = arrayList;
        }
        return (int) jMax;
    }

    public final void e(mr0 mr0Var, int i, ArrayList arrayList) {
        qg qgVar;
        qg qgVar2;
        qg qgVar3;
        Iterator it = mr0Var.h.k.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            qgVar = mr0Var.i;
            if (!zHasNext) {
                break;
            }
            og ogVar = (og) it.next();
            if (ogVar instanceof qg) {
                qgVar3 = (qg) ogVar;
            } else if (ogVar instanceof mr0) {
                qgVar3 = ((mr0) ogVar).h;
            }
            a(qgVar3, i, arrayList, null);
        }
        for (og ogVar2 : qgVar.k) {
            if (ogVar2 instanceof qg) {
                qgVar2 = (qg) ogVar2;
            } else if (ogVar2 instanceof mr0) {
                qgVar2 = ((mr0) ogVar2).i;
            }
            a(qgVar2, i, arrayList, null);
        }
        if (i == 1) {
            for (og ogVar3 : ((to0) mr0Var).k.k) {
                if (ogVar3 instanceof qg) {
                    a((qg) ogVar3, i, arrayList, null);
                }
            }
        }
    }

    public final void f(xd xdVar, int i, int i2, int i3, int i4) {
        n8 n8Var = this.g;
        n8Var.a = i;
        n8Var.b = i3;
        n8Var.c = i2;
        n8Var.d = i4;
        this.f.b(xdVar, n8Var);
        xdVar.P(n8Var.e);
        xdVar.M(n8Var.f);
        xdVar.E = n8Var.h;
        xdVar.J(n8Var.g);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006f A[PHI: r2 r3
  0x006f: PHI (r2v9 x.bh) = (r2v7 x.bh), (r2v12 x.bh) binds: [B:33:0x008d, B:27:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x006f: PHI (r3v6 int) = (r3v4 int), (r3v8 int) binds: [B:33:0x008d, B:27:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x0072 A[PHI: r2 r3
  0x0072: PHI (r2v8 x.bh) = (r2v7 x.bh), (r2v12 x.bh) binds: [B:33:0x008d, B:27:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x0072: PHI (r3v5 int) = (r3v4 int), (r3v8 int) binds: [B:33:0x008d, B:27:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    public final void g() {
        bh bhVar;
        int iR;
        l8 l8Var;
        for (xd xdVar : this.a.q0) {
            if (!xdVar.a) {
                int[] iArr = xdVar.p0;
                boolean z = false;
                int i = iArr[0];
                int i2 = iArr[1];
                int i3 = xdVar.r;
                int i4 = xdVar.s;
                boolean z2 = i == 2 || (i == 3 && i3 == 1);
                if (i2 == 2 || (i2 == 3 && i4 == 1)) {
                    z = true;
                }
                bh bhVar2 = xdVar.d.e;
                boolean z3 = bhVar2.j;
                bh bhVar3 = xdVar.e.e;
                boolean z4 = bhVar3.j;
                if (z3 && z4) {
                    f(xdVar, 1, bhVar2.g, 1, bhVar3.g);
                } else {
                    if (z3 && z) {
                        f(xdVar, 1, bhVar2.g, 2, bhVar3.g);
                        bhVar = xdVar.e.e;
                        iR = xdVar.l();
                        if (i2 == 3) {
                            bhVar.m = iR;
                        } else {
                            bhVar.d(iR);
                        }
                    } else if (z4 && z2) {
                        f(xdVar, 2, bhVar2.g, 1, bhVar3.g);
                        bhVar = xdVar.d.e;
                        iR = xdVar.r();
                        if (i == 3) {
                            bhVar.m = iR;
                        } else {
                            bhVar.d(iR);
                        }
                    }
                    if (!xdVar.a && (l8Var = xdVar.e.l) != null) {
                        l8Var.d(xdVar.a0);
                    }
                }
                xdVar.a = true;
                if (!xdVar.a) {
                }
            }
        }
    }
}
