package com.fastclicker.link;

import android.R;
import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import x.a0;
import x.f60;
import x.fh;
import x.h50;
import x.hf;
import x.i2;
import x.k00;
import x.th0;
import x.v50;
import x.vl;
import x.wt;
import x.x50;

/* JADX INFO: loaded from: classes.dex */
public final class PowerLinkWatchdogService extends Service {
    public static volatile boolean m;
    public int f;
    public boolean h;
    public i2 i;
    public long j;
    public final Handler g = new Handler(Looper.getMainLooper());
    public final fh k = new fh(10, this);
    public final vl l = new vl(this, new Handler(Looper.getMainLooper()), 2);

    public static void b(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext.getSharedPreferences("fc_link_engine", 0).getBoolean("watchdogOn2", true) && !m) {
                Intent intent = new Intent(applicationContext, (Class<?>) PowerLinkWatchdogService.class);
                if (Build.VERSION.SDK_INT >= 26) {
                    applicationContext.startForegroundService(intent);
                } else {
                    applicationContext.startService(intent);
                }
            }
        } catch (Throwable th) {
            wt.b(context, "watchdog could not start now", th);
        }
    }

    public static String c(int i) {
        switch (i) {
            case 1:
                return "EXITED BY ITSELF";
            case 2:
                return "KILLED by a signal";
            case LinkWire.F_EXIT /* 3 */:
                return "LOW MEMORY (Android needed the memory)";
            case LinkWire.F_ERROR /* 4 */:
                return "CRASH";
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                return "NATIVE CRASH";
            case LinkWire.F_DESTROY /* 6 */:
                return "NOT RESPONDING (ANR)";
            case 7:
                return "FAILED TO START";
            case 8:
                return "A PERMISSION CHANGED";
            case 9:
                return "TOO MUCH RESOURCE USE";
            case LinkWire.IN_TAP /* 10 */:
                return "FORCE STOP / user or a cleaner closed it";
            case LinkWire.IN_TAP_DIRECT /* 11 */:
                return "USER STOPPED";
            case LinkWire.IN_SWIPE /* 12 */:
                return "SOMETHING IT NEEDED DIED";
            case LinkWire.IN_PING /* 13 */:
            default:
                return th0.g("OTHER (", i, ")");
            case 14:
                return "FROZEN by the phone";
            case 15:
                return "PACKAGE STATE CHANGED";
            case 16:
                return "UPDATED";
        }
    }

    public final Notification a() {
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        if (Build.VERSION.SDK_INT >= 26 && notificationManager != null) {
            notificationManager.createNotificationChannel(x50.l());
        }
        PendingIntent activity = PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) PowerLinkActivity.class).addFlags(268435456), 201326592);
        PendingIntent service = PendingIntent.getService(this, 4, new Intent(this, (Class<?>) PowerLinkWatchdogService.class).setAction("fc.link.watchdog.STOP"), 201326592);
        k00 k00Var = new k00(this, "fc_link_watchdog");
        k00Var.q.icon = R.drawable.ic_dialog_info;
        k00Var.e = k00.c("Power Link watchdog is on");
        k00Var.f = k00.c("Reconnects Power Link by itself if it is ever lost");
        k00Var.d(2, true);
        k00Var.r = true;
        k00Var.g = activity;
        k00Var.a(0, "Turn off", service);
        return k00Var.b();
    }

    public final void d() {
        NotificationManager notificationManager;
        try {
            Notification notificationA = RideAutoAcceptService.O4 == null ? null : RideAutoAcceptService.U4;
            int i = notificationA != null ? 1001 : 7306;
            if (i == this.f) {
                return;
            }
            if (notificationA == null) {
                notificationA = a();
            }
            if (Build.VERSION.SDK_INT >= 34) {
                startForeground(i, notificationA, 1073741824);
            } else {
                startForeground(i, notificationA);
            }
            this.f = i;
            if (i == 7306 || (notificationManager = (NotificationManager) getSystemService("notification")) == null) {
                return;
            }
            notificationManager.cancel(7306);
        } catch (Throwable unused) {
        }
    }

    public final void e() {
        try {
            boolean z = false;
            if (Build.VERSION.SDK_INT >= 30 && Settings.Global.getInt(getContentResolver(), "adb_wifi_enabled", 0) == 1) {
                String[] strArr = v50.a;
                Context applicationContext = getApplicationContext();
                if (!hf.c && ((!v50.s(applicationContext) || h50.d) && ((applicationContext.getApplicationContext().getSharedPreferences("fc_link_engine", 0).getBoolean("setupStarted", false) || h50.d) && v50.R(applicationContext) && v50.t(applicationContext)))) {
                    z = true;
                }
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            i2 i2Var = this.i;
            if (i2Var != null && (!z || jElapsedRealtime - this.j > 120000)) {
                i2Var.c();
                this.i = null;
            }
            if (z && this.i == null) {
                this.j = jElapsedRealtime;
                i2 i2Var2 = new i2(this, "_adb-tls-pairing._tcp", new f60(4, this));
                this.i = i2Var2;
                i2Var2.b();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        m = true;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                ActivityManager activityManager = (ActivityManager) getSystemService("activity");
                if (activityManager != null) {
                    SharedPreferences sharedPreferences = getSharedPreferences("fc_link_engine", 0);
                    long j = sharedPreferences.getLong("lastExitLogged", 0L);
                    List historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(getPackageName(), 0, 8);
                    long jMax = j;
                    for (int size = historicalProcessExitReasons.size() - 1; size >= 0; size--) {
                        ApplicationExitInfo applicationExitInfoG = a0.g(historicalProcessExitReasons.get(size));
                        if (applicationExitInfoG.getTimestamp() > j) {
                            jMax = Math.max(jMax, applicationExitInfoG.getTimestamp());
                            wt.a(this, "process ended " + new SimpleDateFormat("MM-dd HH:mm:ss", Locale.US).format(new Date(applicationExitInfoG.getTimestamp())) + ": " + c(applicationExitInfoG.getReason()) + ", status " + applicationExitInfoG.getStatus() + ", " + String.valueOf(applicationExitInfoG.getDescription()));
                        }
                    }
                    if (jMax > j) {
                        sharedPreferences.edit().putLong("lastExitLogged", jMax).apply();
                    }
                }
            } catch (Throwable unused) {
            }
        }
        try {
            getContentResolver().registerContentObserver(Settings.Global.getUriFor("adb_wifi_enabled"), false, this.l);
        } catch (Throwable unused2) {
        }
        e();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        m = false;
        try {
            getContentResolver().unregisterContentObserver(this.l);
        } catch (Throwable unused) {
        }
        i2 i2Var = this.i;
        if (i2Var != null) {
            i2Var.c();
            this.i = null;
        }
        this.g.removeCallbacks(this.k);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        if (intent != null && "fc.link.watchdog.STOP".equals(intent.getAction())) {
            getSharedPreferences("fc_link_engine", 0).edit().putBoolean("watchdogOn2", false).apply();
            this.g.removeCallbacks(this.k);
            stopSelf();
            return 2;
        }
        if (this.h) {
            return 1;
        }
        this.h = true;
        d();
        this.g.removeCallbacks(this.k);
        Handler handler = this.g;
        fh fhVar = this.k;
        String[] strArr = v50.a;
        handler.postDelayed(fhVar, hf.c ? 30000L : 3000L);
        return 1;
    }
}
