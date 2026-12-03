package x;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public final class t00 {
    public int A;
    public long B;
    public f0 C;
    public ch a = new ch();
    public f0 b = new f0(11);
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public zr e;
    public boolean f;
    public t7 g;
    public boolean h;
    public boolean i;
    public ke j;
    public eh k;
    public Proxy l;
    public ProxySelector m;
    public t7 n;
    public SocketFactory o;
    public SSLSocketFactory p;
    public X509TrustManager q;
    public List r;
    public List s;
    public HostnameVerifier t;
    public ta u;
    public o6 v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f46x;
    public int y;
    public int z;

    public t00() {
        byte[] bArr = wn0.a;
        this.e = new zr(ek.e);
        this.f = true;
        ek ekVar = t7.a;
        this.g = ekVar;
        this.h = true;
        this.i = true;
        this.j = ke.b;
        this.k = eh.c;
        this.n = ekVar;
        SocketFactory socketFactory = SocketFactory.getDefault();
        yn0.l(socketFactory, "getDefault()");
        this.o = socketFactory;
        this.r = u00.J;
        this.s = u00.I;
        this.t = s00.a;
        this.u = ta.c;
        this.f46x = 10000;
        this.y = 10000;
        this.z = 10000;
        this.B = 1024L;
    }
}
