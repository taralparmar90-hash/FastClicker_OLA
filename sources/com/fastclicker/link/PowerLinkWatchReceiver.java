package com.fastclicker.link;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.SystemClock;
import x.h50;
import x.hf;
import x.l2;
import x.l60;
import x.n50;
import x.v50;

/* JADX INFO: loaded from: classes.dex */
public final class PowerLinkWatchReceiver extends BroadcastReceiver {
    public static volatile boolean a;

    public static void a(Context context) {
        Context applicationContext = context.getApplicationContext();
        b(applicationContext);
        if (a) {
            return;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) applicationContext.getSystemService("connectivity");
            if (connectivityManager == null) {
                return;
            }
            int i = 1;
            NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(1).addCapability(12).build();
            connectivityManager.registerNetworkCallback(networkRequestBuild, new l60(applicationContext, 0));
            a = true;
            try {
                connectivityManager.registerDefaultNetworkCallback(new l60(applicationContext, i));
            } catch (Throwable unused) {
            }
            if (Build.VERSION.SDK_INT < 26) {
                return;
            }
            connectivityManager.registerNetworkCallback(networkRequestBuild, PendingIntent.getBroadcast(applicationContext, 7312, new Intent(applicationContext, (Class<?>) PowerLinkWatchReceiver.class).setAction("com.fastclicker.link.WIFI_BACK"), 167772160));
        } catch (Throwable unused2) {
        }
    }

    public static void b(Context context) {
        AlarmManager alarmManager;
        try {
            if ((v50.l(context) || hf.c || l2.d(context)) && (alarmManager = (AlarmManager) context.getSystemService("alarm")) != null) {
                PendingIntent broadcast = PendingIntent.getBroadcast(context, 7311, new Intent(context, (Class<?>) PowerLinkWatchReceiver.class).setAction("com.fastclicker.link.BEAT"), 201326592);
                long jElapsedRealtime = SystemClock.elapsedRealtime() + 60000;
                try {
                    if (Build.VERSION.SDK_INT < 31 || alarmManager.canScheduleExactAlarms()) {
                        alarmManager.setExactAndAllowWhileIdle(2, jElapsedRealtime, broadcast);
                    } else {
                        alarmManager.setAndAllowWhileIdle(2, jElapsedRealtime, broadcast);
                    }
                } catch (SecurityException unused) {
                    alarmManager.setAndAllowWhileIdle(2, jElapsedRealtime, broadcast);
                }
            }
        } catch (Throwable unused2) {
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent == null ? null : intent.getAction();
        if ("com.fastclicker.link.STOP_DOCTOR".equals(action)) {
            n50.B();
            return;
        }
        if ("com.fastclicker.link.STOP_AUTO".equals(action)) {
            h50.u(context, "stopped by the user");
            return;
        }
        if ("com.fastclicker.link.WIFI_BACK".equals(action)) {
            v50.F(context, true);
        } else if ("com.fastclicker.link.BEAT".equals(action)) {
            v50.F(context, false);
            try {
                context.sendBroadcast(new Intent("com.fastclicker.KEEPALIVE").setPackage(context.getPackageName()));
            } catch (Throwable unused) {
            }
            b(context.getApplicationContext());
        }
    }
}
