package x;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class jr implements vh0 {
    public final long f;
    public boolean g;
    public final k9 h = new k9();
    public final k9 i = new k9();
    public boolean j;
    public final /* synthetic */ lr k;

    public jr(lr lrVar, long j, boolean z) {
        this.k = lrVar;
        this.f = j;
        this.g = z;
    }

    @Override // x.vh0
    public final tk0 c() {
        return this.k.k;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j;
        lr lrVar = this.k;
        synchronized (lrVar) {
            this.j = true;
            k9 k9Var = this.i;
            j = k9Var.g;
            k9Var.k(j);
            lrVar.notifyAll();
        }
        if (j > 0) {
            byte[] bArr = wn0.a;
            this.k.b.E(j);
        }
        this.k.a();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x008a A[LOOP:0: B:4:0x0010->B:45:0x008a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x0091 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0094 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code duplicated, block: B:73:0x008d A[SYNTHETIC] */
    @Override // x.vh0
    public final long x(k9 k9Var, long j) throws Throwable {
        bk bkVar;
        Throwable qi0Var;
        boolean z;
        long jX;
        yn0.m(k9Var, "sink");
        long j2 = 0;
        if (j < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        while (true) {
            lr lrVar = this.k;
            synchronized (lrVar) {
                lrVar.k.i();
                try {
                    synchronized (lrVar) {
                        bkVar = lrVar.m;
                    }
                    if (z) {
                        if (jX != -1) {
                            return jX;
                        }
                        if (qi0Var == null) {
                            return -1L;
                        }
                        throw qi0Var;
                    }
                    j2 = 0;
                } catch (Throwable th) {
                    lrVar.k.m();
                    throw th;
                }
            }
            if (bkVar == null || this.g) {
                qi0Var = null;
            } else {
                qi0Var = lrVar.n;
                if (qi0Var == null) {
                    synchronized (lrVar) {
                        bk bkVar2 = lrVar.m;
                        yn0.j(bkVar2);
                        qi0Var = new qi0(bkVar2);
                    }
                }
            }
            if (this.j) {
                throw new IOException("stream closed");
            }
            k9 k9Var2 = this.i;
            long j3 = k9Var2.g;
            z = false;
            if (j3 > j2) {
                jX = k9Var2.x(k9Var, Math.min(j, j3));
                long j4 = lrVar.c + jX;
                lrVar.c = j4;
                long j5 = j4 - lrVar.d;
                if (qi0Var == null && j5 >= lrVar.b.w.a() / 2) {
                    lrVar.b.H(lrVar.a, j5);
                    lrVar.d = lrVar.c;
                }
            } else {
                if (!this.g && qi0Var == null) {
                    lrVar.k();
                    z = true;
                }
                jX = -1;
            }
            lrVar.k.m();
            if (z) {
                if (jX != -1) {
                    return jX;
                }
                if (qi0Var == null) {
                    return -1L;
                }
                throw qi0Var;
            }
            j2 = 0;
        }
    }
}
