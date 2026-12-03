package x;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: loaded from: classes.dex */
public final class gd implements ph0 {
    public static final li a = new li(5, 0);
    public static final fd b = new fd();

    @Override // x.ph0
    public final boolean a(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // x.ph0
    public final String b(SSLSocket sSLSocket) {
        if (a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // x.ph0
    public final boolean c() {
        boolean z = ed.d;
        return ed.d;
    }

    @Override // x.ph0
    public final void d(SSLSocket sSLSocket, String str, List list) {
        yn0.m(list, "protocols");
        if (a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            a40 a40Var = a40.a;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) d70.d(list).toArray(new String[0]));
        }
    }
}
