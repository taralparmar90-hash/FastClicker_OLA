package x;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: loaded from: classes.dex */
public final class fd implements kg {
    @Override // x.kg
    public final boolean a(SSLSocket sSLSocket) {
        boolean z = ed.d;
        return cd.b() && Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // x.kg
    public final ph0 b(SSLSocket sSLSocket) {
        return new gd();
    }
}
