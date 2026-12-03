package x;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes.dex */
public final class f2 implements NsdManager.ResolveListener {
    public final /* synthetic */ g2 a;

    public f2(g2 g2Var) {
        this.a = g2Var;
    }

    @Override // android.net.nsd.NsdManager.ResolveListener
    public final void onResolveFailed(NsdServiceInfo nsdServiceInfo, int i) {
        wt.a(this.a.a.b, "found a screen but could not read it, code " + i);
    }

    @Override // android.net.nsd.NsdManager.ResolveListener
    public final void onServiceResolved(NsdServiceInfo nsdServiceInfo) {
        String hostAddress;
        boolean z;
        String str;
        i2 i2Var = this.a.a;
        i2Var.getClass();
        if (nsdServiceInfo.getHost() == null || (hostAddress = nsdServiceInfo.getHost().getHostAddress()) == null || !i2Var.e) {
            return;
        }
        boolean z2 = false;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            loop0: while (true) {
                if (networkInterfaces == null || !networkInterfaces.hasMoreElements()) {
                    z = false;
                    break;
                }
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    int iIndexOf = hostAddress.indexOf(37);
                    String strSubstring = iIndexOf >= 0 ? hostAddress.substring(0, iIndexOf) : hostAddress;
                    String hostAddress2 = inetAddresses.nextElement().getHostAddress();
                    if (hostAddress2 == null) {
                        str = "";
                    } else {
                        int iIndexOf2 = hostAddress2.indexOf(37);
                        if (iIndexOf2 >= 0) {
                            hostAddress2 = hostAddress2.substring(0, iIndexOf2);
                        }
                        str = hostAddress2;
                    }
                    if (strSubstring.equalsIgnoreCase(str)) {
                        z = true;
                        break loop0;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        boolean zA = i2.a("127.0.0.1", nsdServiceInfo.getPort());
        if (zA || (z && i2.a(hostAddress, nsdServiceInfo.getPort()))) {
            z2 = true;
        }
        wt.a(i2Var.b, "announcement " + hostAddress + ":" + nsdServiceInfo.getPort() + " ownAddress=" + z + " portInUse=" + z2);
        if ((z || zA) && z2) {
            i2Var.g = nsdServiceInfo.getServiceName();
            i2Var.d.b(hostAddress, nsdServiceInfo.getPort());
        }
    }
}
