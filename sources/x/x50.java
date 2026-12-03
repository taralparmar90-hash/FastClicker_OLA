package x;

import android.app.NotificationChannel;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class x50 {
    public static /* synthetic */ NotificationChannel a() {
        return new NotificationChannel("fc_link_keeper", "Power Link connection", 2);
    }

    public static /* synthetic */ NotificationChannel j() {
        return new NotificationChannel("fc_link_pair2", "Power Link pairing code", 4);
    }

    public static /* synthetic */ NotificationChannel l() {
        return new NotificationChannel("fc_link_watchdog", "Power Link watchdog", 1);
    }

    public static /* synthetic */ NotificationChannel n() {
        return new NotificationChannel("fc_svc", "FastClicker", 2);
    }

    public static /* synthetic */ NotificationChannel p() {
        return new NotificationChannel("fc_rides_v4", "Ride Accepted", 4);
    }

    public static /* synthetic */ NotificationChannel r() {
        return new NotificationChannel("fc_alerts", "Alerts", 4);
    }
}
