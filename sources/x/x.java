package x;

import android.app.NotificationChannel;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class x {
    public static /* synthetic */ NotificationChannel A() {
        return new NotificationChannel("fc_alerts", "FastClicker Alerts", 4);
    }

    public static /* synthetic */ NotificationChannel B() {
        return new NotificationChannel("fc_link_alarm", "Power Link alerts", 4);
    }

    public static /* synthetic */ NotificationChannel C() {
        return new NotificationChannel("fc_link_auto", "Smart Setup", 2);
    }

    public static /* synthetic */ NotificationChannel D() {
        return new NotificationChannel("fc_doctor", "Doctor", 2);
    }

    public static /* synthetic */ NotificationChannel b() {
        return new NotificationChannel("fc_boot", "FastClicker Boot", 4);
    }

    public static /* synthetic */ void e() {
    }

    public static /* synthetic */ NotificationChannel u() {
        return new NotificationChannel("fc_keepalive", "FastClicker Keepalive", 4);
    }

    public static /* synthetic */ NotificationChannel x() {
        return new NotificationChannel("fc_ride_accepted", "Ride Accepted", 4);
    }
}
