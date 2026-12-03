package x;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes.dex */
public final class g90 extends uq {
    public final cf0 b;
    public Socket c;
    public Socket d;
    public up e;
    public e70 f;
    public er g;
    public z80 h;
    public y80 i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public int o;
    public final ArrayList p;
    public long q;

    public g90(h90 h90Var, cf0 cf0Var) {
        yn0.m(h90Var, "connectionPool");
        yn0.m(cf0Var, "route");
        this.b = cf0Var;
        this.o = 1;
        this.p = new ArrayList();
        this.q = Long.MAX_VALUE;
    }

    public static void d(u00 u00Var, cf0 cf0Var, IOException iOException) {
        yn0.m(u00Var, "client");
        yn0.m(cf0Var, "failedRoute");
        yn0.m(iOException, "failure");
        if (cf0Var.b.type() != Proxy.Type.DIRECT) {
            o2 o2Var = cf0Var.a;
            o2Var.h.connectFailed(o2Var.i.g(), cf0Var.b.address(), iOException);
        }
        f0 f0Var = u00Var.H;
        synchronized (f0Var) {
            ((Set) f0Var.f).add(cf0Var);
        }
    }

    @Override // x.uq
    public final synchronized void a(er erVar, pg0 pg0Var) {
        yn0.m(erVar, "connection");
        yn0.m(pg0Var, "settings");
        this.o = (pg0Var.a & 16) != 0 ? pg0Var.b[4] : Integer.MAX_VALUE;
    }

