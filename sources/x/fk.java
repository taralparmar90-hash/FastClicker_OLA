package x;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: loaded from: classes.dex */
public final class fk implements mh0 {
    public final mh0 f;
    public final long g;
    public boolean h;
    public long i;
    public boolean j;
    public final /* synthetic */ hk k;

    public fk(hk hkVar, mh0 mh0Var, long j) {
        yn0.m(mh0Var, "delegate");
        this.k = hkVar;
        this.f = mh0Var;
        this.g = j;
    }

    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final String toString() {
        return fk.class.getSimpleName() + '(' + this.f + ')';
    }

    public final void a() {
        this.f.close();
    }

    @Override // x.mh0
    public final tk0 c() {
        return this.f.c();
    }

    @Override // x.mh0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.j) {
            return;
        }
        this.j = true;
        long j = this.g;
        if (j != -1 && this.i != j) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            a();
            n(null);
        } catch (IOException e) {
            throw n(e);
        }
    }

    @Override // x.mh0, java.io.Flushable
    public final void flush() throws IOException {
        try {
            p();
        } catch (IOException e) {
            throw n(e);
        }
    }

    public final IOException n(IOException iOException) {
        if (this.h) {
            return iOException;
        }
        this.h = true;
        return this.k.a(false, true, iOException);
    }

    @Override // x.mh0
    public final void o(k9 k9Var, long j) throws IOException {
        yn0.m(k9Var, "source");
        if (!(!this.j)) {
            throw new IllegalStateException("closed".toString());
        }
        long j2 = this.g;
        if (j2 == -1 || this.i + j <= j2) {
            try {
                this.f.o(k9Var, j);
                this.i += j;
                return;
            } catch (IOException e) {
                throw n(e);
            }
        }
        throw new ProtocolException("expected " + j2 + " bytes but received " + (this.i + j));
    }

    public final void p() {
        this.f.flush();
    }
}
