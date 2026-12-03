package com.fastclicker.link;

import android.R;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import com.fastclicker.RideAutoAcceptService;
import java.util.concurrent.CopyOnWriteArrayList;
import x.k00;
import x.s50;
import x.v50;
import x.x50;
import x.y50;

/* JADX INFO: loaded from: classes.dex */
public final class PowerLinkKeeperService extends Service {
    public static final /* synthetic */ int j = 0;
    public volatile boolean f;
    public boolean g;
    public String h = "";
    public final y50 i = new y50(this, 0);

    public static void a(Context context) {
        Context applicationContext = context.getApplicationContext();
        try {
            Intent intent = new Intent(applicationContext, (Class<?>) PowerLinkKeeperService.class);
            if (Build.VERSION.SDK_INT >= 26) {
                applicationContext.startForegroundService(intent);
            } else {
                applicationContext.startService(intent);
            }
        } catch (Throwable unused) {
            new Thread(new s50(applicationContext, 3), "fc-link-quiet").start();
        }
    }

    public final Notification b() {
        String str;
        String str2;
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        if (Build.VERSION.SDK_INT >= 26 && notificationManager != null) {
            notificationManager.createNotificationChannel(x50.a());
        }
        int i = v50.H;
        String str3 = v50.b;
        if (i == 2) {
            str2 = "Connect to Wi-Fi";
            str = "Power Link reconnects automatically as soon as Wi-Fi is on";
        } else {
            if (str3.isEmpty()) {
                str3 = "Just a moment";
            }
            str = str3;
            str2 = "Connecting Power Link";
        }
        PendingIntent activity = PendingIntent.getActivity(this, 0, (i == 2 ? new Intent("android.settings.WIFI_SETTINGS") : new Intent(this, (Class<?>) PowerLinkActivity.class)).addFlags(268435456), 201326592);
        PendingIntent broadcast = PendingIntent.getBroadcast(this, 3, new Intent(this, (Class<?>) PowerLinkWatchReceiver.class).setAction("com.fastclicker.link.WIFI_BACK"), 201326592);
        k00 k00Var = new k00(this, "fc_link_keeper");
        k00Var.q.icon = R.drawable.ic_dialog_info;
        k00Var.e = k00.c(str2);
        k00Var.f = k00.c(str);
        k00Var.d(2, true);
        k00Var.r = true;
        k00Var.g = activity;
        k00Var.a(0, "Try now", broadcast);
        return k00Var.b();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        y50 y50Var = this.i;
        if (y50Var == null) {
            String[] strArr = v50.a;
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = v50.d;
        if (copyOnWriteArrayList.contains(y50Var)) {
            return;
        }
        copyOnWriteArrayList.add(y50Var);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        v50.d.remove(this.i);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = 1;
        try {
            Notification notificationB = RideAutoAcceptService.O4 == null ? null : RideAutoAcceptService.U4;
            boolean z = notificationB != null;
            this.g = z;
            int i4 = z ? 1001 : 7301;
            if (!z) {
                notificationB = b();
            }
            if (Build.VERSION.SDK_INT >= 34) {
                startForeground(i4, notificationB, 1073741824);
            } else {
                startForeground(i4, notificationB);
            }
        } catch (Throwable unused) {
        }
        if (this.f) {
            return 2;
        }
        this.f = true;
        new Thread(new y50(this, i3), "fc-link-keeper").start();
        return 2;
    }
}
