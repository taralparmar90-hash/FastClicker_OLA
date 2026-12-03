package x;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class k90 extends pj0 {
    public final /* synthetic */ int e = 1;
    public final /* synthetic */ m90 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k90(String str, m90 m90Var) {
        super(str, true);
        this.f = m90Var;
    }

    @Override // x.pj0
    public final long a() {
        int i = this.e;
        m90 m90Var = this.f;
        switch (i) {
            case 0:
                try {
                    return m90Var.g() ? 0L : -1L;
                } catch (IOException e) {
                    m90Var.c(e, null);
                    return -1L;
                }
            default:
                d90 d90Var = m90Var.h;
                yn0.j(d90Var);
                d90Var.d();
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k90(m90 m90Var) {
        super(th0.j(new StringBuilder(), m90Var.m, " writer"), true);
        this.f = m90Var;
    }
}
