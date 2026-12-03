package x;

import android.util.Log;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public class a40 {
    public static volatile a40 a;
    public static final Logger b;

    /* JADX WARN: Code duplicated, block: B:27:0x0092 A[PHI: r1
  0x0092: PHI (r1v18 x.a40) = (r1v16 x.a40), (r1v21 x.a40) binds: [B:34:0x00b6, B:26:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x0095  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00af  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f3  */
    static {
        ps psVar;
        a40 a40VarE;
        a40 f9Var;
        if (yn0.d("Dalvik", System.getProperty("java.vm.name"))) {
            for (Map.Entry entry : c3.b.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                Logger logger = Logger.getLogger(str);
                if (c3.a.add(logger)) {
                    logger.setUseParentHandlers(false);
                    logger.setLevel(Log.isLoggable(str2, 3) ? Level.FINE : Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING);
                    logger.addHandler(d3.a);
                }
            }
            a40VarE = z2.d.e();
            if (a40VarE == null) {
                a40VarE = f3.e.e();
                yn0.j(a40VarE);
            }
        } else if (yn0.d("Conscrypt", Security.getProviders()[0].getName())) {
            f9Var = ed.d ? new ed() : null;
            if (f9Var != null) {
                a40VarE = f9Var;
            } else {
                if (yn0.d("BC", Security.getProviders()[0].getName())) {
                    if (f9.d.k()) {
                        f9Var = new f9();
                    } else {
                        f9Var = null;
                    }
                    if (f9Var != null) {
                        a40VarE = f9Var;
                    }
                }
                if (yn0.d("OpenJSSE", Security.getProviders()[0].getName())) {
                    if (l30.d.k()) {
                        a40VarE = new l30();
                    } else {
                        a40VarE = null;
                    }
                    if (a40VarE == null) {
                        if (ps.c) {
                        }
                        if (psVar != null) {
                            a40VarE = psVar;
                        } else {
                            a40VarE = os.h.e();
                            if (a40VarE == null) {
                                a40VarE = new a40();
                            }
                        }
                    }
                } else {
                    if (ps.c) {
                    }
                    if (psVar != null) {
                        a40VarE = psVar;
                    } else {
                        a40VarE = os.h.e();
                        if (a40VarE == null) {
                            a40VarE = new a40();
                        }
                    }
                }
            }
        } else {
            if (yn0.d("BC", Security.getProviders()[0].getName())) {
                if (f9.d.k()) {
                    f9Var = new f9();
                } else {
                    f9Var = null;
                }
                if (f9Var != null) {
                    a40VarE = f9Var;
                }
            }
            if (yn0.d("OpenJSSE", Security.getProviders()[0].getName())) {
                psVar = ps.c ? new ps() : null;
                if (psVar != null) {
                    a40VarE = psVar;
                } else {
                    a40VarE = os.h.e();
                    if (a40VarE == null) {
                        a40VarE = new a40();
                    }
                }
            } else {
                if (l30.d.k()) {
                    a40VarE = new l30();
                } else {
                    a40VarE = null;
                }
                if (a40VarE == null) {
                    if (ps.c) {
                    }
                    if (psVar != null) {
                        a40VarE = psVar;
                    } else {
                        a40VarE = os.h.e();
                        if (a40VarE == null) {
                            a40VarE = new a40();
                        }
                    }
                }
            }
        }
        a = a40VarE;
        b = Logger.getLogger(u00.class.getName());
    }

    public static void i(String str, int i, Throwable th) {
        yn0.m(str, "message");
        b.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    public void a(SSLSocket sSLSocket) {
    }

    public o6 b(X509TrustManager x509TrustManager) {
        return new m8(c(x509TrustManager));
    }

    public hm0 c(X509TrustManager x509TrustManager) {
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        yn0.l(acceptedIssuers, "trustManager.acceptedIssuers");
        return new o8((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public void d(SSLSocket sSLSocket, String str, List list) {
        yn0.m(list, "protocols");
    }

    public void e(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        yn0.m(inetSocketAddress, "address");
        socket.connect(inetSocketAddress, i);
    }

    public String f(SSLSocket sSLSocket) {
        return null;
    }

    public Object g() {
        if (b.isLoggable(Level.FINE)) {
            return new Throwable("response.body().close()");
        }
        return null;
    }

    public boolean h(String str) {
        yn0.m(str, "hostname");
        return true;
    }

    public void j(Object obj, String str) {
        yn0.m(str, "message");
        if (obj == null) {
            str = str.concat(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        i(str, 5, (Throwable) obj);
    }

    public SSLContext k() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        yn0.l(sSLContext, "getInstance(\"TLS\")");
        return sSLContext;
    }

    public SSLSocketFactory l(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContextK = k();
            sSLContextK.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = sSLContextK.getSocketFactory();
            yn0.l(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e) {
            throw new AssertionError("No System TLS: " + e, e);
        }
    }

    public X509TrustManager m() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        yn0.j(trustManagers);
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                yn0.k(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                return (X509TrustManager) trustManager;
            }
        }
        String string = Arrays.toString(trustManagers);
        yn0.l(string, "toString(this)");
        throw new IllegalStateException("Unexpected default trust managers: ".concat(string).toString());
    }

    public final String toString() {
        return getClass().getSimpleName();
    }
}
