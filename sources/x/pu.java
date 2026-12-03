package x;

/* JADX INFO: loaded from: classes.dex */
public final class pu extends tp0 {
    public static final d70 d = new d70(1);
    public final yh0 c = new yh0();

    @Override // x.tp0
    public final void a() {
        yh0 yh0Var = this.c;
        int i = yh0Var.h;
        if (i > 0) {
            th0.n(yh0Var.g[0]);
            throw null;
        }
        Object[] objArr = yh0Var.g;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        yh0Var.h = 0;
    }
}
