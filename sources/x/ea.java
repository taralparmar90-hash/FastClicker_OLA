package x;

/* JADX INFO: loaded from: classes.dex */
public final class ea {
    public boolean a;
    public da b;
    public boolean c;

    public final void a(da daVar) {
        synchronized (this) {
            while (this.c) {
                try {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.b == daVar) {
                return;
            }
            this.b = daVar;
            if (this.a) {
                daVar.p();
            }
        }
    }
}
