package x;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class gr implements vh0 {
    public final m9 f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;

    public gr(m9 m9Var) {
        this.f = m9Var;
    }

    @Override // x.vh0
    public final tk0 c() {
        return this.f.c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // x.vh0
    public final long x(k9 k9Var, long j) throws IOException {
        int i;
        int iQ;
        yn0.m(k9Var, "sink");
        do {
            int i2 = this.j;
            m9 m9Var = this.f;
            if (i2 != 0) {
                long jX = m9Var.x(k9Var, Math.min(j, i2));
                if (jX == -1) {
                    return -1L;
                }
                this.j -= (int) jX;
                return jX;
            }
            m9Var.k(this.k);
            this.k = 0;
            if ((this.h & 4) != 0) {
                return -1L;
            }
            i = this.i;
            int iR = wn0.r(m9Var);
            this.j = iR;
            this.g = iR;
            int iA = m9Var.A() & 255;
            this.h = m9Var.A() & 255;
            d70 d70Var = hr.j;
            if (d70Var.i().isLoggable(Level.FINE)) {
                Logger loggerI = d70Var.i();
                p9 p9Var = rq.a;
                loggerI.fine(rq.a(true, this.i, this.g, iA, this.h));
            }
            iQ = m9Var.q() & Integer.MAX_VALUE;
            this.i = iQ;
            if (iA != 9) {
                throw new IOException(iA + " != TYPE_CONTINUATION");
            }
        } while (iQ == i);
        throw new IOException("TYPE_CONTINUATION streamId changed");
    }
}
