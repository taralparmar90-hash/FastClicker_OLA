package x;

import java.io.Closeable;
import java.io.IOException;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class fr0 implements Closeable {
    public final boolean f;
    public final l9 g;
    public final Random h;
    public final k9 i;
    public boolean j;
    public final byte[] k;
    public final j9 l;

    public fr0(boolean z, l9 l9Var, Random random, boolean z2, boolean z3, long j) {
        yn0.m(l9Var, "sink");
        yn0.m(random, "random");
        this.f = z;
        this.g = l9Var;
        this.h = random;
        this.i = l9Var.b();
        this.k = z ? new byte[4] : null;
        this.l = z ? new j9() : null;
    }

    public final void a(int i, p9 p9Var) {
        if (this.j) {
            throw new IOException("closed");
        }
        int iC = p9Var.c();
        if (iC > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125".toString());
        }
        k9 k9Var = this.i;
        k9Var.N(i | 128);
        if (this.f) {
            k9Var.N(iC | 128);
            byte[] bArr = this.k;
            yn0.j(bArr);
            this.h.nextBytes(bArr);
            k9Var.K(bArr);
            if (iC > 0) {
                long j = k9Var.g;
                k9Var.J(p9Var);
                j9 j9Var = this.l;
                yn0.j(j9Var);
                k9Var.D(j9Var);
                j9Var.a(j);
                va0.o0(j9Var, bArr);
                j9Var.close();
            }
        } else {
            k9Var.N(iC);
            k9Var.J(p9Var);
        }
        this.g.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
