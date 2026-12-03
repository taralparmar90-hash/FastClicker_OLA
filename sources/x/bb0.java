package x;

import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public final class bb0 extends Thread {
    public final int f;

    public bb0(Runnable runnable, String str, int i) {
        super(runnable, str);
        this.f = i;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f);
        super.run();
    }
}
