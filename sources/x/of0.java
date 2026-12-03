package x;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes.dex */
public final class of0 extends us implements io {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public of0(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // x.io
    public final Object a() {
        switch (this.f) {
            case 0:
                xp0 xp0Var = (xp0) this.g;
                yn0.m(xp0Var, "<this>");
                ArrayList arrayList = new ArrayList();
                qa0.a.getClass();
                Class clsA = new lb(qf0.class).a();
                yn0.k(clsA, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
                arrayList.add(new up0(clsA));
                up0[] up0VarArr = (up0[]) arrayList.toArray(new up0[0]);
                return (qf0) new z1(xp0Var, new yr((up0[]) Arrays.copyOf(up0VarArr, up0VarArr.length))).f(qf0.class, "androidx.lifecycle.internal.SavedStateHandlesVM");
            case 1:
                return c();
            case 2:
                return c();
            default:
                return c();
        }
    }

    public final List c() {
        int i = this.f;
        Object obj = this.g;
        switch (i) {
            case 1:
                return (List) obj;
            case 2:
                try {
                    return (List) ((io) obj).a();
                } catch (SSLPeerUnverifiedException unused) {
                    return qj.f;
                }
            default:
                up upVar = ((g90) obj).e;
                yn0.j(upVar);
                List<Certificate> listA = upVar.a();
                ArrayList arrayList = new ArrayList(i7.w1(listA));
                for (Certificate certificate : listA) {
                    yn0.k(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    arrayList.add((X509Certificate) certificate);
                }
                return arrayList;
        }
    }
}
