package x;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;

/* JADX INFO: loaded from: classes.dex */
public final class g2 implements NsdManager.DiscoveryListener {
    public final /* synthetic */ i2 a;

    public g2(i2 i2Var) {
        this.a = i2Var;
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onDiscoveryStarted(String str) {
        i2 i2Var = this.a;
        i2Var.f = true;
        wt.a(i2Var.b, "looking for " + str);
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onDiscoveryStopped(String str) {
        this.a.f = false;
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onServiceFound(NsdServiceInfo nsdServiceInfo) {
        try {
            this.a.a.resolveService(nsdServiceInfo, new f2(this));
        } catch (Throwable unused) {
        }
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onServiceLost(NsdServiceInfo nsdServiceInfo) {
        if (nsdServiceInfo.getServiceName() != null) {
            String serviceName = nsdServiceInfo.getServiceName();
            i2 i2Var = this.a;
            if (serviceName.equals(i2Var.g)) {
                i2Var.d.b("", -1);
            }
        }
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onStartDiscoveryFailed(String str, int i) {
        wt.a(this.a.b, "search for " + str + " failed, code " + i);
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onStopDiscoveryFailed(String str, int i) {
    }
}
