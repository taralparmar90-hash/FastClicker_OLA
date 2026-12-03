package com.fastclicker.link;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.app.Service;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import x.e60;
import x.f60;
import x.h00;
import x.i00;
import x.i2;
import x.k00;
import x.w5;
import x.wa0;
import x.wt;
import x.x50;

/* JADX INFO: loaded from: classes.dex */
public final class PowerLinkPairingService extends Service {
    public static volatile boolean m = false;
    public static volatile f60 n = null;
    public static volatile String o = "";
    public static volatile long p;
    public boolean g;
    public i2 h;
    public boolean i;
    public String f = "";
    public final Handler j = new Handler(Looper.getMainLooper());
    public final e60 k = new e60(this, 0);
    public final e60 l = new e60(this, 1);

    public static ArrayList a(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("127.0.0.1");
        if (!"auto".equals(str) && str != null && !str.isEmpty() && !arrayList.contains(str)) {
            arrayList.add(str);
        }
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces != null && networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                if (!networkInterfaceNextElement.isLoopback() && networkInterfaceNextElement.isUp()) {
                    Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress inetAddressNextElement = inetAddresses.nextElement();
                        if ((inetAddressNextElement instanceof Inet4Address) && inetAddressNextElement.isSiteLocalAddress() && !arrayList.contains(inetAddressNextElement.getHostAddress())) {
                            arrayList.add(inetAddressNextElement.getHostAddress());
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    public static boolean c(Context context) {
        Context applicationContext = context.getApplicationContext();
        try {
            Intent action = new Intent(applicationContext, (Class<?>) PowerLinkPairingService.class).setAction("fc.link.pair.START");
            if (Build.VERSION.SDK_INT >= 26) {
                applicationContext.startForegroundService(action);
                return true;
            }
            applicationContext.startService(action);
            return true;
        } catch (Throwable th) {
            wt.b(applicationContext, "code helper could not start", th);
            return false;
        }
    }

    public static void e(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            applicationContext.startService(new Intent(applicationContext, (Class<?>) PowerLinkPairingService.class).setAction("fc.link.pair.STOP"));
        } catch (Throwable unused) {
        }
    }

    public static boolean i(int i, ContextWrapper contextWrapper, String str) {
        Context applicationContext = contextWrapper.getApplicationContext();
        try {
            Intent intentPutExtra = new Intent(applicationContext, (Class<?>) PowerLinkPairingService.class).setAction("fc.link.pair.MANUAL").putExtra("port", i).putExtra("code", str);
            if (Build.VERSION.SDK_INT >= 26) {
                applicationContext.startForegroundService(intentPutExtra);
                return true;
            }
            applicationContext.startService(intentPutExtra);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public final k00 b(String str, String str2) {
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        if (Build.VERSION.SDK_INT >= 26 && notificationManager != null) {
            NotificationChannel notificationChannelJ = x50.j();
            notificationChannelJ.setSound(null, null);
            notificationChannelJ.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannelJ);
        }
        PendingIntent activity = PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) PowerLinkActivity.class).addFlags(268435456), 201326592);
        k00 k00Var = new k00(this, "fc_link_pair2");
        k00Var.q.icon = R.drawable.ic_dialog_info;
        k00Var.m = -10856961;
        k00Var.e = k00.c(str);
        k00Var.f = k00.c(str2);
        i00 i00Var = new i00();
        i00Var.b = k00.c(str2);
        k00Var.e(i00Var);
        k00Var.g = activity;
        return k00Var;
    }

    public final void d() {
        i2 i2Var = new i2(this, "_adb-tls-pairing._tcp", new f60(0, this));
        this.h = i2Var;
        i2Var.b();
    }

    public final void f(Notification notification) {
        try {
            if (Build.VERSION.SDK_INT >= 34) {
                startForeground(7302, notification, 1073741824);
            } else {
                startForeground(7302, notification);
            }
        } catch (Throwable unused) {
            k(notification);
        }
    }