    @Override // x.uq
    public final void b(lr lrVar) {
        yn0.m(lrVar, "stream");
        lrVar.c(bk.REFUSED_STREAM, null);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:57:0x0118  */
    /* JADX WARN: Code duplicated, block: B:58:0x011e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0127  */
    /* JADX WARN: Code duplicated, block: B:62:0x012d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0131  */
    /* JADX WARN: Code duplicated, block: B:66:0x0135  */
    /* JADX WARN: Code duplicated, block: B:72:0x0145  */
    /* JADX WARN: Code duplicated, block: B:86:0x014b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x014b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x014b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x014b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x014b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x014b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[LOOP:0: B:84:0x0071->B:95:?, LOOP_END, SYNTHETIC] */
    public final void c(int i, int i2, int i3, int i4, boolean z, d90 d90Var, ek ekVar) throws Throwable {
        Socket socket;
        Socket socket2;
        yn0.m(d90Var, "call");
        yn0.m(ekVar, "eventListener");
        if (this.f != null) {
            throw new IllegalStateException("already connected".toString());
        }
        List list = this.b.a.k;
        bd bdVar = new bd(list);
        o2 o2Var = this.b.a;
        if (o2Var.c == null) {
            if (!list.contains(ad.f)) {
                throw new df0(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.b.a.i.d;
            a40 a40Var = a40.a;
            if (!a40.a.h(str)) {
                throw new df0(new UnknownServiceException(th0.i("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (o2Var.j.contains(e70.k)) {
            throw new df0(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        df0 df0Var = null;
        while (true) {
            try {
                cf0 cf0Var = this.b;
                if (cf0Var.a.c == null || cf0Var.b.type() != Proxy.Type.HTTP) {
                    try {
                        e(i, i2, d90Var, ekVar);
                    } catch (IOException e) {
                        e = e;
                        socket = this.d;
                        if (socket != null) {
                            wn0.c(socket);
                        }
                        socket2 = this.c;
                        if (socket2 != null) {
                            wn0.c(socket2);
                        }
                        this.d = null;
                        this.c = null;
                        this.h = null;
                        this.i = null;
                        this.e = null;
                        this.f = null;
                        this.g = null;
                        this.o = 1;
                        cf0 cf0Var2 = this.b;
                        InetSocketAddress inetSocketAddress = cf0Var2.c;
                        Proxy proxy = cf0Var2.b;
                        yn0.m(inetSocketAddress, "inetSocketAddress");
                        yn0.m(proxy, "proxy");
                        if (df0Var == null) {
                            df0Var = new df0(e);
                        } else {
                            yn0.b(df0Var.f, e);
                            df0Var.g = e;
                        }
                        if (z) {
                            throw df0Var;
                        }
                        bdVar.d = true;
                        if (bdVar.c) {
                            throw df0Var;
                        }
                        if (!(e instanceof ProtocolException)) {
                            throw df0Var;
                        }
                        if (!(e instanceof InterruptedIOException)) {
                            throw df0Var;
                        }
                        if (!(e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) {
                            throw df0Var;
                        }
                        if (!(e instanceof SSLPeerUnverifiedException)) {
                            throw df0Var;
                        }
                        if (e instanceof SSLException) {
                            throw df0Var;
                        }
                    }
                } else {
                    f(i, i2, i3, d90Var, ekVar);
                    if (this.c == null) {
                        break;
                    }
                }
                try {
                    g(bdVar, i4, d90Var, ekVar);
                    cf0 cf0Var3 = this.b;
                    InetSocketAddress inetSocketAddress2 = cf0Var3.c;
                    Proxy proxy2 = cf0Var3.b;
                    yn0.m(inetSocketAddress2, "inetSocketAddress");
                    yn0.m(proxy2, "proxy");
                    break;
                } catch (IOException e2) {
                    e = e2;
                    socket = this.d;
                    if (socket != null) {
                        wn0.c(socket);
                    }
                    socket2 = this.c;
                    if (socket2 != null) {
                        wn0.c(socket2);
                    }
                    this.d = null;
                    this.c = null;
                    this.h = null;
                    this.i = null;
                    this.e = null;
                    this.f = null;
                    this.g = null;
                    this.o = 1;
                    cf0 cf0Var4 = this.b;
                    InetSocketAddress inetSocketAddress3 = cf0Var4.c;
                    Proxy proxy3 = cf0Var4.b;
                    yn0.m(inetSocketAddress3, "inetSocketAddress");
                    yn0.m(proxy3, "proxy");
                    if (df0Var == null) {
                        df0Var = new df0(e);
                    } else {
                        yn0.b(df0Var.f, e);
                        df0Var.g = e;
                    }
                    if (z) {
                        throw df0Var;
                    }
                    bdVar.d = true;
                    if (bdVar.c) {
                        throw df0Var;
                    }
                    if (!(e instanceof ProtocolException)) {
                        throw df0Var;
                    }
                    if (!(e instanceof InterruptedIOException)) {
                        throw df0Var;
                    }
                    if (!(e instanceof SSLHandshakeException)) {
                    }
                    if (!(e instanceof SSLPeerUnverifiedException)) {
                        throw df0Var;
                    }
                    if (e instanceof SSLException) {
                        throw df0Var;
                    }
                }
            } catch (IOException e3) {
                e = e3;
            }
        }
        cf0 cf0Var5 = this.b;
        if (cf0Var5.a.c != null && cf0Var5.b.type() == Proxy.Type.HTTP && this.c == null) {
            throw new df0(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        this.q = System.nanoTime();
    }

    public final void e(int i, int i2, d90 d90Var, ek ekVar) throws IOException {
        Socket socketCreateSocket;
        cf0 cf0Var = this.b;
        Proxy proxy = cf0Var.b;
        o2 o2Var = cf0Var.a;
        Proxy.Type type = proxy.type();
        int i3 = type == null ? -1 : e90.a[type.ordinal()];
        if (i3 == 1 || i3 == 2) {
            socketCreateSocket = o2Var.b.createSocket();
            yn0.j(socketCreateSocket);
        } else {
            socketCreateSocket = new Socket(proxy);
        }
        this.c = socketCreateSocket;
        InetSocketAddress inetSocketAddress = this.b.c;
        ekVar.getClass();
        yn0.m(d90Var, "call");
        yn0.m(inetSocketAddress, "inetSocketAddress");
        socketCreateSocket.setSoTimeout(i2);
        try {
            a40 a40Var = a40.a;
            a40.a.e(socketCreateSocket, this.b.c, i);
            try {
                this.h = new z80(eq.S(socketCreateSocket));
                this.i = eq.e(eq.Q(socketCreateSocket));
            } catch (NullPointerException e) {
                if (yn0.d(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.b.c);
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public final void f(int i, int i2, int i3, d90 d90Var, ek ekVar) throws IOException {
        ab0 ab0Var = new ab0();
        cf0 cf0Var = this.b;
        pr prVar = cf0Var.a.i;
        yn0.m(prVar, "url");
        ab0Var.a = prVar;
        ab0Var.c("CONNECT", null);
        o2 o2Var = cf0Var.a;
        ab0Var.b("Host", wn0.u(o2Var.i, true));
        ab0Var.b("Proxy-Connection", "Keep-Alive");
        ab0Var.b("User-Agent", "okhttp/4.12.0");
        v4 v4VarA = ab0Var.a();
        nb0 nb0Var = new nb0();
        nb0Var.a = v4VarA;
        nb0Var.b = e70.h;
        nb0Var.c = 407;
        nb0Var.d = "Preemptive Authenticate";
        nb0Var.g = wn0.c;
        nb0Var.k = -1L;
        nb0Var.l = -1L;
        yp ypVar = nb0Var.f;
        ypVar.getClass();
        vf0.i("Proxy-Authenticate");
        vf0.k("OkHttp-Preemptive", "Proxy-Authenticate");
        ypVar.c("Proxy-Authenticate");
        ypVar.a("Proxy-Authenticate", "OkHttp-Preemptive");
        nb0Var.a();
        ((ek) o2Var.f).getClass();
        pr prVar2 = (pr) v4VarA.b;
        e(i, i2, d90Var, ekVar);
        String str = "CONNECT " + wn0.u(prVar2, true) + " HTTP/1.1";
        z80 z80Var = this.h;
        yn0.j(z80Var);
        y80 y80Var = this.i;
        yn0.j(y80Var);
        qq qqVar = new qq(null, this, z80Var, y80Var);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        z80Var.f.c().g(i2, timeUnit);
        y80Var.f.c().g(i3, timeUnit);
        qqVar.j((zp) v4VarA.d, str);
        qqVar.e();
        nb0 nb0VarG = qqVar.g(false);
        yn0.j(nb0VarG);
        nb0VarG.a = v4VarA;
        ob0 ob0VarA = nb0VarG.a();
        long j = wn0.j(ob0VarA);
        if (j != -1) {
            nq nqVarI = qqVar.i(j);
            wn0.s(nqVarI, Integer.MAX_VALUE, timeUnit);
            nqVarI.close();
        }
        int i4 = ob0VarA.i;
        if (i4 != 200) {
            if (i4 != 407) {
                throw new IOException(th0.f("Unexpected response code for CONNECT: ", i4));
            }
            ((ek) o2Var.f).getClass();
            throw new IOException("Failed to authenticate with proxy");
        }
        if (!z80Var.g.w() || !y80Var.g.w()) {
            throw new IOException("TLS tunnel buffered too many bytes!");
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void g(bd bdVar, int i, d90 d90Var, ek ekVar) throws Throwable {
        o2 o2Var = this.b.a;
        SSLSocketFactory sSLSocketFactory = o2Var.c;
        e70 e70VarH = e70.h;
        if (sSLSocketFactory == null) {
            List list = o2Var.j;
            e70 e70Var = e70.k;
            if (!list.contains(e70Var)) {
                this.d = this.c;
                this.f = e70VarH;
                return;
            } else {
                this.d = this.c;
                this.f = e70Var;
                l(i);
                return;
            }
        }
        ekVar.getClass();
        yn0.m(d90Var, "call");
        o2 o2Var2 = this.b.a;
        SSLSocketFactory sSLSocketFactory2 = o2Var2.c;
        SSLSocket sSLSocket = null;
        String strF = null;
        try {
            yn0.j(sSLSocketFactory2);
            Socket socket = this.c;
            pr prVar = o2Var2.i;
            Socket socketCreateSocket = sSLSocketFactory2.createSocket(socket, prVar.d, prVar.e, true);
            yn0.k(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                ad adVarA = bdVar.a(sSLSocket2);
                if (adVarA.b) {
                    a40 a40Var = a40.a;
                    a40.a.d(sSLSocket2, o2Var2.i.d, o2Var2.j);
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                yn0.l(session, "sslSocketSession");
                up upVarW = vf0.w(session);
                HostnameVerifier hostnameVerifier = o2Var2.d;
                yn0.j(hostnameVerifier);
                if (hostnameVerifier.verify(o2Var2.i.d, session)) {
                    ta taVar = o2Var2.e;
                    yn0.j(taVar);
                    this.e = new up(upVarW.a, upVarW.b, upVarW.c, new sa(taVar, upVarW, o2Var2, 1));
                    yn0.m(o2Var2.i.d, "hostname");
                    Iterator it = taVar.a.iterator();
                    if (it.hasNext()) {
                        th0.n(it.next());
                        throw null;
                    }
                    if (adVarA.b) {
                        a40 a40Var2 = a40.a;
                        strF = a40.a.f(sSLSocket2);
                    }
                    this.d = sSLSocket2;
                    this.h = new z80(eq.S(sSLSocket2));
                    this.i = eq.e(eq.Q(sSLSocket2));
                    if (strF != null) {
                        e70VarH = d70.h(strF);
                    }
                    this.f = e70VarH;
                    a40 a40Var3 = a40.a;
                    a40.a.a(sSLSocket2);
                    if (this.f == e70.j) {
                        l(i);
                        return;
                    }
                    return;
                }
                List listA = upVarW.a();
                if (!(!listA.isEmpty())) {
                    throw new SSLPeerUnverifiedException("Hostname " + o2Var2.i.d + " not verified (no certificates)");
                }
                Object obj = listA.get(0);
                yn0.k(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                X509Certificate x509Certificate = (X509Certificate) obj;
                StringBuilder sb = new StringBuilder("\n              |Hostname ");
                sb.append(o2Var2.i.d);
                sb.append(" not verified:\n              |    certificate: ");
                ta taVar2 = ta.c;
                StringBuilder sb2 = new StringBuilder("sha256/");
                p9 p9Var = p9.i;
                byte[] encoded = x509Certificate.getPublicKey().getEncoded();
                yn0.l(encoded, "publicKey.encoded");
                sb2.append(li.q(encoded).b("SHA-256").a());
                sb.append(sb2.toString());
                sb.append("\n              |    DN: ");
                sb.append(x509Certificate.getSubjectDN().getName());
                sb.append("\n              |    subjectAltNames: ");
                List listA2 = s00.a(x509Certificate, 7);
                List listA3 = s00.a(x509Certificate, 2);
                ArrayList arrayList = new ArrayList(listA3.size() + listA2.size());
                arrayList.addAll(listA2);
                arrayList.addAll(listA3);
                sb.append(arrayList);
                sb.append("\n              ");
                throw new SSLPeerUnverifiedException(vt.O(sb.toString()));
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    a40 a40Var4 = a40.a;
                    a40.a.a(sSLSocket);
                }
                if (sSLSocket != null) {
                    wn0.c(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean h(o2 o2Var, List list) {
        up upVar;
        yn0.m(o2Var, "address");
        byte[] bArr = wn0.a;
        if (this.p.size() < this.o && !this.j) {
            cf0 cf0Var = this.b;
            if (!cf0Var.a.a(o2Var)) {
                return false;
            }
            pr prVar = o2Var.i;
            String str = prVar.d;
            o2 o2Var2 = cf0Var.a;
            if (yn0.d(str, o2Var2.i.d)) {
                return true;
            }
            if (this.g != null && list != null && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    cf0 cf0Var2 = (cf0) it.next();
                    Proxy.Type type = cf0Var2.b.type();
                    Proxy.Type type2 = Proxy.Type.DIRECT;
                    if (type == type2 && cf0Var.b.type() == type2) {
                        if (yn0.d(cf0Var.c, cf0Var2.c)) {
                            if (o2Var.d == s00.a) {
                                byte[] bArr2 = wn0.a;
                                pr prVar2 = o2Var2.i;
                                if (prVar.e != prVar2.e) {
                                    break;
                                }
                                String str2 = prVar2.d;
                                String str3 = prVar.d;
                                if (!yn0.d(str3, str2)) {
                                    if (!this.k && (upVar = this.e) != null) {
                                        List listA = upVar.a();
                                        if (!(!listA.isEmpty())) {
                                            break;
                                        }
                                        Object obj = listA.get(0);
                                        yn0.k(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                                        if (!s00.c(str3, (X509Certificate) obj)) {
                                            break;
                                        }
                                    } else {
                                        break;
                                        break;
                                    }
                                }
                                try {
                                    ta taVar = o2Var.e;
                                    yn0.j(taVar);
                                    up upVar2 = this.e;
                                    yn0.j(upVar2);
                                    List listA2 = upVar2.a();
                                    yn0.m(str3, "hostname");
                                    yn0.m(listA2, "peerCertificates");
                                    Iterator it2 = taVar.a.iterator();
                                    if (!it2.hasNext()) {
                                        return true;
                                    }
                                    th0.n(it2.next());
                                    throw null;
                                } catch (SSLPeerUnverifiedException unused) {
                                    break;
                                }
                            }
                            return false;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean i(boolean z) {
        long j;
        byte[] bArr = wn0.a;
        long jNanoTime = System.nanoTime();
        Socket socket = this.c;
        yn0.j(socket);
        Socket socket2 = this.d;
        yn0.j(socket2);
        z80 z80Var = this.h;
        yn0.j(z80Var);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        er erVar = this.g;
        if (erVar != null) {
            synchronized (erVar) {
                return !erVar.l && (erVar.u >= erVar.t || jNanoTime < erVar.v);
            }
        }
        synchronized (this) {
            j = jNanoTime - this.q;
        }
        if (j < 10000000000L || !z) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                return !z80Var.w();
            } finally {
                socket2.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final ik j(u00 u00Var, i90 i90Var) throws SocketException {
        Socket socket = this.d;
        yn0.j(socket);
        z80 z80Var = this.h;
        yn0.j(z80Var);
        y80 y80Var = this.i;
        yn0.j(y80Var);
        er erVar = this.g;
        if (erVar != null) {
            return new fr(u00Var, this, i90Var, erVar);
        }
        int i = i90Var.g;
        socket.setSoTimeout(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        z80Var.f.c().g(i, timeUnit);
        y80Var.f.c().g(i90Var.h, timeUnit);
        return new qq(u00Var, this, z80Var, y80Var);
    }

    public final synchronized void k() {
        this.j = true;
    }

    public final void l(int i) throws SocketException {
        String strConcat;
        int i2;
        Socket socket = this.d;
        yn0.j(socket);
        z80 z80Var = this.h;
        yn0.j(z80Var);
        y80 y80Var = this.i;
        yn0.j(y80Var);
        int i3 = 0;
        socket.setSoTimeout(0);
        uj0 uj0Var = uj0.i;
        sq sqVar = new sq(uj0Var);
        String str = this.b.a.i.d;
        yn0.m(str, "peerName");
        sqVar.c = socket;
        if (sqVar.a) {
            strConcat = wn0.f + ' ' + str;
        } else {
            strConcat = "MockWebServer ".concat(str);
        }
        yn0.m(strConcat, "<set-?>");
        sqVar.d = strConcat;
        sqVar.e = z80Var;
        sqVar.f = y80Var;
        sqVar.g = this;
        sqVar.i = i;
        er erVar = new er(sqVar);
        this.g = erVar;
        pg0 pg0Var = er.G;
        this.o = (pg0Var.a & 16) != 0 ? pg0Var.b[4] : Integer.MAX_VALUE;
        mr mrVar = erVar.D;
        synchronized (mrVar) {
            try {
                if (mrVar.j) {
                    throw new IOException("closed");
                }
                if (mrVar.g) {
                    Logger logger = mr.l;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(wn0.h(">> CONNECTION " + rq.a.d(), new Object[0]));
                    }
                    mrVar.f.e(rq.a);
                    mrVar.f.flush();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        mr mrVar2 = erVar.D;
        pg0 pg0Var2 = erVar.w;
        synchronized (mrVar2) {
            try {
                yn0.m(pg0Var2, "settings");
                if (mrVar2.j) {
                    throw new IOException("closed");
                }
                mrVar2.p(0, Integer.bitCount(pg0Var2.a) * 6, 4, 0);
                int i4 = 0;
                while (i4 < 10) {
                    if (((1 << i4) & pg0Var2.a) != 0) {
                        if (i4 != 4) {
                            i2 = i4 != 7 ? i4 : 4;
                        } else {
                            i2 = 3;
                        }
                        mrVar2.f.m(i2);
                        mrVar2.f.r(pg0Var2.b[i4]);
                    }
                    i4++;
                }
                mrVar2.f.flush();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int iA = erVar.w.a();
        if (iA != 65535) {
            erVar.D.F(0, iA - 65535);
        }
        uj0Var.f().c(new qj0(i3, erVar.E, erVar.i), 0L);
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Connection{");
        cf0 cf0Var = this.b;
        sb.append(cf0Var.a.i.d);
        sb.append(':');
        sb.append(cf0Var.a.i.e);
        sb.append(", proxy=");
        sb.append(cf0Var.b);
        sb.append(" hostAddress=");
        sb.append(cf0Var.c);
        sb.append(" cipherSuite=");
        up upVar = this.e;
        if (upVar == null || (obj = upVar.b) == null) {
            obj = "none";
        }
        sb.append(obj);
        sb.append(" protocol=");
        sb.append(this.f);
        sb.append('}');
        return sb.toString();
    }
}
