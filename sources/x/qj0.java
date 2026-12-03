package x;

import java.io.IOException;
import java.net.Socket;

/* JADX INFO: loaded from: classes.dex */
public final class qj0 extends pj0 {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qj0(int i, Object obj, String str) {
        super(str, true);
        this.e = i;
        this.f = obj;
    }

    @Override // x.pj0
    public final long a() {
        int i = 0;
        switch (this.e) {
            case 0:
                ((io) this.f).a();
                return -1L;
            case 1:
                h90 h90Var = (h90) this.f;
                long jNanoTime = System.nanoTime();
                long j = Long.MIN_VALUE;
                g90 g90Var = null;
                int i2 = 0;
                for (g90 g90Var2 : h90Var.e) {
                    yn0.l(g90Var2, "connection");
                    synchronized (g90Var2) {
                        if (h90Var.b(g90Var2, jNanoTime) > 0) {
                            i2++;
                        } else {
                            i++;
                            long j2 = jNanoTime - g90Var2.q;
                            if (j2 > j) {
                                g90Var = g90Var2;
                                j = j2;
                            }
                        }
                    }
                }
                long j3 = h90Var.b;
                if (j < j3 && i <= h90Var.a) {
                    if (i > 0) {
                        return j3 - j;
                    }
                    if (i2 > 0) {
                        return j3;
                    }
                    return -1L;
                }
                yn0.j(g90Var);
                synchronized (g90Var) {
                    if (!(!g90Var.p.isEmpty()) && g90Var.q + j == jNanoTime) {
                        g90Var.j = true;
                        h90Var.e.remove(g90Var);
                        Socket socket = g90Var.d;
                        yn0.j(socket);
                        wn0.c(socket);
                        if (h90Var.e.isEmpty()) {
                            h90Var.c.a();
                        }
                    }
                }
                return 0L;
            default:
                er erVar = (er) this.f;
                erVar.getClass();
                try {
                    erVar.D.D(2, 0, false);
                    break;
                } catch (IOException e) {
                    erVar.n(e);
                }
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj0(h90 h90Var, String str) {
        super(str, true);
        this.e = 1;
        this.f = h90Var;
    }
}
