package x;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j30 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ k30 g;

    public /* synthetic */ j30(k30 k30Var, int i) {
        this.f = i;
        this.g = k30Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        k30 k30Var = this.g;
        switch (i) {
            case 0:
                k30Var.a();
                break;
            default:
                k30Var.b();
                break;
        }
    }
}