    public final Notification g(String str, int i) {
        Set set;
        wa0 wa0Var = new wa0("pairing_code", "6-digit code", true, new Bundle(), new HashSet());
        int i2 = Build.VERSION.SDK_INT;
        int i3 = (i2 >= 31 ? 33554432 : 0) | 134217728;
        Intent intentPutExtra = new Intent(this, (Class<?>) PowerLinkPairingService.class).setAction("fc.link.pair.REPLY").putExtra("host", str).putExtra("port", i);
        PendingIntent foregroundService = i2 >= 26 ? PendingIntent.getForegroundService(this, 1, intentPutExtra, i3) : PendingIntent.getService(this, 1, intentPutExtra, i3);
        Bundle bundle = new Bundle();
        CharSequence charSequenceC = k00.c("Enter code");
        ArrayList<wa0> arrayList = new ArrayList();
        arrayList.add(wa0Var);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (wa0 wa0Var2 : arrayList) {
            if (wa0Var2.c || (set = wa0Var2.e) == null || set.isEmpty()) {
                arrayList3.add(wa0Var2);
            } else {
                arrayList2.add(wa0Var2);
            }
        }
        h00 h00Var = new h00(null, charSequenceC, foregroundService, bundle, arrayList3.isEmpty() ? null : (wa0[]) arrayList3.toArray(new wa0[arrayList3.size()]), arrayList2.isEmpty() ? null : (wa0[]) arrayList2.toArray(new wa0[arrayList2.size()]), true, 0, true, false, false);
        k00 k00VarB = b("Enter your code", "Type the 6 digits shown on your phone");
        k00VarB.h = 1;
        k00VarB.d(2, true);
        k00VarB.b.add(h00Var);
        return k00VarB.b();
    }

    public final void h(int i, String str, String str2) {
        new Thread(new w5(this, str2, str, i, 2), "fc-link-pair").start();
    }

    public final Notification j() {
        PendingIntent service = PendingIntent.getService(this, 2, new Intent(this, (Class<?>) PowerLinkPairingService.class).setAction("fc.link.pair.STOP"), 201326592);
        k00 k00VarB = b("Looking for the code screen", "On your phone tap \"Pair device with pairing code\"");
        k00VarB.d(2, true);
        k00VarB.a(0, "Stop", service);
        return k00VarB.b();
    }

    public final void k(Notification notification) {
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        if (notificationManager != null) {
            notificationManager.notify(7302, notification);
        }
    }

