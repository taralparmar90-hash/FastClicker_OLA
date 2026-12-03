package x;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class a90 implements Runnable {
    public final l90 f;
    public volatile AtomicInteger g = new AtomicInteger(0);
    public final /* synthetic */ d90 h;

    public a90(d90 d90Var, l90 l90Var) {
        this.h = d90Var;
        this.f = l90Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ch chVar;
        String str = "OkHttp " + ((pr) this.h.g.b).f();
        d90 d90Var = this.h;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(str);
        try {
            d90Var.k.i();
            boolean z = false;
            try {
                try {
                    try {
                        this.f.b(d90Var, d90Var.f());
                        chVar = d90Var.f.f;
                    } catch (IOException e) {
                        e = e;
                        z = true;
                        if (z) {
                            a40 a40Var = a40.a;
                            a40 a40Var2 = a40.a;
                            String str2 = "Callback failure for " + d90.a(d90Var);
                            a40Var2.getClass();
                            a40.i(str2, 4, e);
                        } else {
                            this.f.a(d90Var, e);
                        }
                        chVar = d90Var.f.f;
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        d90Var.d();
                        if (!z) {
                            IOException iOException = new IOException("canceled due to " + th);
                            yn0.b(iOException, th);
                            this.f.a(d90Var, iOException);
                        }
                        throw th;
                    }
                } catch (IOException e2) {
                    e = e2;
                } catch (Throwable th2) {
                    th = th2;
                }
                chVar.a(this);
                threadCurrentThread.setName(name);
            } catch (Throwable th3) {
                d90Var.f.f.a(this);
                throw th3;
            }
        } catch (Throwable th4) {
            threadCurrentThread.setName(name);
            throw th4;
        }
    }
}
