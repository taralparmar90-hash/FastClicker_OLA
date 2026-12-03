package x;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: loaded from: classes.dex */
public final class gk implements vh0 {
    public final vh0 f;
    public final long g;
    public long h;
    public boolean i;
    public boolean j;
    public boolean k;
    public final /* synthetic */ hk l;

    public gk(hk hkVar, vh0 vh0Var, long j) {
        yn0.m(vh0Var, "delegate");
        this.l = hkVar;
        this.f = vh0Var;
        this.g = j;
        this.i = true;
        if (j == 0) {
            n(null);
        }
    }

    public final void a() throws IOException {
        this.f.close();
    }

    @Override // x.vh0
    public final tk0 c() {
        return this.f.c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.k) {
            return;
        }
        this.k = true;
        try {
            a();
            n(null);
        } catch (IOException e) {
            throw n(e);
        }
    }

    public final IOException n(IOException iOException) {
        if (this.j) {
            return iOException;
        }
        this.j = true;
        hk hkVar = this.l;
        if (iOException == null && this.i) {
            this.i = false;
            hkVar.b.getClass();
            yn0.m(hkVar.a, "call");
        }
        return hkVar.a(true, false, iOException);
    }

    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final String toString() {
        return gk.class.getSimpleName() + '(' + this.f + ')';
    }

    @Override // x.vh0
    public final long x(k9 k9Var, long j) throws IOException {
        yn0.m(k9Var, "sink");
        if (!(!this.k)) {
            throw new IllegalStateException("closed".toString());
        }
        try {
            long jX = this.f.x(k9Var, j);
            if (this.i) {
                this.i = false;
                hk hkVar = this.l;
                ek ekVar = hkVar.b;
                d90 d90Var = hkVar.a;
                ekVar.getClass();
                yn0.m(d90Var, "call");
            }
            if (jX == -1) {
                n(null);
                return -1L;
            }
            long j2 = this.h + jX;
            long j3 = this.g;
            if (j3 == -1 || j2 <= j3) {
                this.h = j2;
                if (j2 == j3) {
                    n(null);
                }
                return jX;
            }
            throw new ProtocolException("expected " + j3 + " bytes but received " + j2);
        } catch (IOException e) {
            throw n(e);
        }
    }
}
