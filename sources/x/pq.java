package x;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class pq extends kq {
    public boolean i;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.g) {
            return;
        }
        if (!this.i) {
            a();
        }
        this.g = true;
    }

    @Override // x.kq, x.vh0
    public final long x(k9 k9Var, long j) throws IOException {
        yn0.m(k9Var, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (!(!this.g)) {
            throw new IllegalStateException("closed".toString());
        }
        if (this.i) {
            return -1L;
        }
        long jX = super.x(k9Var, j);
        if (jX != -1) {
            return jX;
        }
        this.i = true;
        a();
        return -1L;
    }
}
