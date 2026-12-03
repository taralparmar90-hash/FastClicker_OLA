package x;

import android.R;
import android.app.AlarmManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.Toast;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.DoctorActivity;
import com.fastclicker.link.PowerLinkWatchReceiver;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class n50 {
    public static volatile boolean b;
    public static volatile boolean c;
    public static volatile Context e;
    public static boolean j;
    public static boolean k;
    public static boolean l;
    public static boolean m;
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static volatile String d = "";
    public static final String[][] f = {new String[]{"allow auto-launch", "allow auto launch", "auto-launch", "auto launch", "autostart", "auto start", "self-start", "self start", "chain launch", "associated start", "secondary launch"}, va0.O(new String[]{"allow high background power consumption", "high background power consumption", "allow background activity", "allow background running", "background activity", "run in background", "keep running in background", "background running", "allow background", "background usage", "background pop-up", "display pop-up windows while running in the background", "start in background", "pop-up windows while running in the background", "keep running after screen off"}, va0.q), new String[]{"allow foreground activity"}};
    public static final String[] g = va0.O(new String[]{"pause app activity if unused", "remove permissions and free up space", "manage app if unused", "remove permissions if app is unused", "remove permissions if unused"}, va0.s);
    public static final String[] h = va0.O(new String[]{"Unrestricted", "No restrictions", "Don't optimise", "Don't optimize"}, va0.p, va0.r);
    public static final String[] i = va0.O(new String[]{"Allow", "OK", "Ok", "Confirm", "Turn on", "Enable", "Continue", "Yes", "Agree", "Accept", "Allow anyway", "Add"}, va0.t, va0.u, af0.i, af0.j);

    public static String A(nd ndVar) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (w50 w50Var : (List) ndVar.h) {
            if (!w50Var.e().isEmpty()) {
                sb.append(w50Var.e());
                sb.append('|');
                i2++;
                if (i2 > 14) {
                    break;
                }
            }
        }
        return sb.toString();
    }

    public static void B() {
        if (b) {
            c = true;
            Context context = e;
            if (context != null) {
                v50.j(context, "doctor");
            }
            j60.c = true;
            RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
            if (rideAutoAcceptService != null && h50.d) {
                h50.u(rideAutoAcceptService, "Doctor was switched off");
            }
            d = "Stopping";
            r50.a.post(new fh(4, "Stopping…"));
            a.postDelayed(new xi(3), 800L);
        }
    }

    public static w50 C(w50 w50Var) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(w50Var);
        w50 w50Var2 = null;
        while (!arrayDeque.isEmpty()) {
            w50 w50Var3 = (w50) arrayDeque.poll();
            arrayDeque.addAll(w50Var3.p);
            if (w50Var3 != w50Var && w50Var3.c() > 0 && w50Var3.b() <= w50Var.g + 300) {
                boolean z = w50Var3.d.endsWith("ImageButton") || w50Var3.d.endsWith("ImageView");
                String lowerCase = (w50Var3.b + " " + w50Var3.c).toLowerCase(Locale.ROOT);
                if (z && (lowerCase.contains("more") || lowerCase.contains("menu") || lowerCase.contains("option"))) {
                    return w50Var3;
                }
                if (z && (w50Var2 == null || w50Var3.a() > w50Var2.a())) {
                    w50Var2 = w50Var3;
                }
            }
        }
        return w50Var2;
    }

    public static boolean D(Context context, nd ndVar, nd ndVar2, w50 w50Var) {
        boolean z = false;
        for (w50 w50Var2 : ndVar2.j()) {
            if (Math.abs(w50Var2.a() - w50Var.a()) >= 10 || Math.abs(w50Var2.b() - w50Var.b()) >= 10) {
                for (w50 w50Var3 : ndVar.j()) {
                    if (Math.abs(w50Var2.a() - w50Var3.a()) < 10 && Math.abs(w50Var2.b() - w50Var3.b()) < 10 && w50Var2.k != w50Var3.k) {
                        wt.a(context, "doctor: a wrong switch changed (" + w50Var2.b() + "), pressing it back");
                        yn0.j0(w50Var2);
                        yn0.P(700L);
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    public static boolean E(Context context) {
        try {
            KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
            for (int i2 = 0; i2 < 40 && q() && keyguardManager != null && keyguardManager.isKeyguardLocked(); i2++) {
                x(context, "Please unlock your phone");
                yn0.P(500L);
            }
            if (q()) {
                return keyguardManager == null || !keyguardManager.isKeyguardLocked();
            }
            return false;
        } catch (Throwable unused) {
            return q();
        }
    }

    public static String F(Context context, String str, String str2) {
        String string = context.getApplicationContext().getSharedPreferences("fc_link_engine", 0).getString(str.concat("_why"), "");
        return (string == null || string.isEmpty()) ? str2 : string;
    }

    public static void G(int i2, boolean z) {
        if (i2 < 1 || !z) {
            return;
        }
        yn0.g = true;
    }

    public static void a(Context context) {
        String string;
        String[] strArr;
        String[] strArr2;
        int i2;
        String str;
        String strI;
        boolean z;
        w50 w50Var;
        String packageName = context.getPackageName();
        x(context, "Checking USB debugging, wireless debugging and the time limit");
        if (v50.f(context)) {
            StringBuilder sb = new StringBuilder();
            boolean z2 = hf.c;
            if (!z2 && !v50.O(context)) {
                v50.A(1, context, "adb_enabled");
                sb.append("USB debugging on; ");
            }
            if (Build.VERSION.SDK_INT >= 30 && !z2 && v50.R(context) && v50.n(0, context, "adb_wifi_enabled") != 1) {
                v50.o = SystemClock.elapsedRealtime();
                v50.A(1, context, "adb_wifi_enabled");
                sb.append("wireless debugging on; ");
            }
            if (!v50.N(context)) {
                try {
                    Settings.Global.putLong(context.getContentResolver(), "adb_allowed_connection_time", 0L);
                } catch (Throwable unused) {
                }
                v50.A(0, context, "adb_wifi_auth_timeout_millis");
                sb.append("connection time limit off; ");
            }
            StringBuilder sb2 = new StringBuilder("doctor: connection switches: ");
            sb2.append(sb.length() == 0 ? "all already right" : sb.toString().trim());
            sb2.append(" | usb=");
            sb2.append(v50.O(context));
            sb2.append(" wireless=");
            sb2.append(v50.n(0, context, "adb_wifi_enabled") == 1);
            sb2.append(" timeoutOff=");
            sb2.append(v50.N(context));
            sb2.append(" running=");
            sb2.append(z2);
            wt.a(context, sb2.toString());
        } else {
            wt.a(context, "doctor: connection switches cannot be written from here (no permission yet)");
        }
        if (!RideAutoAcceptService.M2() && v50.f(context)) {
            x(context, "Turning Accessibility on");
            try {
                String strFlattenToString = new ComponentName(context, (Class<?>) RideAutoAcceptService.class).flattenToString();
                String string2 = Settings.Secure.getString(context.getContentResolver(), "enabled_accessibility_services");
                if (string2 == null || string2.isEmpty() || "null".equals(string2)) {
                    Settings.Secure.putString(context.getContentResolver(), "enabled_accessibility_services", strFlattenToString);
                } else if (!string2.contains(strFlattenToString)) {
                    Settings.Secure.putString(context.getContentResolver(), "enabled_accessibility_services", string2 + ":" + strFlattenToString);
                }
                Settings.Secure.putInt(context.getContentResolver(), "accessibility_enabled", 1);
            } catch (Throwable th) {
                wt.b(context, "could not turn Accessibility on from inside", th);
            }
            for (int i3 = 0; i3 < 16 && q() && !RideAutoAcceptService.M2(); i3++) {
                yn0.P(500L);
            }
        }
        if (!y10.j() && Build.VERSION.SDK_INT >= 30) {
            x(context, "Connecting Power Link");
            v50.F(context, true);
            int i4 = (v50.f(context) && v50.x(5555)) ? 24 : 0;
            for (int i5 = 0; i5 < i4 && q() && !y10.j(); i5++) {
                yn0.P(500L);
            }
        }
        if (q()) {
            if (v50.e() != 4 && !v50.G()) {
                yn0.g = true;
            }
            if (yn0.T()) {
                x(context, "Giving every permission");
                y10.i(packageName);
                y10.s(packageName, true);
                yn0.P(1200L);
            } else {
                x(context, "Power Link is not connected, doing it on the screen");
                if (!RideAutoAcceptService.M2()) {
                    return;
                }
            }
            if (q()) {
                if ((v50.e() != 4) && E(context)) {
                    if (!v50.G()) {
                        if (v50.h(context)) {
                            if (v50.e() == 1 && yn0.T()) {
                                wt.a(context, "doctor: permission monitoring written from the shell, no page opened: " + ((String) yn0.X("sh", "-c", "setprop persist.sys.permission.enable false 2>&1; echo now=$(getprop persist.sys.permission.enable)").h).trim());
                                v50.v = 0L;
                            }
                            boolean zG = v50.G();
                            wt.a(context, "doctor: phone security switch with Power Link connected: ".concat(zG ? "commands work" : "still blocked, page not opened"));
                            w(context, "doc_sec", zG, zG ? "Off, so commands work" : "Power Link is connected, so Developer options stay hidden and are not opened. If commands are blocked, do this once by hand: ".concat(yn0.J(oo0.s0(), "security")));
                        } else {
                            v50.r(context, 150000L);
                            try {
                                y(context);
                                v50.D(context);
                            } catch (Throwable th2) {
                                v50.D(context);
                                throw th2;
                            }
                        }
                        if (q() && yn0.T() && v50.G()) {
                            yn0.g = false;
                            x(context, "Giving every permission again, now that commands work");
                            y10.i(packageName);
                            y10.s(packageName, true);
                            yn0.P(1200L);
                        }
                    }
                    if (!q()) {
                        return;
                    }
                    Boolean boolG = g(context);
                    Boolean bool = Boolean.TRUE;
                    if (!bool.equals(boolG) && yn0.T()) {
                        x(context, "Allowing background activity");
                        yn0.X("sh", "-c", "appops set " + packageName + " RUN_ANY_IN_BACKGROUND allow; appops set " + packageName + " RUN_IN_BACKGROUND allow; cmd deviceidle whitelist +" + packageName);
                        boolG = g(context);
                    }
                    if (bool.equals(boolG)) {
                        w(context, "doc_bgact", true, "Allowed");
                    }
                    boolean z3 = bool.equals(boolG) || (boolG == null && i(context, "doc_bgact", 86400000L));
                    boolean z4 = v50.e() == 1;
                    boolean z5 = z4 && !i(context, "doc_bgradio", 86400000L);
                    if (z3 && i(context, "doc_auto", 86400000L) && !z5) {
                        x(context, "Background is already allowed");
                    } else {
                        e(context);
                        if (z4 && m) {
                            w(context, "doc_bgradio", true, "Allow background activity chosen");
                        }
                    }
                    Boolean boolG2 = g(context);
                    if (q() && boolG2 != null) {
                        w(context, "doc_bgact", boolG2.booleanValue(), boolG2.booleanValue() ? "Allowed" : "Could not turn it on. Open FastClicker's battery page and turn on Allow background usage");
                    }
                    if (q() && v50.e() == 1 && !i(context, "doc_lock2", 604800000L)) {
                        x(context, "Locking FastClicker in recent apps");
                        String packageName2 = context.getPackageName();
                        try {
                            string = context.getPackageManager().getApplicationLabel(context.getApplicationInfo()).toString();
                            while (true) {
                                str = "card not found";
                                if (i2 >= 3) {
                                    break;
                                }
                                try {
                                    if (!q()) {
                                        break;
                                    }
                                    nd ndVarR = yn0.R();
                                    w50 w50VarV = v(ndVarR, string);
                                    if (w50VarV != null) {
                                        if (!o(w50VarV)) {
                                            w50 w50VarC = C(w50VarV);
                                            if (w50VarC != null) {
                                                yn0.j0(w50VarC);
                                                yn0.P(1000L);
                                                nd ndVarR2 = yn0.R();
                                                for (int i6 = 0; i6 < 3 && ndVarR2.f(w50VarC, strArr) == null && ndVarR2.f(w50VarC, strArr2) == null; i6++) {
                                                    yn0.P(600L);
                                                    ndVarR2 = yn0.R();
                                                }
                                                if (ndVarR2.f(w50VarC, strArr2) == null) {
                                                    w50 w50VarF = ndVarR2.f(w50VarC, strArr);
                                                    if (w50VarF != null) {
                                                        w50Var = w50VarF;
                                                        break;
                                                    }
                                                    Iterator it = ((List) ndVarR2.h).iterator();
                                                    while (true) {
                                                        if (!it.hasNext()) {
                                                            w50Var = w50VarF;
                                                            break;
                                                        }
                                                        w50 w50Var2 = (w50) it.next();
                                                        String lowerCase = w50Var2.e().trim().toLowerCase(Locale.ROOT);
                                                        if (lowerCase.startsWith("lock") && !lowerCase.startsWith("locked") && !lowerCase.contains("screen") && w50Var2.g >= w50VarC.i - 10 && w50Var2.a() <= w50VarC.h + 40) {
                                                            if (w50Var2.a() >= w50VarC.f - (Math.max(1, w50VarC.c()) * 5)) {
                                                                w50Var = w50Var2;
                                                                break;
                                                            }
                                                        }
                                                        w50VarF = w50VarF;
                                                        w50VarC = w50VarC;
                                                    }
                                                    if (w50Var != null) {
                                                        wt.a(context, "doctor: pressing Lock (enabled=" + w50Var.m + " clickable=" + w50Var.l + " bounds=[" + w50Var.f + "," + w50Var.g + "][" + w50Var.h + "," + w50Var.i + "])");
                                                    }
                                                    if (w50Var == null) {
                                                        r(context, "card menu (no Lock)", ndVarR2);
                                                        str = "no Lock in the menu";
                                                        break;
                                                    }
                                                    yn0.j0(w50Var);
                                                    yn0.P(1000L);
                                                    w50 w50VarV2 = v(yn0.R(), string);
                                                    if (w50VarV2 == null || !o(w50VarV2)) {
                                                        w50 w50VarC2 = w50VarV2 == null ? null : C(w50VarV2);
                                                        String str2 = "not confirmed";
                                                        if (w50VarC2 != null) {
                                                            yn0.j0(w50VarC2);
                                                            yn0.P(1000L);
                                                            nd ndVarR3 = yn0.R();
                                                            str2 = ndVarR3.f(w50VarC2, strArr2) != null ? "ok" : "not confirmed";
                                                            try {
                                                                if (!"ok".equals(str2)) {
                                                                    r(context, "card menu after Lock", ndVarR3);
                                                                }
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                str = str2;
                                                                wt.b(context, "lock in recents failed", th);
                                                            }
                                                        }
                                                        str = str2;
                                                        break;
                                                    }
                                                }
                                                str = "ok";
                                                break;
                                            }
                                            r(context, "recent card (no menu button)", ndVarR);
                                            str = "no menu button on the card";
                                            break;
                                        }
                                        str = "ok";
                                        break;
                                    }
                                    yn0.P(700L);
                                    i2++;
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            }
                        } catch (Throwable unused2) {
                            string = "FastClicker";
                        }
                        strArr = new String[]{"Lock", "Lock app", "Lock this app", "Lock the app", "Lock apps", "Lock in recents", "Lock task", "Add lock", "Keep open", "Keep this app open"};
                        strArr2 = new String[]{"Unlock", "Unlock app", "Unlock this app", "Locked", "Allow closing", "Don't keep open"};
                        yn0.M("-n", th0.h(packageName2, "/com.fastclicker.link.DoctorActivity"));
                        yn0.P(900L);
                        yn0.C(187, 3);
                        yn0.P(1700L);
                        i2 = 0;
                        String str3 = str;
                        yn0.C(3, 2);
                        yn0.P(700L);
                        yn0.M("-n", context.getPackageName() + "/com.fastclicker.link.DoctorActivity");
                        if ("ok".equals(str3)) {
                            strI = "Locked";
                            z = true;
                        } else {
                            strI = th0.i("Doctor could not lock it (", str3, "). Open recent apps, tap ⋮, choose Lock");
                            z = false;
                        }
                        w(context, "doc_lock2", z, strI);
                    }
                }
                if (q() && E(context)) {
                    if (!v50.t(context)) {
                        x(context, "Allowing notifications");
                        m(context, new String[]{"-a", "android.settings.APP_NOTIFICATION_SETTINGS", "--es", "android.provider.extra.APP_PACKAGE", packageName}, va0.O(new String[]{"allow notifications", "show notifications", "all fastclicker notifications", "all notifications"}, va0.l), new i50(context, 3));
                    }
                    if (q() && !t(context)) {
                        x(context, "Allowing display over other apps");
                        m(context, new String[]{"-a", "android.settings.action.MANAGE_OVERLAY_PERMISSION", "-d", "package:" + packageName}, va0.O(new String[]{"allow display over other apps", "allow permission", "display over other apps", "permit drawing over other apps"}, va0.m), new i50(context, 4));
                    }
                    if (q() && !c(context)) {
                        x(context, "Allowing alarms and reminders");
                        m(context, new String[]{"-a", "android.settings.REQUEST_SCHEDULE_EXACT_ALARM", "-d", "package:" + packageName}, va0.O(new String[]{"allow setting alarms and reminders", "allow alarms & reminders", "alarms & reminders"}, va0.n), new i50(context, 5));
                    }
                    if (q() && !p(context)) {
                        x(context, "Allowing installs of FastClicker updates");
                        m(context, new String[]{"-a", "android.settings.MANAGE_UNKNOWN_APP_SOURCES", "-d", "package:" + packageName}, va0.O(new String[]{"allow from this source", "allow from this app", "allow app installs"}, va0.o), new i50(context, 6));
                    }
                    if (q() && !f(context)) {
                        x(context, "Setting battery to unrestricted");
                        if (yn0.M("-a", "android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", "-d", th0.q("package:", context.getPackageName()))) {
                            yn0.P(1300L);
                            w50 w50VarD = yn0.R().d(i);
                            if (w50VarD != null) {
                                yn0.j0(w50VarD);
                                yn0.P(900L);
                            }
                        }
                        if (q() && !f(context)) {
                            e(context);
                        }
                    }
                }
                if (q() && !y10.j() && Build.VERSION.SDK_INT >= 30 && RideAutoAcceptService.M2() && !h50.d) {
                    if (!v50.R(context)) {
                        x(context, "Connect to Wi-Fi to set up Power Link");
                    } else if (E(context)) {
                        x(context, "Setting up Power Link");
                        RideAutoAcceptService.b7();
                        long jCurrentTimeMillis = System.currentTimeMillis() + 420000;
                        while (q() && h50.d && System.currentTimeMillis() < jCurrentTimeMillis) {
                            yn0.P(700L);
                        }
                        if (q() && y10.j()) {
                            x(context, "Power Link is connected, giving every permission");
                            y10.i(packageName);
                            y10.s(packageName, true);
                            yn0.P(1200L);
                        }
                    }
                }
                for (l50 l50Var : h(context)) {
                    if (!l50Var.d) {
                        wt.a(context, "doctor: still not fixed: " + l50Var.a + " (" + l50Var.c + ")");
                    }
                }
                v50.D(context);
                if (q()) {
                    yn0.M("-n", context.getPackageName() + "/com.fastclicker.link.DoctorActivity");
                }
            }
        }
    }

    public static void b(Context context, k50 k50Var) {
        ArrayList arrayList = new ArrayList();
        int i2 = 1;
        int i3 = 0;
        Runnable[] runnableArr = {new pa(new int[]{0}, arrayList, context, k50Var)};
        if (!q()) {
            j(context, k50Var);
            return;
        }
        if (!RideAutoAcceptService.M2()) {
            v50.I(context, true);
            if (Build.VERSION.SDK_INT >= 33) {
                try {
                    Toast.makeText(context, yn0.J(oo0.s0(), "accessibility"), 1).show();
                } catch (Throwable unused) {
                }
            }
            try {
                context.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS").addFlags(268435456));
            } catch (Throwable unused2) {
            }
            j(context, k50Var);
            return;
        }
        if (!v50.t(context)) {
            arrayList.add(new j50(new Intent("android.settings.APP_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName()), false, new i50(context, i3), runnableArr));
        }
        if (!f(context)) {
            arrayList.add(new j50(new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", Uri.parse("package:" + context.getPackageName())), true, new i50(context, i2), runnableArr));
        }
        if (!t(context)) {
            arrayList.add(new j50(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + context.getPackageName())), false, new i50(context, 2), runnableArr));
        }
        runnableArr[0].run();
    }

    public static boolean c(Context context) {
        if (Build.VERSION.SDK_INT < 31) {
            return true;
        }
        try {
            return ((AlarmManager) context.getSystemService("alarm")).canScheduleExactAlarms();
        } catch (Throwable unused) {
            return true;
        }
    }

    public static boolean d(nd ndVar, String str) {
        w50 w50VarD;
        Iterator it = ((List) ndVar.h).iterator();
        while (true) {
            if (!it.hasNext()) {
                w50VarD = null;
                break;
            }
            w50VarD = (w50) it.next();
            if ("android:id/button1".equals(w50VarD.c) && w50VarD.m) {
                break;
            }
        }
        if (w50VarD == null) {
            w50VarD = ndVar.d(i);
        }
        if (w50VarD == null || w50VarD.e().equalsIgnoreCase(str)) {
            return false;
        }
        for (w50 w50Var : (List) ndVar.h) {
            if (w50Var.d.endsWith("CheckBox") || (w50Var.j && !w50Var.d.endsWith("Switch") && !w50Var.d.endsWith("RadioButton"))) {
                if (w50Var.m && !w50Var.k) {
                    int i2 = w50Var.i;
                    int i3 = w50VarD.g;
                    if (i2 <= i3 + 40 && i2 >= i3 - 1100) {
                        yn0.j0(w50Var);
                        yn0.P(450L);
                        for (w50 w50Var2 : yn0.R().j()) {
                            if (Math.abs(w50Var2.a() - w50Var.a()) < 14 && Math.abs(w50Var2.b() - w50Var.b()) < 14) {
                                if (!w50Var2.k) {
                                    yn0.k0(w50Var);
                                    yn0.P(450L);
                                    break;
                                }
                                break;
                            }
                        }
                    }
                }
            }
        }
        yn0.j0(w50VarD);
        yn0.P(900L);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x030b  */
    /* JADX WARN: Code duplicated, block: B:105:0x030e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0332  */
    /* JADX WARN: Code duplicated, block: B:93:0x02ed  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:109:0x0342
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public static void e(android.content.Context r51) {
        /*
            Method dump skipped, instruction units count: 1932
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x.n50.e(android.content.Context):void");
    }

    public static boolean f(Context context) {
        try {
            return ((PowerManager) context.getSystemService("power")).isIgnoringBatteryOptimizations(context.getPackageName());
        } catch (Throwable unused) {
            return true;
        }
    }

    public static Boolean g(Context context) {
        if (!yn0.T()) {
            return null;
        }
        w2 w2VarX = yn0.X("sh", "-c", "appops get " + context.getPackageName() + " RUN_ANY_IN_BACKGROUND 2>&1");
        if (w2VarX.g != 0) {
            return null;
        }
        String lowerCase = ((String) w2VarX.h).toLowerCase(Locale.ROOT);
        if (lowerCase.contains(": allow")) {
            return Boolean.TRUE;
        }
        if (lowerCase.contains(": ignore") || lowerCase.contains(": deny")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static ArrayList h(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new l50("Accessibility", "On", "Off. FastClicker cannot work without it", RideAutoAcceptService.M2()));
        arrayList.add(new l50("Notifications", "Allowed", "Blocked", v50.t(context)));
        arrayList.add(new l50("Battery", "Unrestricted", "Restricted. The phone may stop FastClicker", f(context)));
        arrayList.add(new l50("Display over other apps", "Allowed", "Not allowed", t(context)));
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            arrayList.add(new l50("Alarms & reminders", "Allowed", "Not allowed. Keep-alive timers may be late", c(context)));
        }
        arrayList.add(new l50("Install updates", "Allowed", "Not allowed. Updates cannot be installed", p(context)));
        if (i2 >= 30) {
            arrayList.add(new l50("Power Link / Shizuku", "Authorized", "Not connected or permission missing", y10.j()));
            arrayList.add(new l50("USB debugging", "On", "Off. Doctor turns it on", y10.j() || v50.O(context)));
            arrayList.add(new l50("Wireless debugging", "On", "Off. Power Link needs it to connect", v50.T(context)));
            arrayList.add(new l50("Connection time limit", "Off, so it never expires", "On. The connection may expire", y10.j() || v50.N(context)));
        }
        if (v50.e() != 4) {
            arrayList.add(new l50("Allow background activity", F(context, "doc_bgact", "Allowed"), F(context, "doc_bgact", "Not checked yet. Doctor will turn it on"), context.getApplicationContext().getSharedPreferences("fc_link_engine", 0).getBoolean("doc_bgact", false)));
            arrayList.add(new l50("Auto launch", F(context, "doc_auto", "On"), F(context, "doc_auto", "Not checked yet. Doctor will look for it"), context.getApplicationContext().getSharedPreferences("fc_link_engine", 0).getBoolean("doc_auto", false)));
            arrayList.add(new l50("Phone security switch", "Off, so commands work", "On. It blocks Power Link commands", v50.G()));
        }
        if (v50.e() == 1) {
            arrayList.add(new l50("Locked in recent apps", F(context, "doc_lock2", "Locked"), F(context, "doc_lock2", "Not checked yet. Doctor will lock it"), context.getApplicationContext().getSharedPreferences("fc_link_engine", 0).getBoolean("doc_lock2", false)));
        }
        return arrayList;
    }

    public static boolean i(Context context, String str, long j2) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("fc_link_engine", 0);
        return sharedPreferences.getBoolean(str, false) && System.currentTimeMillis() - sharedPreferences.getLong(str.concat("_at"), 0L) < j2;
    }

    public static void j(Context context, k50 k50Var) {
        v50.j(context, "doctor");
        boolean z = false;
        b = false;
        e = null;
        d = "";
        r50.a.post(new xi(5));
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.cancel(7317);
            }
        } catch (Throwable unused) {
        }
        try {
            context.startActivity(new Intent(context, (Class<?>) DoctorActivity.class).addFlags(872415232));
        } catch (Throwable unused2) {
        }
        if (k50Var != null) {
            Iterator it = h(context).iterator();
            do {
                if (!it.hasNext()) {
                    z = true;
                    break;
                }
            } while (((l50) it.next()).d);
            f60 f60Var = (f60) k50Var;
            switch (f60Var.f) {
                case 1:
                    DoctorActivity doctorActivity = ((gh) f60Var.g).g;
                    int i2 = DoctorActivity.n;
                    doctorActivity.c();
                    break;
                default:
                    ((nh) ((lh) f60Var.g).g).g = z;
                    break;
            }
        }
    }

    public static synchronized void k(Context context, f60 f60Var) {
        if (b) {
            return;
        }
        b = true;
        c = false;
        e = context.getApplicationContext();
        v50.d(900000L, "doctor");
        try {
            context.getApplicationContext().getSharedPreferences("fc_crash_guard", 0).edit().remove("quick").apply();
        } catch (Throwable unused) {
        }
        d = "Starting";
        z(context.getApplicationContext());
        r50.a.post(new g1(context.getApplicationContext(), new xi(4), 9));
        Thread thread = new Thread(new g1(context.getApplicationContext(), f60Var, 8), "doctor");
        thread.setPriority(4);
        thread.start();
    }

    public static String l(nd ndVar) {
        StringBuilder sb = new StringBuilder();
        Iterator it = ((List) ndVar.h).iterator();
        while (it.hasNext()) {
            String strE = ((w50) it.next()).e();
            if (!strE.isEmpty()) {
                sb.append(strE);
                sb.append('|');
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00b4  */
    public static void m(Context context, String[] strArr, String[] strArr2, i50 i50Var) {
        nd ndVarS;
        nd ndVarR;
        w50 w50VarC;
        int iA;
        int i2;
        if (yn0.M(strArr)) {
            yn0.P(1400L);
            for (int i3 = 0; i3 < 8 && q(); i3++) {
                nd ndVarR2 = yn0.R();
                if (ndVarR2.c(strArr2) != null || !ndVarR2.j().isEmpty()) {
                    break;
                }
                yn0.P(500L);
            }
            int iU = u(context, strArr2, true, 1, i50Var);
            if (iU == 1 || iU == 2 || !q() || i50Var.getAsBoolean()) {
                return;
            }
            if (iU == 4 && (w50VarC = (ndVarR = yn0.R()).c(strArr2)) != null) {
                int iMax = Math.max(560, w50VarC.c() * 6);
                int i4 = 0;
                w50 w50Var = w50VarC;
                while (true) {
                    w50 w50Var2 = w50Var.n;
                    if (w50Var2 == null || i4 >= 5 || w50Var2.c() > iMax || ((i2 = ndVarR.f) > 0 && w50Var2.h - w50Var2.f < i2 * 0.5f)) {
                        break;
                    }
                    i4++;
                    w50Var = w50Var2;
                }
                int iC = w50Var.c();
                if (iC > 0) {
                    int i5 = w50Var.h;
                    float f2 = iC;
                    if (i5 - w50Var.f > 3.2f * f2) {
                        iA = i5 - Math.round(f2 * 0.9f);
                    } else {
                        iA = w50Var.a();
                    }
                } else {
                    iA = w50Var.a();
                }
                int[] iArr = {iA, w50Var.b()};
                wt.a(context, "doctor: no switch node for '" + w50VarC.e() + "', pressing the row's switch end at " + iArr[0] + "," + iArr[1]);
                int i6 = iArr[0];
                int i7 = iArr[1];
                if (yn0.v()) {
                    r50.f(i6, i7);
                    if (!yn0.d0() || !yn0.e0(i6, i7)) {
                        yn0.w(i6, i7);
                    }
                }
                yn0.P(1000L);
                if (!i50Var.getAsBoolean()) {
                    d(yn0.R(), "");
                }
                if (i50Var.getAsBoolean() || !q()) {
                    return;
                }
            }
            if (iU == 3) {
                RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
                if (rideAutoAcceptService == null) {
                    ndVarS = new nd();
                } else {
                    yn0.e = true;
                    try {
                        ndVarS = yn0.S(rideAutoAcceptService);
                        yn0.e = false;
                    } catch (Throwable th) {
                        yn0.e = false;
                        throw th;
                    }
                }
                w50 w50VarC2 = ndVarS.c(strArr2);
                if (w50VarC2 != null) {
                    w50 w50VarI = ndVarS.i(w50VarC2);
                    if (w50VarI == null || !w50VarI.k) {
                        wt.a(context, "doctor: '" + w50VarC2.e() + "' was only in the wider read, pressing it where it is");
                        if (w50VarI != null) {
                            w50VarC2 = w50VarI;
                        }
                        yn0.k0(w50VarC2);
                        yn0.P(1000L);
                        if (i50Var.getAsBoolean()) {
                            return;
                        }
                        d(yn0.R(), "");
                        return;
                    }
                    return;
                }
                r(context, "wider read, still no named line", ndVarS);
            }
            nd ndVarR3 = yn0.R();
            ArrayList arrayListJ = ndVarR3.j();
            if (arrayListJ.size() != 1 || ((w50) arrayListJ.get(0)).k || !((w50) arrayListJ.get(0)).m) {
                r(context, "no named line and not a lone switch (" + arrayListJ.size() + " switches)", ndVarR3);
                return;
            }
            w50 w50Var3 = (w50) arrayListJ.get(0);
            yn0.j0(w50Var3);
            yn0.P(1000L);
            nd ndVarR4 = yn0.R();
            D(context, ndVarR3, ndVarR4, w50Var3);
            if (i50Var.getAsBoolean()) {
                return;
            }
            d(ndVarR4, "");
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0059  */
    /* JADX WARN: Code duplicated, block: B:20:0x005d  */
    public static int n(Context context, nd ndVar) {
        int i2;
        w50 w50VarI;
        String[] strArr = h;
        w50 w50VarD = ndVar.d(strArr);
        if (w50VarD != null) {
            l = true;
            w50 w50VarI2 = ndVar.i(w50VarD);
            boolean z = w50VarI2 != null && w50VarI2.k;
            if (!z) {
                x(context, "Choosing " + w50VarD.e());
                yn0.j0(w50VarD);
                yn0.P(900L);
                d(yn0.R(), "");
                nd ndVarR = yn0.R();
                w50 w50VarD2 = ndVarR.d(strArr);
                if (w50VarD2 == null || (w50VarI = ndVarR.i(w50VarD2)) == null || !w50VarI.k) {
                    i2 = 2;
                } else {
                    m = true;
                    i2 = 1;
                }
            } else if (z) {
                m = true;
                i2 = 1;
            } else {
                i2 = 2;
            }
        } else {
            i2 = 0;
        }
        int i3 = 0;
        while (true) {
            String[][] strArr2 = f;
            if (i3 >= strArr2.length || !q()) {
                break;
            }
            if (ndVar.c(strArr2[i3]) != null) {
                int iU = u(context, strArr2[i3], true, 0, null);
                boolean z2 = iU == 1 || iU == 2;
                boolean z3 = iU != 3;
                if (i3 == 0) {
                    j = z3 | j;
                    k |= z2;
                } else {
                    l = z3 | l;
                    m |= z2;
                }
                if (z2) {
                    i2 |= 1;
                } else if (iU == 5 || iU == 4) {
                    i2 |= 2;
                }
            }
            i3++;
        }
        String[] strArr3 = g;
        if (ndVar.c(strArr3) != null && u(context, strArr3, false, 0, null) == 1) {
            wt.a(context, "doctor: switched off 'pause app activity if unused'");
        }
        return i2;
    }

    public static boolean o(w50 w50Var) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(w50Var);
        while (!arrayDeque.isEmpty()) {
            w50 w50Var2 = (w50) arrayDeque.poll();
            arrayDeque.addAll(w50Var2.p);
            if (w50Var2 != w50Var && w50Var2.c.toLowerCase(Locale.ROOT).contains("lock_icon") && w50Var2.h > w50Var2.f && w50Var2.c() > 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean p(Context context) {
        if (Build.VERSION.SDK_INT < 26) {
            return true;
        }
        try {
            return context.getPackageManager().canRequestPackageInstalls();
        } catch (Throwable unused) {
            return true;
        }
    }

    public static boolean q() {
        return !c && v50.P("doctor");
    }

    public static void r(Context context, String str, nd ndVar) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (w50 w50Var : (List) ndVar.h) {
            if (!w50Var.e().isEmpty()) {
                sb.append(w50Var.e().replace('\n', ' '));
                sb.append(w50Var.d() ? w50Var.k ? " [on]" : " [off]" : "");
                sb.append(" | ");
                i2++;
                if (i2 >= 28) {
                    break;
                }
            }
        }
        wt.a(context, "doctor screen (" + str + ") " + ((String) ndVar.i) + ": " + ((Object) sb));
    }

    public static ArrayList s(Context context) {
        ArrayList arrayList = new ArrayList();
        if (!RideAutoAcceptService.M2()) {
            arrayList.add("Accessibility");
        }
        if (!v50.t(context)) {
            arrayList.add("Notifications");
        }
        if (!f(context)) {
            arrayList.add("Battery unrestricted");
        }
        if (!t(context)) {
            arrayList.add("Display over other apps");
        }
        if (Build.VERSION.SDK_INT >= 31 && !c(context)) {
            arrayList.add("Alarms & reminders");
        }
        if (!p(context)) {
            arrayList.add("Install updates");
        }
        return arrayList;
    }

    public static boolean t(Context context) {
        try {
            return Settings.canDrawOverlays(context);
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:98:0x0165  */
    public static int u(Context context, String[] strArr, boolean z, int i2, i50 i50Var) {
        int i3 = 0;
        int i4 = 0;
        boolean z2 = false;
        String str = "";
        while (i4 <= i2 && q()) {
            nd ndVarR = yn0.R();
            if (ndVarR.b()) {
                return 5;
            }
            if (ndVarR.c(strArr) != null) {
                boolean zD0 = yn0.d0();
                int i5 = 0;
                while (true) {
                    if (i3 < 3 && q()) {
                        if (i3 <= 0 || i50Var == null || !i50Var.getAsBoolean()) {
                            nd ndVarR2 = yn0.R();
                            if (!ndVarR2.b()) {
                                w50 w50VarC = ndVarR2.c(strArr);
                                if (w50VarC == null) {
                                    return 3;
                                }
                                w50 w50VarI = ndVarR2.i(w50VarC);
                                if (w50VarI == null && w50VarC.d()) {
                                    w50VarI = w50VarC;
                                }
                                if (w50VarI == null) {
                                    return 4;
                                }
                                if (w50VarI.k == z) {
                                    if (i3 == 0) {
                                        return 2;
                                    }
                                } else if (w50VarI.m) {
                                    yn0.P(250L);
                                    nd ndVarR3 = yn0.R();
                                    w50 w50VarC2 = ndVarR3.c(strArr);
                                    w50 w50VarI2 = w50VarC2 == null ? null : ndVarR3.i(w50VarC2);
                                    if (w50VarI2 != null || w50VarC2 == null || !w50VarC2.d()) {
                                        w50VarC2 = w50VarI2;
                                    }
                                    if (w50VarC2 == null || !((String) ndVarR3.i).equals((String) ndVarR2.i) || Math.abs(w50VarC2.b() - w50VarI.b()) > 6 || Math.abs(w50VarC2.a() - w50VarI.a()) > 6) {
                                        wt.a(context, "doctor: the page moved before the press, nothing pressed, looking again");
                                        i5++;
                                        if (i5 <= 3) {
                                            yn0.P(500L);
                                            i3--;
                                            i3++;
                                        }
                                    } else {
                                        if (i3 == 0) {
                                            yn0.j0(w50VarI);
                                        } else if (i3 != 1) {
                                            yn0.k0(w50VarI);
                                        } else if (yn0.v()) {
                                            r50.f(w50VarI.f(), w50VarI.b());
                                            if (yn0.d0()) {
                                                if (!yn0.n(w50VarI)) {
                                                    yn0.w(w50VarI.f(), w50VarI.b());
                                                }
                                            } else if (!yn0.n(w50VarI) && yn0.T()) {
                                                yn0.e0(w50VarI.f(), w50VarI.b());
                                            }
                                        }
                                        yn0.P(1000L);
                                        nd ndVarR4 = yn0.R();
                                        if (!D(context, ndVarR2, ndVarR4, w50VarI)) {
                                            w50 w50VarC3 = ndVarR4.c(strArr);
                                            w50 w50VarI3 = w50VarC3 == null ? null : ndVarR4.i(w50VarC3);
                                            if (w50VarI3 == null || w50VarI3.k != z) {
                                                if (d(ndVarR4, w50VarC.e())) {
                                                    nd ndVarR5 = yn0.R();
                                                    w50 w50VarC4 = ndVarR5.c(strArr);
                                                    w50 w50VarI4 = w50VarC4 != null ? ndVarR5.i(w50VarC4) : null;
                                                    if (w50VarI4 == null || w50VarI4.k != z) {
                                                        if (i50Var == null) {
                                                            continue;
                                                        }
                                                        i3++;
                                                    }
                                                } else if (i50Var == null || !i50Var.getAsBoolean()) {
                                                    i3++;
                                                }
                                            }
                                            G(i3, zD0);
                                        }
                                    }
                                }
                                return 1;
                            }
                        }
                        G(i3, zD0);
                        return 1;
                    }
                    return 5;
                }
            }
            String strA = A(ndVarR);
            if (!strA.equals(str)) {
                if (z2 && !str.isEmpty()) {
                    yn0.g = true;
                }
                if (i4 < i2) {
                    yn0.i0(ndVarR, false);
                    yn0.P(650L);
                }
                str = strA;
            } else {
                if (z2) {
                    break;
                }
                yn0.i0(ndVarR, true);
                yn0.P(650L);
                z2 = true;
            }
            i4++;
            str = str;
        }
        return 3;
    }

    public static w50 v(nd ndVar, String str) {
        w50 w50Var = null;
        for (w50 w50Var2 : (List) ndVar.h) {
            if (w50Var2.l && w50Var2.c() >= 400 && w50Var2.b.trim().equalsIgnoreCase(str) && (w50Var == null || Math.abs(w50Var2.a() - (ndVar.f / 2)) < Math.abs(w50Var.a() - (ndVar.f / 2)))) {
                w50Var = w50Var2;
            }
        }
        if (w50Var != null) {
            return w50Var;
        }
        for (w50 w50Var3 : (List) ndVar.h) {
            if (w50Var3.d.endsWith("TextView") && w50Var3.a.trim().equalsIgnoreCase(str)) {
                int i2 = 0;
                while (w50Var3 != null && i2 < 4) {
                    if (w50Var3.c() >= 400) {
                        return w50Var3;
                    }
                    i2++;
                    w50Var3 = w50Var3.n;
                }
            }
        }
        return null;
    }

    public static void w(Context context, String str, boolean z, String str2) {
        String strI = "";
        context.getApplicationContext().getSharedPreferences("fc_link_engine", 0).edit().putBoolean(str, z).putString(str.concat("_why"), str2 == null ? "" : str2).putLong(str.concat("_at"), System.currentTimeMillis()).apply();
        StringBuilder sb = new StringBuilder("doctor ");
        sb.append(str);
        sb.append(" -> ");
        sb.append(z ? "ok" : "not done");
        if (str2 != null && !str2.isEmpty()) {
            strI = th0.i(" (", str2, ")");
        }
        sb.append(strI);
        wt.a(context, sb.toString());
    }

    public static void x(Context context, String str) {
        d = str;
        r50.a.post(new fh(4, str));
        wt.a(context, "doctor: " + str);
    }

    public static void y(Context context) {
        String strJ;
        String str;
        String strConcat;
        x(context, "Turning off the phone's command blocker");
        if (!yn0.M("-a", "android.settings.APPLICATION_DEVELOPMENT_SETTINGS")) {
            w(context, "doc_sec", false, "Developer settings could not be opened");
            return;
        }
        yn0.P(1500L);
        i50 i50Var = new i50(context, 7);
        String[][] strArr = {new String[]{"Disable permission monitoring"}, new String[]{"Disable MIUI permission monitoring"}, new String[]{"Disable system permission monitoring"}, new String[]{"Disable system optimization"}, new String[]{"permission monitoring"}, new String[]{"权限监控"}, new String[]{"USB debugging (Security settings)"}, new String[]{"USB debugging (ADB secure"}, new String[]{"USB debugging (Secure"}, new String[]{"USB debugging (Security"}, new String[]{"USB debugging (ADB security"}, new String[]{"ADB security settings"}, new String[]{"ADB security"}, new String[]{"ADB secure settings"}};
        int iU = 3;
        for (int i2 = 0; i2 < 14 && q() && iU == 3; i2++) {
            iU = u(context, strArr[i2], true, 16, i50Var);
        }
        wt.a(context, "doctor security switch: ".concat(th0.x(iU)));
        if (iU != 3 && v50.e() == 1) {
            wt.a(context, "doctor: on OnePlus / realme / Oppo this switch may need a restart of the phone before commands work");
        }
        if (q() && v50.e() == 2) {
            wt.a(context, "doctor install via USB: ".concat(th0.x(u(context, new String[]{"Install via USB"}, true, 16, null))));
        }
        if (iU == 3) {
            r(context, "developer options (no such line)", yn0.R());
        }
        boolean zG = v50.G();
        if (zG) {
            strConcat = "Off, so commands work";
        } else {
            if (iU == 3) {
                strJ = yn0.J(oo0.s0(), "security");
                str = "Not found in this phone's Developer options. ";
            } else {
                strJ = yn0.J(oo0.s0(), "security");
                str = "Could not turn it off. Do it by hand: ";
            }
            strConcat = str.concat(strJ);
        }
        w(context, "doc_sec", zG, strConcat);
    }

    public static void z(Context context) {
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                x.e();
                notificationManager.createNotificationChannel(x.D());
            }
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 7318, new Intent(context, (Class<?>) PowerLinkWatchReceiver.class).setAction("com.fastclicker.link.STOP_DOCTOR"), 201326592);
            k00 k00Var = new k00(context, "fc_doctor");
            k00Var.q.icon = R.drawable.ic_dialog_info;
            k00Var.m = -10856961;
            k00Var.e = k00.c("Doctor is fixing FastClicker");
            k00Var.f = k00.c("Tap Stop to end it at any time");
            k00Var.d(2, true);
            k00Var.r = true;
            k00Var.a(0, "Stop", broadcast);
            notificationManager.notify(7317, k00Var.b());
        } catch (Throwable unused) {
        }
    }
}
