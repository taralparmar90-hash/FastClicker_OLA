package x;

/* JADX INFO: loaded from: classes.dex */
public final class jt {
    public ct a;
    public ft b;

    public final void a(ht htVar, bt btVar) {
        ct ctVarA = btVar.a();
        ct ctVar = this.a;
        yn0.m(ctVar, "state1");
        if (ctVarA.compareTo(ctVar) < 0) {
            ctVar = ctVarA;
        }
        this.a = ctVar;
        this.b.b(htVar, btVar);
        this.a = ctVarA;
    }
}
