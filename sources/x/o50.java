package x;

/* JADX INFO: loaded from: classes.dex */
public final class o50 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;

    public /* synthetic */ o50(int i, int i2, int i3) {
        this.f = i3;
        this.g = i;
        this.h = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        int i2 = this.h;
        int i3 = this.g;
        switch (i) {
            case 0:
                q50 q50Var = r50.h;
                if (q50Var != null) {
                    q50Var.a(i3, i2);
                }
                break;
            default:
                q50 q50Var2 = r50.h;
                if (q50Var2 != null) {
                    q50Var2.a(i3, i2);
                }
                break;
        }
    }
}
