package x;

import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class bd {
    public final List a;
    public int b;
    public boolean c;
    public boolean d;

    public bd(List list) {
        yn0.m(list, "connectionSpecs");
        this.a = list;
    }

    public final ad a(SSLSocket sSLSocket) throws UnknownServiceException {
        ad adVar;
        int i;
        boolean z;
        int i2 = this.b;
        List list = this.a;
        int size = list.size();
        while (true) {
            if (i2 >= size) {
                adVar = null;
                break;
            }
            adVar = (ad) list.get(i2);
            if (adVar.b(sSLSocket)) {
                this.b = i2 + 1;
                break;
            }
            i2++;
        }
        if (adVar == null) {
            StringBuilder sb = new StringBuilder("Unable to find acceptable protocols. isFallback=");
            sb.append(this.d);
            sb.append(", modes=");
            sb.append(list);
            sb.append(", supported protocols=");
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            yn0.j(enabledProtocols);
            String string = Arrays.toString(enabledProtocols);
            yn0.l(string, "toString(this)");
            sb.append(string);
            throw new UnknownServiceException(sb.toString());
        }
        int i3 = this.b;
        int size2 = list.size();
        while (true) {
            i = 0;
            if (i3 >= size2) {
                z = false;
                break;
            }
            if (((ad) list.get(i3)).b(sSLSocket)) {
                z = true;
                break;
            }
            i3++;
        }
        this.c = z;
        boolean z2 = this.d;
        String[] strArr = adVar.c;
        String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        if (strArr != null) {
            yn0.l(enabledCipherSuites, "sslSocket.enabledCipherSuites");
            enabledCipherSuites = wn0.o(enabledCipherSuites, strArr, jb.c);
        }
        String[] strArr2 = adVar.d;
        String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
        if (strArr2 != null) {
            yn0.l(enabledProtocols2, "sslSocket.enabledProtocols");
            enabledProtocols2 = wn0.o(enabledProtocols2, strArr2, nz.a);
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        yn0.l(supportedCipherSuites, "supportedCipherSuites");
        re reVar = jb.c;
        byte[] bArr = wn0.a;
        int length = supportedCipherSuites.length;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            if (reVar.compare(supportedCipherSuites[i], "TLS_FALLBACK_SCSV") == 0) {
                break;
            }
            i++;
        }
        if (z2 && i != -1) {
            yn0.l(enabledCipherSuites, "cipherSuitesIntersection");
            String str = supportedCipherSuites[i];
            yn0.l(str, "supportedCipherSuites[indexOfFallbackScsv]");
            Object[] objArrCopyOf = Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length + 1);
            yn0.l(objArrCopyOf, "copyOf(this, newSize)");
            enabledCipherSuites = (String[]) objArrCopyOf;
            enabledCipherSuites[enabledCipherSuites.length - 1] = str;
        }
        zc zcVar = new zc();
        zcVar.a = adVar.a;
        zcVar.b = strArr;
        zcVar.c = strArr2;
        zcVar.d = adVar.b;
        yn0.l(enabledCipherSuites, "cipherSuitesIntersection");
        zcVar.b((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
        yn0.l(enabledProtocols2, "tlsVersionsIntersection");
        zcVar.e((String[]) Arrays.copyOf(enabledProtocols2, enabledProtocols2.length));
        ad adVarA = zcVar.a();
        if (adVarA.c() != null) {
            sSLSocket.setEnabledProtocols(adVarA.d);
        }
        if (adVarA.a() != null) {
            sSLSocket.setEnabledCipherSuites(adVarA.c);
        }
        return adVar;
    }
}
