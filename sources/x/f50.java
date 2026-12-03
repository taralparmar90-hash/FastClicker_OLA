package x;

/* JADX INFO: loaded from: classes.dex */
public final class f50 implements Runnable {
    public final /* synthetic */ boolean f;

    public f50(boolean z) {
        this.f = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            d60.c(this.f);
        } catch (Throwable unused) {
        }
    }
}
