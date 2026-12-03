package x;

import android.net.ssl.SSLSockets;
import android.os.Build;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class a3 implements ph0 {
    @Override // x.ph0
    public final boolean a(SSLSocket sSLSocket) {
        return SSLSockets.isSupportedSocket(sSLSocket);
    }

    @Override // x.ph0
    public final String b(SSLSocket sSLSocket) {
        String applicationProtocol = sSLSocket.getApplicationProtocol();
        if (applicationProtocol == null || yn0.d(applicationProtocol, "")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // x.ph0
    public final boolean c() {
        a40 a40Var = a40.a;
        return yn0.d("Dalvik", System.getProperty("java.vm.name")) && Build.VERSION.SDK_INT >= 29;
    }

    @Override // x.ph0
    public final void d(SSLSocket sSLSocket, String str, List list) throws IOException {
        yn0.m(list, "protocols");
        try {
            SSLSockets.setUseSessionTickets(sSLSocket, true);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            a40 a40Var = a40.a;
            sSLParameters.setApplicationProtocols((String[]) d70.d(list).toArray(new String[0]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalArgumentException e) {
            throw new IOException("Android internal error", e);
        }
    }
}
