package x;

/* JADX INFO: loaded from: classes.dex */
public final class ir implements mh0 {
    public final boolean f;
    public final k9 g = new k9();
    public boolean h;
    public final /* synthetic */ lr i;

    public ir(lr lrVar, boolean z) {
        this.i = lrVar;
        this.f = z;
    }

    public final void a(boolean z) {
        long jMin;
        boolean z2;
        lr lrVar = this.i;
        synchronized (lrVar) {
            lrVar.l.i();
            while (lrVar.e >= lrVar.f && !this.f && !this.h) {
                try {
                    synchronized (lrVar) {
                        bk bkVar = lrVar.m;
                        if (bkVar != null) {
                            break;
                        } else {
                            lrVar.k();
                        }
                    }
                } catch (Throwable th) {
                    lrVar.l.m();
                    throw th;
                }
            }
            lrVar.l.m();
            lrVar.b();
            jMin = Math.min(lrVar.f - lrVar.e, this.g.g);
            lrVar.e += jMin;
            z2 = z && jMin == this.g.g;
        }
        this.i.l.i();
        try {
            lr lrVar2 = this.i;
            lrVar2.b.F(lrVar2.a, z2, this.g, jMin);
        } finally {
            this.i.l.m();
        }
    }

    @Override // x.mh0
    public final tk0 c() {
        return this.i.l;
    }

    @Override // x.mh0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z;
        lr lrVar = this.i;
        byte[] bArr = wn0.a;
        synchronized (lrVar) {
            if (this.h) {
                return;
            }
            synchronized (lrVar) {
                z = lrVar.m == null;
            }
            lr lrVar2 = this.i;
            if (!lrVar2.j.f) {
                if (this.g.g > 0) {
                    while (this.g.g > 0) {
                        a(true);
                    }
                } else if (z) {
                    lrVar2.b.F(lrVar2.a, true, null, 0L);
                }
            }
            synchronized (this.i) {
                this.h = true;
            }
            this.i.b.flush();
            this.i.a();
        }
    }

    @Override // x.mh0, java.io.Flushable
    public final void flush() {
        lr lrVar = this.i;
        byte[] bArr = wn0.a;
        synchronized (lrVar) {
            lrVar.b();
        }
        while (this.g.g > 0) {
            a(false);
            this.i.b.flush();
        }
    }

    @Override // x.mh0
    public final void o(k9 k9Var, long j) {
        yn0.m(k9Var, "source");
        byte[] bArr = wn0.a;
        k9 k9Var2 = this.g;
        k9Var2.o(k9Var, j);
        while (k9Var2.g >= 16384) {
            a(false);
        }
    }
}
