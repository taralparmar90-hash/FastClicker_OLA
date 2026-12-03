package x;

/* JADX INFO: loaded from: classes.dex */
public final class x20 implements ca {
    public final bn a;
    public final /* synthetic */ androidx.activity.b b;

    public x20(androidx.activity.b bVar, bn bnVar) {
        this.b = bVar;
        this.a = bnVar;
    }

    @Override // x.ca
    public final void cancel() {
        androidx.activity.b bVar = this.b;
        x6 x6Var = bVar.b;
        bn bnVar = this.a;
        x6Var.remove(bnVar);
        if (yn0.d(bVar.c, bnVar)) {
            bnVar.getClass();
            bVar.c = null;
        }
        bnVar.getClass();
        bnVar.b.remove(this);
        io ioVar = bnVar.c;
        if (ioVar != null) {
            ioVar.a();
        }
        bnVar.c = null;
    }
}