    public final void l() {
        this.j.removeCallbacks(this.k);
        this.j.removeCallbacks(this.l);
        this.i = false;
        m = false;
        i2 i2Var = this.h;
        if (i2Var != null) {
            i2Var.c();
        }
        this.i = false;
        try {
            stopForeground(2);
        } catch (Throwable unused) {
        }
        stopSelf();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        m = false;
        i2 i2Var = this.h;
        if (i2Var != null) {
            i2Var.c();
        }
        super.onDestroy();
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0117  */
    /* JADX WARN: Code duplicated, block: B:52:0x0139  */
    /* JADX WARN: Code duplicated, block: B:54:0x0141  */
    /* JADX WARN: Code duplicated, block: B:56:0x0145  */
    /* JADX WARN: Code duplicated, block: B:59:0x0156 A[Catch: all -> 0x015b, TRY_LEAVE, TryCatch #0 {all -> 0x015b, blocks: (B:57:0x014c, B:59:0x0156), top: B:71:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:62:0x015d  */
    /* JADX WARN: Code duplicated, block: B:64:0x016c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0170  */
    /* JADX WARN: Code duplicated, block: B:68:0x0177 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        i2 i2Var;
        NotificationManager notificationManager;
        m = true;
        String action = intent == null ? null : intent.getAction();
        wt.a(this, "code helper: " + action);
        if ("fc.link.pair.STOP".equals(action)) {
            l();
            return 2;
        }
        if ("fc.link.pair.MANUAL".equals(action)) {
            int intExtra = intent.getIntExtra("port", -1);
            String stringExtra = intent.getStringExtra("code");
            if (intExtra > 0 && stringExtra != null) {
                k00 k00VarB = b("Connecting", "Just a moment");
                k00VarB.d(2, true);
                f(k00VarB.b());
                h(intExtra, "auto", stringExtra.replaceAll("\\D", ""));
                return 2;
            }
        }
        if ("fc.link.pair.REPLY".equals(action)) {
            Bundle resultsFromIntent = RemoteInput.getResultsFromIntent(intent);
            CharSequence charSequence = resultsFromIntent != null ? resultsFromIntent.getCharSequence("pairing_code") : null;
            String stringExtra2 = intent.getStringExtra("host");
            int intExtra2 = intent.getIntExtra("port", -1);
            if (charSequence != null && intExtra2 > 0) {
                this.g = false;
                k00 k00VarB2 = b("Connecting", "Just a moment");
                k00VarB2.d(2, true);
                f(k00VarB2.b());
                h(intExtra2, stringExtra2 != null ? stringExtra2 : "127.0.0.1", charSequence.toString().replaceAll("\\D", ""));
                return 2;
            }
        }
        if ("fc.link.pair.FOUND".equals(action)) {
            String stringExtra3 = intent.getStringExtra("host");
            int intExtra3 = intent.getIntExtra("port", -1);
            if (intExtra3 > 0) {
                String str = stringExtra3 != null ? stringExtra3 : "127.0.0.1";
                String str2 = str + ":" + intExtra3;
                if (!this.g || !str2.equals(this.f)) {
                    this.f = str2;
                    this.g = true;
                    wt.a(this, "pairing screen found " + str2 + " (code box shown at once)");
                    f(g(str, intExtra3));
                    f60 f60Var = n;
                    if (f60Var != null) {
                        f60Var.e("Type your code in the notification");
                    }
                }
                if (!this.i) {
                    this.i = true;
                    d();
                    Handler handler = this.j;
                    e60 e60Var = this.l;
                    handler.removeCallbacks(e60Var);
                    handler.postDelayed(e60Var, 20000L);
                }
            } else {
                if ("fc.link.pair.LOST".equals(action)) {
                    if (this.g) {
                        return 2;
                    }
                    this.g = false;
                    this.f = "";
                    l();
                    try {
                        notificationManager = (NotificationManager) getSystemService("notification");
                        if (notificationManager != null) {
                            return 2;
                        }
                        notificationManager.cancel(7302);
                        return 2;
                    } catch (Throwable unused) {
                        return 2;
                    }
                }
                f(j());
                this.f = "";
                this.g = false;
                z = this.i;
                if (z) {
                    i2Var = this.h;
                    if (i2Var != null) {
                        i2Var.c();
                    }
                    d();
                } else if (!z) {
                    this.i = true;
                    d();
                    Handler handler2 = this.j;
                    e60 e60Var2 = this.l;
                    handler2.removeCallbacks(e60Var2);
                    handler2.postDelayed(e60Var2, 20000L);
                }
            }
        } else {
            if ("fc.link.pair.LOST".equals(action)) {
                if (this.g) {
                    return 2;
                }
                this.g = false;
                this.f = "";
                l();
                notificationManager = (NotificationManager) getSystemService("notification");
                if (notificationManager != null) {
                    return 2;
                }
                notificationManager.cancel(7302);
                return 2;
            }
            f(j());
            this.f = "";
            this.g = false;
            z = this.i;
            if (z) {
                i2Var = this.h;
                if (i2Var != null) {
                    i2Var.c();
                }
                d();
            } else if (!z) {
                this.i = true;
                d();
                Handler handler3 = this.j;
                e60 e60Var3 = this.l;
                handler3.removeCallbacks(e60Var3);
                handler3.postDelayed(e60Var3, 20000L);
            }
        }
        this.j.removeCallbacks(this.k);
        this.j.postDelayed(this.k, 600000L);
        return 2;
    }
}
