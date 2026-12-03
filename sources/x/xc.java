package x;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class xc implements ks {
    public static final xc a = new xc();

    @Override // x.ks
    public final ob0 a(i90 i90Var) throws IOException {
        d90 d90Var = i90Var.a;
        d90Var.getClass();
        synchronized (d90Var) {
            try {
                if (!d90Var.t) {
                    throw new IllegalStateException("released".toString());
                }
                if (!(!d90Var.s)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (!(!d90Var.r)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        jk jkVar = d90Var.n;
        yn0.j(jkVar);
        u00 u00Var = d90Var.f;
        yn0.m(u00Var, "client");
        try {
            hk hkVar = new hk(d90Var, d90Var.j, jkVar, jkVar.a(i90Var.f, i90Var.g, i90Var.h, u00Var.F, u00Var.k, !yn0.d((String) i90Var.e.c, "GET")).j(u00Var, i90Var));
            d90Var.q = hkVar;
            d90Var.v = hkVar;
            synchronized (d90Var) {
                d90Var.r = true;
                d90Var.s = true;
            }
            if (d90Var.u) {
                throw new IOException("Canceled");
            }
            return i90.a(i90Var, 0, hkVar, null, 61).b(i90Var.e);
        } catch (IOException e) {
            jkVar.c(e);
            throw new df0(e);
        } catch (df0 e2) {
            jkVar.c(e2.g);
            throw e2;
        }
    }
}
