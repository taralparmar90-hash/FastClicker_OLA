package com.fastclicker;

import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.os.UserManager;
import x.i00;
import x.j0;
import x.k00;
import x.v50;
import x.x;

/* JADX INFO: loaded from: classes.dex */
public class BootReceiver extends BroadcastReceiver {
    /* JADX WARN: Code duplicated, block: B:60:0x013a A[Catch: Exception -> 0x0142, TryCatch #0 {Exception -> 0x0142, blocks: (B:58:0x0134, B:61:0x013e, B:60:0x013a), top: B:66:0x0134 }] */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        boolean z = action.equals("android.intent.action.BOOT_COMPLETED") || action.equals("android.intent.action.LOCKED_BOOT_COMPLETED") || action.equals("android.intent.action.QUICKBOOT_POWERON");
        boolean z2 = action.equals("android.intent.action.MY_PACKAGE_REPLACED") || action.equals("android.intent.action.USER_PRESENT") || action.equals("android.intent.action.SCREEN_ON") || action.equals("android.intent.action.ACTION_POWER_CONNECTED");
        if (z || z2) {
            int i = Build.VERSION.SDK_INT;
            UserManager userManager = (UserManager) context.getSystemService("user");
            if (userManager == null || userManager.isUserUnlocked()) {
                v50.F(context, false);
                SharedPreferences sharedPreferences = context.getSharedPreferences("fc_prefs", 0);
                boolean z3 = sharedPreferences.getBoolean("loggedIn", false);
                boolean z4 = sharedPreferences.getBoolean("autoAccept", false);
                if (z3 && z4 && RideAutoAcceptService.t2(context, sharedPreferences)) {
                    boolean zA = j0.a(context);
                    if (z && !zA) {
                        if (i >= 26) {
                            NotificationChannel notificationChannelB = x.b();
                            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                            if (notificationManager != null) {
                                notificationManager.createNotificationChannel(notificationChannelB);
                            }
                        }
                        Intent intent2 = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                        intent2.addFlags(268435456);
                        PendingIntent activity = PendingIntent.getActivity(context, 0, intent2, 201326592);
                        k00 k00Var = new k00(context, "fc_boot");
                        k00Var.q.icon = android.R.drawable.ic_dialog_info;
                        k00Var.e = k00.c("FastClicker - Phone restarted");
                        k00Var.f = k00.c("Tap to turn Accessibility Service ON again");
                        i00 i00Var = new i00();
                        i00Var.b = k00.c("Phone restarted and Accessibility may be disconnected.\n\nTurn Accessibility ON to keep auto-accept working.\n\nTap to open Settings, choose FastClicker, and enable it.");
                        k00Var.e(i00Var);
                        k00Var.h = 1;
                        k00Var.k = "reminder";
                        k00Var.d(16, true);
                        k00Var.g = activity;
                        k00Var.a(android.R.drawable.ic_menu_manage, "Open Settings", activity);
                        NotificationManager notificationManager2 = (NotificationManager) context.getSystemService("notification");
                        if (notificationManager2 != null) {
                            notificationManager2.notify(2001, k00Var.b());
                        }
                    }
                    int i2 = z ? 10000 : 250;
                    AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
                    if (alarmManager == null) {
                        return;
                    }
                    Intent intent3 = new Intent(context, (Class<?>) KeepaliveReceiver.class);
                    intent3.setAction("com.fastclicker.KEEPALIVE");
                    PendingIntent broadcast = PendingIntent.getBroadcast(context, 999, intent3, 201326592);
                    long jElapsedRealtime = SystemClock.elapsedRealtime() + ((long) i2);
                    if (i >= 31) {
                        try {
                            if (alarmManager.canScheduleExactAlarms()) {
                                alarmManager.setExactAndAllowWhileIdle(2, jElapsedRealtime, broadcast);
                            } else {
                                alarmManager.set(2, jElapsedRealtime, broadcast);
                            }
                        } catch (Exception unused) {
                            alarmManager.set(2, jElapsedRealtime, broadcast);
                        }
                    } else {
                        alarmManager.setExactAndAllowWhileIdle(2, jElapsedRealtime, broadcast);
                    }
                }
            }
        }
    }
}
