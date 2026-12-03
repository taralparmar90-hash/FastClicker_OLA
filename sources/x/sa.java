package x;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class sa extends us implements io {
    public final /* synthetic */ int f;
    public final /* synthetic */ ta g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public sa(ta taVar, Object obj, Object obj2, int i) {
        this.f = i;
        this.g = taVar;
        this.h = obj;
        this.i = obj2;
    }

    @Override // x.io
    public final /* bridge */ /* synthetic */ Object a() {
        switch (this.f) {
            case 0:
                break;
        }
        return c();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0030  */
    public final List c() {
        List<Certificate> listI;
        int i = this.f;
        Object obj = this.i;
        Object obj2 = this.h;
        ta taVar = this.g;
        switch (i) {
            case 0:
                o6 o6Var = taVar.b;
                if (o6Var != null) {
                    listI = o6Var.i((String) obj, (List) obj2);
                    if (listI == null) {
                        listI = (List) obj2;
                    }
                } else {
                    listI = (List) obj2;
                }
                ArrayList arrayList = new ArrayList(i7.w1(listI));
                for (Certificate certificate : listI) {
                    yn0.k(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    arrayList.add((X509Certificate) certificate);
                }
                return arrayList;
            default:
                o6 o6Var2 = taVar.b;
                yn0.j(o6Var2);
                return o6Var2.i(((o2) obj).i.d, ((up) obj2).a());
        }
    }
}
