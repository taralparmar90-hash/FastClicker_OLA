package x;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h10 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Process g;

    public /* synthetic */ h10(Process process, int i) {
        this.f = i;
        this.g = process;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f) {
            case 0:
                p20.f(this.g);
                return;
            default:
                Process process = this.g;
                try {
                    p20.d(process);
                    p20.l.decrementAndGet();
                    Set set = p20.m;
                    synchronized (set) {
                        set.remove(process);
                        break;
                    }
                    return;
                } catch (Throwable th) {
                    p20.l.decrementAndGet();
                    synchronized (p20.m) {
                        p20.m.remove(process);
                        throw th;
                    }
                }
        }
    }
}
