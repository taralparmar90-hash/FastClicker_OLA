package x;

import java.io.Closeable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class j9 implements Closeable {
    public k9 f;
    public boolean g;
    public cg0 h;
    public byte[] j;
    public long i = -1;
    public int k = -1;
    public int l = -1;

    public final int a(long j) {
        k9 k9Var = this.f;
        if (k9Var == null) {
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        if (j >= -1) {
            long j2 = k9Var.g;
            if (j <= j2) {
                if (j == -1 || j == j2) {
                    this.h = null;
                    this.i = j;
                    this.j = null;
                    this.k = -1;
                    this.l = -1;
                    return -1;
                }
                cg0 cg0Var = k9Var.f;
                cg0 cg0Var2 = this.h;
                long j3 = 0;
                if (cg0Var2 != null) {
                    long j4 = this.i - ((long) (this.k - cg0Var2.b));
                    if (j4 > j) {
                        j2 = j4;
                        cg0Var2 = cg0Var;
                        cg0Var = cg0Var2;
                    } else {
                        j3 = j4;
                    }
                } else {
                    cg0Var2 = cg0Var;
                }
                if (j2 - j > j - j3) {
                    while (true) {
                        yn0.j(cg0Var2);
                        long j5 = ((long) (cg0Var2.c - cg0Var2.b)) + j3;
                        if (j < j5) {
                            break;
                        }
                        cg0Var2 = cg0Var2.f;
                        j3 = j5;
                    }
                } else {
                    while (j2 > j) {
                        yn0.j(cg0Var);
                        cg0Var = cg0Var.g;
                        yn0.j(cg0Var);
                        j2 -= (long) (cg0Var.c - cg0Var.b);
                    }
                    cg0Var2 = cg0Var;
                    j3 = j2;
                }
                if (this.g) {
                    yn0.j(cg0Var2);
                    if (cg0Var2.d) {
                        byte[] bArr = cg0Var2.a;
                        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                        yn0.l(bArrCopyOf, "copyOf(this, size)");
                        cg0 cg0Var3 = new cg0(bArrCopyOf, cg0Var2.b, cg0Var2.c, false, true);
                        if (k9Var.f == cg0Var2) {
                            k9Var.f = cg0Var3;
                        }
                        cg0Var2.b(cg0Var3);
                        cg0 cg0Var4 = cg0Var3.g;
                        yn0.j(cg0Var4);
                        cg0Var4.a();
                        cg0Var2 = cg0Var3;
                    }
                }
                this.h = cg0Var2;
                this.i = j;
                yn0.j(cg0Var2);
                this.j = cg0Var2.a;
                int i = cg0Var2.b + ((int) (j - j3));
                this.k = i;
                int i2 = cg0Var2.c;
                this.l = i2;
                return i2 - i;
            }
        }
        throw new ArrayIndexOutOfBoundsException("offset=" + j + " > size=" + k9Var.g);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f == null) {
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        this.f = null;
        this.h = null;
        this.i = -1L;
        this.j = null;
        this.k = -1;
        this.l = -1;
    }
}
