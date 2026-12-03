package x;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: loaded from: classes.dex */
public final class cf0 {
    public final o2 a;
    public final Proxy b;
    public final InetSocketAddress c;

    public cf0(o2 o2Var, Proxy proxy, InetSocketAddress inetSocketAddress) {
        yn0.m(o2Var, "address");
        yn0.m(inetSocketAddress, "socketAddress");
        this.a = o2Var;
        this.b = proxy;
        this.c = inetSocketAddress;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cf0) {
            cf0 cf0Var = (cf0) obj;
            if (yn0.d(cf0Var.a, this.a) && yn0.d(cf0Var.b, this.b) && yn0.d(cf0Var.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + ((this.a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Route{" + this.c + '}';
    }
}
