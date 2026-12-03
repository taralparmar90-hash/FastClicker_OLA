package x;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class q60 extends g7 {
    public uh0[] f;
    public uh0[] g;
    public int h;
    public z1 i;

    @Override // x.g7
    public final uh0 d(boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.h; i2++) {
            uh0[] uh0VarArr = this.f;
            uh0 uh0Var = uh0VarArr[i2];
            if (!zArr[uh0Var.g]) {
                z1 z1Var = this.i;
                z1Var.g = uh0Var;
                int i3 = 8;
                if (i != -1) {
                    uh0 uh0Var2 = uh0VarArr[i];
                    while (i3 >= 0) {
                        float f = uh0Var2.m[i3];
                        float f2 = ((uh0) z1Var.g).m[i3];
                        if (f2 != f) {
                            if (f2 >= f) {
                                break;
                            }
                            i = i2;
                            break;
                            break;
                        }
                        i3--;
                    }
                } else {
                    while (i3 >= 0) {
                        float f3 = ((uh0) z1Var.g).m[i3];
                        if (f3 > 0.0f) {
                            break;
                        }
                        if (f3 < 0.0f) {
                            i = i2;
                            break;
                        }
                        i3--;
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.f[i];
    }

    @Override // x.g7
    public final boolean e() {
        return this.h == 0;
    }

    @Override // x.g7
    public final void i(st stVar, g7 g7Var, boolean z) {
        uh0 uh0Var = g7Var.a;
        if (uh0Var == null) {
            return;
        }
        f7 f7Var = g7Var.d;
        int iK = f7Var.k();
        for (int i = 0; i < iK; i++) {
            uh0 uh0VarF = f7Var.f(i);
            float fA = f7Var.a(i);
            z1 z1Var = this.i;
            z1Var.g = uh0VarF;
            boolean z2 = uh0VarF.f;
            float[] fArr = uh0Var.m;
            if (z2) {
                boolean z3 = true;
                for (int i2 = 0; i2 < 9; i2++) {
                    float[] fArr2 = ((uh0) z1Var.g).m;
                    float f = (fArr[i2] * fA) + fArr2[i2];
                    fArr2[i2] = f;
                    if (Math.abs(f) < 1.0E-4f) {
                        ((uh0) z1Var.g).m[i2] = 0.0f;
                    } else {
                        z3 = false;
                    }
                }
                if (z3) {
                    ((q60) z1Var.i).k((uh0) z1Var.g);
                }
            } else {
                for (int i3 = 0; i3 < 9; i3++) {
                    float f2 = fArr[i3];
                    if (f2 != 0.0f) {
                        float f3 = f2 * fA;
                        if (Math.abs(f3) < 1.0E-4f) {
                            f3 = 0.0f;
                        }
                        ((uh0) z1Var.g).m[i3] = f3;
                    } else {
                        ((uh0) z1Var.g).m[i3] = 0.0f;
                    }
                }
                j(uh0VarF);
            }
            this.b = (g7Var.b * fA) + this.b;
        }
        k(uh0Var);
    }

    public final void j(uh0 uh0Var) {
        int i;
        int i2 = this.h + 1;
        uh0[] uh0VarArr = this.f;
        if (i2 > uh0VarArr.length) {
            uh0[] uh0VarArr2 = (uh0[]) Arrays.copyOf(uh0VarArr, uh0VarArr.length * 2);
            this.f = uh0VarArr2;
            this.g = (uh0[]) Arrays.copyOf(uh0VarArr2, uh0VarArr2.length * 2);
        }
        uh0[] uh0VarArr3 = this.f;
        int i3 = this.h;
        uh0VarArr3[i3] = uh0Var;
        int i4 = i3 + 1;
        this.h = i4;
        if (i4 > 1 && uh0VarArr3[i3].g > uh0Var.g) {
            int i5 = 0;
            while (true) {
                i = this.h;
                if (i5 >= i) {
                    break;
                }
                this.g[i5] = this.f[i5];
                i5++;
            }
            Arrays.sort(this.g, 0, i, new p60(0, this));
            for (int i6 = 0; i6 < this.h; i6++) {
                this.f[i6] = this.g[i6];
            }
        }
        uh0Var.f = true;
        uh0Var.a(this);
    }

    public final void k(uh0 uh0Var) {
        int i = 0;
        while (i < this.h) {
            if (this.f[i] == uh0Var) {
                while (true) {
                    int i2 = this.h;
                    if (i >= i2 - 1) {
                        this.h = i2 - 1;
                        uh0Var.f = false;
                        return;
                    } else {
                        uh0[] uh0VarArr = this.f;
                        int i3 = i + 1;
                        uh0VarArr[i] = uh0VarArr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // x.g7
    public final String toString() {
        String str = " goal -> (" + this.b + ") : ";
        for (int i = 0; i < this.h; i++) {
            uh0 uh0Var = this.f[i];
            z1 z1Var = this.i;
            z1Var.g = uh0Var;
            str = str + z1Var + " ";
        }
        return str;
    }
}
