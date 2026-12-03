package x;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import com.fastclicker.link.core.LinkWire;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public final class f3 extends a40 {
    public static final d70 e;
    public static final boolean f;
    public final ArrayList c;
    public final ub d;

    static {
        boolean z = false;
        z = false;
        e = new d70(24, z ? 1 : 0);
        if (yn0.d("Dalvik", System.getProperty("java.vm.name")) && Build.VERSION.SDK_INT < 30) {
            z = true;
        }
        f = z;
    }

    public f3() throws NoSuchMethodException {
        ji0 ji0Var;
        kg kgVar;
        kg kgVar2;
        Method method;
        Method method2;
        ph0[] ph0VarArr = new ph0[4];
        Method method3 = null;
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketImpl"));
            Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketFactoryImpl"));
            Class.forName("com.android.org.conscrypt".concat(".SSLParametersImpl"));
            ji0Var = new ji0(cls);
        } catch (Exception e2) {
            a40.a.getClass();
            a40.i("unable to load android socket classes", 5, e2);
            ji0Var = null;
        }
        ph0VarArr[0] = ji0Var;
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
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls2.getMethod("get", new Class[0]);
            method2 = cls2.getMethod("open", String.class);
            method = cls2.getMethod("warnIfOpen", new Class[0]);
            method3 = method4;
        } catch (Exception unused) {
            method = null;
            method2 = null;
        }
        this.d = new ub(method3, method2, method);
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
    public final hm0 c(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new e3(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.c(x509TrustManager);
        }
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
    public final void e(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        yn0.m(inetSocketAddress, "address");
        try {
            socket.connect(inetSocketAddress, i);
        } catch (ClassCastException e2) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e2;
            }
            throw new IOException("Exception in connect", e2);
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
    public final Object g() {
        ub ubVar = this.d;
        ubVar.getClass();
        Method method = ubVar.a;
        if (method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(null, new Object[0]);
            Method method2 = ubVar.b;
            yn0.j(method2);
            method2.invoke(objInvoke, "response.body().close()");
            return objInvoke;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // x.a40
    public final boolean h(String str) {
        yn0.m(str, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    @Override // x.a40
    public final void j(Object obj, String str) {
        yn0.m(str, "message");
        ub ubVar = this.d;
        ubVar.getClass();
        if (obj != null) {
            try {
                Method method = ubVar.c;
                yn0.j(method);
                method.invoke(obj, new Object[0]);
                return;
            } catch (Exception unused) {
            }
        }
        a40.i(str, 5, null);
    }
}
