package x;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class h9 implements ph0 {
    public static final li a = new li(3, 0);
    public static final g9 b = new g9();

    @Override // x.ph0
    public final boolean a(SSLSocket sSLSocket) {
        return sSLSocket instanceof BCSSLSocket;
    }

    @Override // x.ph0
    public final String b(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null || yn0.d(applicationProtocol, "")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // x.ph0
    public final boolean c() {
        return f9.d.k();
    }

    @Override // x.ph0
    public final void d(SSLSocket sSLSocket, String str, List list) {
        yn0.m(list, "protocols");
        if (a(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            a40 a40Var = a40.a;
            parameters.setApplicationProtocols((String[]) d70.d(list).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
