package x;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes.dex */
public final class rb0 implements ks {
    public final u00 a;

    public rb0(u00 u00Var) {
        yn0.m(u00Var, "client");
        this.a = u00Var;
    }

    public static int d(ob0 ob0Var, int i) {
        String strA = ob0.a(ob0Var, "Retry-After");
        if (strA == null) {
            return i;
        }
        Pattern patternCompile = Pattern.compile("\\d+");
        yn0.l(patternCompile, "compile(pattern)");
        if (!patternCompile.matcher(strA).matches()) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strA);
        yn0.l(numValueOf, "valueOf(header)");
        return numValueOf.intValue();
    }

    @Override // x.ks
    public final ob0 a(i90 i90Var) throws Throwable {
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        ta taVar;
        v4 v4Var = i90Var.e;
        d90 d90Var = i90Var.a;
        boolean z = true;
        List list = qj.f;
        ob0 ob0Var = null;
        int i = 0;
        v4 v4VarB = v4Var;
        boolean z2 = true;
        while (true) {
            d90Var.getClass();
            yn0.m(v4VarB, "request");
            if (d90Var.q != null) {
                throw new IllegalStateException("Check failed.".toString());
            }
            synchronized (d90Var) {
                try {
                    if (!(d90Var.s ^ z)) {
                        throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()".toString());
                    }
                    if (!(d90Var.r ^ z)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z2) {
                h90 h90Var = d90Var.i;
                pr prVar = (pr) v4VarB.b;
                boolean z3 = prVar.i;
                u00 u00Var = d90Var.f;
                if (z3) {
                    SSLSocketFactory sSLSocketFactory2 = u00Var.u;
                    if (sSLSocketFactory2 == null) {
                        throw new IllegalStateException("CLEARTEXT-only client");
                    }
                    HostnameVerifier hostnameVerifier2 = u00Var.y;
                    taVar = u00Var.z;
                    sSLSocketFactory = sSLSocketFactory2;
                    hostnameVerifier = hostnameVerifier2;
                } else {
                    sSLSocketFactory = null;
                    hostnameVerifier = null;
                    taVar = null;
                }
                d90Var.n = new jk(h90Var, new o2(prVar.d, prVar.e, u00Var.p, u00Var.t, sSLSocketFactory, hostnameVerifier, taVar, u00Var.s, u00Var.q, u00Var.f48x, u00Var.w, u00Var.r), d90Var, d90Var.j);
            }
            try {
                if (d90Var.u) {
                    throw new IOException("Canceled");
                }
                try {
                    try {
                        try {
                            ob0 ob0VarB = i90Var.b(v4VarB);
                            if (ob0Var != null) {
                                nb0 nb0VarN = ob0VarB.n();
                                nb0 nb0VarN2 = ob0Var.n();
                                nb0VarN2.g = null;
                                ob0 ob0VarA = nb0VarN2.a();
                                if (ob0VarA.l != null) {
                                    throw new IllegalArgumentException("priorResponse.body != null".toString());
                                }
                                nb0VarN.j = ob0VarA;
                                ob0VarB = nb0VarN.a();
                            }
                            ob0Var = ob0VarB;
                            hk hkVar = d90Var.q;
                            try {
                                v4VarB = b(ob0Var, hkVar);
                                if (v4VarB == null) {
                                    if (hkVar != null && hkVar.e) {
                                        if (!(!d90Var.p)) {
                                            throw new IllegalStateException("Check failed.".toString());
                                        }
                                        d90Var.p = true;
                                        d90Var.k.j();
                                    }
                                    d90Var.e(false);
                                    return ob0Var;
                                }
                                qb0 qb0Var = ob0Var.l;
                                if (qb0Var != null) {
                                    wn0.b(qb0Var);
                                }
                                i++;
                                if (i > 20) {
                                    throw new ProtocolException("Too many follow-up requests: " + i);
                                }
                                d90Var.e(true);
                                list = list;
                                z2 = true;
                                z = true;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (IOException e) {
                            if (!c(e, d90Var, v4VarB, !(e instanceof yc))) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    yn0.b(e, (Exception) it.next());
                                }
                                throw e;
                            }
                            ArrayList arrayList = new ArrayList(list.size() + 1);
                            arrayList.addAll(list);
                            arrayList.add(e);
                            d90Var.e(true);
                            list = arrayList;
                            z = true;
                            i = i;
                            z2 = false;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (df0 e2) {
                    List list2 = list;
                    if (!c(e2.g, d90Var, v4VarB, false)) {
                        IOException iOException = e2.f;
                        yn0.m(iOException, "<this>");
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            yn0.b(iOException, (Exception) it2.next());
                        }
                        throw iOException;
                    }
                    IOException iOException2 = e2.f;
                    ArrayList arrayList2 = new ArrayList(list2.size() + 1);
                    arrayList2.addAll(list2);
                    arrayList2.add(iOException2);
                    d90Var.e(true);
                    list = arrayList2;
                    z2 = false;
                    z = true;
                    i = i;
                }
            } catch (Throwable th4) {
                th = th4;
            }
            d90Var.e(true);
            throw th;
        }
    }

    public final v4 b(ob0 ob0Var, hk hkVar) throws ProtocolException {
        String strA;
        or orVar;
        g90 g90Var;
        cf0 cf0Var = (hkVar == null || (g90Var = hkVar.g) == null) ? null : g90Var.b;
        int i = ob0Var.i;
        String str = (String) ob0Var.f.c;
        if (i != 307 && i != 308) {
            if (i == 401) {
                ((ek) this.a.l).getClass();
                return null;
            }
            if (i == 421) {
                if (hkVar == null || !(!yn0.d(hkVar.c.b.i.d, hkVar.g.b.a.i.d))) {
                    return null;
                }
                g90 g90Var2 = hkVar.g;
                synchronized (g90Var2) {
                    g90Var2.k = true;
                }
                return ob0Var.f;
            }
            if (i == 503) {
                ob0 ob0Var2 = ob0Var.o;
                if ((ob0Var2 == null || ob0Var2.i != 503) && d(ob0Var, Integer.MAX_VALUE) == 0) {
                    return ob0Var.f;
                }
                return null;
            }
            if (i == 407) {
                yn0.j(cf0Var);
                if (cf0Var.b.type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                ((ek) this.a.s).getClass();
                return null;
            }
            if (i == 408) {
                if (!this.a.k) {
                    return null;
                }
                ob0 ob0Var3 = ob0Var.o;
                if ((ob0Var3 == null || ob0Var3.i != 408) && d(ob0Var, 0) <= 0) {
                    return ob0Var.f;
                }
                return null;
            }
            switch (i) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        u00 u00Var = this.a;
        if (!u00Var.m || (strA = ob0.a(ob0Var, "Location")) == null) {
            return null;
        }
        v4 v4Var = ob0Var.f;
        pr prVar = (pr) v4Var.b;
        prVar.getClass();
        try {
            orVar = new or();
            orVar.b(prVar, strA);
        } catch (IllegalArgumentException unused) {
            orVar = null;
        }
        pr prVarA = orVar != null ? orVar.a() : null;
        if (prVarA == null) {
            return null;
        }
        if (!yn0.d(prVarA.a, ((pr) v4Var.b).a) && !u00Var.n) {
            return null;
        }
        ab0 ab0VarE = v4Var.e();
        if (va0.f0(str)) {
            boolean zD = yn0.d(str, "PROPFIND");
            int i2 = ob0Var.i;
            boolean z = zD || i2 == 308 || i2 == 307;
            if (!(true ^ yn0.d(str, "PROPFIND")) || i2 == 308 || i2 == 307) {
                ab0VarE.c(str, z ? (o6) v4Var.e : null);
            } else {
                ab0VarE.c("GET", null);
            }
            if (!z) {
                ab0VarE.c.c("Transfer-Encoding");
                ab0VarE.c.c("Content-Length");
                ab0VarE.c.c("Content-Type");
            }
        }
        if (!wn0.a((pr) v4Var.b, prVarA)) {
            ab0VarE.c.c("Authorization");
        }
        ab0VarE.a = prVarA;
        return ab0VarE.a();
    }

    public final boolean c(IOException iOException, d90 d90Var, v4 v4Var, boolean z) {
        ef0 ef0Var;
        g90 g90Var;
        if (!this.a.k) {
            return false;
        }
        if ((z && (iOException instanceof FileNotFoundException)) || (iOException instanceof ProtocolException) || (!(iOException instanceof InterruptedIOException) ? !(((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) : (iOException instanceof SocketTimeoutException) && !z)) {
            return false;
        }
        jk jkVar = d90Var.n;
        yn0.j(jkVar);
        int i = jkVar.g;
        if (i != 0 || jkVar.h != 0 || jkVar.i != 0) {
            if (jkVar.j == null) {
                cf0 cf0Var = null;
                if (i <= 1 && jkVar.h <= 1 && jkVar.i <= 0 && (g90Var = jkVar.c.o) != null) {
                    synchronized (g90Var) {
                        if (g90Var.l == 0 && wn0.a(g90Var.b.a.i, jkVar.b.i)) {
                            cf0Var = g90Var.b;
                        }
                    }
                }
                if (cf0Var != null) {
                    jkVar.j = cf0Var;
                } else {
                    gm gmVar = jkVar.e;
                    if ((gmVar == null || !gmVar.a()) && (ef0Var = jkVar.f) != null && !ef0Var.a()) {
                    }
                }
            }
            return true;
        }
        return false;
    }
}
