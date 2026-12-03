package x;

import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class g9 implements kg {
    @Override // x.kg
    public final boolean a(SSLSocket sSLSocket) {
        return f9.d.k() && (sSLSocket instanceof BCSSLSocket);
    }

    @Override // x.kg
    public final ph0 b(SSLSocket sSLSocket) {
        return new h9();
    }
}
