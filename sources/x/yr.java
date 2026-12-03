package x;

/* JADX INFO: loaded from: classes.dex */
public final class yr implements vp0 {
    public final up0[] a;

    public yr(up0... up0VarArr) {
        yn0.m(up0VarArr, "initializers");
        this.a = up0VarArr;
    }

    @Override // x.vp0
    public final tp0 b(Class cls, kz kzVar) {
        tp0 tp0Var = null;
        for (up0 up0Var : this.a) {
            if (yn0.d(up0Var.a, cls)) {
                Object objB = up0Var.b.b(kzVar);
                tp0Var = objB instanceof tp0 ? (tp0) objB : null;
            }
        }
        if (tp0Var != null) {
            return tp0Var;
        }
        throw new IllegalArgumentException("No initializer set for given class ".concat(cls.getName()));
    }
}
