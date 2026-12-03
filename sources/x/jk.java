package x;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class jk {
    public final h90 a;
    public final o2 b;
    public final d90 c;
    public final ek d;
    public gm e;
    public ef0 f;
    public int g;
    public int h;
    public int i;
    public cf0 j;

    public jk(h90 h90Var, o2 o2Var, d90 d90Var, ek ekVar) {
        yn0.m(h90Var, "connectionPool");
        yn0.m(ekVar, "eventListener");
        this.a = h90Var;
        this.b = o2Var;
        this.c = d90Var;
        this.d = ekVar;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x026b  */
    /* JADX WARN: Code duplicated, block: B:119:0x0282  */
    /* JADX WARN: Code duplicated, block: B:121:0x028e  */
    /* JADX WARN: Code duplicated, block: B:122:0x029e  */
    /* JADX WARN: Code duplicated, block: B:124:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:133:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:134:0x0314  */
    /* JADX WARN: Code duplicated, block: B:175:0x0315 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x02db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x0385 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x0245 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x037d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0377 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x006a  */
    /* JADX WARN: Code duplicated, block: B:33:0x007e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0083  */
    /* JADX WARN: Code duplicated, block: B:37:0x0088  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:54:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:75:0x015d  */
    public final g90 a(int i, int i2, int i3, int i4, boolean z, boolean z2) throws IOException {
        cf0 cf0Var;
        gm gmVar;
        ef0 ef0Var;
        ArrayList arrayList;
        gm gmVar2;
        d90 d90Var;
        boolean z3;
        o2 o2Var;
        Proxy proxy;
        String hostAddress;
        int port;
        List listW0;
        boolean zContains;
        String str;
        g90 g90Var;
        f0 f0Var;
        cf0 cf0Var2;
        gm gmVar3;
        ef0 ef0Var2;
        Socket socketI;
        while (!this.c.u) {
            g90 g90Var2 = this.c.o;
            if (g90Var2 != null) {
                synchronized (g90Var2) {
                    try {
                        socketI = (g90Var2.j || !b(g90Var2.b.a.i)) ? this.c.i() : null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (this.c.o == null) {
                    if (socketI != null) {
                        wn0.c(socketI);
                    }
                    ek ekVar = this.d;
                    d90 d90Var2 = this.c;
                    ekVar.getClass();
                    yn0.m(d90Var2, "call");
                    this.g = 0;
                    this.h = 0;
                    this.i = 0;
                    if (this.a.a(this.b, this.c, null, false)) {
                        g90Var2 = this.c.o;
                        yn0.j(g90Var2);
                        ek ekVar2 = this.d;
                        d90Var = this.c;
                        ekVar2.getClass();
                    } else {
                        cf0Var = this.j;
                        try {
                            if (cf0Var != null) {
                                this.j = null;
                            } else {
                                gmVar = this.e;
                                if (gmVar == null && gmVar.a()) {
                                    gm gmVar4 = this.e;
                                    yn0.j(gmVar4);
                                    if (!gmVar4.a()) {
                                        throw new NoSuchElementException();
                                    }
                                    int i5 = gmVar4.b;
                                    gmVar4.b = i5 + 1;
                                    cf0Var = (cf0) gmVar4.a.get(i5);
                                } else {
                                    ef0Var = this.f;
                                    if (ef0Var == null) {
                                        o2 o2Var2 = this.b;
                                        d90 d90Var3 = this.c;
                                        ef0Var = new ef0(o2Var2, d90Var3.f.H, d90Var3, this.d);
                                        this.f = ef0Var;
                                    }
                                    if (ef0Var.a()) {
                                        throw new NoSuchElementException();
                                    }
                                    arrayList = new ArrayList();
                                    while (ef0Var.f < ef0Var.e.size()) {
                                        if (ef0Var.f < ef0Var.e.size()) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        o2Var = ef0Var.a;
                                        if (z3) {
                                            throw new SocketException("No route to " + o2Var.i.d + "; exhausted proxy configurations: " + ef0Var.e);
                                        }
                                        List list = ef0Var.e;
                                        int i6 = ef0Var.f;
                                        ef0Var.f = i6 + 1;
                                        proxy = (Proxy) list.get(i6);
                                        ArrayList arrayList2 = new ArrayList();
                                        ef0Var.g = arrayList2;
                                        if (proxy.type() != Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                                            pr prVar = o2Var.i;
                                            hostAddress = prVar.d;
                                            port = prVar.e;
                                        } else {
                                            SocketAddress socketAddressAddress = proxy.address();
                                            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                                                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass()).toString());
                                            }
                                            yn0.l(socketAddressAddress, "proxyAddress");
                                            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                                            InetAddress address = inetSocketAddress.getAddress();
                                            if (address == null) {
                                                hostAddress = inetSocketAddress.getHostName();
                                                str = "hostName";
                                            } else {
                                                hostAddress = address.getHostAddress();
                                                str = "address.hostAddress";
                                            }
                                            yn0.l(hostAddress, str);
                                            port = inetSocketAddress.getPort();
                                        }
                                        if (1 <= port || port >= 65536) {
                                            throw new SocketException("No route to " + hostAddress + ':' + port + "; port is out of range");
                                        }
                                        if (proxy.type() == Proxy.Type.SOCKS) {
                                            arrayList2.add(InetSocketAddress.createUnresolved(hostAddress, port));
                                        } else {
                                            byte[] bArr = wn0.a;
                                            yn0.m(hostAddress, "<this>");
                                            sa0 sa0Var = wn0.e;
                                            sa0Var.getClass();
                                            if (sa0Var.f.matcher(hostAddress).matches()) {
                                                listW0 = oo0.w0(InetAddress.getByName(hostAddress));
                                            } else {
                                                ef0Var.d.getClass();
                                                yn0.m(ef0Var.c, "call");
                                                List listB = ((ek) o2Var.a).b(hostAddress);
                                                if (listB.isEmpty()) {
                                                    throw new UnknownHostException(o2Var.a + " returned no addresses for " + hostAddress);
                                                }
                                                listW0 = listB;
                                            }
                                            Iterator it = listW0.iterator();
                                            while (it.hasNext()) {
                                                arrayList2.add(new InetSocketAddress((InetAddress) it.next(), port));
                                            }
                                        }
                                        Iterator it2 = ef0Var.g.iterator();
                                        while (it2.hasNext()) {
                                            cf0 cf0Var3 = new cf0(ef0Var.a, proxy, (InetSocketAddress) it2.next());
                                            f0 f0Var2 = ef0Var.b;
                                            synchronized (f0Var2) {
                                                zContains = ((Set) f0Var2.f).contains(cf0Var3);
                                            }
                                            if (zContains) {
                                                ef0Var.h.add(cf0Var3);
                                            } else {
                                                arrayList.add(cf0Var3);
                                            }
                                        }
                                        if (!arrayList.isEmpty()) {
                                            break;
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        dc.D1(ef0Var.h, arrayList);
                                        ef0Var.h.clear();
                                    }
                                    gmVar2 = new gm(arrayList, 0);
                                    this.e = gmVar2;
                                    if (!this.c.u) {
                                        throw new IOException("Canceled");
                                    }
                                    if (this.a.a(this.b, this.c, arrayList, false)) {
                                        g90Var2 = this.c.o;
                                        yn0.j(g90Var2);
                                        ek ekVar3 = this.d;
                                        d90Var = this.c;
                                        ekVar3.getClass();
                                    } else {
                                        if (gmVar2.a()) {
                                            throw new NoSuchElementException();
                                        }
                                        int i7 = gmVar2.b;
                                        gmVar2.b = i7 + 1;
                                        cf0Var = (cf0) arrayList.get(i7);
                                    }
                                }
                                g90Var = new g90(this.a, cf0Var);
                                this.c.w = g90Var;
                                g90Var.c(i, i2, i3, i4, z, this.c, this.d);
                                this.c.w = null;
                                f0Var = this.c.f.H;
                                cf0Var2 = g90Var.b;
                                synchronized (f0Var) {
                                    yn0.m(cf0Var2, "route");
                                    ((Set) f0Var.f).remove(cf0Var2);
                                }
                                if (this.a.a(this.b, this.c, arrayList, true)) {
                                    g90 g90Var3 = this.c.o;
                                    yn0.j(g90Var3);
                                    this.j = cf0Var;
                                    Socket socket = g90Var.d;
                                    yn0.j(socket);
                                    wn0.c(socket);
                                    ek ekVar4 = this.d;
                                    d90 d90Var4 = this.c;
                                    ekVar4.getClass();
                                    yn0.m(d90Var4, "call");
                                    g90Var2 = g90Var3;
                                } else {
                                    synchronized (g90Var) {
                                        h90 h90Var = this.a;
                                        h90Var.getClass();
                                        byte[] bArr2 = wn0.a;
                                        h90Var.e.add(g90Var);
                                        h90Var.c.c(h90Var.d, 0L);
                                        this.c.b(g90Var);
                                    }
                                    ek ekVar5 = this.d;
                                    d90 d90Var5 = this.c;
                                    ekVar5.getClass();
                                    yn0.m(d90Var5, "call");
                                    g90Var2 = g90Var;
                                }
                            }
                            g90Var.c(i, i2, i3, i4, z, this.c, this.d);
                            this.c.w = null;
                            f0Var = this.c.f.H;
                            cf0Var2 = g90Var.b;
                            synchronized (f0Var) {
                                yn0.m(cf0Var2, "route");
                                ((Set) f0Var.f).remove(cf0Var2);
                                if (this.a.a(this.b, this.c, arrayList, true)) {
                                    g90 g90Var4 = this.c.o;
                                    yn0.j(g90Var4);
                                    this.j = cf0Var;
                                    Socket socket2 = g90Var.d;
                                    yn0.j(socket2);
                                    wn0.c(socket2);
                                    ek ekVar6 = this.d;
                                    d90 d90Var6 = this.c;
                                    ekVar6.getClass();
                                    yn0.m(d90Var6, "call");
                                    g90Var2 = g90Var4;
                                } else {
                                    synchronized (g90Var) {
                                        h90 h90Var2 = this.a;
                                        h90Var2.getClass();
                                        byte[] bArr3 = wn0.a;
                                        h90Var2.e.add(g90Var);
                                        h90Var2.c.c(h90Var2.d, 0L);
                                        this.c.b(g90Var);
                                        ek ekVar7 = this.d;
                                        d90 d90Var7 = this.c;
                                        ekVar7.getClass();
                                        yn0.m(d90Var7, "call");
                                        g90Var2 = g90Var;
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            this.c.w = null;
                            throw th2;
                        }
                        arrayList = null;
                        g90Var = new g90(this.a, cf0Var);
                        this.c.w = g90Var;
                    }
                    yn0.m(d90Var, "call");
                } else if (socketI != null) {
                    throw new IllegalStateException("Check failed.".toString());
                }
            } else {
                this.g = 0;
                this.h = 0;
                this.i = 0;
                if (this.a.a(this.b, this.c, null, false)) {
                    g90Var2 = this.c.o;
                    yn0.j(g90Var2);
                    ek ekVar8 = this.d;
                    d90Var = this.c;
                    ekVar8.getClass();
                } else {
                    cf0Var = this.j;
                    if (cf0Var != null) {
                        this.j = null;
                    } else {
                        gmVar = this.e;
                        if (gmVar == null) {
                        }
                        ef0Var = this.f;
                        if (ef0Var == null) {
                            o2 o2Var3 = this.b;
                            d90 d90Var8 = this.c;
                            ef0Var = new ef0(o2Var3, d90Var8.f.H, d90Var8, this.d);
                            this.f = ef0Var;
                        }
                        if (ef0Var.a()) {
                            throw new NoSuchElementException();
                        }
                        arrayList = new ArrayList();
                        while (ef0Var.f < ef0Var.e.size()) {
                            if (ef0Var.f < ef0Var.e.size()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            o2Var = ef0Var.a;
                            if (z3) {
                                throw new SocketException("No route to " + o2Var.i.d + "; exhausted proxy configurations: " + ef0Var.e);
                            }
                            List list2 = ef0Var.e;
                            int i8 = ef0Var.f;
                            ef0Var.f = i8 + 1;
                            proxy = (Proxy) list2.get(i8);
                            ArrayList arrayList3 = new ArrayList();
                            ef0Var.g = arrayList3;
                            if (proxy.type() != Proxy.Type.DIRECT) {
                                pr prVar2 = o2Var.i;
                                hostAddress = prVar2.d;
                                port = prVar2.e;
                            } else {
                                pr prVar3 = o2Var.i;
                                hostAddress = prVar3.d;
                                port = prVar3.e;
                            }
                            if (1 <= port) {
                            }
                            throw new SocketException("No route to " + hostAddress + ':' + port + "; port is out of range");
                        }
                        if (arrayList.isEmpty()) {
                            dc.D1(ef0Var.h, arrayList);
                            ef0Var.h.clear();
                        }
                        gmVar2 = new gm(arrayList, 0);
                        this.e = gmVar2;
                        if (!this.c.u) {
                            throw new IOException("Canceled");
                        }
                        if (this.a.a(this.b, this.c, arrayList, false)) {
                            g90Var2 = this.c.o;
                            yn0.j(g90Var2);
                            ek ekVar9 = this.d;
                            d90Var = this.c;
                            ekVar9.getClass();
                        } else {
                            if (gmVar2.a()) {
                                throw new NoSuchElementException();
                            }
                            int i9 = gmVar2.b;
                            gmVar2.b = i9 + 1;
                            cf0Var = (cf0) arrayList.get(i9);
                            g90Var = new g90(this.a, cf0Var);
                            this.c.w = g90Var;
                            g90Var.c(i, i2, i3, i4, z, this.c, this.d);
                            this.c.w = null;
                            f0Var = this.c.f.H;
                            cf0Var2 = g90Var.b;
                            synchronized (f0Var) {
                                yn0.m(cf0Var2, "route");
                                ((Set) f0Var.f).remove(cf0Var2);
                                if (this.a.a(this.b, this.c, arrayList, true)) {
                                    g90 g90Var5 = this.c.o;
                                    yn0.j(g90Var5);
                                    this.j = cf0Var;
                                    Socket socket3 = g90Var.d;
                                    yn0.j(socket3);
                                    wn0.c(socket3);
                                    ek ekVar10 = this.d;
                                    d90 d90Var9 = this.c;
                                    ekVar10.getClass();
                                    yn0.m(d90Var9, "call");
                                    g90Var2 = g90Var5;
                                } else {
                                    synchronized (g90Var) {
                                        h90 h90Var3 = this.a;
                                        h90Var3.getClass();
                                        byte[] bArr4 = wn0.a;
                                        h90Var3.e.add(g90Var);
                                        h90Var3.c.c(h90Var3.d, 0L);
                                        this.c.b(g90Var);
                                        ek ekVar11 = this.d;
                                        d90 d90Var10 = this.c;
                                        ekVar11.getClass();
                                        yn0.m(d90Var10, "call");
                                        g90Var2 = g90Var;
                                    }
                                }
                            }
                        }
                    }
                    arrayList = null;
                    g90Var = new g90(this.a, cf0Var);
                    this.c.w = g90Var;
                    g90Var.c(i, i2, i3, i4, z, this.c, this.d);
                    this.c.w = null;
                    f0Var = this.c.f.H;
                    cf0Var2 = g90Var.b;
                    synchronized (f0Var) {
                        yn0.m(cf0Var2, "route");
                        ((Set) f0Var.f).remove(cf0Var2);
                        if (this.a.a(this.b, this.c, arrayList, true)) {
                            g90 g90Var6 = this.c.o;
                            yn0.j(g90Var6);
                            this.j = cf0Var;
                            Socket socket4 = g90Var.d;
                            yn0.j(socket4);
                            wn0.c(socket4);
                            ek ekVar12 = this.d;
                            d90 d90Var11 = this.c;
                            ekVar12.getClass();
                            yn0.m(d90Var11, "call");
                            g90Var2 = g90Var6;
                        } else {
                            synchronized (g90Var) {
                                h90 h90Var4 = this.a;
                                h90Var4.getClass();
                                byte[] bArr5 = wn0.a;
                                h90Var4.e.add(g90Var);
                                h90Var4.c.c(h90Var4.d, 0L);
                                this.c.b(g90Var);
                                ek ekVar13 = this.d;
                                d90 d90Var12 = this.c;
                                ekVar13.getClass();
                                yn0.m(d90Var12, "call");
                                g90Var2 = g90Var;
                            }
                        }
                    }
                }
                yn0.m(d90Var, "call");
            }
            if (g90Var2.i(z2)) {
                return g90Var2;
            }
            g90Var2.k();
            if (this.j == null && (gmVar3 = this.e) != null && !gmVar3.a() && (ef0Var2 = this.f) != null && !ef0Var2.a()) {
                throw new IOException("exhausted all routes");
            }
        }
        throw new IOException("Canceled");
    }

    public final boolean b(pr prVar) {
        yn0.m(prVar, "url");
        pr prVar2 = this.b.i;
        return prVar.e == prVar2.e && yn0.d(prVar.d, prVar2.d);
    }

    public final void c(IOException iOException) {
        yn0.m(iOException, "e");
        this.j = null;
        if (iOException instanceof qi0) {
            if (((qi0) iOException).f == bk.REFUSED_STREAM) {
                this.g++;
                return;
            }
        }
        if (iOException instanceof yc) {
            this.h++;
        } else {
            this.i++;
        }
    }
}
