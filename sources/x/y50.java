package x;

import android.app.NotificationManager;
import android.os.PowerManager;
import com.fastclicker.link.PowerLinkKeeperService;

/* JADX INFO: loaded from: classes.dex */
public final class y50 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ PowerLinkKeeperService g;

    public /* synthetic */ y50(PowerLinkKeeperService powerLinkKeeperService, int i) {
        this.f = i;
        this.g = powerLinkKeeperService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zIsHeld;
        switch (this.f) {
            case 0:
                PowerLinkKeeperService powerLinkKeeperService = this.g;
                int i = PowerLinkKeeperService.j;
                powerLinkKeeperService.getClass();
                try {
                    NotificationManager notificationManager = (NotificationManager) powerLinkKeeperService.getSystemService("notification");
                    if (notificationManager != null && powerLinkKeeperService.f && !powerLinkKeeperService.g) {
                        String str = th0.z(v50.H) + "|" + v50.b;
                        if (str.equals(powerLinkKeeperService.h)) {
                            return;
                        }
                        powerLinkKeeperService.h = str;
                        notificationManager.notify(7301, powerLinkKeeperService.b());
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                int i2 = 1;
                PowerManager.WakeLock wakeLockNewWakeLock = null;
                try {
                    PowerManager powerManager = (PowerManager) this.g.getSystemService("power");
                    if (powerManager != null) {
                        wakeLockNewWakeLock = powerManager.newWakeLock(1, "FastClicker:PowerLink");
                        wakeLockNewWakeLock.acquire(1200000L);
                    }
                    break;
                } catch (Throwable unused2) {
                }
                try {
                    v50.C(this.g);
                    if (wakeLockNewWakeLock != null) {
                        try {
                            if (zIsHeld) {
                            }
                            break;
                        } catch (Throwable unused3) {
                        }
                    }
                    try {
                        break;
                    } catch (Throwable unused4) {
                    }
                    return;
                } finally {
                    if (wakeLockNewWakeLock != null) {
                        try {
                            if (wakeLockNewWakeLock.isHeld()) {
                                wakeLockNewWakeLock.release();
                            }
                            break;
                        } catch (Throwable unused5) {
                        }
                    }
                    this.g.f = false;
                    PowerLinkKeeperService powerLinkKeeperService2 = this.g;
                    powerLinkKeeperService2.getClass();
                    try {
                        powerLinkKeeperService2.stopForeground(powerLinkKeeperService2.g ? 2 : 1);
                        break;
                    } catch (Throwable unused6) {
                    }
                    this.g.stopSelf();
                }
        }
    }
}
