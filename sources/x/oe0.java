package x;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.SystemClock;
import com.fastclicker.RideAutoAcceptService;

/* JADX INFO: loaded from: classes.dex */
public final class oe0 extends BroadcastReceiver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ oe0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Handler handler;
        int i = 1;
        switch (this.a) {
            case 0:
                try {
                    RideAutoAcceptService.e((RideAutoAcceptService) this.b, intent);
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 1:
                RideAutoAcceptService rideAutoAcceptService = (RideAutoAcceptService) this.b;
                rideAutoAcceptService.e1 = true;
                rideAutoAcceptService.g.edit().putBoolean("autoAccept", false).apply();
                rideAutoAcceptService.j7();
                rideAutoAcceptService.k7();
                rideAutoAcceptService.e6();
                Runnable runnable = rideAutoAcceptService.h;
                if (runnable != null && (handler = rideAutoAcceptService.f) != null) {
                    handler.removeCallbacks(runnable);
                }
                rideAutoAcceptService.h = null;
                rideAutoAcceptService.m7();
                rideAutoAcceptService.h7();
                rideAutoAcceptService.z2();
                rideAutoAcceptService.L5();
                rideAutoAcceptService.g.edit().putLong("serviceHeartbeatAt", 0L).apply();
                rideAutoAcceptService.L();
                try {
                    rideAutoAcceptService.stopForeground(true);
                    break;
                } catch (Exception unused2) {
                }
                rideAutoAcceptService.stopSelf();
                break;
            case 2:
                RideAutoAcceptService rideAutoAcceptService2 = (RideAutoAcceptService) this.b;
                RideAutoAcceptService rideAutoAcceptService3 = RideAutoAcceptService.O4;
                if (rideAutoAcceptService2.N6() && y10.j()) {
                    try {
                        y10.f.execute(new cl(11));
                        break;
                    } catch (Throwable unused3) {
                    }
                }
                if (rideAutoAcceptService2.I1 && rideAutoAcceptService2.N6() && rideAutoAcceptService2.f != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    rideAutoAcceptService2.K6();
                    rideAutoAcceptService2.f.postDelayed(new t70(rideAutoAcceptService2, jElapsedRealtime, i), 3500L);
                    break;
                }
                break;
            default:
                ((p4) this.b).f();
                break;
        }
    }
}
