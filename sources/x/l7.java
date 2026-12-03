package x;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class l7 implements vh0 {
    public final /* synthetic */ int f = 1;
    public final Object g;
    public final Object h;

    public l7(InputStream inputStream, tk0 tk0Var) {
        this.g = inputStream;
        this.h = tk0Var;
    }

    @Override // x.vh0
    public final tk0 c() {
        switch (this.f) {
            case 0:
                return (m7) this.g;
            default:
                return (tk0) this.h;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i = this.f;
        Object obj = this.g;
        switch (i) {
            case 0:
                m7 m7Var = (m7) obj;
                vh0 vh0Var = (vh0) this.h;
                m7Var.i();
                try {
                    try {
                        vh0Var.close();
                        if (m7Var.j()) {
                            throw m7Var.k(null);
                        }
                        return;
                    } catch (IOException e) {
                        if (!m7Var.j()) {
                            throw e;
                        }
                        throw m7Var.k(e);
                    }
                } catch (Throwable th) {
                    m7Var.j();
                    throw th;
                }
            default:
                ((InputStream) obj).close();
                return;
        }
    }

    public final String toString() {
        switch (this.f) {
            case 0:
                return "AsyncTimeout.source(" + ((vh0) this.h) + ')';
            default:
                return "source(" + ((InputStream) this.g) + ')';
        }
    }

    @Override // x.vh0
    public final long x(k9 k9Var, long j) throws IOException {
        int i = this.f;
        Object obj = this.g;
        Object obj2 = this.h;
        switch (i) {
            case 0:
                yn0.m(k9Var, "sink");
                m7 m7Var = (m7) obj;
                vh0 vh0Var = (vh0) obj2;
                m7Var.i();
                try {
                    try {
                        long jX = vh0Var.x(k9Var, j);
                        if (m7Var.j()) {
                            throw m7Var.k(null);
                        }
                        return jX;
                    } catch (IOException e) {
                        if (m7Var.j()) {
                            throw m7Var.k(e);
                        }
                        throw e;
                    }
                } catch (Throwable th) {
                    m7Var.j();
                    throw th;
                }
            default:
                yn0.m(k9Var, "sink");
                if (j == 0) {
                    return 0L;
                }
                if (j < 0) {
                    throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
                }
                try {
                    ((tk0) obj2).f();
                    cg0 cg0VarI = k9Var.I(1);
                    int i2 = ((InputStream) obj).read(cg0VarI.a, cg0VarI.c, (int) Math.min(j, 8192 - cg0VarI.c));
                    if (i2 == -1) {
                        if (cg0VarI.b == cg0VarI.c) {
                            k9Var.f = cg0VarI.a();
                            dg0.a(cg0VarI);
                        }
                        return -1L;
                    }
                    cg0VarI.c += i2;
                    long j2 = i2;
                    k9Var.g += j2;
                    return j2;
                } catch (AssertionError e2) {
                    if (eq.x(e2)) {
                        throw new IOException(e2);
                    }
                    throw e2;
                }
        }
    }

    public l7(qh0 qh0Var, l7 l7Var) {
        this.g = qh0Var;
        this.h = l7Var;
    }
}
