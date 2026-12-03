package x;

/* JADX INFO: loaded from: classes.dex */
public class bh extends qg {
    public int m;

    public bh(mr0 mr0Var) {
        super(mr0Var);
        this.e = mr0Var instanceof gq ? 2 : 3;
    }

    @Override // x.qg
    public final void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        for (og ogVar : this.k) {
            ogVar.a(ogVar);
        }
    }
}
