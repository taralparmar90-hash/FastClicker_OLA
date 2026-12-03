package x;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class uh0 implements Comparable {
    public boolean f;
    public float j;
    public int q;
    public int g = -1;
    public int h = -1;
    public int i = 0;
    public boolean k = false;
    public final float[] l = new float[9];
    public final float[] m = new float[9];
    public g7[] n = new g7[16];
    public int o = 0;
    public int p = 0;

    public uh0(int i) {
        this.q = i;
    }

    public final void a(g7 g7Var) {
        int i = 0;
        while (true) {
            int i2 = this.o;
            if (i >= i2) {
                g7[] g7VarArr = this.n;
                if (i2 >= g7VarArr.length) {
                    this.n = (g7[]) Arrays.copyOf(g7VarArr, g7VarArr.length * 2);
                }
                g7[] g7VarArr2 = this.n;
                int i3 = this.o;
                g7VarArr2[i3] = g7Var;
                this.o = i3 + 1;
                return;
            }
            if (this.n[i] == g7Var) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void b(g7 g7Var) {
        int i = this.o;
        int i2 = 0;
        while (i2 < i) {
            if (this.n[i2] == g7Var) {
                while (i2 < i - 1) {
                    g7[] g7VarArr = this.n;
                    int i3 = i2 + 1;
                    g7VarArr[i2] = g7VarArr[i3];
                    i2 = i3;
                }
                this.o--;
                return;
            }
            i2++;
        }
    }

    public final void c() {
        this.q = 5;
        this.i = 0;
        this.g = -1;
        this.h = -1;
        this.j = 0.0f;
        this.k = false;
        int i = this.o;
        for (int i2 = 0; i2 < i; i2++) {
            this.n[i2] = null;
        }
        this.o = 0;
        this.p = 0;
        this.f = false;
        Arrays.fill(this.m, 0.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.g - ((uh0) obj).g;
    }

    public final void d(st stVar, float f) {
        this.j = f;
        this.k = true;
        int i = this.o;
        this.h = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.n[i2].h(stVar, this, false);
        }
        this.o = 0;
    }

    public final void e(st stVar, g7 g7Var) {
        int i = this.o;
        for (int i2 = 0; i2 < i; i2++) {
            this.n[i2].i(stVar, g7Var, false);
        }
        this.o = 0;
    }

    public final String toString() {
        return "" + this.g;
    }
}
