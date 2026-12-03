package x;

import java.net.ProtocolException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public final class u00 implements Cloneable {
    public static final List I = wn0.k(e70.j, e70.h);
    public static final List J = wn0.k(ad.e, ad.f);
    public final o6 A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final long G;
    public final f0 H;
    public final ch f;
    public final f0 g;
    public final List h;
    public final List i;
    public final zr j;
    public final boolean k;
    public final t7 l;
    public final boolean m;
    public final boolean n;
    public final ke o;
    public final eh p;
    public final Proxy q;
    public final ProxySelector r;
    public final t7 s;
    public final SocketFactory t;
    public final SSLSocketFactory u;
    public final X509TrustManager v;
    public final List w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final List f48x;
    public final HostnameVerifier y;
    public final ta z;

    /* JADX WARN: Code duplicated, block: B:4:0x003d  */
    public u00(t00 t00Var) {
        ProxySelector proxySelector;
        ta taVar;
        ta taVar2;
        this.f = t00Var.a;
        this.g = t00Var.b;
        this.h = wn0.v(t00Var.c);
        this.i = wn0.v(t00Var.d);
        this.j = t00Var.e;
        this.k = t00Var.f;
        this.l = t00Var.g;
        this.m = t00Var.h;
        this.n = t00Var.i;
        this.o = t00Var.j;
        this.p = t00Var.k;
        Proxy proxy = t00Var.l;
        this.q = proxy;
        if (proxy == null) {
            proxySelector = t00Var.m;
            proxySelector = proxySelector == null ? ProxySelector.getDefault() : proxySelector;
            proxySelector = proxySelector == null ? q00.a : proxySelector;
        }
        this.r = proxySelector;
        this.s = t00Var.n;
        this.t = t00Var.o;
        List list = t00Var.r;
        this.w = list;
        this.f48x = t00Var.s;
        this.y = t00Var.t;
        this.B = t00Var.w;
        this.C = t00Var.f46x;
        this.D = t00Var.y;
        this.E = t00Var.z;
        this.F = t00Var.A;
        this.G = t00Var.B;
        f0 f0Var = t00Var.C;
        this.H = f0Var == null ? new f0(12) : f0Var;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    this.u = null;
                    this.A = null;
                    this.v = null;
                    taVar = ta.c;
                    break;
                }
                if (((ad) it.next()).a) {
                    SSLSocketFactory sSLSocketFactory = t00Var.p;
                    if (sSLSocketFactory == null) {
                        a40 a40Var = a40.a;
                        X509TrustManager x509TrustManagerM = a40.a.m();
                        this.v = x509TrustManagerM;
                        a40 a40Var2 = a40.a;
                        yn0.j(x509TrustManagerM);
                        this.u = a40Var2.l(x509TrustManagerM);
                        o6 o6VarB = a40.a.b(x509TrustManagerM);
                        this.A = o6VarB;
                        taVar = t00Var.u;
                        yn0.j(o6VarB);
                        if (!yn0.d(taVar.b, o6VarB)) {
                            taVar2 = new ta(taVar.a, o6VarB);
                            taVar = taVar2;
                            break;
                        }
                        break;
                    }
                    this.u = sSLSocketFactory;
                    o6 o6Var = t00Var.v;
                    yn0.j(o6Var);
                    this.A = o6Var;
                    X509TrustManager x509TrustManager = t00Var.q;
                    yn0.j(x509TrustManager);
                    this.v = x509TrustManager;
                    taVar = t00Var.u;
                    if (!yn0.d(taVar.b, o6Var)) {
                        taVar2 = new ta(taVar.a, o6Var);
                        taVar = taVar2;
                        break;
                    }
                    break;
                }
            }
        } else {
            this.u = null;
            this.A = null;
            this.v = null;
            taVar = ta.c;
            break;
        }
        this.z = taVar;
        List list2 = this.h;
        yn0.k(list2, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (!(!list2.contains(null))) {
            throw new IllegalStateException(("Null interceptor: " + list2).toString());
        }
        List list3 = this.i;
        yn0.k(list3, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (!(!list3.contains(null))) {
            throw new IllegalStateException(("Null network interceptor: " + list3).toString());
        }
        List list4 = this.w;
        boolean z = list4 instanceof Collection;
        X509TrustManager x509TrustManager2 = this.v;
        o6 o6Var2 = this.A;
        SSLSocketFactory sSLSocketFactory2 = this.u;
        if (!z || !list4.isEmpty()) {
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                if (((ad) it2.next()).a) {
                    if (sSLSocketFactory2 == null) {
                        throw new IllegalStateException("sslSocketFactory == null".toString());
                    }
                    if (o6Var2 == null) {
                        throw new IllegalStateException("certificateChainCleaner == null".toString());
                    }
                    if (x509TrustManager2 == null) {
                        throw new IllegalStateException("x509TrustManager == null".toString());
                    }
                    return;
                }
            }
        }
        if (sSLSocketFactory2 != null) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (o6Var2 != null) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (x509TrustManager2 != null) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!yn0.d(this.z, ta.c)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    public final m90 a(v4 v4Var, z1 z1Var) {
        m90 m90Var = new m90(uj0.i, v4Var, z1Var, new Random(), this.F, this.G);
        a90 a90Var = null;
        if (((zp) m90Var.a.d).a("Sec-WebSocket-Extensions") != null) {
            m90Var.c(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null);
        } else {
            t00 t00Var = new t00();
            t00Var.a = this.f;
            t00Var.b = this.g;
            dc.D1(this.h, t00Var.c);
            dc.D1(this.i, t00Var.d);
            t00Var.f = this.k;
            t00Var.g = this.l;
            t00Var.h = this.m;
            t00Var.i = this.n;
            t00Var.j = this.o;
            t00Var.k = this.p;
            t00Var.l = this.q;
            t00Var.m = this.r;
            t00Var.n = this.s;
            t00Var.o = this.t;
            t00Var.p = this.u;
            t00Var.q = this.v;
            t00Var.r = this.w;
            t00Var.s = this.f48x;
            t00Var.t = this.y;
            t00Var.u = this.z;
            t00Var.v = this.A;
            t00Var.w = this.B;
            t00Var.f46x = this.C;
            t00Var.y = this.D;
            t00Var.z = this.E;
            t00Var.A = this.F;
            t00Var.B = this.G;
            t00Var.C = this.H;
            t00Var.e = new zr(ek.e);
            List list = m90.w;
            yn0.m(list, "protocols");
            ArrayList arrayList = new ArrayList(list);
            e70 e70Var = e70.k;
            if (!arrayList.contains(e70Var) && !arrayList.contains(e70.h)) {
                throw new IllegalArgumentException(("protocols must contain h2_prior_knowledge or http/1.1: " + arrayList).toString());
            }
            if (arrayList.contains(e70Var) && arrayList.size() > 1) {
                throw new IllegalArgumentException(("protocols containing h2_prior_knowledge cannot use other protocols: " + arrayList).toString());
            }
            if (!(!arrayList.contains(e70.g))) {
                throw new IllegalArgumentException(("protocols must not contain http/1.0: " + arrayList).toString());
            }
            if (!(!arrayList.contains(null))) {
                throw new IllegalArgumentException("protocols must not contain null".toString());
            }
            arrayList.remove(e70.i);
            if (!yn0.d(arrayList, t00Var.s)) {
                t00Var.C = null;
            }
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            yn0.l(listUnmodifiableList, "unmodifiableList(protocolsCopy)");
            t00Var.s = listUnmodifiableList;
            u00 u00Var = new u00(t00Var);
            ab0 ab0VarE = m90Var.a.e();
            ab0VarE.b("Upgrade", "websocket");
            ab0VarE.b("Connection", "Upgrade");
            ab0VarE.b("Sec-WebSocket-Key", m90Var.g);
            ab0VarE.b("Sec-WebSocket-Version", "13");
            ab0VarE.b("Sec-WebSocket-Extensions", "permessage-deflate");
            v4 v4VarA = ab0VarE.a();
            d90 d90Var = new d90(u00Var, v4VarA, true);
            m90Var.h = d90Var;
            l90 l90Var = new l90(m90Var, v4VarA);
            if (!d90Var.l.compareAndSet(false, true)) {
                throw new IllegalStateException("Already Executed".toString());
            }
            a40 a40Var = a40.a;
            d90Var.m = a40.a.g();
            d90Var.j.getClass();
            ch chVar = d90Var.f.f;
            a90 a90Var2 = new a90(d90Var, l90Var);
            chVar.getClass();
            synchronized (chVar) {
                chVar.b.add(a90Var2);
                if (!d90Var.h) {
                    String str = ((pr) d90Var.g.b).d;
                    Iterator it = chVar.c.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            for (a90 a90Var3 : chVar.b) {
                                if (yn0.d(((pr) a90Var3.h.g.b).d, str)) {
                                }
                            }
                            break;
                        }
                        a90Var3 = (a90) it.next();
                        if (yn0.d(((pr) a90Var3.h.g.b).d, str)) {
                        }
                        a90Var = a90Var3;
                        break;
                    }
                    if (a90Var != null) {
                        a90Var2.g = a90Var.g;
                    }
                }
            }
            chVar.b();
        }
        return m90Var;
    }

    public final Object clone() {
        return super.clone();
    }
}
