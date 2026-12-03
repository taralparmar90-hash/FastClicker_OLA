package x;

/* JADX INFO: loaded from: classes.dex */
public final class lq implements mh0 {
    public final mm f;
    public boolean g;
    public final /* synthetic */ qq h;

    public lq(qq qqVar) {
        this.h = qqVar;
        this.f = new mm(qqVar.d.c());
    }

    @Override // x.mh0
    public final tk0 c() {
        return this.f;
    }

    @Override // x.mh0, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.g) {
            return;
        }
        this.g = true;
        this.h.d.v("0\r\n\r\n");
        qq qqVar = this.h;
        mm mmVar = this.f;
        qqVar.getClass();
        tk0 tk0Var = mmVar.e;
        mmVar.e = tk0.d;
        tk0Var.a();
        tk0Var.b();
        this.h.e = 3;
    }

    @Override // x.mh0, java.io.Flushable
    public final synchronized void flush() {
        if (this.g) {
            return;
        }
        this.h.d.flush();
    }

    @Override // x.mh0
    public final void o(k9 k9Var, long j) {
        yn0.m(k9Var, "source");
        if (!(!this.g)) {
            throw new IllegalStateException("closed".toString());
        }
        if (j == 0) {
            return;
        }
        qq qqVar = this.h;
        qqVar.d.h(j);
        l9 l9Var = qqVar.d;
        l9Var.v("\r\n");
        l9Var.o(k9Var, j);
        l9Var.v("\r\n");
    }
}
