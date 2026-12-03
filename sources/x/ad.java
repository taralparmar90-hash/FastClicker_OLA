package x;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class ad {
    public static final ad e;
    public static final ad f;
    public final boolean a;
    public final boolean b;
    public final String[] c;
    public final String[] d;

    static {
        jb jbVar = jb.r;
        jb jbVar2 = jb.s;
        jb jbVar3 = jb.t;
        jb jbVar4 = jb.l;
        jb jbVar5 = jb.n;
        jb jbVar6 = jb.m;
        jb jbVar7 = jb.o;
        jb jbVar8 = jb.q;
        jb jbVar9 = jb.p;
        jb[] jbVarArr = {jbVar, jbVar2, jbVar3, jbVar4, jbVar5, jbVar6, jbVar7, jbVar8, jbVar9, jb.j, jb.k, jb.h, jb.i, jb.f, jb.g, jb.e};
        zc zcVar = new zc();
        zcVar.c((jb[]) Arrays.copyOf(new jb[]{jbVar, jbVar2, jbVar3, jbVar4, jbVar5, jbVar6, jbVar7, jbVar8, jbVar9}, 9));
        yk0 yk0Var = yk0.g;
        yk0 yk0Var2 = yk0.h;
        zcVar.f(yk0Var, yk0Var2);
        zcVar.d();
        zcVar.a();
        zc zcVar2 = new zc();
        zcVar2.c((jb[]) Arrays.copyOf(jbVarArr, 16));
        zcVar2.f(yk0Var, yk0Var2);
        zcVar2.d();
        e = zcVar2.a();
        zc zcVar3 = new zc();
        zcVar3.c((jb[]) Arrays.copyOf(jbVarArr, 16));
        zcVar3.f(yk0Var, yk0Var2, yk0.i, yk0.j);
        zcVar3.d();
        zcVar3.a();
        f = new ad(false, false, null, null);
    }

    public ad(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.a = z;
        this.b = z2;
        this.c = strArr;
        this.d = strArr2;
    }

    public final List a() {
        String[] strArr = this.c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(jb.b.v(str));
        }
        return fc.G1(arrayList);
    }

    public final boolean b(SSLSocket sSLSocket) {
        if (!this.a) {
            return false;
        }
        String[] strArr = this.d;
        if (strArr != null && !wn0.i(strArr, sSLSocket.getEnabledProtocols(), nz.a)) {
            return false;
        }
        String[] strArr2 = this.c;
        return strArr2 == null || wn0.i(strArr2, sSLSocket.getEnabledCipherSuites(), jb.c);
    }

    public final List c() {
        String[] strArr = this.d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(d70.g(str));
        }
        return fc.G1(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ad)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        ad adVar = (ad) obj;
        boolean z = adVar.a;
        boolean z2 = this.a;
        if (z2 != z) {
            return false;
        }
        return !z2 || (Arrays.equals(this.c, adVar.c) && Arrays.equals(this.d, adVar.d) && this.b == adVar.b);
    }

    public final int hashCode() {
        if (!this.a) {
            return 17;
        }
        String[] strArr = this.c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.b ? 1 : 0);
    }

    public final String toString() {
        if (!this.a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(a(), "[all enabled]") + ", tlsVersions=" + Objects.toString(c(), "[all enabled]") + ", supportsTlsExtensions=" + this.b + ')';
    }
}
