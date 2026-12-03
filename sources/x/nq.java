package x;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class nq extends kq {
    public long i;
    public final /* synthetic */ qq j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nq(qq qqVar, long j) {
        super(qqVar);
        this.j = qqVar;
        this.i = j;
        if (j == 0) {
            a();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.g) {
            return;
        }
        if (this.i != 0 && !wn0.g(this, TimeUnit.MILLISECONDS)) {
            this.j.b.k();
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
        long j2 = this.i;
        if (j2 == 0) {
            return -1L;
        }
        long jX = super.x(k9Var, Math.min(j2, j));
        if (jX == -1) {
            this.j.b.k();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            a();
            throw protocolException;
        }
        long j3 = this.i - jX;
        this.i = j3;
        if (j3 == 0) {
            a();
        }
        return jX;
    }
}
