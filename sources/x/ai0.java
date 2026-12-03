package x;

/* JADX INFO: loaded from: classes.dex */
public final class ai0 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ bi0 g;
    public final /* synthetic */ ci0 h;

    public /* synthetic */ ai0(ci0 ci0Var, bi0 bi0Var, int i) {
        this.f = i;
        this.h = ci0Var;
        this.g = bi0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        bi0 bi0Var = this.g;
        ci0 ci0Var = this.h;
        switch (i) {
            case 0:
                if (ci0Var.b.contains(bi0Var)) {
                    th0.a(bi0Var.a, bi0Var.c.J);
                }
                break;
            default:
                ci0Var.b.remove(bi0Var);
                ci0Var.c.remove(bi0Var);
                break;
        }
    }
}
