package x;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class va extends mr0 {
    public final ArrayList k;
    public int l;

    public va(int i, xd xdVar) {
        xd xdVarM;
        super(xdVar);
        this.k = new ArrayList();
        this.f = i;
        xd xdVarN = this.b;
        while (true) {
            xd xdVar2 = xdVarN;
            xdVarN = xdVarN.n(i);
            xdVarM = xdVar2;
            if (xdVarN == null) {
                break;
            } else {
                i = this.f;
            }
        }
        this.b = xdVarM;
        int i2 = this.f;
        mr0 mr0Var = i2 == 0 ? xdVarM.d : i2 == 1 ? xdVarM.e : null;
        ArrayList<mr0> arrayList = this.k;
        while (true) {
            arrayList.add(mr0Var);
            xdVarM = xdVarM.m(this.f);
            if (xdVarM == null) {
                break;
            }
            int i3 = this.f;
            mr0Var = i3 == 0 ? xdVarM.d : i3 == 1 ? xdVarM.e : null;
        }
        for (mr0 mr0Var2 : arrayList) {
            int i4 = this.f;
            if (i4 == 0) {
                mr0Var2.b.b = this;
            } else if (i4 == 1) {
                mr0Var2.b.c = this;
            }
        }
        if (this.f == 0 && ((yd) this.b.T).v0 && arrayList.size() > 1) {
            this.b = ((mr0) arrayList.get(arrayList.size() - 1)).b;
        }
        this.l = this.f == 0 ? this.b.i0 : this.b.j0;
    }

    /* JADX WARN: Code duplicated, block: B:301:0x00e5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00da  */
    /* JADX WARN: Code duplicated, block: B:67:0x00dd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:91:0x014d  */
    @Override // x.og
    public final void a(og ogVar) {
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        int i7;
        boolean z;
        ArrayList arrayList2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        float f2;
        qg qgVar = this.h;
        if (qgVar.j) {
            qg qgVar2 = this.i;
            if (qgVar2.j) {
                xd xdVar = this.b.T;
                boolean z2 = xdVar instanceof yd ? ((yd) xdVar).v0 : false;
                int i16 = qgVar2.g - qgVar.g;
                ArrayList arrayList3 = this.k;
                int size = arrayList3.size();
                int i17 = 0;
                while (true) {
                    i = -1;
                    i2 = 8;
                    if (i17 >= size) {
                        i17 = -1;
                        break;
                    } else if (((mr0) arrayList3.get(i17)).b.g0 != 8) {
                        break;
                    } else {
                        i17++;
                    }
                }
                int i18 = size - 1;
                for (int i19 = i18; i19 >= 0; i19--) {
                    if (((mr0) arrayList3.get(i19)).b.g0 != 8) {
                        i = i19;
                        break;
                    }
                }
                int i20 = 0;
                while (true) {
                    if (i20 >= 2) {
                        arrayList = arrayList3;
                        i3 = i17;
                        i4 = 0;
                        i5 = 0;
                        i6 = 0;
                        f = 0.0f;
                        break;
                    }
                    int i21 = 0;
                    i6 = 0;
                    int i22 = 0;
                    int i23 = 0;
                    f = 0.0f;
                    while (i21 < size) {
                        mr0 mr0Var = (mr0) arrayList3.get(i21);
                        xd xdVar2 = mr0Var.b;
                        ArrayList arrayList4 = arrayList3;
                        if (xdVar2.g0 == i2) {
                            i14 = i17;
                        } else {
                            i23++;
                            if (i21 > 0 && i21 >= i17) {
                                i6 += mr0Var.h.f;
                            }
                            bh bhVar = mr0Var.e;
                            int i24 = bhVar.g;
                            i14 = i17;
                            boolean z3 = mr0Var.d != 3;
                            if (z3) {
                                int i25 = this.f;
                                if (i25 == 0 && !xdVar2.d.e.j) {
                                    return;
                                }
                                if (i25 == 1 && !xdVar2.e.e.j) {
                                    return;
                                }
                            } else {
                                if (mr0Var.a == 1 && i20 == 0) {
                                    i15 = bhVar.m;
                                    i22++;
                                } else {
                                    if (bhVar.j) {
                                        i15 = i24;
                                    }
                                    if (z3) {
                                        i6 += i15;
                                    } else {
                                        i22++;
                                        f2 = xdVar2.k0[this.f];
                                        if (f2 >= 0.0f) {
                                            f += f2;
                                        }
                                    }
                                    if (i21 >= i18 && i21 < i) {
                                        i6 += -mr0Var.i.f;
                                    }
                                }
                                z3 = true;
                                if (z3) {
                                    i22++;
                                    f2 = xdVar2.k0[this.f];
                                    if (f2 >= 0.0f) {
                                        f += f2;
                                    }
                                } else {
                                    i6 += i15;
                                }
                                if (i21 >= i18) {
                                }
                            }
                            i15 = i24;
                            if (z3) {
                                i22++;
                                f2 = xdVar2.k0[this.f];
                                if (f2 >= 0.0f) {
                                    f += f2;
                                }
                            } else {
                                i6 += i15;
                            }
                            if (i21 >= i18) {
                            }
                        }
                        i21++;
                        arrayList3 = arrayList4;
                        i17 = i14;
                        i2 = 8;
                    }
                    arrayList = arrayList3;
                    i3 = i17;
                    if (i6 < i16 || i22 == 0) {
                        i4 = i22;
                        i5 = i23;
                        break;
                    } else {
                        i20++;
                        arrayList3 = arrayList;
                        i17 = i3;
                        i2 = 8;
                    }
                }
                int i26 = qgVar.g;
                if (z2) {
                    i26 = qgVar2.g;
                }
                if (i6 > i16) {
                    int i27 = (int) (((i6 - i16) / 2.0f) + 0.5f);
                    i26 = z2 ? i26 + i27 : i26 - i27;
                }
                if (i4 > 0) {
                    float f3 = i16 - i6;
                    int i28 = (int) ((f3 / i4) + 0.5f);
                    int i29 = 0;
                    int i30 = 0;
                    while (i29 < size) {
                        ArrayList arrayList5 = arrayList;
                        mr0 mr0Var2 = (mr0) arrayList5.get(i29);
                        int i31 = i28;
                        xd xdVar3 = mr0Var2.b;
                        int i32 = i6;
                        int i33 = i26;
                        if (xdVar3.g0 != 8 && mr0Var2.d == 3) {
                            bh bhVar2 = mr0Var2.e;
                            if (bhVar2.j) {
                                z2 = z2;
                            } else {
                                int i34 = f > 0.0f ? (int) (((xdVar3.k0[this.f] * f3) / f) + 0.5f) : i31;
                                if (this.f == 0) {
                                    i12 = xdVar3.v;
                                    i13 = xdVar3.u;
                                } else {
                                    i12 = xdVar3.y;
                                    i13 = xdVar3.f59x;
                                }
                                int iMax = Math.max(i13, mr0Var2.a == 1 ? Math.min(i34, bhVar2.m) : i34);
                                if (i12 > 0) {
                                    iMax = Math.min(i12, iMax);
                                }
                                if (iMax != i34) {
                                    i30++;
                                    i34 = iMax;
                                }
                                bhVar2.d(i34);
                            }
                        } else {
                            z2 = z2;
                        }
                        i29++;
                        i28 = i31;
                        i6 = i32;
                        i26 = i33;
                        z2 = z2;
                        f3 = f3;
                        arrayList = arrayList5;
                    }
                    i7 = i26;
                    z = z2;
                    arrayList2 = arrayList;
                    int i35 = i6;
                    if (i30 > 0) {
                        i4 -= i30;
                        int i36 = 0;
                        i6 = 0;
                        while (i36 < size) {
                            mr0 mr0Var3 = (mr0) arrayList2.get(i36);
                            if (mr0Var3.b.g0 == 8) {
                                i11 = i3;
                            } else {
                                i11 = i3;
                                if (i36 > 0 && i36 >= i11) {
                                    i6 += mr0Var3.h.f;
                                }
                                i6 += mr0Var3.e.g;
                                if (i36 < i18 && i36 < i) {
                                    i6 += -mr0Var3.i.f;
                                }
                            }
                            i36++;
                            i3 = i11;
                        }
                        i8 = i3;
                    } else {
                        i8 = i3;
                        i6 = i35;
                    }
                    i10 = 2;
                    if (this.l == 2 && i30 == 0) {
                        i9 = 0;
                        this.l = 0;
                    } else {
                        i9 = 0;
                    }
                } else {
                    i7 = i26;
                    z = z2;
                    arrayList2 = arrayList;
                    i8 = i3;
                    i9 = 0;
                    i10 = 2;
                }
                if (i6 > i16) {
                    this.l = i10;
                }
                if (i5 > 0 && i4 == 0 && i8 == i) {
                    this.l = i10;
                }
                int i37 = this.l;
                if (i37 == 1) {
                    int i38 = i5 > 1 ? (i16 - i6) / (i5 - 1) : i5 == 1 ? (i16 - i6) / 2 : i9;
                    if (i4 > 0) {
                        i38 = i9;
                    }
                    int i39 = i7;
                    for (int i40 = i9; i40 < size; i40++) {
                        mr0 mr0Var4 = (mr0) arrayList2.get(z ? size - (i40 + 1) : i40);
                        int i41 = mr0Var4.b.g0;
                        qg qgVar3 = mr0Var4.i;
                        qg qgVar4 = mr0Var4.h;
                        if (i41 == 8) {
                            qgVar4.d(i39);
                            qgVar3.d(i39);
                        } else {
                            if (i40 > 0) {
                                i39 = z ? i39 - i38 : i39 + i38;
                            }
                            if (i40 > 0 && i40 >= i8) {
                                int i42 = qgVar4.f;
                                i39 = z ? i39 - i42 : i39 + i42;
                            }
                            if (z) {
                                qgVar3.d(i39);
                            } else {
                                qgVar4.d(i39);
                            }
                            bh bhVar3 = mr0Var4.e;
                            int i43 = bhVar3.g;
                            if (mr0Var4.d == 3 && mr0Var4.a == 1) {
                                i43 = bhVar3.m;
                            }
                            i39 = z ? i39 - i43 : i39 + i43;
                            if (z) {
                                qgVar4.d(i39);
                            } else {
                                qgVar3.d(i39);
                            }
                            mr0Var4.g = true;
                            if (i40 < i18 && i40 < i) {
                                int i44 = -qgVar3.f;
                                i39 = z ? i39 - i44 : i39 + i44;
                            }
                        }
                    }
                    return;
                }
                if (i37 == 0) {
                    int i45 = (i16 - i6) / (i5 + 1);
                    if (i4 > 0) {
                        i45 = i9;
                    }
                    int i46 = i7;
                    for (int i47 = i9; i47 < size; i47++) {
                        mr0 mr0Var5 = (mr0) arrayList2.get(z ? size - (i47 + 1) : i47);
                        int i48 = mr0Var5.b.g0;
                        qg qgVar5 = mr0Var5.i;
                        qg qgVar6 = mr0Var5.h;
                        if (i48 == 8) {
                            qgVar6.d(i46);
                            qgVar5.d(i46);
                        } else {
                            int i49 = z ? i46 - i45 : i46 + i45;
                            if (i47 > 0 && i47 >= i8) {
                                int i50 = qgVar6.f;
                                i49 = z ? i49 - i50 : i49 + i50;
                            }
                            if (z) {
                                qgVar5.d(i49);
                            } else {
                                qgVar6.d(i49);
                            }
                            bh bhVar4 = mr0Var5.e;
                            int iMin = bhVar4.g;
                            if (mr0Var5.d == 3 && mr0Var5.a == 1) {
                                iMin = Math.min(iMin, bhVar4.m);
                            }
                            i46 = z ? i49 - iMin : i49 + iMin;
                            if (z) {
                                qgVar6.d(i46);
                            } else {
                                qgVar5.d(i46);
                            }
                            if (i47 < i18 && i47 < i) {
                                int i51 = -qgVar5.f;
                                i46 = z ? i46 - i51 : i46 + i51;
                            }
                        }
                    }
                    return;
                }
                if (i37 == 2) {
                    float f4 = this.f == 0 ? this.b.d0 : this.b.e0;
                    if (z) {
                        f4 = 1.0f - f4;
                    }
                    int i52 = (int) (((i16 - i6) * f4) + 0.5f);
                    if (i52 < 0 || i4 > 0) {
                        i52 = i9;
                    }
                    int i53 = z ? i7 - i52 : i7 + i52;
                    for (int i54 = i9; i54 < size; i54++) {
                        mr0 mr0Var6 = (mr0) arrayList2.get(z ? size - (i54 + 1) : i54);
                        int i55 = mr0Var6.b.g0;
                        qg qgVar7 = mr0Var6.i;
                        qg qgVar8 = mr0Var6.h;
                        if (i55 == 8) {
                            qgVar8.d(i53);
                            qgVar7.d(i53);
                        } else {
                            if (i54 > 0 && i54 >= i8) {
                                int i56 = qgVar8.f;
                                i53 = z ? i53 - i56 : i53 + i56;
                            }
                            if (z) {
                                qgVar7.d(i53);
                            } else {
                                qgVar8.d(i53);
                            }
                            bh bhVar5 = mr0Var6.e;
                            int i57 = bhVar5.g;
                            if (mr0Var6.d == 3 && mr0Var6.a == 1) {
                                i57 = bhVar5.m;
                            }
                            i53 = z ? i53 - i57 : i53 + i57;
                            if (z) {
                                qgVar8.d(i53);
                            } else {
                                qgVar7.d(i53);
                            }
                            if (i54 < i18 && i54 < i) {
                                int i58 = -qgVar7.f;
                                i53 = z ? i53 - i58 : i53 + i58;
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009f A[PHI: r0 r1
  0x009f: PHI (r0v9 int) = (r0v6 int), (r0v13 int) binds: [B:29:0x009d, B:19:0x0069] A[DONT_GENERATE, DONT_INLINE]
  0x009f: PHI (r1v10 x.qg) = (r1v7 x.qg), (r1v14 x.qg) binds: [B:29:0x009d, B:19:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // x.mr0
    public final void d() {
        qg qgVarI;
        int iE;
        ArrayList arrayList = this.k;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((mr0) it.next()).d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        xd xdVar = ((mr0) arrayList.get(0)).b;
        xd xdVar2 = ((mr0) arrayList.get(size - 1)).b;
        int i = this.f;
        qg qgVar = this.i;
        qg qgVar2 = this.h;
        if (i == 0) {
            hd hdVar = xdVar.I;
            hd hdVar2 = xdVar2.K;
            qg qgVarI2 = mr0.i(hdVar, 0);
            int iE2 = hdVar.e();
            xd xdVarM = m();
            if (xdVarM != null) {
                iE2 = xdVarM.I.e();
            }
            if (qgVarI2 != null) {
                mr0.b(qgVar2, qgVarI2, iE2);
            }
            qgVarI = mr0.i(hdVar2, 0);
            iE = hdVar2.e();
            xd xdVarN = n();
            if (xdVarN != null) {
                iE = xdVarN.K.e();
            }
            if (qgVarI != null) {
                mr0.b(qgVar, qgVarI, -iE);
            }
        } else {
            hd hdVar3 = xdVar.J;
            hd hdVar4 = xdVar2.L;
            qg qgVarI3 = mr0.i(hdVar3, 1);
            int iE3 = hdVar3.e();
            xd xdVarM2 = m();
            if (xdVarM2 != null) {
                iE3 = xdVarM2.J.e();
            }
            if (qgVarI3 != null) {
                mr0.b(qgVar2, qgVarI3, iE3);
            }
            qgVarI = mr0.i(hdVar4, 1);
            iE = hdVar4.e();
            xd xdVarN2 = n();
            if (xdVarN2 != null) {
                iE = xdVarN2.L.e();
            }
            if (qgVarI != null) {
                mr0.b(qgVar, qgVarI, -iE);
            }
        }
        qgVar2.a = this;
        qgVar.a = this;
    }

    @Override // x.mr0
    public final void e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i >= arrayList.size()) {
                return;
            }
            ((mr0) arrayList.get(i)).e();
            i++;
        }
    }

    @Override // x.mr0
    public final void f() {
        this.c = null;
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            ((mr0) it.next()).f();
        }
    }

    @Override // x.mr0
    public final long j() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            mr0 mr0Var = (mr0) arrayList.get(i);
            j = ((long) mr0Var.i.f) + mr0Var.j() + j + ((long) mr0Var.h.f);
        }
        return j;
    }

    @Override // x.mr0
    public final boolean k() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!((mr0) arrayList.get(i)).k()) {
                return false;
            }
        }
        return true;
    }

    public final xd m() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i >= arrayList.size()) {
                return null;
            }
            xd xdVar = ((mr0) arrayList.get(i)).b;
            if (xdVar.g0 != 8) {
                return xdVar;
            }
            i++;
        }
    }

    public final xd n() {
        ArrayList arrayList = this.k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            xd xdVar = ((mr0) arrayList.get(size)).b;
            if (xdVar.g0 != 8) {
                return xdVar;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f == 0 ? "horizontal : " : "vertical : ");
        for (mr0 mr0Var : this.k) {
            sb.append("<");
            sb.append(mr0Var);
            sb.append("> ");
        }
        return sb.toString();
    }
}
