package x;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class k7 implements mh0 {
    public final /* synthetic */ int f = 1;
    public final Object g;
    public final Object h;

    public k7(OutputStream outputStream, qh0 qh0Var) {
        this.g = outputStream;
        this.h = qh0Var;
    }

    @Override // x.mh0
    public final tk0 c() {
        switch (this.f) {
            case 0:
                return (m7) this.g;
            default:
                return (tk0) this.h;
        }
    }

    @Override // x.mh0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i = this.f;
        Object obj = this.g;
        switch (i) {
            case 0:
                m7 m7Var = (m7) obj;
                mh0 mh0Var = (mh0) this.h;
                m7Var.i();
                try {
                    try {
                        mh0Var.close();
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
                ((OutputStream) obj).close();
                return;
        }
    }

    @Override // x.mh0, java.io.Flushable
    public final void flush() throws IOException {
        int i = this.f;
        Object obj = this.g;
        switch (i) {
            case 0:
                m7 m7Var = (m7) obj;
                mh0 mh0Var = (mh0) this.h;
                m7Var.i();
                try {
                    try {
                        mh0Var.flush();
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
                ((OutputStream) obj).flush();
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0098 A[LOOP:1: B:12:0x0062->B:25:0x0098, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x009a A[SYNTHETIC] */
    @Override // x.mh0
    public final void o(k9 k9Var, long j) throws IOException {
        m7 m7Var;
        int i = this.f;
        Object obj = this.g;
        Object obj2 = this.h;
        switch (i) {
            case 0:
                yn0.m(k9Var, "source");
                o6.g(k9Var.g, 0L, j);
                while (j > 0) {
                    cg0 cg0Var = k9Var.f;
                    yn0.j(cg0Var);
                    long j2 = 0;
                    try {
                        try {
                            while (j2 < 65536) {
                                j2 += (long) (cg0Var.c - cg0Var.b);
                                if (j2 >= j) {
                                    j2 = j;
                                    m7Var = (m7) obj;
                                    mh0 mh0Var = (mh0) obj2;
                                    m7Var.i();
                                    mh0Var.o(k9Var, j2);
                                    if (!m7Var.j()) {
                                        throw m7Var.k(null);
                                    }
                                    j -= j2;
                                } else {
                                    cg0Var = cg0Var.f;
                                    yn0.j(cg0Var);
                                }
                            }
                            mh0Var.o(k9Var, j2);
                            if (!m7Var.j()) {
                                throw m7Var.k(null);
                            }
                            j -= j2;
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
                    m7Var = (m7) obj;
                    mh0 mh0Var2 = (mh0) obj2;
                    m7Var.i();
                }
                return;
            default:
                yn0.m(k9Var, "source");
                o6.g(k9Var.g, 0L, j);
                while (j > 0) {
                    ((tk0) obj2).f();
                    cg0 cg0Var2 = k9Var.f;
                    yn0.j(cg0Var2);
                    int iMin = (int) Math.min(j, cg0Var2.c - cg0Var2.b);
                    ((OutputStream) obj).write(cg0Var2.a, cg0Var2.b, iMin);
                    int i2 = cg0Var2.b + iMin;
                    cg0Var2.b = i2;
                    long j3 = iMin;
                    j -= j3;
                    k9Var.g -= j3;
                    if (i2 == cg0Var2.c) {
                        k9Var.f = cg0Var2.a();
                        dg0.a(cg0Var2);
                    }
                }
                return;
        }
    }

    public final String toString() {
        switch (this.f) {
            case 0:
                return "AsyncTimeout.sink(" + ((mh0) this.h) + ')';
            default:
                return "sink(" + ((OutputStream) this.g) + ')';
        }
    }

    public k7(qh0 qh0Var, k7 k7Var) {
        this.g = qh0Var;
        this.h = k7Var;
    }
}
