package x;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class xq extends pj0 {
    public final /* synthetic */ yq e;
    public final /* synthetic */ boolean f = false;
    public final /* synthetic */ pg0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xq(String str, yq yqVar, pg0 pg0Var) {
        super(str, true);
        this.e = yqVar;
        this.g = pg0Var;
    }

    @Override // x.pj0
    public final long a() {
        long jA;
        int i;
        lr[] lrVarArr;
        yq yqVar = this.e;
        boolean z = this.f;
        pg0 pg0Var = this.g;
        yqVar.getClass();
        yn0.m(pg0Var, "settings");
        pa0 pa0Var = new pa0();
        er erVar = yqVar.g;
        synchronized (erVar.D) {
            synchronized (erVar) {
                try {
                    pg0 pg0Var2 = erVar.f20x;
                    if (!z) {
                        pg0 pg0Var3 = new pg0();
                        pg0Var3.b(pg0Var2);
                        pg0Var3.b(pg0Var);
                        pg0Var = pg0Var3;
                    }
                    pa0Var.f = pg0Var;
                    jA = ((long) pg0Var.a()) - ((long) pg0Var2.a());
                    lrVarArr = (jA == 0 || erVar.h.isEmpty()) ? null : (lr[]) erVar.h.values().toArray(new lr[0]);
                    pg0 pg0Var4 = pa0Var.f;
                    yn0.m(pg0Var4, "<set-?>");
                    erVar.f20x = pg0Var4;
                    erVar.p.c(new vq(erVar.i + " onSettings", erVar, pa0Var, 0), 0L);
                } catch (Throwable th) {
                    throw th;
                }
            }
            try {
                erVar.D.a(pa0Var.f);
            } catch (IOException e) {
                erVar.n(e);
            }
        }
        if (lrVarArr == null) {
            return -1L;
        }
        for (lr lrVar : lrVarArr) {
            synchronized (lrVar) {
                lrVar.f += jA;
                if (jA > 0) {
                    lrVar.notifyAll();
                }
            }
        }
        return -1L;
    }
}
