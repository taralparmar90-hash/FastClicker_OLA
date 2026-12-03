package x;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class mm extends tk0 {
    public tk0 e;

    public mm(tk0 tk0Var) {
        yn0.m(tk0Var, "delegate");
        this.e = tk0Var;
    }

    @Override // x.tk0
    public final tk0 a() {
        return this.e.a();
    }

    @Override // x.tk0
    public final tk0 b() {
        return this.e.b();
    }

    @Override // x.tk0
    public final long c() {
        return this.e.c();
    }

    @Override // x.tk0
    public final tk0 d(long j) {
        return this.e.d(j);
    }

    @Override // x.tk0
    public final boolean e() {
        return this.e.e();
    }

    @Override // x.tk0
    public final void f() throws InterruptedIOException {
        this.e.f();
    }

    @Override // x.tk0
    public final tk0 g(long j, TimeUnit timeUnit) {
        yn0.m(timeUnit, "unit");
        return this.e.g(j, timeUnit);
    }

    @Override // x.tk0
    public final long h() {
        return this.e.h();
    }
}
