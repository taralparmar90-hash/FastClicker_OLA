package x;

/* JADX INFO: loaded from: classes.dex */
public final class dg implements Runnable {
    public final /* synthetic */ bi0 f;
    public final /* synthetic */ bi0 g;
    public final /* synthetic */ boolean h;

    public dg(bi0 bi0Var, bi0 bi0Var2, boolean z, e7 e7Var) {
        this.f = bi0Var;
        this.g = bi0Var2;
        this.h = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rm rmVar = this.f.c;
        rm rmVar2 = this.g.c;
        yn ynVar = tn.a;
        if (this.h) {
            rmVar2.getClass();
        } else {
            rmVar.getClass();
        }
    }
}
