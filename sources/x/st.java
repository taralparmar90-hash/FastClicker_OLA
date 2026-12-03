package x;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class st {
    public static boolean q = false;
    public final q60 d;
    public final aj0 m;
    public g7 p;
    public int a = 1000;
    public boolean b = false;
    public int c = 0;
    public int e = 32;
    public int f = 32;
    public boolean h = false;
    public boolean[] i = new boolean[32];
    public int j = 1;
    public int k = 0;
    public int l = 32;
    public uh0[] n = new uh0[1000];
    public int o = 0;
    public g7[] g = new g7[32];

    public st() {
        s();
        aj0 aj0Var = new aj0(1);
        this.m = aj0Var;
        q60 q60Var = new q60(aj0Var);
        q60Var.f = new uh0[128];
        q60Var.g = new uh0[128];
        q60Var.h = 0;
        q60Var.i = new z1(q60Var, q60Var);
        this.d = q60Var;
        this.p = new g7(aj0Var);
    }

    public static int n(hd hdVar) {
        uh0 uh0Var = hdVar.i;
        if (uh0Var != null) {
            return (int) (uh0Var.j + 0.5f);
        }
        return 0;
    }

    public final uh0 a(int i) {
        uh0 uh0Var = (uh0) ((d40) this.m.c).a();
        if (uh0Var == null) {
            uh0Var = new uh0(i);
        } else {
            uh0Var.c();
        }
        uh0Var.q = i;
        int i2 = this.o;
        int i3 = this.a;
        if (i2 >= i3) {
            int i4 = i3 * 2;
            this.a = i4;
            this.n = (uh0[]) Arrays.copyOf(this.n, i4);
        }
        uh0[] uh0VarArr = this.n;
        int i5 = this.o;
        this.o = i5 + 1;
        uh0VarArr[i5] = uh0Var;
        return uh0Var;
    }

    public final void b(uh0 uh0Var, uh0 uh0Var2, int i, float f, uh0 uh0Var3, uh0 uh0Var4, int i2, int i3) {
        int i4;
        float f2;
        g7 g7VarL = l();
        if (uh0Var2 == uh0Var3) {
            g7VarL.d.e(uh0Var, 1.0f);
            g7VarL.d.e(uh0Var4, 1.0f);
            g7VarL.d.e(uh0Var2, -2.0f);
        } else if (f == 0.5f) {
            g7VarL.d.e(uh0Var, 1.0f);
            g7VarL.d.e(uh0Var2, -1.0f);
            g7VarL.d.e(uh0Var3, -1.0f);
            g7VarL.d.e(uh0Var4, 1.0f);
            if (i > 0 || i2 > 0) {
                i4 = (-i) + i2;
                f2 = i4;
                g7VarL.b = f2;
            }
        } else if (f <= 0.0f) {
            g7VarL.d.e(uh0Var, -1.0f);
            g7VarL.d.e(uh0Var2, 1.0f);
            f2 = i;
            g7VarL.b = f2;
        } else if (f >= 1.0f) {
            g7VarL.d.e(uh0Var4, -1.0f);
            g7VarL.d.e(uh0Var3, 1.0f);
            i4 = -i2;
            f2 = i4;
            g7VarL.b = f2;
        } else {
            float f3 = 1.0f - f;
            g7VarL.d.e(uh0Var, f3 * 1.0f);
            g7VarL.d.e(uh0Var2, f3 * (-1.0f));
            g7VarL.d.e(uh0Var3, (-1.0f) * f);
            g7VarL.d.e(uh0Var4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                g7VarL.b = (i2 * f) + ((-i) * f3);
            }
        }
        if (i3 != 8) {
            g7VarL.a(this, i3);
        }
        c(g7VarL);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0195  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00de  */
    public final void c(g7 g7Var) {
        boolean z;
        boolean z2;
        uh0 uh0VarF;
        ArrayList arrayList;
        if (this.k + 1 >= this.l || this.j + 1 >= this.f) {
            o();
        }
        if (!g7Var.e) {
            if (this.g.length != 0) {
                boolean z3 = false;
                while (!z3) {
                    int iK = g7Var.d.k();
                    int i = 0;
                    while (true) {
                        arrayList = g7Var.c;
                        if (i >= iK) {
                            break;
                        }
                        uh0 uh0VarF2 = g7Var.d.f(i);
                        if (uh0VarF2.h != -1 || uh0VarF2.k) {
                            arrayList.add(uh0VarF2);
                        }
                        i++;
                    }
                    int size = arrayList.size();
                    if (size > 0) {
                        for (int i2 = 0; i2 < size; i2++) {
                            uh0 uh0Var = (uh0) arrayList.get(i2);
                            if (uh0Var.k) {
                                g7Var.h(this, uh0Var, true);
                            } else {
                                g7Var.i(this, this.g[uh0Var.h], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z3 = true;
                    }
                }
                if (g7Var.a != null && g7Var.d.k() == 0) {
                    g7Var.e = true;
                    this.b = true;
                }
            }
            if (g7Var.e()) {
                return;
            }
            float f = g7Var.b;
            if (f < 0.0f) {
                g7Var.b = f * (-1.0f);
                g7Var.d.j();
            }
            int iK2 = g7Var.d.k();
            float f2 = 0.0f;
            float f3 = 0.0f;
            uh0 uh0Var2 = null;
            uh0 uh0Var3 = null;
            boolean z4 = false;
            boolean z5 = false;
            for (int i3 = 0; i3 < iK2; i3++) {
                float fA = g7Var.d.a(i3);
                uh0 uh0VarF3 = g7Var.d.f(i3);
                if (uh0VarF3.q == 1) {
                    if (uh0Var2 == null) {
                        if (uh0VarF3.p <= 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        uh0Var2 = uh0VarF3;
                        f2 = fA;
                    } else {
                        if (f2 > fA) {
                            if (uh0VarF3.p > 1) {
                                z4 = false;
                            }
                            uh0Var2 = uh0VarF3;
                            f2 = fA;
                        } else if (z4 || uh0VarF3.p > 1) {
                        }
                        z4 = true;
                        uh0Var2 = uh0VarF3;
                        f2 = fA;
                    }
                } else if (uh0Var2 == null && fA < 0.0f) {
                    if (uh0Var3 == null) {
                        if (uh0VarF3.p <= 1) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        uh0Var3 = uh0VarF3;
                        f3 = fA;
                    } else {
                        if (f3 > fA) {
                            if (uh0VarF3.p > 1) {
                                z5 = false;
                            }
                            uh0Var3 = uh0VarF3;
                            f3 = fA;
                        } else if (z5 || uh0VarF3.p > 1) {
                        }
                        z5 = true;
                        uh0Var3 = uh0VarF3;
                        f3 = fA;
                    }
                }
            }
            if (uh0Var2 == null) {
                uh0Var2 = uh0Var3;
            }
            if (uh0Var2 == null) {
                z = true;
            } else {
                g7Var.g(uh0Var2);
                z = false;
            }
            if (g7Var.d.k() == 0) {
                g7Var.e = true;
            }
            if (z) {
                if (this.j + 1 >= this.f) {
                    o();
                }
                uh0 uh0VarA = a(3);
                int i4 = this.c + 1;
                this.c = i4;
                this.j++;
                uh0VarA.g = i4;
                aj0 aj0Var = this.m;
                ((uh0[]) aj0Var.d)[i4] = uh0VarA;
                g7Var.a = uh0VarA;
                int i5 = this.k;
                h(g7Var);
                if (this.k == i5 + 1) {
                    g7 g7Var2 = this.p;
                    g7Var2.getClass();
                    g7Var2.a = null;
                    g7Var2.d.clear();
                    for (int i6 = 0; i6 < g7Var.d.k(); i6++) {
                        g7Var2.d.g(g7Var.d.f(i6), g7Var.d.a(i6), true);
                    }
                    r(this.p);
                    if (uh0VarA.h == -1) {
                        if (g7Var.a == uh0VarA && (uh0VarF = g7Var.f(null, uh0VarA)) != null) {
                            g7Var.g(uh0VarF);
                        }
                        if (!g7Var.e) {
                            g7Var.a.e(this, g7Var);
                        }
                        ((d40) aj0Var.b).b(g7Var);
                        this.k--;
                    }
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            uh0 uh0Var4 = g7Var.a;
            if (uh0Var4 == null) {
                return;
            }
            if ((uh0Var4.q != 1 && g7Var.b < 0.0f) || z2) {
                return;
            }
        }
        h(g7Var);
    }

    public final void d(uh0 uh0Var, int i) {
        g7 g7VarL;
        f7 f7Var;
        float f;
        int i2 = uh0Var.h;
        if (i2 == -1) {
            uh0Var.d(this, i);
            for (int i3 = 0; i3 < this.c + 1; i3++) {
                uh0 uh0Var2 = ((uh0[]) this.m.d)[i3];
            }
            return;
        }
        if (i2 != -1) {
            g7 g7Var = this.g[i2];
            if (!g7Var.e) {
                if (g7Var.d.k() == 0) {
                    g7Var.e = true;
                } else {
                    g7VarL = l();
                    if (i < 0) {
                        g7VarL.b = i * (-1);
                        f7Var = g7VarL.d;
                        f = 1.0f;
                    } else {
                        g7VarL.b = i;
                        f7Var = g7VarL.d;
                        f = -1.0f;
                    }
                    f7Var.e(uh0Var, f);
                }
            }
            g7Var.b = i;
            return;
        }
        g7VarL = l();
        g7VarL.a = uh0Var;
        float f2 = i;
        uh0Var.j = f2;
        g7VarL.b = f2;
        g7VarL.e = true;
        c(g7VarL);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    public final void e(uh0 uh0Var, uh0 uh0Var2, int i, int i2) {
        boolean z;
        if (i2 == 8 && uh0Var2.k && uh0Var.h == -1) {
            uh0Var.d(this, uh0Var2.j + i);
            return;
        }
        g7 g7VarL = l();
        if (i == 0) {
            g7VarL.d.e(uh0Var, -1.0f);
            g7VarL.d.e(uh0Var2, 1.0f);
        } else {
            if (i < 0) {
                i *= -1;
                z = true;
            } else {
                z = false;
            }
            g7VarL.b = i;
            if (z) {
                g7VarL.d.e(uh0Var, 1.0f);
                g7VarL.d.e(uh0Var2, -1.0f);
            } else {
                g7VarL.d.e(uh0Var, -1.0f);
                g7VarL.d.e(uh0Var2, 1.0f);
            }
        }
        if (i2 != 8) {
            g7VarL.a(this, i2);
        }
        c(g7VarL);
    }

    public final void f(uh0 uh0Var, uh0 uh0Var2, int i, int i2) {
        g7 g7VarL = l();
        uh0 uh0VarM = m();
        uh0VarM.i = 0;
        g7VarL.b(uh0Var, uh0Var2, uh0VarM, i);
        if (i2 != 8) {
            g7VarL.d.e(j(i2), (int) (g7VarL.d.b(uh0VarM) * (-1.0f)));
        }
        c(g7VarL);
    }

    public final void g(uh0 uh0Var, uh0 uh0Var2, int i, int i2) {
        g7 g7VarL = l();
        uh0 uh0VarM = m();
        uh0VarM.i = 0;
        g7VarL.c(uh0Var, uh0Var2, uh0VarM, i);
        if (i2 != 8) {
            g7VarL.d.e(j(i2), (int) (g7VarL.d.b(uh0VarM) * (-1.0f)));
        }
        c(g7VarL);
    }

    public final void h(g7 g7Var) {
        int i;
        if (g7Var.e) {
            g7Var.a.d(this, g7Var.b);
        } else {
            g7[] g7VarArr = this.g;
            int i2 = this.k;
            g7VarArr[i2] = g7Var;
            uh0 uh0Var = g7Var.a;
            uh0Var.h = i2;
            this.k = i2 + 1;
            uh0Var.e(this, g7Var);
        }
        if (this.b) {
            int i3 = 0;
            while (i3 < this.k) {
                if (this.g[i3] == null) {
                    System.out.println("WTF");
                }
                g7 g7Var2 = this.g[i3];
                if (g7Var2 != null && g7Var2.e) {
                    g7Var2.a.d(this, g7Var2.b);
                    ((d40) this.m.b).b(g7Var2);
                    this.g[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.k;
                        if (i4 >= i) {
                            break;
                        }
                        g7[] g7VarArr2 = this.g;
                        int i6 = i4 - 1;
                        g7 g7Var3 = g7VarArr2[i4];
                        g7VarArr2[i6] = g7Var3;
                        uh0 uh0Var2 = g7Var3.a;
                        if (uh0Var2.h == i4) {
                            uh0Var2.h = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.g[i5] = null;
                    }
                    this.k = i - 1;
                    i3--;
                }
                i3++;
            }
            this.b = false;
        }
    }

    public final void i() {
        for (int i = 0; i < this.k; i++) {
            g7 g7Var = this.g[i];
            g7Var.a.j = g7Var.b;
        }
    }

    public final uh0 j(int i) {
        if (this.j + 1 >= this.f) {
            o();
        }
        uh0 uh0VarA = a(4);
        int i2 = this.c + 1;
        this.c = i2;
        this.j++;
        uh0VarA.g = i2;
        uh0VarA.i = i;
        ((uh0[]) this.m.d)[i2] = uh0VarA;
        q60 q60Var = this.d;
        q60Var.i.g = uh0VarA;
        float[] fArr = uh0VarA.m;
        Arrays.fill(fArr, 0.0f);
        fArr[uh0VarA.i] = 1.0f;
        q60Var.j(uh0VarA);
        return uh0VarA;
    }

    public final uh0 k(Object obj) {
        uh0 uh0Var = null;
        if (obj == null) {
            return null;
        }
        if (this.j + 1 >= this.f) {
            o();
        }
        if (obj instanceof hd) {
            hd hdVar = (hd) obj;
            uh0Var = hdVar.i;
            if (uh0Var == null) {
                hdVar.k();
                uh0Var = hdVar.i;
            }
            int i = uh0Var.g;
            aj0 aj0Var = this.m;
            if (i == -1 || i > this.c || ((uh0[]) aj0Var.d)[i] == null) {
                if (i != -1) {
                    uh0Var.c();
                }
                int i2 = this.c + 1;
                this.c = i2;
                this.j++;
                uh0Var.g = i2;
                uh0Var.q = 1;
                ((uh0[]) aj0Var.d)[i2] = uh0Var;
            }
        }
        return uh0Var;
    }

    public final g7 l() {
        aj0 aj0Var = this.m;
        g7 g7Var = (g7) ((d40) aj0Var.b).a();
        if (g7Var == null) {
            return new g7(aj0Var);
        }
        g7Var.a = null;
        g7Var.d.clear();
        g7Var.b = 0.0f;
        g7Var.e = false;
        return g7Var;
    }

    public final uh0 m() {
        if (this.j + 1 >= this.f) {
            o();
        }
        uh0 uh0VarA = a(3);
        int i = this.c + 1;
        this.c = i;
        this.j++;
        uh0VarA.g = i;
        ((uh0[]) this.m.d)[i] = uh0VarA;
        return uh0VarA;
    }

    public final void o() {
        int i = this.e * 2;
        this.e = i;
        this.g = (g7[]) Arrays.copyOf(this.g, i);
        aj0 aj0Var = this.m;
        aj0Var.d = (uh0[]) Arrays.copyOf((uh0[]) aj0Var.d, this.e);
        int i2 = this.e;
        this.i = new boolean[i2];
        this.f = i2;
        this.l = i2;
    }

    public final void p() {
        q60 q60Var = this.d;
        if (q60Var.e()) {
            i();
            return;
        }
        if (this.h) {
            for (int i = 0; i < this.k; i++) {
                if (this.g[i].e) {
                }
            }
            i();
            return;
        }
        q(q60Var);
    }

    public final void q(q60 q60Var) {
        for (int i = 0; i < this.k; i++) {
            g7 g7Var = this.g[i];
            int i2 = 1;
            if (g7Var.a.q != 1) {
                float f = 0.0f;
                if (g7Var.b < 0.0f) {
                    boolean z = false;
                    int i3 = 0;
                    while (!z) {
                        i3 += i2;
                        float f2 = Float.MAX_VALUE;
                        int i4 = -1;
                        int i5 = -1;
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < this.k) {
                            g7 g7Var2 = this.g[i6];
                            if (g7Var2.a.q != i2 && !g7Var2.e && g7Var2.b < f) {
                                int iK = g7Var2.d.k();
                                int i8 = 0;
                                while (i8 < iK) {
                                    uh0 uh0VarF = g7Var2.d.f(i8);
                                    float fB = g7Var2.d.b(uh0VarF);
                                    if (fB > f) {
                                        for (int i9 = 0; i9 < 9; i9++) {
                                            float f3 = uh0VarF.l[i9] / fB;
                                            if ((f3 < f2 && i9 == i7) || i9 > i7) {
                                                i7 = i9;
                                                i5 = uh0VarF.g;
                                                i4 = i6;
                                                f2 = f3;
                                            }
                                        }
                                    }
                                    i8++;
                                    f = 0.0f;
                                }
                            }
                            i6++;
                            f = 0.0f;
                            i2 = 1;
                        }
                        if (i4 != -1) {
                            g7 g7Var3 = this.g[i4];
                            g7Var3.a.h = -1;
                            g7Var3.g(((uh0[]) this.m.d)[i5]);
                            uh0 uh0Var = g7Var3.a;
                            uh0Var.h = i4;
                            uh0Var.e(this, g7Var3);
                        } else {
                            z = true;
                        }
                        if (i3 > this.j / 2) {
                            z = true;
                        }
                        f = 0.0f;
                        i2 = 1;
                    }
                    break;
                }
            }
        }
        r(q60Var);
        i();
    }

    public final void r(g7 g7Var) {
        for (int i = 0; i < this.j; i++) {
            this.i[i] = false;
        }
        boolean z = false;
        int i2 = 0;
        while (!z) {
            i2++;
            if (i2 >= this.j * 2) {
                return;
            }
            uh0 uh0Var = g7Var.a;
            if (uh0Var != null) {
                this.i[uh0Var.g] = true;
            }
            uh0 uh0VarD = g7Var.d(this.i);
            if (uh0VarD != null) {
                boolean[] zArr = this.i;
                int i3 = uh0VarD.g;
                if (zArr[i3]) {
                    return;
                } else {
                    zArr[i3] = true;
                }
            }
            if (uh0VarD != null) {
                float f = Float.MAX_VALUE;
                int i4 = -1;
                for (int i5 = 0; i5 < this.k; i5++) {
                    g7 g7Var2 = this.g[i5];
                    if (g7Var2.a.q != 1 && !g7Var2.e && g7Var2.d.i(uh0VarD)) {
                        float fB = g7Var2.d.b(uh0VarD);
                        if (fB < 0.0f) {
                            float f2 = (-g7Var2.b) / fB;
                            if (f2 < f) {
                                i4 = i5;
                                f = f2;
                            }
                        }
                    }
                }
                if (i4 > -1) {
                    g7 g7Var3 = this.g[i4];
                    g7Var3.a.h = -1;
                    g7Var3.g(uh0VarD);
                    uh0 uh0Var2 = g7Var3.a;
                    uh0Var2.h = i4;
                    uh0Var2.e(this, g7Var3);
                }
            } else {
                z = true;
            }
        }
    }

    public final void s() {
        for (int i = 0; i < this.k; i++) {
            g7 g7Var = this.g[i];
            if (g7Var != null) {
                ((d40) this.m.b).b(g7Var);
            }
            this.g[i] = null;
        }
    }

    public final void t() {
        aj0 aj0Var;
        int i = 0;
        while (true) {
            aj0Var = this.m;
            uh0[] uh0VarArr = (uh0[]) aj0Var.d;
            if (i >= uh0VarArr.length) {
                break;
            }
            uh0 uh0Var = uh0VarArr[i];
            if (uh0Var != null) {
                uh0Var.c();
            }
            i++;
        }
        d40 d40Var = (d40) aj0Var.c;
        uh0[] uh0VarArr2 = this.n;
        int length = this.o;
        d40Var.getClass();
        if (length > uh0VarArr2.length) {
            length = uh0VarArr2.length;
        }
        for (int i2 = 0; i2 < length; i2++) {
            uh0 uh0Var2 = uh0VarArr2[i2];
            int i3 = d40Var.c;
            Object[] objArr = d40Var.b;
            if (i3 < objArr.length) {
                objArr[i3] = uh0Var2;
                d40Var.c = i3 + 1;
            }
        }
        this.o = 0;
        Arrays.fill((uh0[]) aj0Var.d, (Object) null);
        this.c = 0;
        q60 q60Var = this.d;
        q60Var.h = 0;
        q60Var.b = 0.0f;
        this.j = 1;
        for (int i4 = 0; i4 < this.k; i4++) {
            g7 g7Var = this.g[i4];
        }
        s();
        this.k = 0;
        this.p = new g7(aj0Var);
    }
}
