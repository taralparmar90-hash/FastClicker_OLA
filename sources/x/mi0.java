package x;

/* JADX INFO: loaded from: classes.dex */
public final class mi0 {
    public static final mi0 f = new mi0(zk0.b, 0, 0, 0);
    public final int a;
    public final zk0 b;
    public final int c;
    public final int d;
    public final int e;

    public mi0(zk0 zk0Var, int i, int i2, int i3) {
        this.b = zk0Var;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? 21 : i2 > 31 ? 20 : i2 > 0 ? 10 : 0;
    }

    public final mi0 a(int i) {
        int i2;
        zk0 lh0Var = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int[] iArr = fq.c[i3];
            i3 = 0;
            int i5 = iArr[0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            lh0Var.getClass();
            i4 += i7;
            lh0Var = new lh0(lh0Var, i6, i7);
        }
        int i8 = this.c;
        if (i8 == 0 || i8 == 31) {
            i2 = 18;
        } else {
            i2 = i8 == 62 ? 9 : 8;
        }
        int i9 = i8 + 1;
        mi0 mi0Var = new mi0(lh0Var, i3, i9, i4 + i2);
        return i9 == 2078 ? mi0Var.b(i + 1) : mi0Var;
    }

    public final mi0 b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        zk0 zk0Var = this.b;
        zk0Var.getClass();
        return new mi0(new r8(zk0Var, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(mi0 mi0Var) {
        int i = this.d + (fq.c[this.a][mi0Var.a] >> 16);
        int i2 = this.c;
        int i3 = mi0Var.c;
        if (i2 < i3) {
            i += mi0Var.e - this.e;
        } else if (i2 > i3 && i3 > 0) {
            i += 10;
        }
        return i <= mi0Var.d;
    }

    public final mi0 d(int i, int i2) {
        int i3 = this.d;
        zk0 lh0Var = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = fq.c[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            lh0Var.getClass();
            i3 += i7;
            lh0Var = new lh0(lh0Var, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        lh0Var.getClass();
        return new mi0(new lh0(lh0Var, i2, i8), i, 0, i3 + i8);
    }

    public final mi0 e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = fq.e[i3][i];
        zk0 zk0Var = this.b;
        zk0Var.getClass();
        return new mi0(new lh0(new lh0(zk0Var, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", fq.b[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
