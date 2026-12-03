package x;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class ee0 extends ThreadPoolExecutor {
    public static final /* synthetic */ int g = 0;
    public final /* synthetic */ String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee0(TimeUnit timeUnit, ArrayBlockingQueue arrayBlockingQueue, gc0 gc0Var, ThreadPoolExecutor.AbortPolicy abortPolicy, String str) {
        super(1, 1, 0L, timeUnit, arrayBlockingQueue, gc0Var, abortPolicy);
        this.f = str;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        zr zrVar = new zr(this.f);
        if (runnable == null) {
            throw new NullPointerException("task");
        }
        super.execute(new zt(runnable, 1, zrVar));
    }
}
