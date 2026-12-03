package com.fastclicker;

import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import x.c4;
import x.i00;
import x.j0;
import x.k00;
import x.v50;
import x.x;
import x.y10;

/* JADX INFO: loaded from: classes.dex */
public class KeepaliveReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    public static boolean a(Context context) {
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), "enabled_accessibility_services");
            if (TextUtils.isEmpty(string)) {
                return false;
            }
            TextUtils.SimpleStringSplitter simpleStringSplitter = new TextUtils.SimpleStringSplitter(':');
            simpleStringSplitter.setString(string);
            while (simpleStringSplitter.hasNext()) {
                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(simpleStringSplitter.next());
                if (componentNameUnflattenFromString != null && context.getPackageName().equals(componentNameUnflattenFromString.getPackageName()) && RideAutoAcceptService.class.getName().equals(componentNameUnflattenFromString.getClassName())) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static void b(Context context, long j) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        if (alarmManager == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) KeepaliveReceiver.class);
        intent.setAction("com.fastclicker.KEEPALIVE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 999, intent, 201326592);
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        try {
            if (Build.VERSION.SDK_INT < 31 || alarmManager.canScheduleExactAlarms()) {
                alarmManager.setExactAndAllowWhileIdle(2, jElapsedRealtime, broadcast);
            } else {
                alarmManager.set(2, jElapsedRealtime, broadcast);
            }
        } catch (Exception unused) {
            alarmManager.set(2, jElapsedRealtime, broadcast);
        }
    }

    public static void c(Context context, boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannelU = x.u();
            notificationChannelU.setDescription("Alerts when accessibility service needs attention");
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannelU);
            }
        }
        Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
        intent.addFlags(268435456);
        PendingIntent activity = PendingIntent.getActivity(context, 55, intent, 201326592);
        k00 k00Var = new k00(context, "fc_keepalive");
        k00Var.q.icon = android.R.drawable.ic_dialog_alert;
        k00Var.e = k00.c(z ? "FastClicker - Accessibility needs attention" : "FastClicker - Accessibility disconnected");
        k00Var.f = k00.c(z ? "Service is ON but slow to respond. Tap if rides are not detecting." : "Service is off. Tap to fix it now.");
        i00 i00Var = new i00();
        i00Var.b = k00.c(z ? "FastClicker Accessibility is enabled, but Android has delayed the service heartbeat.\n\nIf rides are still detecting, you can ignore this. If rides stop, tap and reopen Accessibility Settings." : "FastClicker Accessibility Service is OFF.\n\nOpen Accessibility Settings, turn FastClicker ON again.\n\nAlso keep Battery usage on Unrestricted / No restrictions.");
        k00Var.e(i00Var);
        k00Var.h = 2;
        k00Var.k = "alarm";
        k00Var.d(2, true);
        k00Var.d(16, false);
        k00Var.n = 1;
        k00Var.g = activity;
        k00Var.a(android.R.drawable.ic_menu_manage, "Fix Now", activity);
        NotificationManager notificationManager2 = (NotificationManager) context.getSystemService("notification");
        if (notificationManager2 != null) {
            notificationManager2.notify(3001, k00Var.b());
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action == null || !action.equals("com.fastclicker.KEEPALIVE")) {
            return;
        }
        boolean z = false;
        v50.F(context, false);
        SharedPreferences sharedPreferences = context.getSharedPreferences("fc_prefs", 0);
        boolean z2 = sharedPreferences.getBoolean("loggedIn", false);
        boolean z3 = sharedPreferences.getBoolean("autoAccept", false);
        if (!z2 || !z3) {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.cancel(3001);
                return;
            }
            return;
        }
        if (!RideAutoAcceptService.t2(context, sharedPreferences)) {
            if (!RideAutoAcceptService.Q6(sharedPreferences, false)) {
                NotificationManager notificationManager2 = (NotificationManager) context.getSystemService("notification");
                if (notificationManager2 != null) {
                    notificationManager2.cancel(3001);
                    return;
                }
                return;
            }
            b(context, 60000L);
            RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
            if (rideAutoAcceptService == null || !rideAutoAcceptService.a7() || rideAutoAcceptService.N6()) {
                return;
            }
            rideAutoAcceptService.W5();
            return;
        }
        b(context, 15000L);
        if (!a(context)) {
            j0.a(context);
        }
        boolean zA = a(context);
        long j = sharedPreferences.getLong("serviceHeartbeatAt", 0L);
        boolean z4 = j > 0 && System.currentTimeMillis() - j < 120000;
        boolean z5 = RideAutoAcceptService.O4 != null;
        if (z3 && zA && !z5) {
            new Thread(new c4(context.getApplicationContext(), 12, goAsync()), "fc-a11y-revive").start();
            return;
        }
        if (!z3 || (zA && z4)) {
            NotificationManager notificationManager3 = (NotificationManager) context.getSystemService("notification");
            if (notificationManager3 != null) {
                notificationManager3.cancel(3001);
                return;
            }
            return;
        }
        try {
            if (y10.j()) {
                y10.s(context.getPackageName(), true);
                z = true;
            }
        } catch (Throwable unused) {
        }
        NotificationManager notificationManager4 = (NotificationManager) context.getSystemService("notification");
        if (!z) {
            c(context, zA);
        } else if (notificationManager4 != null) {
            notificationManager4.cancel(3001);
        }
    }
}
