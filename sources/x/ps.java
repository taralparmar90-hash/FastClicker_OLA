package x;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class ps extends a40 {
    public static final boolean c;

    static {
        String property = System.getProperty("java.specification.version");
        Integer numR = property != null ? ui0.R(property) : null;
        boolean z = true;
        if (numR == null) {
            try {
                SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]);
            } catch (NoSuchMethodException unused) {
                z = false;
            }
        } else if (numR.intValue() < 9) {
            z = false;
        }
        c = z;
    }

    @Override // x.a40
    public final void d(SSLSocket sSLSocket, String str, List list) {
        yn0.m(list, "protocols");
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((e70) obj) != e70.g) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(i7.w1(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((e70) it.next()).f);
        }
        sSLParameters.setApplicationProtocols((String[]) arrayList2.toArray(new String[0]));
        sSLSocket.setSSLParameters(sSLParameters);
    }

    @Override // x.a40
    public final String f(SSLSocket sSLSocket) {
        try {
            String applicationProtocol = sSLSocket.getApplicationProtocol();
            if (applicationProtocol == null || yn0.d(applicationProtocol, "")) {
                return null;
            }
            return applicationProtocol;
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }
}
