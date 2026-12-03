package x;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class d2 {
    public final o90 d;
    public final d40 a = new d40(30, 1);
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final f60 e = new f60(2, this);

    public d2(o90 o90Var) {
        this.d = o90Var;
    }

    public final boolean a(int i) {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            c2 c2Var = (c2) arrayList.get(i2);
            int i3 = c2Var.a;
            if (i3 == 8) {
                if (f(c2Var.d, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = c2Var.b;
                int i5 = c2Var.d + i4;
                while (i4 < i5) {
                    if (f(i4, i2 + 1) == i) {
                        return true;
                    }
                    i4++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public final void b() {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            this.d.a((c2) arrayList.get(i));
        }
        k(arrayList);
    }

    public final void c() {
        b();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            c2 c2Var = (c2) arrayList.get(i);
            int i2 = c2Var.a;
            o90 o90Var = this.d;
            if (i2 == 1) {
                o90Var.a(c2Var);
                o90Var.d(c2Var.b, c2Var.d);
            } else if (i2 == 2) {
                o90Var.a(c2Var);
                int i3 = c2Var.b;
                int i4 = c2Var.d;
                RecyclerView recyclerView = o90Var.a;
                recyclerView.O(i3, i4, true);
                recyclerView.k0 = true;
                recyclerView.h0.c += i4;
            } else if (i2 == 4) {
                o90Var.a(c2Var);
                o90Var.c(c2Var.b, c2Var.d, c2Var.c);
            } else if (i2 == 8) {
                o90Var.a(c2Var);
                o90Var.e(c2Var.b, c2Var.d);
            }
        }
        k(arrayList);
    }

    public final void d(c2 c2Var) {
        int i;
        d40 d40Var;
        int i2 = c2Var.a;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iL = l(c2Var.b, i2);
        int i3 = c2Var.b;
        int i4 = c2Var.a;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + c2Var);
            }
            i = 1;
        }
        int i5 = 1;
        int i6 = 1;
        while (true) {
            int i7 = c2Var.d;
            d40Var = this.a;
            if (i5 >= i7) {
                break;
            }
            int iL2 = l((i * i5) + c2Var.b, c2Var.a);
            int i8 = c2Var.a;
            if (i8 == 2 ? iL2 != iL : !(i8 == 4 && iL2 == iL + 1)) {
                c2 c2VarH = h(c2Var.c, i8, iL, i6);
                e(c2VarH, i3);
                c2VarH.c = null;
                d40Var.b(c2VarH);
                if (c2Var.a == 4) {
                    i3 += i6;
                }
                i6 = 1;
                iL = iL2;
            } else {
                i6++;
            }
            i5++;
        }
        Object obj = c2Var.c;
        c2Var.c = null;
        d40Var.b(c2Var);
        if (i6 > 0) {
            c2 c2VarH2 = h(obj, c2Var.a, iL, i6);
            e(c2VarH2, i3);
            c2VarH2.c = null;
            d40Var.b(c2VarH2);
        }
    }

    public final void e(c2 c2Var, int i) {
        o90 o90Var = this.d;
        o90Var.a(c2Var);
        int i2 = c2Var.a;
        if (i2 != 2) {
            if (i2 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            o90Var.c(i, c2Var.d, c2Var.c);
        } else {
            int i3 = c2Var.d;
            RecyclerView recyclerView = o90Var.a;
            recyclerView.O(i, i3, true);
            recyclerView.k0 = true;
            recyclerView.h0.c += i3;
        }
    }

    public final int f(int i, int i2) {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        while (i2 < size) {
            c2 c2Var = (c2) arrayList.get(i2);
            int i3 = c2Var.a;
            if (i3 == 8) {
                int i4 = c2Var.b;
                if (i4 == i) {
                    i = c2Var.d;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (c2Var.d <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = c2Var.b;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = c2Var.d;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += c2Var.d;
                }
            }
            i2++;
        }
        return i;
    }

    public final boolean g() {
        return this.b.size() > 0;
    }

    public final c2 h(Object obj, int i, int i2, int i3) {
        c2 c2Var = (c2) this.a.a();
        if (c2Var != null) {
            c2Var.a = i;
            c2Var.b = i2;
            c2Var.d = i3;
            c2Var.c = obj;
            return c2Var;
        }
        c2 c2Var2 = new c2();
        c2Var2.a = i;
        c2Var2.b = i2;
        c2Var2.d = i3;
        c2Var2.c = obj;
        return c2Var2;
    }

    public final void i(c2 c2Var) {
        this.c.add(c2Var);
        int i = c2Var.a;
        o90 o90Var = this.d;
        if (i == 1) {
            o90Var.d(c2Var.b, c2Var.d);
            return;
        }
        if (i == 2) {
            int i2 = c2Var.b;
            int i3 = c2Var.d;
            RecyclerView recyclerView = o90Var.a;
            recyclerView.O(i2, i3, false);
            recyclerView.k0 = true;
            return;
        }
        if (i == 4) {
            o90Var.c(c2Var.b, c2Var.d, c2Var.c);
        } else if (i == 8) {
            o90Var.e(c2Var.b, c2Var.d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + c2Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x019a  */
    /* JADX WARN: Code duplicated, block: B:104:0x019e  */
    /* JADX WARN: Code duplicated, block: B:183:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x0122 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x01a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x006c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0071  */
    /* JADX WARN: Code duplicated, block: B:33:0x0076  */
    /* JADX WARN: Code duplicated, block: B:37:0x0090  */
    /* JADX WARN: Code duplicated, block: B:38:0x0094  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:75:0x0138  */
    /* JADX WARN: Code duplicated, block: B:76:0x013a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0140  */
    /* JADX WARN: Code duplicated, block: B:81:0x014b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0156  */
    /* JADX WARN: Code duplicated, block: B:87:0x0161 A[PHI: r5
  0x0161: PHI (r5v29 int) = (r5v22 int), (r5v32 int) binds: [B:99:0x018e, B:86:0x015f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:88:0x0167  */
    /* JADX WARN: Code duplicated, block: B:89:0x0169  */
    /* JADX WARN: Code duplicated, block: B:91:0x016f  */
    /* JADX WARN: Code duplicated, block: B:94:0x017a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0185  */
    public final void j() {
        byte b;
        int i;
        boolean z;
        byte b2;
        c2 c2VarH;
        int i2;
        int i3;
        int i4;
        c2 c2VarH2;
        boolean z2;
        boolean z3;
        c2 c2VarH3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList = this.b;
        f60 f60Var = this.e;
        f60Var.getClass();
        while (true) {
            int size = arrayList.size() - 1;
            boolean z4 = false;
            while (true) {
                b = -1;
                i = 8;
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (((c2) arrayList.get(size)).a != 8) {
                    z4 = true;
                } else if (z4) {
                    break;
                }
                size--;
            }
            if (size == -1) {
                break;
            }
            int i12 = size + 1;
            c2 c2Var = (c2) arrayList.get(size);
            c2 c2Var2 = (c2) arrayList.get(i12);
            int i13 = c2Var2.a;
            if (i13 != 1) {
                Object obj = f60Var.g;
                if (i13 == 2) {
                    int i14 = c2Var.b;
                    int i15 = c2Var.d;
                    int i16 = c2Var2.b;
                    if (i14 < i15) {
                        z3 = i16 == i14 && c2Var2.d == i15 - i14;
                        z2 = false;
                    } else if (i16 == i15 + 1 && c2Var2.d == i14 - i15) {
                        z3 = true;
                        z2 = true;
                    } else {
                        z2 = true;
                        z3 = false;
                    }
                    int i17 = c2Var2.b;
                    if (i15 < i17) {
                        c2Var2.b = i17 - 1;
                    } else {
                        int i18 = c2Var2.d;
                        if (i15 < i17 + i18) {
                            c2Var2.d = i18 - 1;
                            c2Var.a = 2;
                            c2Var.d = 1;
                            if (c2Var2.d == 0) {
                                arrayList.remove(i12);
                                d2 d2Var = (d2) obj;
                                d2Var.getClass();
                                c2Var2.c = null;
                                d2Var.a.b(c2Var2);
                            }
                        }
                    }
                    int i19 = c2Var.b;
                    int i20 = c2Var2.b;
                    if (i19 <= i20) {
                        c2Var2.b = i20 + 1;
                    } else {
                        int i21 = i20 + c2Var2.d;
                        if (i19 < i21) {
                            c2VarH3 = ((d2) obj).h(null, 2, i19 + 1, i21 - i19);
                            c2Var2.d = c2Var.b - c2Var2.b;
                        }
                        if (z3) {
                            arrayList.set(size, c2Var2);
                            arrayList.remove(i12);
                            d2 d2Var2 = (d2) obj;
                            d2Var2.getClass();
                            c2Var.c = null;
                            d2Var2.a.b(c2Var);
                        } else {
                            if (z2) {
                                if (c2VarH3 != null) {
                                    i10 = c2Var.b;
                                    if (i10 > c2VarH3.b) {
                                        c2Var.b = i10 - c2VarH3.d;
                                    }
                                    i11 = c2Var.d;
                                    if (i11 > c2VarH3.b) {
                                        c2Var.d = i11 - c2VarH3.d;
                                    }
                                }
                                i9 = c2Var.b;
                                if (i9 > c2Var2.b) {
                                    c2Var.b = i9 - c2Var2.d;
                                }
                                i6 = c2Var.d;
                                if (i6 > c2Var2.b) {
                                    c2Var.d = i6 - c2Var2.d;
                                }
                            } else {
                                if (c2VarH3 != null) {
                                    i7 = c2Var.b;
                                    if (i7 >= c2VarH3.b) {
                                        c2Var.b = i7 - c2VarH3.d;
                                    }
                                    i8 = c2Var.d;
                                    if (i8 >= c2VarH3.b) {
                                        c2Var.d = i8 - c2VarH3.d;
                                    }
                                }
                                i5 = c2Var.b;
                                if (i5 >= c2Var2.b) {
                                    c2Var.b = i5 - c2Var2.d;
                                }
                                i6 = c2Var.d;
                                if (i6 >= c2Var2.b) {
                                    c2Var.d = i6 - c2Var2.d;
                                }
                            }
                            arrayList.set(size, c2Var2);
                            if (c2Var.b != c2Var.d) {
                                arrayList.set(i12, c2Var);
                            } else {
                                arrayList.remove(i12);
                            }
                            if (c2VarH3 != null) {
                                arrayList.add(size, c2VarH3);
                            }
                        }
                    }
                    c2VarH3 = null;
                    if (z3) {
                        arrayList.set(size, c2Var2);
                        arrayList.remove(i12);
                        d2 d2Var3 = (d2) obj;
                        d2Var3.getClass();
                        c2Var.c = null;
                        d2Var3.a.b(c2Var);
                    } else {
                        if (z2) {
                            if (c2VarH3 != null) {
                                i10 = c2Var.b;
                                if (i10 > c2VarH3.b) {
                                    c2Var.b = i10 - c2VarH3.d;
                                }
                                i11 = c2Var.d;
                                if (i11 > c2VarH3.b) {
                                    c2Var.d = i11 - c2VarH3.d;
                                }
                            }
                            i9 = c2Var.b;
                            if (i9 > c2Var2.b) {
                                c2Var.b = i9 - c2Var2.d;
                            }
                            i6 = c2Var.d;
                            if (i6 > c2Var2.b) {
                                c2Var.d = i6 - c2Var2.d;
                            }
                        } else {
                            if (c2VarH3 != null) {
                                i7 = c2Var.b;
                                if (i7 >= c2VarH3.b) {
                                    c2Var.b = i7 - c2VarH3.d;
                                }
                                i8 = c2Var.d;
                                if (i8 >= c2VarH3.b) {
                                    c2Var.d = i8 - c2VarH3.d;
                                }
                            }
                            i5 = c2Var.b;
                            if (i5 >= c2Var2.b) {
                                c2Var.b = i5 - c2Var2.d;
                            }
                            i6 = c2Var.d;
                            if (i6 >= c2Var2.b) {
                                c2Var.d = i6 - c2Var2.d;
                            }
                        }
                        arrayList.set(size, c2Var2);
                        if (c2Var.b != c2Var.d) {
                            arrayList.set(i12, c2Var);
                        } else {
                            arrayList.remove(i12);
                        }
                        if (c2VarH3 != null) {
                            arrayList.add(size, c2VarH3);
                        }
                    }
                } else if (i13 == 4) {
                    int i22 = c2Var.d;
                    int i23 = c2Var2.b;
                    if (i22 < i23) {
                        c2Var2.b = i23 - 1;
                    } else {
                        int i24 = c2Var2.d;
                        if (i22 < i23 + i24) {
                            c2Var2.d = i24 - 1;
                            c2VarH = ((d2) obj).h(c2Var2.c, 4, c2Var.b, 1);
                        }
                        i2 = c2Var.b;
                        i3 = c2Var2.b;
                        if (i2 <= i3) {
                            c2Var2.b = i3 + 1;
                        } else {
                            i4 = i3 + c2Var2.d;
                            if (i2 < i4) {
                                int i25 = i4 - i2;
                                c2VarH2 = ((d2) obj).h(c2Var2.c, 4, i2 + 1, i25);
                                c2Var2.d -= i25;
                            }
                            arrayList.set(i12, c2Var);
                            if (c2Var2.d > 0) {
                                arrayList.set(size, c2Var2);
                            } else {
                                arrayList.remove(size);
                                d2 d2Var4 = (d2) obj;
                                d2Var4.getClass();
                                c2Var2.c = null;
                                d2Var4.a.b(c2Var2);
                            }
                            if (c2VarH != null) {
                                arrayList.add(size, c2VarH);
                            }
                            if (c2VarH2 != null) {
                                arrayList.add(size, c2VarH2);
                            }
                        }
                        c2VarH2 = null;
                        arrayList.set(i12, c2Var);
                        if (c2Var2.d > 0) {
                            arrayList.set(size, c2Var2);
                        } else {
                            arrayList.remove(size);
                            d2 d2Var5 = (d2) obj;
                            d2Var5.getClass();
                            c2Var2.c = null;
                            d2Var5.a.b(c2Var2);
                        }
                        if (c2VarH != null) {
                            arrayList.add(size, c2VarH);
                        }
                        if (c2VarH2 != null) {
                            arrayList.add(size, c2VarH2);
                        }
                    }
                    c2VarH = null;
                    i2 = c2Var.b;
                    i3 = c2Var2.b;
                    if (i2 <= i3) {
                        c2Var2.b = i3 + 1;
                    } else {
                        i4 = i3 + c2Var2.d;
                        if (i2 < i4) {
                            int i26 = i4 - i2;
                            c2VarH2 = ((d2) obj).h(c2Var2.c, 4, i2 + 1, i26);
                            c2Var2.d -= i26;
                        }
                        arrayList.set(i12, c2Var);
                        if (c2Var2.d > 0) {
                            arrayList.set(size, c2Var2);
                        } else {
                            arrayList.remove(size);
                            d2 d2Var6 = (d2) obj;
                            d2Var6.getClass();
                            c2Var2.c = null;
                            d2Var6.a.b(c2Var2);
                        }
                        if (c2VarH != null) {
                            arrayList.add(size, c2VarH);
                        }
                        if (c2VarH2 != null) {
                            arrayList.add(size, c2VarH2);
                        }
                    }
                    c2VarH2 = null;
                    arrayList.set(i12, c2Var);
                    if (c2Var2.d > 0) {
                        arrayList.set(size, c2Var2);
                    } else {
                        arrayList.remove(size);
                        d2 d2Var7 = (d2) obj;
                        d2Var7.getClass();
                        c2Var2.c = null;
                        d2Var7.a.b(c2Var2);
                    }
                    if (c2VarH != null) {
                        arrayList.add(size, c2VarH);
                    }
                    if (c2VarH2 != null) {
                        arrayList.add(size, c2VarH2);
                    }
                }
            } else {
                int i27 = c2Var.d;
                int i28 = c2Var2.b;
                int i29 = i27 < i28 ? -1 : 0;
                int i30 = c2Var.b;
                if (i30 < i28) {
                    i29++;
                }
                if (i28 <= i30) {
                    c2Var.b = i30 + c2Var2.d;
                }
                int i31 = c2Var2.b;
                if (i31 <= i27) {
                    c2Var.d = i27 + c2Var2.d;
                }
                c2Var2.b = i31 + i29;
                arrayList.set(size, c2Var2);
                arrayList.set(i12, c2Var);
            }
        }
        int size2 = arrayList.size();
        int i32 = 0;
        while (i32 < size2) {
            c2 c2VarH4 = (c2) arrayList.get(i32);
            int i33 = c2VarH4.a;
            if (i33 != 1) {
                d40 d40Var = this.a;
                o90 o90Var = this.d;
                if (i33 == 2) {
                    int i34 = c2VarH4.b;
                    int i35 = c2VarH4.d + i34;
                    int i36 = i34;
                    int i37 = 0;
                    byte b3 = -1;
                    while (i36 < i35) {
                        if (o90Var.b(i36) != null || a(i36)) {
                            if (b3 == 0) {
                                d(h(null, 2, i34, i37));
                                z = true;
                            } else {
                                z = false;
                            }
                            b2 = 1;
                        } else {
                            if (b3 == 1) {
                                i(h(null, 2, i34, i37));
                                z = true;
                            } else {
                                z = false;
                            }
                            b2 = 0;
                        }
                        if (z) {
                            i36 -= i37;
                            i35 -= i37;
                            i37 = 1;
                        } else {
                            i37++;
                        }
                        i36++;
                        b3 = b2;
                    }
                    if (i37 != c2VarH4.d) {
                        c2VarH4.c = null;
                        d40Var.b(c2VarH4);
                        c2VarH4 = h(null, 2, i34, i37);
                    }
                    if (b3 == 0) {
                        d(c2VarH4);
                    } else {
                        i(c2VarH4);
                    }
                } else if (i33 == 4) {
                    int i38 = c2VarH4.b;
                    int i39 = c2VarH4.d + i38;
                    byte b4 = b;
                    int i40 = i38;
                    int i41 = 0;
                    while (i38 < i39) {
                        if (o90Var.b(i38) != null || a(i38)) {
                            if (b4 == 0) {
                                d(h(c2VarH4.c, 4, i40, i41));
                                i40 = i38;
                                i41 = 0;
                            }
                            b4 = 1;
                        } else {
                            if (b4 == 1) {
                                i(h(c2VarH4.c, 4, i40, i41));
                                i40 = i38;
                                i41 = 0;
                            }
                            b4 = 0;
                        }
                        i41++;
                        i38++;
                    }
                    if (i41 != c2VarH4.d) {
                        Object obj2 = c2VarH4.c;
                        c2VarH4.c = null;
                        d40Var.b(c2VarH4);
                        c2VarH4 = h(obj2, 4, i40, i41);
                    }
                    if (b4 == 0) {
                        d(c2VarH4);
                    } else {
                        i(c2VarH4);
                    }
                } else if (i33 == i) {
                    i(c2VarH4);
                }
            } else {
                i(c2VarH4);
            }
            i32++;
            b = -1;
            i = 8;
        }
        arrayList.clear();
    }

    public final void k(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            c2 c2Var = (c2) arrayList.get(i);
            c2Var.c = null;
            this.a.b(c2Var);
        }
        arrayList.clear();
    }

    public final int l(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            c2 c2Var = (c2) arrayList.get(size);
            int i9 = c2Var.a;
            if (i9 == 8) {
                int i10 = c2Var.b;
                int i11 = c2Var.d;
                if (i10 < i11) {
                    i5 = i10;
                    i4 = i11;
                } else {
                    i4 = i10;
                    i5 = i11;
                }
                if (i < i5 || i > i4) {
                    if (i < i10) {
                        if (i2 == 1) {
                            c2Var.b = i10 + 1;
                            i6 = i11 + 1;
                        } else if (i2 == 2) {
                            c2Var.b = i10 - 1;
                            i6 = i11 - 1;
                        }
                        c2Var.d = i6;
                    }
                } else if (i5 == i10) {
                    if (i2 == 1) {
                        i8 = i11 + 1;
                    } else {
                        if (i2 == 2) {
                            i8 = i11 - 1;
                        }
                        i++;
                    }
                    c2Var.d = i8;
                    i++;
                } else {
                    if (i2 == 1) {
                        i7 = i10 + 1;
                    } else {
                        if (i2 == 2) {
                            i7 = i10 - 1;
                        }
                        i--;
                    }
                    c2Var.b = i7;
                    i--;
                }
            } else {
                int i12 = c2Var.b;
                if (i12 > i) {
                    if (i2 == 1) {
                        i3 = i12 + 1;
                    } else if (i2 == 2) {
                        i3 = i12 - 1;
                    }
                    c2Var.b = i3;
                } else if (i9 == 1) {
                    i -= c2Var.d;
                } else if (i9 == 2) {
                    i += c2Var.d;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            c2 c2Var2 = (c2) arrayList.get(size2);
            int i13 = c2Var2.a;
            d40 d40Var = this.a;
            if (i13 == 8) {
                int i14 = c2Var2.d;
                if (i14 == c2Var2.b || i14 < 0) {
                    arrayList.remove(size2);
                    c2Var2.c = null;
                    d40Var.b(c2Var2);
                }
            } else if (c2Var2.d <= 0) {
                arrayList.remove(size2);
                c2Var2.c = null;
                d40Var.b(c2Var2);
            }
        }
        return i;
    }
}
