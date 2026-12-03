package x;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class te implements Thread.UncaughtExceptionHandler {
    public final /* synthetic */ Context a;
    public final /* synthetic */ Thread.UncaughtExceptionHandler b;

    public te(Context context, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.a = context;
        this.b = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        try {
            oo0.a(this.a, thread, th);
        } catch (Throwable unused) {
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.b;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
