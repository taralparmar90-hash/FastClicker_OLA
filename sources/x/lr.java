package x;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class lr {
    public final int a;
    public final er b;
    public long c;
    public long d;
    public long e;
    public long f;
    public final ArrayDeque g;
    public boolean h;
    public final jr i;
    public final ir j;
    public final kr k;
    public final kr l;
    public bk m;
    public IOException n;

    public lr(int i, er erVar, boolean z, boolean z2, zp zpVar) {
        this.a = i;
        this.b = erVar;
        this.f = erVar.f20x.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.g = arrayDeque;
        this.i = new jr(this, erVar.w.a(), z2);
        this.j = new ir(this, z);
        this.k = new kr(this);
        this.l = new kr(this);
        if (zpVar == null) {
            if (!g()) {
                throw new IllegalStateException("remotely-initiated streams should have headers".toString());
            }
        } else {
            if (!(!g())) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet".toString());
            }
            arrayDeque.add(zpVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001b  */
    public final void a() {
        boolean z;
        boolean zH;
        byte[] bArr = wn0.a;
        synchronized (this) {
            try {
                jr jrVar = this.i;
                if (jrVar.g || !jrVar.j) {
                    z = false;
                } else {
                    ir irVar = this.j;
                    if (irVar.f || irVar.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                zH = h();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            c(bk.CANCEL, null);
        } else {
            if (zH) {
                return;
            }
            this.b.C(this.a);
        }
    }

    public final void b() throws IOException {
        ir irVar = this.j;
        if (irVar.h) {
            throw new IOException("stream closed");
        }
        if (irVar.f) {
            throw new IOException("stream finished");
        }
        if (this.m != null) {
            IOException iOException = this.n;
            if (iOException != null) {
                throw iOException;
            }
            bk bkVar = this.m;
            yn0.j(bkVar);
            throw new qi0(bkVar);
        }
    }

    public final void c(bk bkVar, IOException iOException) {
        if (d(bkVar, iOException)) {
            er erVar = this.b;
            erVar.getClass();
            erVar.D.E(this.a, bkVar);
        }
    }

    public final boolean d(bk bkVar, IOException iOException) {
        byte[] bArr = wn0.a;
        synchronized (this) {
            if (this.m != null) {
                return false;
            }
            this.m = bkVar;
            this.n = iOException;
            notifyAll();
            if (this.i.g && this.j.f) {
                return false;
            }
            this.b.C(this.a);
            return true;
        }
    }

    public final void e(bk bkVar) {
        if (d(bkVar, null)) {
            this.b.G(this.a, bkVar);
        }
    }

    public final ir f() {
        synchronized (this) {
            if (!this.h && !g()) {
                throw new IllegalStateException("reply before requesting the sink".toString());
            }
        }
        return this.j;
    }

    public final boolean g() {
        return this.b.f == ((this.a & 1) == 1);
    }

    public final synchronized boolean h() {
        if (this.m != null) {
            return false;
        }
        jr jrVar = this.i;
        if (jrVar.g || jrVar.j) {
            ir irVar = this.j;
            if ((irVar.f || irVar.h) && this.h) {
                return false;
            }
        }
        return true;
    }

    public final void i(zp zpVar, boolean z) {
        boolean zH;
        yn0.m(zpVar, "headers");
        byte[] bArr = wn0.a;
        synchronized (this) {
            try {
                if (this.h && z) {
                    this.i.getClass();
                } else {
                    this.h = true;
                    this.g.add(zpVar);
                }
                if (z) {
                    this.i.g = true;
                }
                zH = h();
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zH) {
            return;
        }
        this.b.C(this.a);
    }

    public final synchronized void j(bk bkVar) {
        if (this.m == null) {
            this.m = bkVar;
            notifyAll();
        }
    }

    public final void k() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}
