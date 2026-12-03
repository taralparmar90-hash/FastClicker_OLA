package x;

import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class g3 implements kg {
    public final /* synthetic */ String a = "com.google.android.gms.org.conscrypt";

    @Override // x.kg
    public final boolean a(SSLSocket sSLSocket) {
        return wi0.k0(sSLSocket.getClass().getName(), this.a + '.', false);
    }

    @Override // x.kg
    public final ph0 b(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> superclass = cls;
        while (!yn0.d(superclass.getSimpleName(), "OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
            }
        }
        return new h3(superclass);
    }
}
