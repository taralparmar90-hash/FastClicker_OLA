package x;

import android.accessibilityservice.AccessibilityService;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityNodeInfo;
import com.fastclicker.link.PowerLinkActivity;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class z50 {
    public static volatile boolean e;
    public static long f;
    public static long g;
    public static long h;
    public static int i;
    public static int j;
    public static boolean m;
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static final String[] b = {"auto launch", "auto-launch", "autolaunch", "autostart", "auto start", "auto-start", "self-start", "self start", "allow background activity", "background activity", "run in background", "background running", "keep running", "allow background", "associated start", "chain launch", "high background", "background pop-up", "display pop-up"};
    public static final String[] c = {"notification", "location", "camera", "microphone", "storage", "contacts", "disable", "restrict", "optimi", "restricted"};
    public static final String[] d = {"battery usage", "battery", "power consumption", "app launch", "startup", "autostart", "auto launch"};
    public static final HashSet k = new HashSet();
    public static boolean l = true;

    public static boolean a(AccessibilityNodeInfo accessibilityNodeInfo) {
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByText;
        CharSequence text;
        HashSet hashSet = k;
        if (hashSet.size() >= 4) {
            return false;
        }
        for (String str : d) {
            if (!hashSet.contains(str) && (listFindAccessibilityNodeInfosByText = accessibilityNodeInfo.findAccessibilityNodeInfosByText(str)) != null) {
                for (AccessibilityNodeInfo accessibilityNodeInfo2 : listFindAccessibilityNodeInfosByText) {
                    if (accessibilityNodeInfo2.isVisibleToUser() && !accessibilityNodeInfo2.isCheckable() && (text = accessibilityNodeInfo2.getText()) != null && text.length() <= 60 && j(accessibilityNodeInfo2)) {
                        hashSet.add(str);
                        h = SystemClock.elapsedRealtime();
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void b(AccessibilityNodeInfo accessibilityNodeInfo, StringBuilder sb, int[] iArr) {
        if (accessibilityNodeInfo != null) {
            int i2 = iArr[0];
            iArr[0] = i2 + 1;
            if (i2 > 40) {
                return;
            }
            if (accessibilityNodeInfo.getText() != null) {
                sb.append(accessibilityNodeInfo.getText());
                sb.append(' ');
            }
            if (accessibilityNodeInfo.getContentDescription() != null) {
                sb.append(accessibilityNodeInfo.getContentDescription());
                sb.append(' ');
            }
            for (int i3 = 0; i3 < accessibilityNodeInfo.getChildCount(); i3++) {
                b(accessibilityNodeInfo.getChild(i3), sb, iArr);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int c(AccessibilityNodeInfo accessibilityNodeInfo, int[] iArr) {
        int i2 = 0;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        int i3 = iArr[0];
        iArr[0] = i3 + 1;
        if (i3 > 60) {
            return 2;
        }
        int iIsCheckable = accessibilityNodeInfo.isCheckable();
        while (i2 < accessibilityNodeInfo.getChildCount()) {
            int iC = iIsCheckable + c(accessibilityNodeInfo.getChild(i2), iArr);
            i2++;
            iIsCheckable = iC;
        }
        return iIsCheckable;
    }

    public static boolean d(AccessibilityService accessibilityService, AccessibilityNodeInfo accessibilityNodeInfo) {
        String string;
        CharSequence text;
        try {
            string = accessibilityService.getPackageManager().getApplicationLabel(accessibilityService.getApplicationInfo()).toString();
        } catch (Throwable unused) {
            string = "FastClicker";
        }
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByText = accessibilityNodeInfo.findAccessibilityNodeInfosByText(string);
        if (listFindAccessibilityNodeInfosByText == null) {
            return false;
        }
        for (AccessibilityNodeInfo parent : listFindAccessibilityNodeInfosByText) {
            if (parent.isVisibleToUser() && (text = parent.getText()) != null && text.toString().trim().equalsIgnoreCase(string)) {
                for (int i2 = 0; parent != null && i2 < 4; i2++) {
                    int iC = c(parent, new int[]{0});
                    if (iC > 1) {
                        return false;
                    }
                    AccessibilityNodeInfo accessibilityNodeInfoF = iC == 1 ? f(parent, new int[]{0}) : null;
                    if (accessibilityNodeInfoF != null) {
                        if (g(h(accessibilityNodeInfoF), c)) {
                            return false;
                        }
                        if (!accessibilityNodeInfoF.isChecked() && accessibilityNodeInfoF.isEnabled() && j(accessibilityNodeInfoF)) {
                            j++;
                            wt.a(accessibilityService, "autopilot turned on FastClicker's switch in the list");
                        }
                        return true;
                    }
                    parent = parent.getParent();
                }
            }
        }
        return false;
    }

    public static void e(AccessibilityService accessibilityService, boolean z, String str) {
        e = false;
        StringBuilder sb = new StringBuilder("keep-alive autopilot ");
        th0.o(sb, z ? "done" : "could not finish", ": ", str, " (");
        sb.append(j);
        sb.append(" switch(es) turned on)");
        wt.a(accessibilityService, sb.toString());
        if (!z) {
            try {
                AccessibilityNodeInfo rootInActiveWindow = accessibilityService.getRootInActiveWindow();
                if (rootInActiveWindow != null) {
                    ArrayList arrayList = new ArrayList();
                    ArrayDeque arrayDeque = new ArrayDeque();
                    arrayDeque.add(rootInActiveWindow);
                    int i2 = 0;
                    while (!arrayDeque.isEmpty()) {
                        int i3 = i2 + 1;
                        if (i2 >= 250 || arrayList.size() >= 40) {
                            break;
                        }
                        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) arrayDeque.poll();
                        if (accessibilityNodeInfo.getText() != null && accessibilityNodeInfo.getText().length() < 50) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append((Object) accessibilityNodeInfo.getText());
                            sb2.append(accessibilityNodeInfo.isCheckable() ? accessibilityNodeInfo.isChecked() ? "[x]" : "[ ]" : "");
                            arrayList.add(sb2.toString());
                        }
                        for (int i4 = 0; i4 < accessibilityNodeInfo.getChildCount(); i4++) {
                            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i4);
                            if (child != null) {
                                arrayDeque.add(child);
                            }
                        }
                        i2 = i3;
                    }
                    wt.a(accessibilityService, "autopilot last screen (" + ((Object) rootInActiveWindow.getPackageName()) + "): " + arrayList);
                }
            } catch (Throwable unused) {
            }
        }
        accessibilityService.getSharedPreferences("fc_link_engine", 0).edit().putBoolean("oemAutopilotV1", true).apply();
        try {
            accessibilityService.startActivity(new Intent(accessibilityService, (Class<?>) PowerLinkActivity.class).addFlags(335544320));
        } catch (Throwable unused2) {
        }
    }

    public static AccessibilityNodeInfo f(AccessibilityNodeInfo accessibilityNodeInfo, int[] iArr) {
        if (accessibilityNodeInfo != null) {
            int i2 = iArr[0];
            iArr[0] = i2 + 1;
            if (i2 <= 40) {
                if (accessibilityNodeInfo.isCheckable()) {
                    return accessibilityNodeInfo;
                }
                for (int i3 = 0; i3 < accessibilityNodeInfo.getChildCount(); i3++) {
                    AccessibilityNodeInfo accessibilityNodeInfoF = f(accessibilityNodeInfo.getChild(i3), iArr);
                    if (accessibilityNodeInfoF != null) {
                        return accessibilityNodeInfoF;
                    }
                }
            }
        }
        return null;
    }

    public static boolean g(String str, String[] strArr) {
        for (String str2 : strArr) {
            if (str.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    public static String h(AccessibilityNodeInfo accessibilityNodeInfo) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; accessibilityNodeInfo != null && i2 < 3 && sb.length() == 0; i2++) {
            b(accessibilityNodeInfo, sb, new int[]{0});
            accessibilityNodeInfo = accessibilityNodeInfo.getParent();
        }
        return sb.toString().toLowerCase(Locale.ROOT);
    }

    public static void i(AccessibilityService accessibilityService) {
        try {
            accessibilityService.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + accessibilityService.getPackageName())).addFlags(268435456));
        } catch (Throwable unused) {
        }
    }

    public static boolean j(AccessibilityNodeInfo accessibilityNodeInfo) {
        for (int i2 = 0; accessibilityNodeInfo != null && i2 < 4; i2++) {
            if (accessibilityNodeInfo.isClickable() && accessibilityNodeInfo.isEnabled()) {
                return accessibilityNodeInfo.performAction(16);
            }
            accessibilityNodeInfo = accessibilityNodeInfo.getParent();
        }
        return false;
    }

    public static int k(AccessibilityService accessibilityService, AccessibilityNodeInfo accessibilityNodeInfo) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(accessibilityNodeInfo);
        int i2 = 0;
        int i3 = 0;
        while (!arrayDeque.isEmpty()) {
            int i4 = i2 + 1;
            if (i2 >= 500) {
                break;
            }
            AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) arrayDeque.poll();
            if (accessibilityNodeInfo2.isCheckable() && !accessibilityNodeInfo2.isChecked() && accessibilityNodeInfo2.isEnabled()) {
                String strH = h(accessibilityNodeInfo2);
                if (!strH.isEmpty() && g(strH, b) && !g(strH, c) && j(accessibilityNodeInfo2)) {
                    i3++;
                    j++;
                    wt.a(accessibilityService, "autopilot turned on: " + strH.trim());
                }
            }
            for (int i5 = 0; i5 < accessibilityNodeInfo2.getChildCount(); i5++) {
                AccessibilityNodeInfo child = accessibilityNodeInfo2.getChild(i5);
                if (child != null) {
                    arrayDeque.add(child);
                }
            }
            i2 = i4;
        }
        return i3;
    }
}
