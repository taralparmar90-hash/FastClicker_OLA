package x;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import com.fastclicker.RideAutoAcceptService;

/* JADX INFO: loaded from: classes.dex */
public final class mo0 extends ConnectivityManager.NetworkCallback {
    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        synchronized (oo0.class) {
            if (!network.equals(oo0.e)) {
                oo0.e = network;
                oo0.b = false;
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        RideAutoAcceptService rideAutoAcceptService;
        Handler handler;
        synchronized (oo0.class) {
            try {
                if (network.equals(oo0.e)) {
                    boolean z = false;
                    boolean z2 = networkCapabilities != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16);
                    if (z2 && !oo0.b) {
                        z = true;
                    }
                    oo0.b = z2;
                    if (!z || (rideAutoAcceptService = RideAutoAcceptService.O4) == null || (handler = rideAutoAcceptService.f) == null) {
                        return;
                    }
                    handler.post(new ub0(rideAutoAcceptService, 3));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        synchronized (oo0.class) {
            if (network.equals(oo0.e)) {
                oo0.b = false;
                oo0.e = null;
            }
        }
    }
}
