package x;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class er implements Closeable {
    public static final pg0 G;
    public long A;
    public long B;
    public final Socket C;
    public final mr D;
    public final yq E;
    public final LinkedHashSet F;
    public final boolean f;
    public final uq g;
    public final LinkedHashMap h;
    public final String i;
    public int j;
    public int k;
    public boolean l;
    public final uj0 m;
    public final rj0 n;
    public final rj0 o;
    public final rj0 p;
    public final ek q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public final pg0 w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public pg0 f20x;
    public long y;
    public long z;

    static {
        pg0 pg0Var = new pg0();
        pg0Var.c(7, 65535);
        pg0Var.c(5, 16384);
        G = pg0Var;
    }

    public er(sq sqVar) {
        boolean z = sqVar.a;
        this.f = z;
        this.g = sqVar.g;
        this.h = new LinkedHashMap();
        String str = sqVar.d;
        if (str == null) {
            yn0.l0("connectionName");
            throw null;
        }
        this.i = str;
        this.k = z ? 3 : 2;
        uj0 uj0Var = sqVar.b;
        this.m = uj0Var;
        rj0 rj0VarF = uj0Var.f();
        this.n = rj0VarF;
        this.o = uj0Var.f();
        this.p = uj0Var.f();
        this.q = sqVar.h;
        pg0 pg0Var = new pg0();
        if (z) {
            pg0Var.c(7, 16777216);
        }
        this.w = pg0Var;
        pg0 pg0Var2 = G;
        this.f20x = pg0Var2;
        this.B = pg0Var2.a();
        Socket socket = sqVar.c;
        if (socket == null) {
            yn0.l0("socket");
            throw null;
        }
        this.C = socket;
        l9 l9Var = sqVar.f;
        if (l9Var == null) {
            yn0.l0("sink");
            throw null;
        }
        this.D = new mr(l9Var, z);
        m9 m9Var = sqVar.e;
        if (m9Var == null) {
            yn0.l0("source");
            throw null;
        }
        this.E = new yq(this, new hr(m9Var, z));
        this.F = new LinkedHashSet();
        int i = sqVar.i;
        if (i != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(i);
            rj0VarF.c(new cr(str.concat(" ping"), this, nanos, 0), nanos);
        }
    }

    public final synchronized lr C(int i) {
        lr lrVar;
        lrVar = (lr) this.h.remove(Integer.valueOf(i));
        notifyAll();
        return lrVar;
    }

    public final void D(bk bkVar) {
        synchronized (this.D) {
            synchronized (this) {
                if (this.l) {
                    return;
                }
                this.l = true;
                this.D.C(this.j, bkVar, wn0.a);
            }
        }
    }

    public final synchronized void E(long j) {
        long j2 = this.y + j;
        this.y = j2;
        long j3 = j2 - this.z;
        if (j3 >= this.w.a() / 2) {
            H(0, j3);
            this.z += j3;
        }
    }

    public final void F(int i, boolean z, k9 k9Var, long j) {
        long j2;
        long j3;
        int iMin;
        long j4;
        if (j == 0) {
            this.D.n(z, i, k9Var, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j2 = this.A;
                            j3 = this.B;
                            if (j2 >= j3) {
                                if (!this.h.containsKey(Integer.valueOf(i))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                iMin = Math.min((int) Math.min(j, j3 - j2), this.D.i);
                j4 = iMin;
                this.A += j4;
            }
            j -= j4;
            this.D.n(z && j == 0, i, k9Var, iMin);
        }
    }

    public final void G(int i, bk bkVar) {
        this.n.c(new br(this.i + '[' + i + "] writeSynReset", this, i, bkVar, 1), 0L);
    }

    public final void H(int i, long j) {
        this.n.c(new dr(this.i + '[' + i + "] windowUpdate", this, i, j), 0L);
    }

    public final void a(bk bkVar, bk bkVar2, IOException iOException) {
        int i;
        Object[] array;
        byte[] bArr = wn0.a;
        try {
            D(bkVar);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (!this.h.isEmpty()) {
                array = this.h.values().toArray(new lr[0]);
                this.h.clear();
            } else {
                array = null;
            }
        }
        lr[] lrVarArr = (lr[]) array;
        if (lrVarArr != null) {
            for (lr lrVar : lrVarArr) {
                try {
                    lrVar.c(bkVar2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.D.close();
        } catch (IOException unused3) {
        }
        try {
            this.C.close();
        } catch (IOException unused4) {
        }
        this.n.e();
        this.o.e();
        this.p.e();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a(bk.NO_ERROR, bk.CANCEL, null);
    }

    public final void flush() {
        this.D.flush();
    }

    public final void n(IOException iOException) {
        bk bkVar = bk.PROTOCOL_ERROR;
        a(bkVar, bkVar, iOException);
    }

    public final synchronized lr p(int i) {
        return (lr) this.h.get(Integer.valueOf(i));
    }
}
