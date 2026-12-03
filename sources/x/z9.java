package x;

import android.accessibilityservice.AccessibilityService;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import com.fastclicker.link.core.LinkWire;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class z9 implements Runnable {
    public final /* synthetic */ int f;
    public final Object g;
    public final Object h;
    public final Object i;

    public /* synthetic */ z9(Serializable serializable, Object obj, Object obj2, int i) {
        this.f = i;
        this.g = serializable;
        this.h = obj;
        this.i = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:182:0x023b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x0185 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0109 A[Catch: all -> 0x023b, TryCatch #8 {all -> 0x023b, blocks: (B:14:0x0056, B:18:0x0063, B:22:0x007a, B:26:0x0083, B:28:0x0098, B:48:0x0104, B:50:0x0109, B:52:0x0117, B:54:0x012a, B:55:0x0150, B:57:0x0158, B:59:0x015c, B:61:0x016f, B:63:0x0182, B:64:0x0185, B:67:0x018c, B:69:0x0194, B:74:0x01a1, B:78:0x01db, B:80:0x01e3, B:33:0x00bd), top: B:173:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0158 A[Catch: all -> 0x023b, TryCatch #8 {all -> 0x023b, blocks: (B:14:0x0056, B:18:0x0063, B:22:0x007a, B:26:0x0083, B:28:0x0098, B:48:0x0104, B:50:0x0109, B:52:0x0117, B:54:0x012a, B:55:0x0150, B:57:0x0158, B:59:0x015c, B:61:0x016f, B:63:0x0182, B:64:0x0185, B:67:0x018c, B:69:0x0194, B:74:0x01a1, B:78:0x01db, B:80:0x01e3, B:33:0x00bd), top: B:173:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x015b  */
    /* JADX WARN: Code duplicated, block: B:61:0x016f A[Catch: all -> 0x023b, TryCatch #8 {all -> 0x023b, blocks: (B:14:0x0056, B:18:0x0063, B:22:0x007a, B:26:0x0083, B:28:0x0098, B:48:0x0104, B:50:0x0109, B:52:0x0117, B:54:0x012a, B:55:0x0150, B:57:0x0158, B:59:0x015c, B:61:0x016f, B:63:0x0182, B:64:0x0185, B:67:0x018c, B:69:0x0194, B:74:0x01a1, B:78:0x01db, B:80:0x01e3, B:33:0x00bd), top: B:173:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0182 A[Catch: all -> 0x023b, TryCatch #8 {all -> 0x023b, blocks: (B:14:0x0056, B:18:0x0063, B:22:0x007a, B:26:0x0083, B:28:0x0098, B:48:0x0104, B:50:0x0109, B:52:0x0117, B:54:0x012a, B:55:0x0150, B:57:0x0158, B:59:0x015c, B:61:0x016f, B:63:0x0182, B:64:0x0185, B:67:0x018c, B:69:0x0194, B:74:0x01a1, B:78:0x01db, B:80:0x01e3, B:33:0x00bd), top: B:173:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x018a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:72:0x019c  */
    /* JADX WARN: Code duplicated, block: B:73:0x019f  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v4 */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        Object objCall;
        boolean zContains;
        int size;
        String str;
        String strA;
        int iIndexOf;
        z9 z9Var = this;
        int i2 = 1;
        switch (z9Var.f) {
            case 0:
                vs vsVar = (vs) z9Var.g;
                Typeface typeface = (Typeface) z9Var.h;
                va0 va0Var = (va0) vsVar.g;
                if (va0Var != null) {
                    va0Var.a0(typeface);
                    return;
                }
                return;
            case 1:
                ((ae) z9Var.g).accept(z9Var.h);
                return;
            case 2:
                try {
                    objCall = ((Callable) z9Var.g).call();
                    break;
                } catch (Exception unused) {
                    objCall = null;
                }
                ((Handler) z9Var.i).post(new z9(z9Var, (ae) z9Var.h, objCall, 1));
                return;
            case LinkWire.F_EXIT /* 3 */:
                List list = (List) z9Var.g;
                bi0 bi0Var = (bi0) z9Var.h;
                if (list.contains(bi0Var)) {
                    list.remove(bi0Var);
                    ((gg) z9Var.i).getClass();
                    th0.a(bi0Var.a, bi0Var.c.J);
                    return;
                }
                return;
            case LinkWire.F_ERROR /* 4 */:
                ((fg) z9Var.g).b();
                if (Log.isLoggable("FragmentManager", 2)) {
                    Objects.toString((bi0) z9Var.h);
                    return;
                }
                return;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                try {
                    ((String[]) z9Var.g)[0] = ((e2) z9Var.h).a("shell:" + ((String) z9Var.i));
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case LinkWire.F_DESTROY /* 6 */:
                try {
                    if (SystemClock.elapsedRealtime() <= k60.c) {
                        try {
                            int[] iArr = (int[]) this.g;
                            i = 0;
                            try {
                                int i3 = iArr[0];
                                iArr[0] = i3 + 1;
                                if (i3 <= 34) {
                                    AccessibilityNodeInfo rootInActiveWindow = ((AccessibilityService) this.h).getRootInActiveWindow();
                                    if (rootInActiveWindow == null) {
                                        k60.a.postDelayed(this, 350L);
                                        return;
                                    }
                                    try {
                                        String[] strArr = k60.b;
                                        int length = strArr.length;
                                        int i4 = 0;
                                        while (true) {
                                            if (i4 >= length) {
                                                int iA = ((yf0) this.i).a(oo0.t1(rootInActiveWindow));
                                                if (iA != 3) {
                                                    oo0.M0(rootInActiveWindow, iA);
                                                    try {
                                                        rootInActiveWindow.recycle();
                                                        break;
                                                    } catch (Throwable unused3) {
                                                    }
                                                    k60.a.postDelayed(this, 420L);
                                                    return;
                                                }
                                                k60.d = false;
                                                k60.b = new String[0];
                                            } else {
                                                List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByText = rootInActiveWindow.findAccessibilityNodeInfosByText(strArr[i4]);
                                                if (listFindAccessibilityNodeInfosByText != null) {
                                                    Iterator<AccessibilityNodeInfo> it = listFindAccessibilityNodeInfosByText.iterator();
                                                    while (true) {
                                                        if (!it.hasNext()) {
                                                            continue;
                                                        } else if (it.next().isVisibleToUser()) {
                                                            k60.d = false;
                                                            k60.b = new String[0];
                                                        }
                                                    }
                                                }
                                                i4++;
                                            }
                                        }
                                        try {
                                            rootInActiveWindow.recycle();
                                            return;
                                        } catch (Throwable unused4) {
                                            return;
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            rootInActiveWindow.recycle();
                                            break;
                                        } catch (Throwable unused5) {
                                        }
                                        throw th;
                                    }
                                    k60.d = i;
                                    k60.b = new String[i];
                                    return;
                                }
                            } catch (Throwable unused6) {
                            }
                        } catch (Throwable unused7) {
                            i = 0;
                        }
                    }
                    k60.d = false;
                    k60.b = new String[0];
                    return;
                } catch (Throwable unused8) {
                }
                break;
            case 7:
                Object obj = z9Var.h;
                ArrayList arrayList = new ArrayList();
                StringBuilder sb = new StringBuilder("guard started for ");
                Object obj2 = z9Var.g;
                sb.append((String) obj2);
                vt.b(sb.toString());
                long j = 0;
                long j2 = 0;
                long jMin = 0;
                long j3 = 0;
                long j4 = 0;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                boolean zContains2 = false;
                while (true) {
                    try {
                        Thread.sleep(4000L);
                        i5 += i2;
                        try {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            int i8 = jCurrentTimeMillis >= j2 ? i2 : 0;
                            String strA2 = vt.a(vt.H((String) obj2, (String) obj, (String) z9Var.i, i5 % 15 == i2 ? i2 : 0, i5 % 8 == i2 ? i2 : 0, i8));
                            if (strA2.contains("ADDED")) {
                                i6++;
                                vt.b("Accessibility was off or missing: put back (" + i6 + " in a row)");
                                if (i6 < 4) {
                                    if (i5 % 5 == 2 && !(zContains2 = vt.a("p=$(cat /data/local/tmp/fc_revive_wd.pid 2>/dev/null); if [ -n \"$p\" ] && grep -q FC_REVIVE_WD /proc/$p/cmdline 2>/dev/null; then echo LOOP; fi").contains("LOOP")) && (iIndexOf = (strA = vt.a(LinkWire.permissionKeeper((String) obj2))).indexOf("PERM_FIXED")) >= 0) {
                                        vt.b("a permission had been turned off, put back:" + strA.substring(iIndexOf + 10).trim().replace('\n', ' '));
                                    }
                                    if (strA2.contains("DEAD")) {
                                        i7++;
                                    } else {
                                        i7 = 0;
                                    }
                                    strA2.contains("STALE");
                                    zContains = strA2.contains("CRASHED");
                                    for (size = arrayList.size() - 1; size >= 0; size--) {
                                        if (jCurrentTimeMillis - ((Long) arrayList.get(size)).longValue() > 3600000) {
                                            arrayList.remove(size);
                                        }
                                    }
                                    if (zContains && !zContains2 && arrayList.size() < 12 && jCurrentTimeMillis - j3 > 60000) {
                                        if (zContains) {
                                            str = "Accessibility was listed but dead (crashed): switched off and on";
                                        } else {
                                            str = "Accessibility went silent: switched off and on";
                                        }
                                        vt.b(str);
                                        String str2 = (String) obj;
                                        vt.a("e=$(settings get secure enabled_accessibility_services 2>/dev/null); n=$(echo \"$e\" | sed \"s#" + str2 + "##g; s#::#:#g; s#^:##; s#:\\$##\"); settings put secure enabled_accessibility_services \"$n\"; sleep 1; case \"$n\" in \"\"|null) settings put secure enabled_accessibility_services " + str2 + " ;; *) settings put secure enabled_accessibility_services \"$n:" + str2 + "\" ;; esac; settings put secure accessibility_enabled 1");
                                        arrayList.add(Long.valueOf(jCurrentTimeMillis));
                                        j3 = jCurrentTimeMillis;
                                    }
                                    if (i7 < 2 && !zContains2 && jCurrentTimeMillis - j4 > 20000) {
                                        String strA3 = vt.a("dumpsys activity exit-info " + ((String) obj2) + " 2>/dev/null | grep reason= | head -2 | cut -c1-230");
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append("the app process is gone, waking it. Last exits: ");
                                        sb2.append(strA3.trim().replace("\n", " | "));
                                        vt.b(sb2.toString());
                                        vt.a("am broadcast --include-stopped-packages -a android.intent.action.USER_PRESENT -n " + ((String) obj2) + "/com.fastclicker.BootReceiver >/dev/null 2>&1");
                                        j4 = jCurrentTimeMillis;
                                    }
                                } else {
                                    jMin = jMin == j ? 60000L : Math.min(jMin * 2, 600000L);
                                    j2 = jCurrentTimeMillis + jMin;
                                    try {
                                        vt.b("the phone keeps taking it away at once: pausing " + (jMin / 1000) + " s (a phone protection may be doing it; nothing is forced)");
                                        i6 = 0;
                                        if (i5 % 5 == 2) {
                                            vt.b("a permission had been turned off, put back:" + strA.substring(iIndexOf + 10).trim().replace('\n', ' '));
                                        }
                                        if (strA2.contains("DEAD")) {
                                            i7++;
                                        } else {
                                            i7 = 0;
                                        }
                                        strA2.contains("STALE");
                                        zContains = strA2.contains("CRASHED");
                                        while (size >= 0) {
                                            if (jCurrentTimeMillis - ((Long) arrayList.get(size)).longValue() > 3600000) {
                                                arrayList.remove(size);
                                            }
                                        }
                                        if (zContains) {
                                            if (zContains) {
                                                str = "Accessibility was listed but dead (crashed): switched off and on";
                                            } else {
                                                str = "Accessibility went silent: switched off and on";
                                            }
                                            vt.b(str);
                                            String str3 = (String) obj;
                                            vt.a("e=$(settings get secure enabled_accessibility_services 2>/dev/null); n=$(echo \"$e\" | sed \"s#" + str3 + "##g; s#::#:#g; s#^:##; s#:\\$##\"); settings put secure enabled_accessibility_services \"$n\"; sleep 1; case \"$n\" in \"\"|null) settings put secure enabled_accessibility_services " + str3 + " ;; *) settings put secure enabled_accessibility_services \"$n:" + str3 + "\" ;; esac; settings put secure accessibility_enabled 1");
                                            arrayList.add(Long.valueOf(jCurrentTimeMillis));
                                            j3 = jCurrentTimeMillis;
                                        }
                                        if (i7 < 2) {
                                        }
                                    } catch (Throwable unused9) {
                                        i6 = 0;
                                    }
                                }
                            } else if (i8 == 0) {
                                if (i5 % 5 == 2) {
                                    vt.b("a permission had been turned off, put back:" + strA.substring(iIndexOf + 10).trim().replace('\n', ' '));
                                }
                                if (strA2.contains("DEAD")) {
                                    i7++;
                                } else {
                                    i7 = 0;
                                }
                                strA2.contains("STALE");
                                zContains = strA2.contains("CRASHED");
                                while (size >= 0) {
                                    if (jCurrentTimeMillis - ((Long) arrayList.get(size)).longValue() > 3600000) {
                                        arrayList.remove(size);
                                    }
                                }
                                if (zContains) {
                                    if (zContains) {
                                        str = "Accessibility was listed but dead (crashed): switched off and on";
                                    } else {
                                        str = "Accessibility went silent: switched off and on";
                                    }
                                    vt.b(str);
                                    String str4 = (String) obj;
                                    vt.a("e=$(settings get secure enabled_accessibility_services 2>/dev/null); n=$(echo \"$e\" | sed \"s#" + str4 + "##g; s#::#:#g; s#^:##; s#:\\$##\"); settings put secure enabled_accessibility_services \"$n\"; sleep 1; case \"$n\" in \"\"|null) settings put secure enabled_accessibility_services " + str4 + " ;; *) settings put secure enabled_accessibility_services \"$n:" + str4 + "\" ;; esac; settings put secure accessibility_enabled 1");
                                    arrayList.add(Long.valueOf(jCurrentTimeMillis));
                                    j3 = jCurrentTimeMillis;
                                }
                                if (i7 < 2) {
                                }
                            } else {
                                if (jMin != 0 && jCurrentTimeMillis - j2 > 120000) {
                                    jMin = 0;
                                }
                                i6 = 0;
                                if (i5 % 5 == 2) {
                                    vt.b("a permission had been turned off, put back:" + strA.substring(iIndexOf + 10).trim().replace('\n', ' '));
                                }
                                if (strA2.contains("DEAD")) {
                                    i7++;
                                } else {
                                    i7 = 0;
                                }
                                strA2.contains("STALE");
                                zContains = strA2.contains("CRASHED");
                                while (size >= 0) {
                                    if (jCurrentTimeMillis - ((Long) arrayList.get(size)).longValue() > 3600000) {
                                        arrayList.remove(size);
                                    }
                                }
                                if (zContains) {
                                    if (zContains) {
                                        str = "Accessibility was listed but dead (crashed): switched off and on";
                                    } else {
                                        str = "Accessibility went silent: switched off and on";
                                    }
                                    vt.b(str);
                                    String str5 = (String) obj;
                                    vt.a("e=$(settings get secure enabled_accessibility_services 2>/dev/null); n=$(echo \"$e\" | sed \"s#" + str5 + "##g; s#::#:#g; s#^:##; s#:\\$##\"); settings put secure enabled_accessibility_services \"$n\"; sleep 1; case \"$n\" in \"\"|null) settings put secure enabled_accessibility_services " + str5 + " ;; *) settings put secure enabled_accessibility_services \"$n:" + str5 + "\" ;; esac; settings put secure accessibility_enabled 1");
                                    arrayList.add(Long.valueOf(jCurrentTimeMillis));
                                    j3 = jCurrentTimeMillis;
                                }
                                if (i7 < 2) {
                                }
                            }
                        } catch (Throwable unused10) {
                        }
                        z9Var = this;
                        i2 = 1;
                        j = 0;
                    } catch (InterruptedException unused11) {
                        return;
                    }
                }
                break;
            case 8:
                if (((View) z9Var.h) != null) {
                    ((xp) z9Var.i).getClass();
                    return;
                }
                return;
            default:
                ((a8) z9Var.i).h((View) z9Var.g, (FrameLayout) z9Var.h);
                return;
        }
    }

    public /* synthetic */ z9(Object obj, Object obj2, Object obj3, int i) {
        this.f = i;
        this.i = obj;
        this.g = obj2;
        this.h = obj3;
    }
}
