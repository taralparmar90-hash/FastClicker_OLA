package x;

import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public final class tj0 implements Runnable {
    public final /* synthetic */ uj0 f;

    public tj0(uj0 uj0Var) {
        this.f = uj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pj0 pj0VarC;
        long jNanoTime;
        while (true) {
            uj0 uj0Var = this.f;
            synchronized (uj0Var) {
                pj0VarC = uj0Var.c();
            }
            if (pj0VarC == null) {
                return;
            }
            rj0 rj0Var = pj0VarC.c;
            yn0.j(rj0Var);
            uj0 uj0Var2 = this.f;
            boolean zIsLoggable = uj0.h.i().isLoggable(Level.FINE);
            if (zIsLoggable) {
                rj0Var.a.a.getClass();
                jNanoTime = System.nanoTime();
                eq.a(pj0VarC, rj0Var, "starting");
            } else {
                jNanoTime = -1;
            }
            try {
                uj0.a(uj0Var2, pj0VarC);
                if (zIsLoggable) {
                    rj0Var.a.a.getClass();
                    eq.a(pj0VarC, rj0Var, "finished run in ".concat(eq.r(System.nanoTime() - jNanoTime)));
                }
            } catch (Throwable th) {
                try {
                    sj0 sj0Var = uj0Var2.a;
                    sj0Var.getClass();
                    sj0Var.a.execute(this);
                    throw th;
                } catch (Throwable th2) {
                    if (zIsLoggable) {
                        rj0Var.a.a.getClass();
                        eq.a(pj0VarC, rj0Var, "failed a run in ".concat(eq.r(System.nanoTime() - jNanoTime)));
                    }
                    throw th2;
                }
            }
        }
    }
}
