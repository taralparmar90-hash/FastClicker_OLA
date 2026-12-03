package x;

import java.io.IOException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class kr extends m7 {
    public final /* synthetic */ lr m;

    public kr(lr lrVar) {
        this.m = lrVar;
    }

    @Override // x.m7
    public final IOException k(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // x.m7
    public final void l() {
        this.m.e(bk.CANCEL);
        er erVar = this.m.b;
        synchronized (erVar) {
            long j = erVar.u;
            long j2 = erVar.t;
            if (j < j2) {
                return;
            }
            erVar.t = j2 + 1;
            erVar.v = System.nanoTime() + ((long) 1000000000);
            erVar.n.c(new qj0(2, erVar, th0.j(new StringBuilder(), erVar.i, " ping")), 0L);
        }
    }

    public final void m() {
        if (j()) {
            throw k(null);
        }
    }
}
