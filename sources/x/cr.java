package x;

import java.io.IOException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class cr extends pj0 {
    public final /* synthetic */ int e;
    public final /* synthetic */ long f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cr(String str, Object obj, long j, int i) {
        super(str, true);
        this.e = i;
        this.g = obj;
        this.f = j;
    }

    @Override // x.pj0
    public final long a() {
        Object obj;
        boolean z;
        fr0 fr0Var;
        switch (this.e) {
            case 0:
                synchronized (((er) this.g)) {
                    obj = this.g;
                    if (((er) obj).s < ((er) obj).r) {
                        z = true;
                    } else {
                        ((er) obj).r++;
                        z = false;
                    }
                }
                er erVar = (er) obj;
                if (z) {
                    erVar.n(null);
                    return -1L;
                }
                erVar.getClass();
                try {
                    erVar.D.D(1, 0, false);
                    break;
                } catch (IOException e) {
                    erVar.n(e);
                }
                return this.f;
            default:
                m90 m90Var = (m90) this.g;
                synchronized (m90Var) {
                    try {
                        if (!m90Var.t && (fr0Var = m90Var.k) != null) {
                            int i = m90Var.v ? m90Var.u : -1;
                            m90Var.u++;
                            m90Var.v = true;
                            if (i != -1) {
                                m90Var.c(new SocketTimeoutException("sent ping but didn't receive pong within " + m90Var.d + "ms (after " + (i - 1) + " successful ping/pongs)"), null);
                            } else {
                                try {
                                    p9 p9Var = p9.i;
                                    yn0.m(p9Var, "payload");
                                    fr0Var.a(9, p9Var);
                                } catch (IOException e2) {
                                    m90Var.c(e2, null);
                                }
                            }
                            break;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return this.f;
        }
    }
}
