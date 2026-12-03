package x;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class g7 {
    public final f7 d;
    public uh0 a = null;
    public float b = 0.0f;
    public final ArrayList c = new ArrayList();
    public boolean e = false;

    public g7(aj0 aj0Var) {
        this.d = new y6(this, aj0Var);
    }

    public final void a(st stVar, int i) {
        this.d.e(stVar.j(i), 1.0f);
        this.d.e(stVar.j(i), -1.0f);
    }

    public final void b(uh0 uh0Var, uh0 uh0Var2, uh0 uh0Var3, int i) {
        boolean z;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            } else {
                z = false;
            }
            this.b = i;
            if (z) {
                this.d.e(uh0Var, 1.0f);
                this.d.e(uh0Var2, -1.0f);
                this.d.e(uh0Var3, -1.0f);
                return;
            }
        }
        this.d.e(uh0Var, -1.0f);
        this.d.e(uh0Var2, 1.0f);
        this.d.e(uh0Var3, 1.0f);
    }

    public final void c(uh0 uh0Var, uh0 uh0Var2, uh0 uh0Var3, int i) {
        boolean z;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            } else {
                z = false;
            }
            this.b = i;
            if (z) {
                this.d.e(uh0Var, 1.0f);
                this.d.e(uh0Var2, -1.0f);
                this.d.e(uh0Var3, 1.0f);
                return;
            }
        }
        this.d.e(uh0Var, -1.0f);
        this.d.e(uh0Var2, 1.0f);
        this.d.e(uh0Var3, -1.0f);
    }

    public uh0 d(boolean[] zArr) {
        return f(zArr, null);
    }

    public boolean e() {
        return this.a == null && this.b == 0.0f && this.d.k() == 0;
    }

    public final uh0 f(boolean[] zArr, uh0 uh0Var) {
        int i;
        int iK = this.d.k();
        uh0 uh0Var2 = null;
        float f = 0.0f;
        for (int i2 = 0; i2 < iK; i2++) {
            float fA = this.d.a(i2);
            if (fA < 0.0f) {
                uh0 uh0VarF = this.d.f(i2);
                if ((zArr == null || !zArr[uh0VarF.g]) && uh0VarF != uh0Var && (((i = uh0VarF.q) == 3 || i == 4) && fA < f)) {
                    f = fA;
                    uh0Var2 = uh0VarF;
                }
            }
        }
        return uh0Var2;
    }

    public final void g(uh0 uh0Var) {
        uh0 uh0Var2 = this.a;
        if (uh0Var2 != null) {
            this.d.e(uh0Var2, -1.0f);
            this.a.h = -1;
            this.a = null;
        }
        float fC = this.d.c(uh0Var, true) * (-1.0f);
        this.a = uh0Var;
        if (fC == 1.0f) {
            return;
        }
        this.b /= fC;
        this.d.h(fC);
    }

    public final void h(st stVar, uh0 uh0Var, boolean z) {
        if (uh0Var == null || !uh0Var.k) {
            return;
        }
        float fB = this.d.b(uh0Var);
        this.b = (uh0Var.j * fB) + this.b;
        this.d.c(uh0Var, z);
        if (z) {
            uh0Var.b(this);
        }
        if (this.d.k() == 0) {
            this.e = true;
            stVar.b = true;
        }
    }

    public void i(st stVar, g7 g7Var, boolean z) {
        float fD = this.d.d(g7Var, z);
        this.b = (g7Var.b * fD) + this.b;
        if (z) {
            g7Var.a.b(this);
        }
        if (this.a == null || this.d.k() != 0) {
            return;
        }
        this.e = true;
        stVar.b = true;
    }

    public String toString() {
        boolean z;
        String str;
        String strH = th0.h(this.a == null ? "0" : "" + this.a, " = ");
        if (this.b != 0.0f) {
            strH = strH + this.b;
            z = true;
        } else {
            z = false;
        }
        int iK = this.d.k();
        for (int i = 0; i < iK; i++) {
            uh0 uh0VarF = this.d.f(i);
            if (uh0VarF != null) {
                float fA = this.d.a(i);
                if (fA != 0.0f) {
                    String string = uh0VarF.toString();
                    if (z) {
                        if (fA > 0.0f) {
                            strH = th0.h(strH, " + ");
                        } else {
                            str = " - ";
                            strH = th0.h(strH, str);
                            fA *= -1.0f;
                        }
                    } else if (fA < 0.0f) {
                        str = "- ";
                        strH = th0.h(strH, str);
                        fA *= -1.0f;
                    }
                    strH = fA == 1.0f ? th0.h(strH, string) : strH + fA + " " + string;
                    z = true;
                }
            }
        }
        return !z ? th0.h(strH, "0.0") : strH;
    }
}
