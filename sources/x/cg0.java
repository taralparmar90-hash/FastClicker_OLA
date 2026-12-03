package x;

/* JADX INFO: loaded from: classes.dex */
public final class cg0 {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;
    public cg0 f;
    public cg0 g;

    public cg0() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }

    public final cg0 a() {
        cg0 cg0Var = this.f;
        if (cg0Var == this) {
            cg0Var = null;
        }
        cg0 cg0Var2 = this.g;
        yn0.j(cg0Var2);
        cg0Var2.f = this.f;
        cg0 cg0Var3 = this.f;
        yn0.j(cg0Var3);
        cg0Var3.g = this.g;
        this.f = null;
        this.g = null;
        return cg0Var;
    }

    public final void b(cg0 cg0Var) {
        cg0Var.g = this;
        cg0Var.f = this.f;
        cg0 cg0Var2 = this.f;
        yn0.j(cg0Var2);
        cg0Var2.g = cg0Var;
        this.f = cg0Var;
    }

    public final cg0 c() {
        this.d = true;
        return new cg0(this.a, this.b, this.c, true, false);
    }

    public final void d(cg0 cg0Var, int i) {
        if (!cg0Var.e) {
            throw new IllegalStateException("only owner can write".toString());
        }
        int i2 = cg0Var.c;
        int i3 = i2 + i;
        byte[] bArr = cg0Var.a;
        if (i3 > 8192) {
            if (cg0Var.d) {
                throw new IllegalArgumentException();
            }
            int i4 = cg0Var.b;
            if (i3 - i4 > 8192) {
                throw new IllegalArgumentException();
            }
            i7.x1(0, i4, i2, bArr, bArr);
            cg0Var.c -= cg0Var.b;
            cg0Var.b = 0;
        }
        int i5 = cg0Var.c;
        int i6 = this.b;
        i7.x1(i5, i6, i6 + i, this.a, bArr);
        cg0Var.c += i;
        this.b += i;
    }

    public cg0(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        yn0.m(bArr, "data");
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }
}
