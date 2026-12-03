package x;

import com.fastclicker.link.core.LinkWire;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class d70 implements vp0 {
    public final /* synthetic */ int a;

    public /* synthetic */ d70(int i) {
        this.a = i;
    }

    public static final ob0 c(ob0 ob0Var) {
        int i = r9.a;
        if ((ob0Var != null ? ob0Var.l : null) == null) {
            return ob0Var;
        }
        nb0 nb0VarN = ob0Var.n();
        nb0VarN.g = null;
        return nb0VarN.a();
    }

    public static ArrayList d(List list) {
        yn0.m(list, "protocols");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((e70) obj) != e70.g) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(i7.w1(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((e70) it.next()).f);
        }
        return arrayList2;
    }

    public static byte[] f(List list) {
        yn0.m(list, "protocols");
        k9 k9Var = new k9();
        for (String str : d(list)) {
            k9Var.N(str.length());
            k9Var.R(str);
        }
        return k9Var.E(k9Var.g);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static yk0 g(String str) {
        yn0.m(str, "javaName");
        int iHashCode = str.hashCode();
        if (iHashCode != 79201641) {
            if (iHashCode != 79923350) {
                switch (iHashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return yk0.i;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return yk0.h;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return yk0.g;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return yk0.j;
            }
        } else if (str.equals("SSLv3")) {
            return yk0.k;
        }
        throw new IllegalArgumentException("Unexpected TLS version: ".concat(str));
    }

    public static e70 h(String str) throws IOException {
        e70 e70Var = e70.g;
        if (!yn0.d(str, "http/1.0")) {
            e70Var = e70.h;
            if (!yn0.d(str, "http/1.1")) {
                e70Var = e70.k;
                if (!yn0.d(str, "h2_prior_knowledge")) {
                    e70Var = e70.j;
                    if (!yn0.d(str, "h2")) {
                        e70Var = e70.i;
                        if (!yn0.d(str, "spdy/3.1")) {
                            e70Var = e70.l;
                            if (!yn0.d(str, "quic")) {
                                throw new IOException("Unexpected protocol: ".concat(str));
                            }
                        }
                    }
                }
            }
        }
        return e70Var;
    }

    public static boolean j(String str) {
        return (wi0.V("Connection", str) || wi0.V("Keep-Alive", str) || wi0.V("Proxy-Authenticate", str) || wi0.V("Proxy-Authorization", str) || wi0.V("TE", str) || wi0.V("Trailers", str) || wi0.V("Transfer-Encoding", str) || wi0.V("Upgrade", str)) ? false : true;
    }

    public static int l(int i, int i2, int i3) throws IOException {
        if ((i2 & 8) != 0) {
            i--;
        }
        if (i3 <= i) {
            return i - i3;
        }
        throw new IOException("PROTOCOL_ERROR padding " + i3 + " > remaining length " + i);
    }

    public static pi0 m(String str) throws ProtocolException {
        int i;
        String strSubstring;
        yn0.m(str, "statusLine");
        boolean zK0 = wi0.k0(str, "HTTP/1.", false);
        e70 e70Var = e70.g;
        if (zK0) {
            i = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt != 0) {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                e70Var = e70.h;
            }
        } else {
            if (!wi0.k0(str, "ICY ", false)) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            i = 4;
        }
        int i2 = i + 3;
        if (str.length() < i2) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            String strSubstring2 = str.substring(i, i2);
            yn0.l(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            int i3 = Integer.parseInt(strSubstring2);
            if (str.length() <= i2) {
                strSubstring = "";
            } else {
                if (str.charAt(i2) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                strSubstring = str.substring(i + 4);
                yn0.l(strSubstring, "this as java.lang.String).substring(startIndex)");
            }
            return new pi0(e70Var, i3, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }

    @Override // x.vp0
    public tp0 a(Class cls) {
        switch (this.a) {
            case 0:
                return new ln(true);
            default:
                return new pu();
        }
    }

    public a40 e() {
        switch (this.a) {
            case 23:
                if (k()) {
                    return new z2();
                }
                return null;
            case 24:
                if (k()) {
                    return new f3();
                }
                return null;
            default:
                String property = System.getProperty("java.specification.version", "unknown");
                try {
                    yn0.l(property, "jvmVersion");
                    if (Integer.parseInt(property) >= 9) {
                        return null;
                    }
                } catch (NumberFormatException unused) {
                }
                try {
                    Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                    Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                    Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                    Class<?> cls4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                    Method method = cls.getMethod("put", SSLSocket.class, cls2);
                    Method method2 = cls.getMethod("get", SSLSocket.class);
                    Method method3 = cls.getMethod("remove", SSLSocket.class);
                    yn0.l(method, "putMethod");
                    yn0.l(method2, "getMethod");
                    yn0.l(method3, "removeMethod");
                    yn0.l(cls3, "clientProviderClass");
                    yn0.l(cls4, "serverProviderClass");
                    return new os(method, method2, method3, cls3, cls4);
                } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                    return null;
                }
        }
    }

    public Logger i() {
        switch (this.a) {
            case LinkWire.F_DESTROY /* 6 */:
                return uj0.j;
            default:
                return hr.k;
        }
    }

    public boolean k() {
        switch (this.a) {
            case 23:
                return z2.e;
            case 24:
                return f3.f;
            case 25:
                return f9.e;
            default:
                return l30.e;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d70(int i, int i2) {
        this(0);
        this.a = i;
        switch (i) {
            case 1:
                this(1);
                break;
            case 2:
                this(2);
                break;
            case LinkWire.F_EXIT /* 3 */:
                this(3);
                break;
            case LinkWire.F_ERROR /* 4 */:
                this(4);
                break;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                this(5);
                break;
            case LinkWire.F_DESTROY /* 6 */:
                this(6);
                break;
            case 7:
                this(7);
                break;
            case 8:
                this(8);
                break;
            case 9:
                this(9);
                break;
            case LinkWire.IN_TAP /* 10 */:
                this(10);
                break;
            case LinkWire.IN_TAP_DIRECT /* 11 */:
                this(11);
                break;
            case LinkWire.IN_SWIPE /* 12 */:
                this(12);
                break;
            case LinkWire.IN_PING /* 13 */:
                this(13);
                break;
            case 14:
                this(14);
                break;
            case 15:
                this(15);
                break;
            case 16:
                this(16);
                break;
            case 17:
                this(17);
                break;
            case 18:
                this(18);
                break;
            case 19:
                this(19);
                break;
            case 20:
                this(20);
                break;
            case 21:
                this(21);
                break;
            case 22:
                this(22);
                break;
            case 23:
                this(23);
                break;
            case 24:
                this(24);
                break;
            case 25:
                this(25);
                break;
            case 26:
                this(26);
                break;
            case 27:
                this(27);
                break;
            case 28:
                this(28);
                break;
            case 29:
                this(29);
                break;
            default:
                break;
        }
    }
}
