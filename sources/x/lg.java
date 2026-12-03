package x;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class lg implements ph0 {
    public final kg a;
    public ph0 b;

    public lg(kg kgVar) {
        this.a = kgVar;
    }

    @Override // x.ph0
    public final boolean a(SSLSocket sSLSocket) {
        return this.a.a(sSLSocket);
    }

    @Override // x.ph0
    public final String b(SSLSocket sSLSocket) {
        ph0 ph0VarE = e(sSLSocket);
        if (ph0VarE != null) {
            return ph0VarE.b(sSLSocket);
        }
        return null;
    }

    @Override // x.ph0
    public final boolean c() {
        return true;
    }

    @Override // x.ph0
    public final void d(SSLSocket sSLSocket, String str, List list) {
        yn0.m(list, "protocols");
        ph0 ph0VarE = e(sSLSocket);
        if (ph0VarE != null) {
            ph0VarE.d(sSLSocket, str, list);
        }
    }

    public final synchronized ph0 e(SSLSocket sSLSocket) {
        try {
            if (this.b == null && this.a.a(sSLSocket)) {
                this.b = this.a.b(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }
}
