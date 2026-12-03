package x;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class mq extends kq {
    public final pr i;
    public long j;
    public boolean k;
    public final /* synthetic */ qq l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mq(qq qqVar, pr prVar) {
        super(qqVar);
        yn0.m(prVar, "url");
        this.l = qqVar;
        this.i = prVar;
        this.j = -1L;
        this.k = true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.g) {
            return;
        }
        if (this.k && !wn0.g(this, TimeUnit.MILLISECONDS)) {
            this.l.b.k();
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
        if (!this.k) {
            return -1L;
        }
        long j2 = this.j;
        qq qqVar = this.l;
        if (j2 == 0 || j2 == -1) {
            if (j2 != -1) {
                qqVar.c.t();
            }
            try {
                this.j = qqVar.c.z();
                String string = wi0.o0(qqVar.c.t()).toString();
                if (this.j < 0 || (string.length() > 0 && !wi0.k0(string, ";", false))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.j + string + '\"');
                }
                if (this.j == 0) {
                    this.k = false;
                    qqVar.g = qqVar.f.a();
                    u00 u00Var = qqVar.a;
                    yn0.j(u00Var);
                    zp zpVar = qqVar.g;
                    yn0.j(zpVar);
                    nr.b(u00Var.o, this.i, zpVar);
                    a();
                }
                if (!this.k) {
                    return -1L;
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }
        long jX = super.x(k9Var, Math.min(j, this.j));
        if (jX != -1) {
            this.j -= jX;
            return jX;
        }
        qqVar.b.k();
        ProtocolException protocolException = new ProtocolException("unexpected end of stream");
        a();
        throw protocolException;
    }
}
