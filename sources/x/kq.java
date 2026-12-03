package x;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class kq implements vh0 {
    public final mm f;
    public boolean g;
    public final /* synthetic */ qq h;

    public kq(qq qqVar) {
        this.h = qqVar;
        this.f = new mm(qqVar.c.c());
    }

    public final void a() {
        qq qqVar = this.h;
        int i = qqVar.e;
        if (i == 6) {
            return;
        }
        if (i != 5) {
            throw new IllegalStateException("state: " + qqVar.e);
        }
        mm mmVar = this.f;
        tk0 tk0Var = mmVar.e;
        mmVar.e = tk0.d;
        tk0Var.a();
        tk0Var.b();
        qqVar.e = 6;
    }

    @Override // x.vh0
    public final tk0 c() {
        return this.f;
    }

    @Override // x.vh0
    public long x(k9 k9Var, long j) throws IOException {
        qq qqVar = this.h;
        yn0.m(k9Var, "sink");
        try {
            return qqVar.c.x(k9Var, j);
        } catch (IOException e) {
            qqVar.b.k();
            a();
            throw e;
        }
    }
}
