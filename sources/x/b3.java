package x;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public final class b3 extends o6 {
    public final X509TrustManager m;
    public final X509TrustManagerExtensions n;

    public b3(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        this.m = x509TrustManager;
        this.n = x509TrustManagerExtensions;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof b3) && ((b3) obj).m == this.m;
    }

    public final int hashCode() {
        return System.identityHashCode(this.m);
    }

    @Override // x.o6
    public final List i(String str, List list) throws SSLPeerUnverifiedException {
        yn0.m(list, "chain");
        yn0.m(str, "hostname");
        try {
            List<X509Certificate> listCheckServerTrusted = this.n.checkServerTrusted((X509Certificate[]) list.toArray(new X509Certificate[0]), "RSA", str);
            yn0.l(listCheckServerTrusted, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");
            return listCheckServerTrusted;
        } catch (CertificateException e) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e.getMessage());
            sSLPeerUnverifiedException.initCause(e);
            throw sSLPeerUnverifiedException;
        }
    }
}
