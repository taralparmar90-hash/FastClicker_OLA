package x;

import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ef0 {
    public final o2 a;
    public final f0 b;
    public final x9 c;
    public final ek d;
    public final List e;
    public int f;
    public List g;
    public final ArrayList h;

    public ef0(o2 o2Var, f0 f0Var, d90 d90Var, ek ekVar) {
        List listK;
        yn0.m(o2Var, "address");
        yn0.m(f0Var, "routeDatabase");
        yn0.m(d90Var, "call");
        yn0.m(ekVar, "eventListener");
        this.a = o2Var;
        this.b = f0Var;
        this.c = d90Var;
        this.d = ekVar;
        qj qjVar = qj.f;
        this.e = qjVar;
        this.g = qjVar;
        this.h = new ArrayList();
        pr prVar = o2Var.i;
        yn0.m(prVar, "url");
        Proxy proxy = o2Var.g;
        if (proxy != null) {
            listK = oo0.w0(proxy);
        } else {
            URI uriG = prVar.g();
            if (uriG.getHost() == null) {
                listK = wn0.k(Proxy.NO_PROXY);
            } else {
                List<Proxy> listSelect = o2Var.h.select(uriG);
                listK = (listSelect == null || listSelect.isEmpty()) ? wn0.k(Proxy.NO_PROXY) : wn0.v(listSelect);
            }
        }
        this.e = listK;
        this.f = 0;
    }

    public final boolean a() {
        return (this.f < this.e.size()) || (this.h.isEmpty() ^ true);
    }
}
