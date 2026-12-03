package x;

/* JADX INFO: loaded from: classes.dex */
public final class tt implements Thread.UncaughtExceptionHandler {
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        System.out.println("uncaught in " + thread.getName());
        th.printStackTrace();
    }
}
