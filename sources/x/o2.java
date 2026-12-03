package x;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes.dex */
public final class o2 {
    public final eh a;
    public final SocketFactory b;
    public final SSLSocketFactory c;
    public final HostnameVerifier d;
    public final ta e;
    public final t7 f;
    public final Proxy g;
    public final ProxySelector h;
    public final pr i;
    public final List j;
    public final List k;

    public o2(String str, int i, eh ehVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, ta taVar, t7 t7Var, Proxy proxy, List list, List list2, ProxySelector proxySelector) {
        yn0.m(str, "uriHost");
        yn0.m(ehVar, "dns");
        yn0.m(socketFactory, "socketFactory");
        yn0.m(t7Var, "proxyAuthenticator");
        yn0.m(list, "protocols");
        yn0.m(list2, "connectionSpecs");
        yn0.m(proxySelector, "proxySelector");
        this.a = ehVar;
        this.b = socketFactory;
        this.c = sSLSocketFactory;
        this.d = hostnameVerifier;
        this.e = taVar;
        this.f = t7Var;
        this.g = proxy;
        this.h = proxySelector;
        or orVar = new or();
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (wi0.V(str2, "http")) {
            orVar.a = "http";
        } else {
            if (!wi0.V(str2, "https")) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(str2));
            }
            orVar.a = "https";
        }
        char[] cArr = pr.j;
        String strN = vt.N(vf0.E(str, 0, 0, false, 7));
        if (strN == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(str));
        }
        orVar.d = strN;
        if (1 > i || i >= 65536) {
            throw new IllegalArgumentException(th0.f("unexpected port: ", i).toString());
        }
        orVar.e = i;
        this.i = orVar.a();
        this.j = wn0.v(list);
        this.k = wn0.v(list2);
    }

    public final boolean a(o2 o2Var) {
        yn0.m(o2Var, "that");
        return yn0.d(this.a, o2Var.a) && yn0.d(this.f, o2Var.f) && yn0.d(this.j, o2Var.j) && yn0.d(this.k, o2Var.k) && yn0.d(this.h, o2Var.h) && yn0.d(this.g, o2Var.g) && yn0.d(this.c, o2Var.c) && yn0.d(this.d, o2Var.d) && yn0.d(this.e, o2Var.e) && this.i.e == o2Var.i.e;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o2) {
            o2 o2Var = (o2) obj;
            if (yn0.d(this.i, o2Var.i) && a(o2Var)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.e) + ((Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((Objects.hashCode(this.g) + ((this.h.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.f.hashCode() + ((this.a.hashCode() + ((this.i.h.hashCode() + 527) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Address{");
        pr prVar = this.i;
        sb.append(prVar.d);
        sb.append(':');
        sb.append(prVar.e);
        sb.append(", ");
        Proxy proxy = this.g;
        if (proxy != null) {
            str = "proxy=" + proxy;
        } else {
            str = "proxySelector=" + this.h;
        }
        sb.append(str);
        sb.append('}');
        return sb.toString();
    }
}
