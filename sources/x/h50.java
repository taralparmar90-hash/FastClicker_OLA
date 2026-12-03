package x;

import android.R;
import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import android.widget.Toast;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.PowerLinkActivity;
import com.fastclicker.link.PowerLinkKeeperService;
import com.fastclicker.link.PowerLinkWatchReceiver;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class h50 {
    public static int C;
    public static ArrayList F;
    public static long G;
    public static long J;
    public static String K;
    public static int M;
    public static Handler b;
    public static volatile boolean d;
    public static long e;
    public static long f;
    public static long g;
    public static long h;
    public static long i;
    public static long j;
    public static long k;
    public static int l;
    public static boolean n;
    public static boolean o;
    public static long p;
    public static long q;
    public static int r;
    public static long s;
    public static int t;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static int f22x;
    public static boolean y;
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static final xi c = new xi(1);
    public static boolean m = true;
    public static final HashSet u = new HashSet();
    public static String v = "";
    public static final yf0 w = new yf0();
    public static final HashSet z = new HashSet();
    public static final HashMap A = new HashMap();
    public static final HashMap B = new HashMap();
    public static final String[] D = {"version", "software", "about", "information", "info"};
    public static final String[] E = {"legal", "regulatory", "safety", "warranty", "manual", "certif", "privacy", "licen", "terms", "policy", "feedback", "update", "storage", "battery", "status", "imei", "wi-fi", "bluetooth", "sim "};
    public static final HashSet H = new HashSet();
    public static String I = "";
    public static final HashMap L = new HashMap();

    public static boolean A(AccessibilityService accessibilityService, long j2) {
        if (v50.R(accessibilityService)) {
            return false;
        }
        r(accessibilityService, "Connect to Wi-Fi to continue. Smart Setup carries on by itself");
        if (j2 - G <= 25000) {
            return true;
        }
        G = j2;
        o(accessibilityService, new Intent("android.settings.WIFI_SETTINGS"), j2);
        return true;
    }

    public static synchronized Handler B() {
        try {
            if (b == null) {
                HandlerThread handlerThread = new HandlerThread("fc-autosetup", 5);
                handlerThread.start();
                b = new Handler(handlerThread.getLooper());
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }

    /* JADX WARN: Code duplicated, block: B:169:0x031b  */
    public static void a(AccessibilityService accessibilityService) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!v50.P("smart-setup")) {
            str7 = "Setup session ended";
        } else {
            if (jElapsedRealtime - e <= 360000) {
                if (hf.c) {
                    e(accessibilityService, true, "Power Link is connected");
                    return;
                }
                if (v50.f(accessibilityService)) {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    if (jElapsedRealtime2 - v50.p >= 4000) {
                        v50.p = jElapsedRealtime2;
                        v50.z(accessibilityService, v50.R(accessibilityService) && v50.n(0, accessibilityService, "adb_wifi_enabled") != 1);
                        if (v50.C.a(SystemClock.elapsedRealtime()) && v50.n(0, accessibilityService, "development_settings_enabled") != 1) {
                            v50.A(1, accessibilityService, "development_settings_enabled");
                            accessibilityService.getApplicationContext().getSharedPreferences("fc_link_engine", 0).edit().putBoolean("hideDone", false).apply();
                            wt.a(accessibilityService, "developer options shown for this setup; they hide again when it ends");
                        }
                        v50.A(0, accessibilityService, "adb_wifi_auth_timeout_millis");
                    }
                }
                if ("switches".equals(v) && !v50.h(accessibilityService)) {
                    v50.r(accessibilityService, 45000L);
                }
                if (!n && v50.e() != 4 && v50.G()) {
                    n = true;
                }
                boolean zH = v50.h(accessibilityService);
                if (zH) {
                    n = true;
                }
                boolean z2 = v50.n(0, accessibilityService, "development_settings_enabled") == 1 || zH;
                boolean z3 = z2 && z(accessibilityService) && v50.T(accessibilityService) && w(accessibilityService) && (v50.e() != 1 || m()) && n;
                if (!z2) {
                    str = "unlock";
                } else if (z3) {
                    str = !v50.s(accessibilityService) ? "pair" : "connect";
                } else {
                    str = "switches";
                }
                if (!str.equals(v)) {
                    v = str;
                    p = jElapsedRealtime;
                    r = 0;
                    w.b();
                    f22x = 0;
                    wt.a(accessibilityService, "smart setup phase: ".concat(str));
                }
                try {
                    NotificationManager notificationManager = (NotificationManager) accessibilityService.getSystemService("notification");
                    if (notificationManager != null) {
                        if (Build.VERSION.SDK_INT >= 26) {
                            x.e();
                            notificationManager.createNotificationChannel(x.C());
                        }
                        if ("unlock".equals(str)) {
                            str6 = "Unlocking the hidden settings";
                        } else if ("switches".equals(str)) {
                            str6 = "Turning on the required switches";
                        } else {
                            str6 = "pair".equals(str) ? "Pairing with your phone" : "Connecting";
                        }
                        if (str6.equals(K)) {
                            str3 = "Unlocking the hidden settings";
                            str2 = "fc_link_engine";
                        } else {
                            K = str6;
                            str3 = "Unlocking the hidden settings";
                            try {
                                str2 = "fc_link_engine";
                                try {
                                    PendingIntent broadcast = PendingIntent.getBroadcast(accessibilityService, 7316, new Intent(accessibilityService, (Class<?>) PowerLinkWatchReceiver.class).setAction("com.fastclicker.link.STOP_AUTO"), 201326592);
                                    k00 k00Var = new k00(accessibilityService, "fc_link_auto");
                                    k00Var.q.icon = R.drawable.ic_dialog_info;
                                    k00Var.m = -10856961;
                                    k00Var.e = k00.c("Smart Setup is working");
                                    k00Var.f = k00.c(str6.concat(". Please don't touch the phone."));
                                    k00Var.d(2, true);
                                    k00Var.r = true;
                                    k00Var.a(0, "Stop", broadcast);
                                    notificationManager.notify(7305, k00Var.b());
                                } catch (Throwable unused) {
                                }
                            } catch (Throwable unused2) {
                                str2 = "fc_link_engine";
                            }
                        }
                    } else {
                        str3 = "Unlocking the hidden settings";
                        str2 = "fc_link_engine";
                    }
                } catch (Throwable unused3) {
                }
                String[] strArr = {"Unlock hidden settings", "Turn on USB debugging", "Turn on Wireless debugging", "Remove the connection time limit", "Phone security switches", "Pair FastClicker with your phone", "Connect Power Link", "Give FastClicker every permission"};
                boolean[] zArr = new boolean[8];
                zArr[0] = z2;
                zArr[1] = z(accessibilityService);
                zArr[2] = v50.T(accessibilityService);
                zArr[3] = w(accessibilityService);
                zArr[4] = n && (v50.e() != 1 || m());
                zArr[5] = v50.s(accessibilityService);
                zArr[6] = hf.c;
                zArr[7] = false;
                int i2 = 0;
                while (i2 < 7 && zArr[i2]) {
                    i2++;
                }
                if ("unlock".equals(str)) {
                    str5 = str3;
                } else {
                    if ("switches".equals(str)) {
                        str4 = "Turning on " + strArr[Math.min(i2, 4)].replace("Turn on ", "").replace("Remove the ", "the ");
                    } else {
                        str4 = "pair".equals(str) ? "Pairing FastClicker with your phone" : "Connecting Power Link";
                    }
                    str5 = str4;
                }
                Handler handler = a;
                handler.post(new w5((Object) strArr, (Serializable) zArr, i2, (Object) str5, 1));
                if ("connect".equals(str)) {
                    if (jElapsedRealtime - p > 50000 && v50.H == 5 && !v50.x(5555)) {
                        accessibilityService.getApplicationContext().getSharedPreferences(str2, 0).edit().putBoolean("paired", false).apply();
                        wt.a(accessibilityService, "the phone does not accept FastClicker any more: pairing is needed again");
                        return;
                    } else {
                        if (jElapsedRealtime - k > 15000) {
                            k = jElapsedRealtime;
                            PowerLinkKeeperService.a(accessibilityService);
                            return;
                        }
                        return;
                    }
                }
                byte b2 = 0;
                AccessibilityNodeInfo rootInActiveWindow = accessibilityService.getRootInActiveWindow();
                boolean z4 = rootInActiveWindow != null && l(accessibilityService, rootInActiveWindow);
                if (z4 != o) {
                    o = z4;
                    handler.post(new f50(z4));
                }
                if (z4) {
                    r(accessibilityService, "Enter your PIN to continue");
                    if (rootInActiveWindow != null) {
                        rootInActiveWindow.recycle();
                        return;
                    }
                    return;
                }
                try {
                    int iHashCode = str.hashCode();
                    if (iHashCode != -840442044) {
                        if (iHashCode == -85276958 && str.equals("switches")) {
                            b2 = 1;
                        } else {
                            b2 = -1;
                        }
                    } else if (!str.equals("unlock")) {
                        b2 = -1;
                    }
                    if (b2 == 0) {
                        y(accessibilityService, rootInActiveWindow, jElapsedRealtime);
                    } else if (b2 != 1) {
                        p(accessibilityService, rootInActiveWindow, jElapsedRealtime);
                    } else {
                        v(accessibilityService, rootInActiveWindow, jElapsedRealtime);
                    }
                    if (rootInActiveWindow != null) {
                        try {
                            return;
                        } catch (Throwable unused4) {
                            return;
                        }
                    }
                    return;
                } finally {
                    if (rootInActiveWindow != null) {
                        try {
                            rootInActiveWindow.recycle();
                        } catch (Throwable unused5) {
                        }
                    }
                }
            }
            str7 = "time is up";
        }
        e(accessibilityService, false, str7);
    }

    public static AccessibilityNodeInfo b(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        if (accessibilityNodeInfo == null) {
            return null;
        }
        try {
            List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId = accessibilityNodeInfo.findAccessibilityNodeInfosByViewId(str);
            if (listFindAccessibilityNodeInfosByViewId == null) {
                return null;
            }
            for (AccessibilityNodeInfo accessibilityNodeInfo2 : listFindAccessibilityNodeInfosByViewId) {
                if (accessibilityNodeInfo2.isVisibleToUser()) {
                    return accessibilityNodeInfo2;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    public static boolean c(AccessibilityService accessibilityService, AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z2;
        if (M < 3) {
            if (accessibilityNodeInfo == null) {
                z2 = false;
            } else {
                try {
                    if (b(accessibilityNodeInfo, "android:id/button1") == null && b(accessibilityNodeInfo, "android:id/alertTitle") == null) {
                        Rect rect = new Rect();
                        accessibilityNodeInfo.getBoundsInScreen(rect);
                        DisplayMetrics displayMetrics = accessibilityService.getResources().getDisplayMetrics();
                        if (((long) rect.width()) * ((long) rect.height()) >= ((double) displayMetrics.widthPixels) * 0.85d * ((double) displayMetrics.heightPixels)) {
                            z2 = false;
                        }
                    }
                    z2 = true;
                } catch (Throwable unused) {
                }
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(accessibilityNodeInfo);
            int i2 = 0;
            while (!arrayDeque.isEmpty()) {
                int i3 = i2 + 1;
                if (i2 >= 400) {
                    break;
                }
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) arrayDeque.poll();
                String strValueOf = String.valueOf(accessibilityNodeInfo2.getClassName());
                if (accessibilityNodeInfo2.isCheckable() && !strValueOf.endsWith("Switch") && !strValueOf.endsWith("RadioButton") && accessibilityNodeInfo2.isEnabled() && !accessibilityNodeInfo2.isChecked()) {
                    StringBuilder sb = new StringBuilder(n(accessibilityNodeInfo2.getText()));
                    sb.append(' ');
                    sb.append(n(accessibilityNodeInfo2.getContentDescription()));
                    AccessibilityNodeInfo parent = accessibilityNodeInfo2.getParent();
                    if (parent != null) {
                        for (int i4 = 0; i4 < parent.getChildCount(); i4++) {
                            AccessibilityNodeInfo child = parent.getChild(i4);
                            if (child != null && child != accessibilityNodeInfo2) {
                                sb.append(' ');
                                sb.append(n(child.getText()));
                            }
                        }
                    }
                    String string = sb.toString();
                    if (z2 || string.contains("always") || string.contains("don't ask") || string.contains("do not ask") || string.contains("understand") || string.contains("agree") || string.contains("remember") || string.contains("accept") || string.contains("trust")) {
                        M++;
                        wt.a(accessibilityService, "ticked: " + string.trim());
                        q(accessibilityNodeInfo2);
                        return true;
                    }
                }
                for (int i5 = 0; i5 < accessibilityNodeInfo2.getChildCount(); i5++) {
                    AccessibilityNodeInfo child2 = accessibilityNodeInfo2.getChild(i5);
                    if (child2 != null) {
                        arrayDeque.add(child2);
                    }
                }
                i2 = i3;
            }
        }
        AccessibilityNodeInfo accessibilityNodeInfoB = b(accessibilityNodeInfo, "android:id/button1");
        if (accessibilityNodeInfoB != null && accessibilityNodeInfoB.isEnabled()) {
            wt.a(accessibilityService, "confirmed: " + n(accessibilityNodeInfoB.getText()) + " (the dialog's button)");
            M = 0;
            return q(accessibilityNodeInfoB);
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr = af0.j;
        for (int i6 = 0; i6 < 12; i6++) {
            arrayList.add(strArr[i6]);
        }
        String[] strArr2 = af0.o;
        for (int i7 = 0; i7 < 8; i7++) {
            arrayList.add(strArr2[i7]);
        }
        ArrayDeque arrayDeque2 = new ArrayDeque();
        arrayDeque2.add(accessibilityNodeInfo);
        int i8 = 0;
        while (!arrayDeque2.isEmpty()) {
            int i9 = i8 + 1;
            if (i8 >= 400) {
                break;
            }
            AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) arrayDeque2.poll();
            if (accessibilityNodeInfo3.isClickable() && accessibilityNodeInfo3.isEnabled() && accessibilityNodeInfo3.getText() != null) {
                String strN = n(accessibilityNodeInfo3.getText());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (strN.equals(n((String) it.next()))) {
                        wt.a(accessibilityService, "confirmed: ".concat(strN));
                        M = 0;
                        return q(accessibilityNodeInfo3);
                    }
                }
            }
            for (int i10 = 0; i10 < accessibilityNodeInfo3.getChildCount(); i10++) {
                AccessibilityNodeInfo child3 = accessibilityNodeInfo3.getChild(i10);
                if (child3 != null) {
                    arrayDeque2.add(child3);
                }
            }
            i8 = i9;
        }
        return false;
    }

    public static AccessibilityNodeInfo d(AccessibilityNodeInfo accessibilityNodeInfo, String[] strArr, boolean z2) {
        if (accessibilityNodeInfo == null) {
            return null;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(accessibilityNodeInfo);
        int i2 = 0;
        while (!arrayDeque.isEmpty()) {
            int i3 = i2 + 1;
            if (i2 >= 600) {
                break;
            }
            AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) arrayDeque.poll();
            if (accessibilityNodeInfo2.getText() != null && accessibilityNodeInfo2.isVisibleToUser()) {
                String strN = n(accessibilityNodeInfo2.getText());
                if (!strN.isEmpty() && strN.length() < 80) {
                    for (String str : strArr) {
                        String strN2 = n(str);
                        if (!strN2.isEmpty()) {
                            if (z2) {
                                if (strN.equals(strN2)) {
                                    return accessibilityNodeInfo2;
                                }
                            } else if (strN.equals(strN2) || strN.contains(strN2)) {
                                return accessibilityNodeInfo2;
                            }
                        }
                    }
                }
            }
            for (int i4 = 0; i4 < accessibilityNodeInfo2.getChildCount(); i4++) {
                AccessibilityNodeInfo child = accessibilityNodeInfo2.getChild(i4);
                if (child != null) {
                    arrayDeque.add(child);
                }
            }
            i2 = i3;
        }
        return null;
    }

    public static void e(Context context, boolean z2, String str) {
        d = false;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            f(context, z2, str);
        } else {
            a.post(new g50(context, z2, str));
        }
    }

    public static void f(Context context, boolean z2, String str) {
        Intent intent;
        d = false;
        StringBuilder sb = new StringBuilder("smart setup ");
        sb.append(z2 ? "finished" : "could not finish");
        sb.append(": ");
        sb.append(str);
        wt.a(context, sb.toString());
        K = null;
        if (z2) {
            c60 c60Var = d60.f;
            if (c60Var != null) {
                c60Var.g = true;
            }
            TextView textView = d60.g;
            if (textView != null) {
                textView.setText("All set. FastClicker is ready.");
            }
            a.postDelayed(new xi(2), 2200L);
        } else {
            d60.b();
        }
        if (z2) {
            try {
                n50.k(context, null);
            } catch (Throwable unused) {
            }
        }
        v50.j(context, "smart-setup");
        try {
            ((NotificationManager) context.getSystemService("notification")).cancel(7305);
            if (z2) {
                intent = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
                if (intent == null) {
                    intent = new Intent(context, (Class<?>) PowerLinkActivity.class);
                }
            } else {
                Toast.makeText(context, "Smart Setup could not finish. Continue with the steps on the Power Link page", 1).show();
                intent = new Intent(context, (Class<?>) PowerLinkActivity.class);
            }
            context.startActivity(intent.addFlags(335544320));
        } catch (Throwable unused2) {
        }
    }

    public static AccessibilityNodeInfo g(AccessibilityNodeInfo accessibilityNodeInfo, boolean z2) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(accessibilityNodeInfo);
        int i2 = 0;
        while (!arrayDeque.isEmpty()) {
            int i3 = i2 + 1;
            if (i2 >= 80) {
                return null;
            }
            AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) arrayDeque.poll();
            if (accessibilityNodeInfo2.isCheckable() && accessibilityNodeInfo2.isEnabled() && (!z2 || !accessibilityNodeInfo2.isChecked())) {
                return accessibilityNodeInfo2;
            }
            for (int i4 = 0; i4 < accessibilityNodeInfo2.getChildCount(); i4++) {
                AccessibilityNodeInfo child = accessibilityNodeInfo2.getChild(i4);
                if (child != null) {
                    arrayDeque.add(child);
                }
            }
            i2 = i3;
        }
        return null;
    }

    public static boolean h(AccessibilityNodeInfo accessibilityNodeInfo, String[] strArr) {
        AccessibilityNodeInfo accessibilityNodeInfoD;
        if (accessibilityNodeInfo != null && C <= 20) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            for (String str : strArr) {
                String strN = n(str);
                HashMap map = A;
                Integer num = (Integer) map.get(strN);
                HashMap map2 = B;
                Long l2 = (Long) map2.get(strN);
                if ((num == null || num.intValue() < 3) && ((l2 == null || jElapsedRealtime - l2.longValue() >= 4000) && (accessibilityNodeInfoD = d(accessibilityNodeInfo, new String[]{str}, true)) != null && q(accessibilityNodeInfoD))) {
                    w.b();
                    z.add(strN);
                    map.put(strN, Integer.valueOf(num == null ? 1 : num.intValue() + 1));
                    map2.put(strN, Long.valueOf(jElapsedRealtime));
                    C++;
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean i(Context context, AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null || accessibilityNodeInfo.getPackageName() == null) {
            return false;
        }
        String string = accessibilityNodeInfo.getPackageName().toString();
        return (string.equals(context.getPackageName()) || string.equals("com.android.systemui") || string.toLowerCase(Locale.ROOT).contains("launcher") || !yn0.c0(string)) ? false : true;
    }

    public static AccessibilityNodeInfo j(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr = af0.b;
        for (int i2 = 0; i2 < 11; i2++) {
            arrayList.add(strArr[i2]);
        }
        String[] strArr2 = af0.l;
        for (int i3 = 0; i3 < 10; i3++) {
            arrayList.add(strArr2[i3]);
        }
        AccessibilityNodeInfo accessibilityNodeInfoD = d(accessibilityNodeInfo, oo0.I(oo0.r1(oo0.s0()), (String[]) arrayList.toArray(new String[0])), false);
        if (accessibilityNodeInfoD != null) {
            return accessibilityNodeInfoD;
        }
        if (F == null) {
            String str = Build.DISPLAY;
            String str2 = Build.ID;
            String str3 = Build.VERSION.INCREMENTAL;
            ArrayList arrayList2 = new ArrayList();
            String[] strArr3 = {str, str2, str3};
            for (int i4 = 0; i4 < 3; i4++) {
                String str4 = strArr3[i4];
                if (str4 != null) {
                    String lowerCase = str4.trim().toLowerCase(Locale.ROOT);
                    boolean z2 = false;
                    for (int i5 = 0; i5 < lowerCase.length(); i5++) {
                        if (Character.isDigit(lowerCase.charAt(i5))) {
                            z2 = true;
                        }
                    }
                    if (lowerCase.length() >= 6 && z2 && !arrayList2.contains(lowerCase)) {
                        arrayList2.add(lowerCase);
                    }
                }
            }
            F = arrayList2;
        }
        if (F.isEmpty()) {
            return null;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(accessibilityNodeInfo);
        int i6 = 0;
        while (!arrayDeque.isEmpty()) {
            int i7 = i6 + 1;
            if (i6 >= 600) {
                break;
            }
            AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) arrayDeque.poll();
            if (accessibilityNodeInfo2.getText() != null && accessibilityNodeInfo2.isVisibleToUser()) {
                String string = accessibilityNodeInfo2.getText().toString();
                ArrayList arrayList3 = F;
                if (string != null && !arrayList3.isEmpty()) {
                    String lowerCase2 = string.trim().toLowerCase(Locale.ROOT);
                    if (!lowerCase2.isEmpty() && lowerCase2.length() <= 120) {
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            if (lowerCase2.contains((String) it.next())) {
                                return accessibilityNodeInfo2;
                            }
                        }
                    }
                }
            }
            for (int i8 = 0; i8 < accessibilityNodeInfo2.getChildCount(); i8++) {
                AccessibilityNodeInfo child = accessibilityNodeInfo2.getChild(i8);
                if (child != null) {
                    arrayDeque.add(child);
                }
            }
            i6 = i7;
        }
        return null;
    }

    public static void k(Context context, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (String strSubstring : oo0.t1(accessibilityNodeInfo)) {
            int i3 = i2 + 1;
            if (i2 >= 40) {
                break;
            }
            if (sb.length() > 0) {
                sb.append(" | ");
            }
            if (strSubstring.length() > 40) {
                strSubstring = strSubstring.substring(0, 40);
            }
            sb.append(strSubstring);
            i2 = i3;
        }
        wt.a(context, "page (" + str + ") shows: " + ((Object) sb));
    }

    public static boolean l(Context context, AccessibilityNodeInfo accessibilityNodeInfo) {
        try {
            KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
            if (keyguardManager != null && keyguardManager.isKeyguardLocked()) {
                return true;
            }
        } catch (Throwable unused) {
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(accessibilityNodeInfo);
        int i2 = 0;
        while (!arrayDeque.isEmpty()) {
            int i3 = i2 + 1;
            if (i2 >= 120) {
                break;
            }
            AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) arrayDeque.poll();
            if (accessibilityNodeInfo2.isPassword()) {
                return true;
            }
            for (int i4 = 0; i4 < accessibilityNodeInfo2.getChildCount(); i4++) {
                AccessibilityNodeInfo child = accessibilityNodeInfo2.getChild(i4);
                if (child != null) {
                    arrayDeque.add(child);
                }
            }
            i2 = i3;
        }
        return false;
    }

    public static boolean m() {
        return v50.G() || H.contains("monitor");
    }

    public static String n(CharSequence charSequence) {
        if (charSequence == null) {
            return "";
        }
        String lowerCase = charSequence.toString().toLowerCase(Locale.ROOT);
        String[] strArr = {"\u200d", "\u200c", "\u200b", "\u00ad", " ", "‑"};
        for (int i2 = 0; i2 < 6; i2++) {
            String str = strArr[i2];
            lowerCase = lowerCase.replace(str, str.equals("‑") ? "-" : str.equals(" ") ? " " : "");
        }
        return lowerCase.trim();
    }

    public static void o(Context context, Intent intent, long j2) {
        if (j2 - f < 5000) {
            return;
        }
        f = j2;
        w.b();
        try {
            context.startActivity(intent.addFlags(268435456));
        } catch (Throwable th) {
            wt.b(context, "could not open a settings page", th);
        }
    }

    public static void p(AccessibilityService accessibilityService, AccessibilityNodeInfo accessibilityNodeInfo, long j2) {
        if (A(accessibilityService, j2)) {
            return;
        }
        v50.k(accessibilityService, false);
        if (accessibilityNodeInfo == null || !i(accessibilityService, accessibilityNodeInfo)) {
            v50.w(accessibilityService);
            f = j2;
            return;
        }
        AccessibilityNodeInfo accessibilityNodeInfoD = d(accessibilityNodeInfo, af0.f, false);
        if (accessibilityNodeInfoD != null) {
            if (j2 - i > 7000) {
                i = j2;
                wt.a(accessibilityService, "pressing 'Pair device with pairing code'");
                q(accessibilityNodeInfoD);
                v50.k(accessibilityService, true);
                return;
            }
            return;
        }
        AccessibilityNodeInfo accessibilityNodeInfoD2 = d(accessibilityNodeInfo, af0.e, true);
        if (accessibilityNodeInfoD2 != null && j2 - h > 2500) {
            h = j2;
            q(accessibilityNodeInfoD2);
        } else if (j2 - f <= 6000) {
            s(accessibilityNodeInfo);
        } else {
            f = j2;
            v50.w(accessibilityService);
        }
    }

    public static boolean q(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence packageName = accessibilityNodeInfo.getPackageName();
        if (packageName != null && !yn0.c0(packageName.toString()) && !packageName.toString().equals("com.fastclicker")) {
            RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
            if (rideAutoAcceptService != null) {
                wt.a(rideAutoAcceptService, "smart setup: not pressing in " + ((Object) packageName));
            }
            return false;
        }
        AccessibilityNodeInfo parent = accessibilityNodeInfo;
        int i2 = 0;
        while (true) {
            if (parent != null && i2 < 5) {
                if (parent.isClickable() && parent.isEnabled()) {
                    break;
                }
                parent = parent.getParent();
                i2++;
            } else {
                parent = null;
                break;
            }
        }
        Rect rect = new Rect();
        (parent != null ? parent : accessibilityNodeInfo).getBoundsInScreen(rect);
        String str = n(accessibilityNodeInfo.getText()) + "|" + (rect.top / 50) + "|" + (rect.left / 50);
        HashMap map = L;
        Integer num = (Integer) map.get(str);
        int iIntValue = num == null ? 0 : num.intValue();
        if (map.size() > 200) {
            map.clear();
        }
        map.put(str, Integer.valueOf(iIntValue + 1));
        boolean z2 = iIntValue % 2 == 0;
        RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
        boolean z3 = (rideAutoAcceptService2 == null || rect.isEmpty()) ? false : true;
        if (z2 && z3 && x(rideAutoAcceptService2, rect.centerX(), rect.centerY())) {
            return true;
        }
        if (parent == null || !parent.performAction(16)) {
            return !z2 && z3 && x(rideAutoAcceptService2, rect.centerX(), rect.centerY());
        }
        return true;
    }

    public static void r(Context context, String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - j < 5000) {
            return;
        }
        j = jElapsedRealtime;
        a.post(new g1(context, str, 7));
    }

    public static void s(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null) {
            return;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(accessibilityNodeInfo);
        int i2 = 0;
        while (!arrayDeque.isEmpty()) {
            int i3 = i2 + 1;
            if (i2 >= 150) {
                return;
            }
            AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) arrayDeque.poll();
            if (accessibilityNodeInfo2.isScrollable()) {
                if (accessibilityNodeInfo2.performAction(m ? 4096 : 8192)) {
                    return;
                }
                m = !m;
                return;
            } else {
                for (int i4 = 0; i4 < accessibilityNodeInfo2.getChildCount(); i4++) {
                    AccessibilityNodeInfo child = accessibilityNodeInfo2.getChild(i4);
                    if (child != null) {
                        arrayDeque.add(child);
                    }
                }
                i2 = i3;
            }
        }
    }

    public static void t(AccessibilityService accessibilityService, AccessibilityNodeInfo accessibilityNodeInfo, String str, long j2) {
        AccessibilityNodeInfo accessibilityNodeInfo2;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        if (accessibilityNodeInfo == null || j2 - q < 6000) {
            return;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(accessibilityNodeInfo);
        int i2 = 0;
        while (true) {
            accessibilityNodeInfo2 = null;
            if (!arrayDeque.isEmpty()) {
                int i3 = i2 + 1;
                if (i2 < 300) {
                    accessibilityNodeInfo3 = (AccessibilityNodeInfo) arrayDeque.poll();
                    if (accessibilityNodeInfo3.isEditable() && accessibilityNodeInfo3.isVisibleToUser() && !accessibilityNodeInfo3.isPassword()) {
                        break;
                    }
                    for (int i4 = 0; i4 < accessibilityNodeInfo3.getChildCount(); i4++) {
                        AccessibilityNodeInfo child = accessibilityNodeInfo3.getChild(i4);
                        if (child != null) {
                            arrayDeque.add(child);
                        }
                    }
                    i2 = i3;
                }
            }
            accessibilityNodeInfo3 = null;
            break;
        }
        if (accessibilityNodeInfo3 != null) {
            Bundle bundle = new Bundle();
            bundle.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", str);
            boolean zPerformAction = accessibilityNodeInfo3.performAction(2097152, bundle);
            q = j2;
            r++;
            wt.a(accessibilityService, "searched Settings for '" + str + "': " + zPerformAction);
            l = 0;
            w.b();
            g = 0L;
            return;
        }
        ArrayDeque arrayDeque2 = new ArrayDeque();
        arrayDeque2.add(accessibilityNodeInfo);
        int i5 = 0;
        while (!arrayDeque2.isEmpty()) {
            int i6 = i5 + 1;
            if (i5 >= 300) {
                break;
            }
            AccessibilityNodeInfo accessibilityNodeInfo4 = (AccessibilityNodeInfo) arrayDeque2.poll();
            String lowerCase = accessibilityNodeInfo4.getViewIdResourceName() == null ? "" : accessibilityNodeInfo4.getViewIdResourceName().toLowerCase(Locale.ROOT);
            String str2 = n(accessibilityNodeInfo4.getContentDescription()) + " " + n(accessibilityNodeInfo4.getText());
            if (accessibilityNodeInfo4.isVisibleToUser() && (lowerCase.contains("search") || str2.contains("search"))) {
                accessibilityNodeInfo2 = accessibilityNodeInfo4;
                break;
            }
            for (int i7 = 0; i7 < accessibilityNodeInfo4.getChildCount(); i7++) {
                AccessibilityNodeInfo child2 = accessibilityNodeInfo4.getChild(i7);
                if (child2 != null) {
                    arrayDeque2.add(child2);
                }
            }
            i5 = i6;
        }
        if (accessibilityNodeInfo2 != null && q(accessibilityNodeInfo2)) {
            q = j2 - 3500;
        } else {
            o(accessibilityService, new Intent("android.settings.SETTINGS"), j2);
            q = j2 - 3000;
        }
    }

    public static void u(Context context, String str) {
        if (d) {
            d = false;
            v50.j(context, "smart-setup");
            a.post(c);
            wt.a(context, "smart setup stopped: ".concat(str));
            v50.D(context);
            K = null;
            try {
                ((NotificationManager) context.getSystemService("notification")).cancel(7305);
            } catch (Throwable unused) {
            }
        }
    }

    public static void v(AccessibilityService accessibilityService, AccessibilityNodeInfo accessibilityNodeInfo, long j2) {
        String[] strArr;
        String str;
        int i2;
        AccessibilityNodeInfo accessibilityNodeInfoG;
        AccessibilityNodeInfo accessibilityNodeInfoD;
        if (v50.h(accessibilityService)) {
            return;
        }
        boolean z2 = z(accessibilityService);
        String[] strArr2 = af0.m;
        String[] strArr3 = af0.g;
        String[] strArr4 = af0.d;
        String[] strArr5 = af0.e;
        if (!z2) {
            strArr = strArr4;
        } else if (!v50.T(accessibilityService)) {
            strArr = strArr5;
        } else if (w(accessibilityService)) {
            strArr = (v50.e() != 1 || m()) ? null : strArr2;
        } else {
            strArr = strArr3;
        }
        if (strArr == strArr2) {
            if (j2 - h < 3000) {
                return;
            }
            v50.v = 0L;
            if (v50.G()) {
                return;
            }
        }
        if (strArr == strArr5 && A(accessibilityService, j2)) {
            return;
        }
        boolean zQ = false;
        if (strArr != null) {
            if (accessibilityNodeInfo == null || !i(accessibilityService, accessibilityNodeInfo)) {
                o(accessibilityService, new Intent("android.settings.APPLICATION_DEVELOPMENT_SETTINGS"), j2);
                return;
            }
            if (j2 - h >= 4500 || !c(accessibilityService, accessibilityNodeInfo)) {
                AccessibilityNodeInfo accessibilityNodeInfoD2 = d(accessibilityNodeInfo, strArr, true);
                if (accessibilityNodeInfoD2 != null) {
                    if (j2 - h > 1800) {
                        h = j2;
                        boolean z3 = strArr == strArr2;
                        int i3 = 0;
                        AccessibilityNodeInfo parent = accessibilityNodeInfoD2;
                        while (true) {
                            if (parent == null || i3 >= 4) {
                                zQ = q(accessibilityNodeInfoD2);
                                break;
                            }
                            AccessibilityNodeInfo accessibilityNodeInfoG2 = g(parent, false);
                            if (accessibilityNodeInfoG2 != null) {
                                if (accessibilityNodeInfoG2.isChecked() && !z3) {
                                    break;
                                }
                                zQ = q(accessibilityNodeInfoG2);
                                break;
                            }
                            parent = parent.getParent();
                            i3++;
                        }
                        if (strArr == strArr5) {
                            v50.o = SystemClock.elapsedRealtime();
                        }
                        StringBuilder sb = new StringBuilder("switch '");
                        sb.append(accessibilityNodeInfoD2.getText() == null ? "" : accessibilityNodeInfoD2.getText().toString());
                        sb.append("': ");
                        sb.append(zQ ? "pressed" : "no switch found");
                        wt.a(accessibilityService, sb.toString());
                        return;
                    }
                    return;
                }
                if (strArr == strArr5 && j2 - h > 1800 && d(accessibilityNodeInfo, strArr5, false) != null && (accessibilityNodeInfoG = g(accessibilityNodeInfo, true)) != null && q(accessibilityNodeInfoG)) {
                    v50.o = SystemClock.elapsedRealtime();
                    wt.a(accessibilityService, "switched on wireless debugging on its own page");
                    h = j2;
                    return;
                }
                if (strArr == strArr4) {
                    str = "usb";
                } else if (strArr == strArr3) {
                    str = "timeout";
                } else {
                    str = strArr == strArr2 ? "monitor" : "wireless";
                }
                if (!str.equals(I)) {
                    I = str;
                    J = j2;
                }
                if (!"wireless".equals(str) && j2 - J > 50000 && r >= 2) {
                    H.add(str);
                    wt.a(accessibilityService, "'" + strArr[0] + "' is not on this phone: skipped");
                    r(accessibilityService, "This phone has no \"" + strArr[0] + "\", moving on");
                    return;
                }
                if (!h(accessibilityNodeInfo, new String[]{af0.c[0]})) {
                    yf0 yf0Var = w;
                    int iA = yf0Var.a(oo0.t1(accessibilityNodeInfo));
                    if (iA != 3) {
                        oo0.L0(accessibilityService, accessibilityNodeInfo, iA);
                    } else if (r >= 8) {
                        int i4 = f22x;
                        if (i4 >= 3) {
                            k(accessibilityService, accessibilityNodeInfo, "switches, giving up");
                            e(accessibilityService, false, "Could not find \"" + strArr[0] + "\" on this phone");
                            return;
                        }
                        if (j2 - f > 5000) {
                            f22x = i4 + 1;
                            wt.a(accessibilityService, "'" + strArr[0] + "' is not found yet: starting again from Developer options (" + f22x + " of 3)");
                            k(accessibilityService, accessibilityNodeInfo, "switches");
                            yf0Var.b();
                            r = 0;
                            q = 0L;
                            o(accessibilityService, new Intent("android.settings.APPLICATION_DEVELOPMENT_SETTINGS"), j2);
                            return;
                        }
                        return;
                    }
                }
                if (j2 - p <= 16000 || (i2 = r) >= 8) {
                    return;
                }
                t(accessibilityService, accessibilityNodeInfo, strArr[i2 % strArr.length], j2);
                return;
            }
            return;
        }
        if (v50.h(accessibilityService)) {
            return;
        }
        if (s == 0) {
            s = j2;
        }
        if (accessibilityNodeInfo == null || !i(accessibilityService, accessibilityNodeInfo)) {
            o(accessibilityService, new Intent("android.settings.APPLICATION_DEVELOPMENT_SETTINGS"), j2);
            return;
        }
        if (String.valueOf(accessibilityNodeInfo.getPackageName()).toLowerCase(Locale.ROOT).contains("account")) {
            r(accessibilityService, "Sign in to your account to continue");
            s = j2;
            return;
        }
        if (j2 - h < 4500 && c(accessibilityService, accessibilityNodeInfo)) {
            return;
        }
        String[] strArr6 = af0.n;
        int i5 = 0;
        while (true) {
            HashSet hashSet = u;
            if (i5 >= 9) {
                boolean z4 = m;
                s(accessibilityNodeInfo);
                if (z4 != m) {
                    t++;
                }
                if (t >= 2 || j2 - s > 30000) {
                    n = true;
                    wt.a(accessibilityService, "extra switches pass done (" + hashSet.size() + " found)");
                    return;
                }
                return;
            }
            String str2 = strArr6[i5];
            if (!hashSet.contains(n(str2)) && ((v50.e() != 1 || !str2.toLowerCase(Locale.ROOT).contains("permission monitoring")) && (accessibilityNodeInfoD = d(accessibilityNodeInfo, new String[]{str2}, true)) != null)) {
                AccessibilityNodeInfo accessibilityNodeInfoG3 = null;
                for (int i6 = 0; accessibilityNodeInfoD != null && i6 < 4 && accessibilityNodeInfoG3 == null; i6++) {
                    accessibilityNodeInfoG3 = g(accessibilityNodeInfoD, false);
                    accessibilityNodeInfoD = accessibilityNodeInfoD.getParent();
                }
                hashSet.add(n(str2));
                if (accessibilityNodeInfoG3 != null && !accessibilityNodeInfoG3.isChecked() && j2 - h > 1500) {
                    h = j2;
                    wt.a(accessibilityService, "extra switch '" + str2 + "': pressed");
                    q(accessibilityNodeInfoG3);
                    return;
                }
                StringBuilder sb2 = new StringBuilder("extra switch '");
                sb2.append(str2);
                sb2.append("': ");
                sb2.append(accessibilityNodeInfoG3 == null ? "no switch" : "already on");
                wt.a(accessibilityService, sb2.toString());
            }
            i5++;
        }
    }

    public static boolean w(Context context) {
        return v50.N(context) || H.contains("timeout");
    }

    public static boolean x(RideAutoAcceptService rideAutoAcceptService, int i2, int i3) {
        try {
            Path path = new Path();
            path.moveTo(i2 + ((float) ((Math.random() * 3.0d) - 1.5d)), i3 + ((float) ((Math.random() * 3.0d) - 1.5d)));
            return rideAutoAcceptService.dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, ((long) (Math.random() * 45.0d)) + 70)).build(), null, null);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:158:?, code lost:
    
        r7 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:?, code lost:
    
        r7 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:?, code lost:
    
        r7 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:?, code lost:
    
        r7 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:?, code lost:
    
        r7 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:?, code lost:
    
        r7 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:?, code lost:
    
        r7 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:?, code lost:
    
        r7 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0087, code lost:
    
        r7 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0090, code lost:
    
        if (r4.equals("samsung") != true) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0093, code lost:
    
        r7 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009b, code lost:
    
        if (r4.equals("transsion") != true) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009e, code lost:
    
        r7 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a6, code lost:
    
        if (r4.equals("vivo") != true) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a9, code lost:
    
        r7 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b1, code lost:
    
        if (r4.equals("oppo") != true) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b4, code lost:
    
        r7 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00bc, code lost:
    
        if (r4.equals("asus") != true) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bf, code lost:
    
        r7 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c7, code lost:
    
        if (r4.equals("xiaomi") == false) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d0, code lost:
    
        if (r4.equals("realme") != true) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d3, code lost:
    
        r7 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00db, code lost:
    
        if (r4.equals("oneplus") != true) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00de, code lost:
    
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00e7, code lost:
    
        switch(r7) {
            case 0: goto L67;
            case 1: goto L67;
            case 2: goto L66;
            case 3: goto L65;
            case 4: goto L67;
            case 5: goto L64;
            case 6: goto L63;
            case 7: goto L62;
            default: goto L61;
        };
     */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r7v0 int, still in use, count: 2, list:
  (r7v0 int) from 0x00df: PHI (r7v23 int) = 
  (r7v2 int)
  (r7v3 int)
  (r7v5 int)
  (r7v6 int)
  (r7v0 int)
  (r7v7 int)
  (r7v9 int)
  (r7v10 int)
  (r7v12 int)
  (r7v13 int)
  (r7v15 int)
  (r7v16 int)
  (r7v18 int)
  (r7v19 int)
  (r7v21 int)
  (r7v22 int)
  (r7v28 int)
 binds: [B:165:?, B:58:0x00de, B:164:?, B:54:0x00d3, B:49:0x00c7, B:163:?, B:162:?, B:47:0x00bf, B:161:?, B:43:0x00b4, B:160:?, B:39:0x00a9, B:159:?, B:35:0x009e, B:158:?, B:31:0x0093, B:27:0x0087] A[DONT_GENERATE, DONT_INLINE, REMOVE]
  (r7v0 int) from 0x006c: CONSTRUCTOR (r17v0 android.accessibilityservice.AccessibilityService), (r7v0 int) A[MD:(android.accessibilityservice.AccessibilityService, int):void (m), REMOVE, WRAPPED] (LINE:109) call: x.e50.<init>(android.accessibilityservice.AccessibilityService, int):void type: CONSTRUCTOR
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
    	at jadx.core.utils.InsnRemover.removeAllMarked(InsnRemover.java:276)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:354)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void y(android.accessibilityservice.AccessibilityService r17, android.view.accessibility.AccessibilityNodeInfo r18, long r19) {
        /*
            Method dump skipped, instruction units count: 732
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x.h50.y(android.accessibilityservice.AccessibilityService, android.view.accessibility.AccessibilityNodeInfo, long):void");
    }

    public static boolean z(Context context) {
        return v50.O(context) || H.contains("usb");
    }
}
