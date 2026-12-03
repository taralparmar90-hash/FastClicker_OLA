package x;

import android.accessibilityservice.AccessibilityService;
import android.content.Context;
import android.os.Handler;
import android.os.PowerManager;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.fastclicker.link.DoctorActivity;
import com.fastclicker.link.PowerLinkPairingService;
import com.fastclicker.link.PowerLinkWatchdogService;
import com.fastclicker.link.core.LinkWire;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class fh implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ fh(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    /* JADX WARN: Code duplicated, block: B:191:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x015b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00e8 A[Catch: all -> 0x00e2, TryCatch #3 {all -> 0x00e2, blocks: (B:29:0x0089, B:31:0x009b, B:33:0x00a3, B:39:0x00c0, B:52:0x00e8, B:57:0x00f4, B:59:0x00f8, B:61:0x0101, B:66:0x010f, B:68:0x0115, B:69:0x011e, B:71:0x0124, B:73:0x012a, B:75:0x0136, B:79:0x013f, B:81:0x0145, B:83:0x014c, B:85:0x0152, B:87:0x0158, B:88:0x015b, B:56:0x00f2, B:42:0x00c7, B:43:0x00cb, B:45:0x00d1, B:47:0x00dd, B:90:0x0160, B:92:0x016a, B:94:0x016f, B:97:0x017a, B:98:0x018a), top: B:177:0x0089, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f2 A[Catch: all -> 0x00e2, TryCatch #3 {all -> 0x00e2, blocks: (B:29:0x0089, B:31:0x009b, B:33:0x00a3, B:39:0x00c0, B:52:0x00e8, B:57:0x00f4, B:59:0x00f8, B:61:0x0101, B:66:0x010f, B:68:0x0115, B:69:0x011e, B:71:0x0124, B:73:0x012a, B:75:0x0136, B:79:0x013f, B:81:0x0145, B:83:0x014c, B:85:0x0152, B:87:0x0158, B:88:0x015b, B:56:0x00f2, B:42:0x00c7, B:43:0x00cb, B:45:0x00d1, B:47:0x00dd, B:90:0x0160, B:92:0x016a, B:94:0x016f, B:97:0x017a, B:98:0x018a), top: B:177:0x0089, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0124 A[Catch: all -> 0x00e2, TryCatch #3 {all -> 0x00e2, blocks: (B:29:0x0089, B:31:0x009b, B:33:0x00a3, B:39:0x00c0, B:52:0x00e8, B:57:0x00f4, B:59:0x00f8, B:61:0x0101, B:66:0x010f, B:68:0x0115, B:69:0x011e, B:71:0x0124, B:73:0x012a, B:75:0x0136, B:79:0x013f, B:81:0x0145, B:83:0x014c, B:85:0x0152, B:87:0x0158, B:88:0x015b, B:56:0x00f2, B:42:0x00c7, B:43:0x00cb, B:45:0x00d1, B:47:0x00dd, B:90:0x0160, B:92:0x016a, B:94:0x016f, B:97:0x017a, B:98:0x018a), top: B:177:0x0089, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x012a A[Catch: all -> 0x00e2, TryCatch #3 {all -> 0x00e2, blocks: (B:29:0x0089, B:31:0x009b, B:33:0x00a3, B:39:0x00c0, B:52:0x00e8, B:57:0x00f4, B:59:0x00f8, B:61:0x0101, B:66:0x010f, B:68:0x0115, B:69:0x011e, B:71:0x0124, B:73:0x012a, B:75:0x0136, B:79:0x013f, B:81:0x0145, B:83:0x014c, B:85:0x0152, B:87:0x0158, B:88:0x015b, B:56:0x00f2, B:42:0x00c7, B:43:0x00cb, B:45:0x00d1, B:47:0x00dd, B:90:0x0160, B:92:0x016a, B:94:0x016f, B:97:0x017a, B:98:0x018a), top: B:177:0x0089, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x013a  */
    /* JADX WARN: Code duplicated, block: B:78:0x013d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0145 A[Catch: all -> 0x00e2, TryCatch #3 {all -> 0x00e2, blocks: (B:29:0x0089, B:31:0x009b, B:33:0x00a3, B:39:0x00c0, B:52:0x00e8, B:57:0x00f4, B:59:0x00f8, B:61:0x0101, B:66:0x010f, B:68:0x0115, B:69:0x011e, B:71:0x0124, B:73:0x012a, B:75:0x0136, B:79:0x013f, B:81:0x0145, B:83:0x014c, B:85:0x0152, B:87:0x0158, B:88:0x015b, B:56:0x00f2, B:42:0x00c7, B:43:0x00cb, B:45:0x00d1, B:47:0x00dd, B:90:0x0160, B:92:0x016a, B:94:0x016f, B:97:0x017a, B:98:0x018a), top: B:177:0x0089, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x014b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0152 A[Catch: all -> 0x00e2, TryCatch #3 {all -> 0x00e2, blocks: (B:29:0x0089, B:31:0x009b, B:33:0x00a3, B:39:0x00c0, B:52:0x00e8, B:57:0x00f4, B:59:0x00f8, B:61:0x0101, B:66:0x010f, B:68:0x0115, B:69:0x011e, B:71:0x0124, B:73:0x012a, B:75:0x0136, B:79:0x013f, B:81:0x0145, B:83:0x014c, B:85:0x0152, B:87:0x0158, B:88:0x015b, B:56:0x00f2, B:42:0x00c7, B:43:0x00cb, B:45:0x00d1, B:47:0x00dd, B:90:0x0160, B:92:0x016a, B:94:0x016f, B:97:0x017a, B:98:0x018a), top: B:177:0x0089, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0158 A[Catch: all -> 0x00e2, TryCatch #3 {all -> 0x00e2, blocks: (B:29:0x0089, B:31:0x009b, B:33:0x00a3, B:39:0x00c0, B:52:0x00e8, B:57:0x00f4, B:59:0x00f8, B:61:0x0101, B:66:0x010f, B:68:0x0115, B:69:0x011e, B:71:0x0124, B:73:0x012a, B:75:0x0136, B:79:0x013f, B:81:0x0145, B:83:0x014c, B:85:0x0152, B:87:0x0158, B:88:0x015b, B:56:0x00f2, B:42:0x00c7, B:43:0x00cb, B:45:0x00d1, B:47:0x00dd, B:90:0x0160, B:92:0x016a, B:94:0x016f, B:97:0x017a, B:98:0x018a), top: B:177:0x0089, outer: #5 }] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        String string;
        int iK;
        boolean zD;
        ArrayDeque arrayDeque;
        int i2;
        int i3;
        AccessibilityNodeInfo accessibilityNodeInfo;
        int i4;
        int i5;
        AccessibilityNodeInfo child;
        boolean z = true;
        boolean z2 = false;
        z2 = false;
        switch (this.f) {
            case 0:
                DoctorActivity doctorActivity = (DoctorActivity) this.g;
                int i6 = DoctorActivity.n;
                doctorActivity.c();
                doctorActivity.f.postDelayed(this, 700L);
                return;
            case 1:
                nh nhVar = (nh) this.g;
                Iterator it = n50.h(nhVar.a).iterator();
                while (it.hasNext()) {
                    if (!((l50) it.next()).d) {
                        z = false;
                        nhVar.c.post(new mh(this, z, z2 ? 1 : 0));
                        return;
                    }
                }
                nhVar.c.post(new mh(this, z, z2 ? 1 : 0));
                return;
            case 2:
                n50.a.postDelayed(((j50) this.g).i[0], 500L);
                return;
            case LinkWire.F_EXIT /* 3 */:
                Object obj = this.g;
                try {
                    n50.b((Context) ((g1) obj).g, (k50) ((g1) obj).h);
                    return;
                } catch (Throwable th) {
                    g1 g1Var = (g1) obj;
                    wt.b((Context) g1Var.g, "doctor screen steps failed", th);
                    n50.j((Context) g1Var.g, (k50) g1Var.h);
                    return;
                }
            case LinkWire.F_ERROR /* 4 */:
                TextView textView = r50.f;
                if (textView != null) {
                    textView.setText((String) this.g);
                    return;
                }
                return;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                Context context = ((t50) this.g).a;
                String[] strArr = v50.a;
                try {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    v50.h = jElapsedRealtime;
                    PowerManager powerManager = (PowerManager) context.getSystemService("power");
                    StringBuilder sb = new StringBuilder("power link dropped after ");
                    sb.append(v50.g > 0 ? ((jElapsedRealtime - v50.g) / 1000) + " s" : "an unknown time");
                    sb.append(" | wifi=");
                    sb.append(v50.R(context));
                    sb.append(" usb=");
                    sb.append(v50.n(-1, context, "adb_enabled"));
                    sb.append(" wireless=");
                    sb.append(v50.n(-1, context, "adb_wifi_enabled"));
                    sb.append(" fastPort=");
                    sb.append(v50.x(5555));
                    sb.append(" tcp=");
                    sb.append(v50.M());
                    sb.append(" screenOn=");
                    sb.append(powerManager != null && powerManager.isInteractive());
                    sb.append(" powerSave=");
                    sb.append(powerManager != null && powerManager.isPowerSaveMode());
                    sb.append(" doze=");
                    if (powerManager != null && powerManager.isDeviceIdleMode()) {
                        z2 = true;
                    }
                    sb.append(z2);
                    wt.a(context, sb.toString());
                    break;
                } catch (Throwable unused) {
                }
                try {
                    Thread.sleep(350L);
                    v50.F(((t50) this.g).a, true);
                    return;
                } catch (InterruptedException unused2) {
                    return;
                }
            case LinkWire.F_DESTROY /* 6 */:
                Object obj2 = this.g;
                try {
                    if (v50.n(0, (Context) ((vl) ((fh) obj2).g).b, "development_settings_enabled") == 1 && v50.p((Context) ((vl) ((fh) obj2).g).b)) {
                        wt.a((Context) ((vl) ((fh) obj2).g).b, "developer options came back on: hiding them again");
                        v50.a((Context) ((vl) ((fh) obj2).g).b, 0L);
                        return;
                    }
                    return;
                } catch (Throwable unused3) {
                    return;
                }
            case 7:
                new Thread(new fh(6, this), "fc-link-hide").start();
                return;
            case 8:
                AccessibilityService accessibilityService = ((e50) this.g).g;
                Handler handler = z50.a;
                try {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    if (jElapsedRealtime2 - z50.f > 45000) {
                        if (z50.j <= 0) {
                            z = false;
                        }
                        z50.e(accessibilityService, z, "time is up");
                        return;
                    }
                    AccessibilityNodeInfo rootInActiveWindow = accessibilityService.getRootInActiveWindow();
                    Handler handler2 = z50.a;
                    if (rootInActiveWindow == null) {
                        handler2.postDelayed(this, 650L);
                        return;
                    }
                    try {
                        String strValueOf = String.valueOf(rootInActiveWindow.getPackageName());
                        if (!strValueOf.equals(accessibilityService.getPackageName()) && !strValueOf.equals("com.android.systemui") && !strValueOf.contains("launcher")) {
                            try {
                                string = accessibilityService.getPackageManager().getApplicationLabel(accessibilityService.getApplicationInfo()).toString();
                            } catch (Throwable unused4) {
                                string = "FastClicker";
                            }
                            List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByText = rootInActiveWindow.findAccessibilityNodeInfosByText(string);
                            if (listFindAccessibilityNodeInfosByText != null) {
                                Iterator<AccessibilityNodeInfo> it2 = listFindAccessibilityNodeInfosByText.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (it2.next().isVisibleToUser()) {
                                            iK = z50.k(accessibilityService, rootInActiveWindow);
                                        }
                                    }
                                }
                                if (iK == 0) {
                                    zD = z50.d(accessibilityService, rootInActiveWindow);
                                } else {
                                    zD = false;
                                }
                                if (iK <= 0 || zD) {
                                    z50.h = jElapsedRealtime2;
                                }
                                if (z50.j <= 0 && jElapsedRealtime2 - z50.h > 2500) {
                                    z50.e(accessibilityService, true, "all switches are on");
                                    try {
                                        rootInActiveWindow.recycle();
                                        return;
                                    } catch (Throwable unused5) {
                                        return;
                                    }
                                }
                                if (iK == 0 && !zD && !z50.a(rootInActiveWindow)) {
                                    arrayDeque = new ArrayDeque();
                                    arrayDeque.add(rootInActiveWindow);
                                    i2 = 0;
                                    while (!arrayDeque.isEmpty()) {
                                        i3 = i2 + 1;
                                        if (i2 < 150) {
                                            accessibilityNodeInfo = (AccessibilityNodeInfo) arrayDeque.poll();
                                            if (accessibilityNodeInfo.isScrollable()) {
                                                if (z50.l) {
                                                    i4 = 4096;
                                                } else {
                                                    i4 = 8192;
                                                }
                                                if (!accessibilityNodeInfo.performAction(i4)) {
                                                    z50.l = !z50.l;
                                                }
                                            } else {
                                                for (i5 = 0; i5 < accessibilityNodeInfo.getChildCount(); i5++) {
                                                    child = accessibilityNodeInfo.getChild(i5);
                                                    if (child != null) {
                                                        arrayDeque.add(child);
                                                    }
                                                }
                                                i2 = i3;
                                            }
                                        }
                                    }
                                }
                            }
                            iK = 0;
                            if (iK == 0) {
                                zD = z50.d(accessibilityService, rootInActiveWindow);
                            } else {
                                zD = false;
                            }
                            if (iK <= 0) {
                                z50.h = jElapsedRealtime2;
                            } else {
                                z50.h = jElapsedRealtime2;
                            }
                            if (z50.j <= 0) {
                            }
                            if (iK == 0) {
                                arrayDeque = new ArrayDeque();
                                arrayDeque.add(rootInActiveWindow);
                                i2 = 0;
                                while (!arrayDeque.isEmpty()) {
                                    i3 = i2 + 1;
                                    if (i2 < 150) {
                                        accessibilityNodeInfo = (AccessibilityNodeInfo) arrayDeque.poll();
                                        if (accessibilityNodeInfo.isScrollable()) {
                                            if (z50.l) {
                                                i4 = 4096;
                                            } else {
                                                i4 = 8192;
                                            }
                                            if (!accessibilityNodeInfo.performAction(i4)) {
                                                z50.l = !z50.l;
                                            }
                                        } else {
                                            while (i5 < accessibilityNodeInfo.getChildCount()) {
                                                child = accessibilityNodeInfo.getChild(i5);
                                                if (child != null) {
                                                    arrayDeque.add(child);
                                                }
                                            }
                                            i2 = i3;
                                        }
                                    }
                                }
                            }
                            break;
                        } else if (jElapsedRealtime2 - z50.g > 6000 && (i = z50.i) < 3) {
                            int i7 = i + 1;
                            z50.i = i7;
                            z50.g = jElapsedRealtime2;
                            if (z50.m && i7 == 1) {
                                new Thread(new xi(12)).start();
                            } else {
                                z50.i(accessibilityService);
                            }
                        }
                        try {
                            rootInActiveWindow.recycle();
                            break;
                        } catch (Throwable unused6) {
                        }
                        handler2.postDelayed(this, 650L);
                        return;
                    } catch (Throwable th2) {
                        try {
                            rootInActiveWindow.recycle();
                            break;
                        } catch (Throwable unused7) {
                        }
                        throw th2;
                    }
                } catch (Throwable th3) {
                    z50.e(accessibilityService, false, "error " + th3);
                    return;
                }
            case 9:
                PowerLinkPairingService powerLinkPairingService = (PowerLinkPairingService) ((f60) this.g).g;
                boolean z3 = PowerLinkPairingService.m;
                k00 k00VarB = powerLinkPairingService.b("Connecting", "Just a moment");
                k00VarB.d(2, true);
                powerLinkPairingService.f(k00VarB.b());
                return;
            default:
                PowerLinkWatchdogService powerLinkWatchdogService = (PowerLinkWatchdogService) this.g;
                boolean z4 = PowerLinkWatchdogService.m;
                powerLinkWatchdogService.d();
                ((PowerLinkWatchdogService) this.g).e();
                try {
                    v50.F((PowerLinkWatchdogService) this.g, false);
                    break;
                } catch (Throwable unused8) {
                }
                String[] strArr2 = v50.a;
                ((PowerLinkWatchdogService) this.g).g.postDelayed(this, hf.c ? 30000L : 3000L);
                return;
        }
    }
}
