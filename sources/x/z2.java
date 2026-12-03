package x;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import com.fastclicker.link.core.LinkWire;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public final class z2 extends a40 {
    public static final d70 d = new d70(23, 0);
    public static final boolean e;
    public final ArrayList c;

    static {
        boolean z = false;
        if (yn0.d("Dalvik", System.getProperty("java.vm.name")) && Build.VERSION.SDK_INT >= 29) {
            z = true;
        }
        e = z;
    }

    public z2() {
        kg kgVar;
        kg kgVar2;
        ph0[] ph0VarArr = new ph0[4];
        ph0VarArr[0] = (!yn0.d("Dalvik", System.getProperty("java.vm.name")) || Build.VERSION.SDK_INT < 29) ? null : new a3();
        ph0VarArr[1] = new lg(h3.f);
        switch (gd.a.f) {
            case LinkWire.F_EXIT /* 3 */:
                kgVar = h9.b;
                break;
            default:
                kgVar = gd.b;
                break;
        }
        ph0VarArr[2] = new lg(kgVar);
        switch (h9.a.f) {
            case LinkWire.F_EXIT /* 3 */:
                kgVar2 = h9.b;
                break;
            default:
                kgVar2 = gd.b;
                break;
        }
        ph0VarArr[3] = new lg(kgVar2);
        ArrayList arrayListB1 = i7.B1(ph0VarArr);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListB1) {
            if (((ph0) obj).c()) {
                arrayList.add(obj);
            }
        }
        this.c = arrayList;
    }

    @Override // x.a40
    public final o6 b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        b3 b3Var = x509TrustManagerExtensions != null ? new b3(x509TrustManager, x509TrustManagerExtensions) : null;
        return b3Var != null ? b3Var : new m8(c(x509TrustManager));
    }

    @Override // x.a40
    public final void d(SSLSocket sSLSocket, String str, List list) {
        Object next;
        yn0.m(list, "protocols");
        Iterator it = this.c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((ph0) next).a(sSLSocket));
        ph0 ph0Var = (ph0) next;
        if (ph0Var != null) {
            ph0Var.d(sSLSocket, str, list);
        }
    }

    @Override // x.a40
    public final String f(SSLSocket sSLSocket) {
        Object next;
        Iterator it = this.c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((ph0) next).a(sSLSocket));
        ph0 ph0Var = (ph0) next;
        if (ph0Var != null) {
            return ph0Var.b(sSLSocket);
        }
        return null;
    }

    @Override // x.a40
    public final boolean h(String str) {
        yn0.m(str, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }
}
