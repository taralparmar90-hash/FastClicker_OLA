package x;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public final class wi extends af0 {
    public final /* synthetic */ af0 s;
    public final /* synthetic */ ThreadPoolExecutor t;

    public wi(af0 af0Var, ThreadPoolExecutor threadPoolExecutor) {
        this.s = af0Var;
        this.t = threadPoolExecutor;
    }

    @Override // x.af0
    public final void n(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.t;
        try {
            this.s.n(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // x.af0
    public final void o(aj0 aj0Var) {
        ThreadPoolExecutor threadPoolExecutor = this.t;
        try {
            this.s.o(aj0Var);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
