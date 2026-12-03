package x;

import android.accessibilityservice.AccessibilityService;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.fastclicker.link.PowerLinkPairingService;
import java.io.Serializable;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class h60 {
    public static final Pattern a = Pattern.compile("(?:\\d{1,3}\\.){3}\\d{1,3}:(\\d{4,5})");
    public static final Pattern b = Pattern.compile("^\\d{6}$");
    public static final long[] c = {250, 700, 1400, 2500, 4000, 6000};
    public static final Handler d = new Handler(Looper.getMainLooper());
    public static volatile long e;
    public static volatile boolean f;

    public static boolean a(AccessibilityNodeInfo accessibilityNodeInfo) {
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByText = accessibilityNodeInfo.findAccessibilityNodeInfosByText("always allow");
        if (listFindAccessibilityNodeInfosByText == null || listFindAccessibilityNodeInfosByText.isEmpty()) {
            return true;
        }
        for (AccessibilityNodeInfo accessibilityNodeInfo2 : listFindAccessibilityNodeInfosByText) {
            AccessibilityNodeInfo parent = null;
            AccessibilityNodeInfo parent2 = accessibilityNodeInfo2;
            for (int i = 0; parent2 != null && i < 4 && parent == null; i++) {
                if (parent2.isCheckable()) {
                    parent = parent2;
                }
                parent2 = parent2.getParent();
            }
            if (parent == null && accessibilityNodeInfo2.getParent() != null) {
                AccessibilityNodeInfo parent3 = accessibilityNodeInfo2.getParent();
                for (int i2 = 0; i2 < parent3.getChildCount() && parent == null; i2++) {
                    AccessibilityNodeInfo child = parent3.getChild(i2);
                    if (child != null && child.isCheckable()) {
                        parent = child;
                    }
                }
            }
            if (parent != null && !parent.isChecked()) {
                for (int i3 = 0; parent != null && i3 < 3; i3++) {
                    if (parent.isClickable() && parent.isEnabled()) {
                        parent.performAction(16);
                        break;
                    }
                    parent = parent.getParent();
                }
                return false;
            }
        }
        return true;
    }

    public static boolean b(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByText = accessibilityNodeInfo.findAccessibilityNodeInfosByText(str);
        if (listFindAccessibilityNodeInfosByText == null) {
            return false;
        }
        for (AccessibilityNodeInfo parent : listFindAccessibilityNodeInfosByText) {
            CharSequence text = parent.getText();
            if (text != null && str.equalsIgnoreCase(text.toString().trim()) && parent.isEnabled()) {
                for (int i = 0; parent != null && i < 3; i++) {
                    if (parent.isClickable()) {
                        return parent.performAction(16);
                    }
                    parent = parent.getParent();
                }
            }
        }
        return false;
    }

    public static boolean c(AccessibilityEvent accessibilityEvent) {
        StringBuilder sb = new StringBuilder();
        List<CharSequence> text = accessibilityEvent.getText();
        if (text != null) {
            for (CharSequence charSequence : text) {
                if (charSequence != null) {
                    sb.append(charSequence);
                    sb.append(' ');
                }
            }
        }
        if (accessibilityEvent.getContentDescription() != null) {
            sb.append(accessibilityEvent.getContentDescription());
        }
        String lowerCase = sb.toString().toLowerCase(Locale.ROOT);
        return lowerCase.contains("pair with device") || lowerCase.contains("pairing code") || lowerCase.contains("pair device");
    }

    /* JADX WARN: Type inference failed for: r0v26, types: [int[], java.io.Serializable] */
    public static void d(AccessibilityService accessibilityService, AccessibilityEvent accessibilityEvent) {
        int i = 1;
        int i2 = 0;
        if (!k60.d && k60.b.length != 0 && SystemClock.elapsedRealtime() <= k60.c) {
            k60.d = true;
            k60.a.postDelayed(new z9((Serializable) new int[]{0}, (Object) accessibilityService, (Object) new yf0(), 6), 500L);
        }
        v50.k(accessibilityService, c(accessibilityEvent));
        if (Build.VERSION.SDK_INT < 30 || f) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        List<CharSequence> text = accessibilityEvent.getText();
        if (text != null) {
            for (CharSequence charSequence : text) {
                if (charSequence != null) {
                    sb.append(charSequence);
                    sb.append(' ');
                }
            }
        }
        if (accessibilityEvent.getContentDescription() != null) {
            sb.append(accessibilityEvent.getContentDescription());
        }
        String lowerCase = sb.toString().toLowerCase(Locale.ROOT);
        String[] strArr = af0.h;
        for (int i3 = 0; i3 < 12; i3++) {
            String lowerCase2 = strArr[i3].replace("?", "").trim().toLowerCase(Locale.ROOT);
            if (!lowerCase2.isEmpty() && lowerCase.contains(lowerCase2)) {
                if (v50.H != 3 && !h50.d && !v50.S()) {
                    break;
                }
                d.postDelayed(new g60(accessibilityService, new int[]{0}, i), 250L);
                return;
            }
        }
        if (v50.s(accessibilityService) && v50.S()) {
            StringBuilder sb2 = new StringBuilder();
            List<CharSequence> text2 = accessibilityEvent.getText();
            if (text2 != null) {
                for (CharSequence charSequence2 : text2) {
                    if (charSequence2 != null) {
                        sb2.append(charSequence2);
                        sb2.append(' ');
                    }
                }
            }
            String lowerCase3 = sb2.toString().toLowerCase(Locale.ROOT);
            if (lowerCase3.contains("wireless debugging on this network") || lowerCase3.contains("allow wireless debugging")) {
                d.postDelayed(new g60(accessibilityService, new int[]{0}, 2), 300L);
                return;
            }
        }
        if (hf.c) {
            return;
        }
        if ((!v50.s(accessibilityService) || h50.d || PowerLinkPairingService.m) && c(accessibilityEvent)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - e < 4000) {
                return;
            }
            e = jElapsedRealtime;
            f = true;
            d.postDelayed(new g60(accessibilityService, new int[]{0}, i2), c[0]);
        }
    }

    public static void e(AccessibilityNodeInfo accessibilityNodeInfo, String[] strArr, int[] iArr) {
        int i = iArr[0];
        iArr[0] = i + 1;
        if (i <= 250) {
            if (strArr[0] == null || strArr[1] == null) {
                CharSequence text = accessibilityNodeInfo.getText();
                if (text != null) {
                    String strTrim = text.toString().trim();
                    Matcher matcher = a.matcher(strTrim);
                    if (strArr[0] == null && matcher.find()) {
                        strArr[0] = matcher.group(1);
                    }
                    String strReplace = strTrim.replace(" ", "").replace(" ", "");
                    if (strArr[1] == null && b.matcher(strReplace).matches()) {
                        strArr[1] = strReplace;
                    }
                }
                for (int i2 = 0; i2 < accessibilityNodeInfo.getChildCount(); i2++) {
                    AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i2);
                    if (child != null) {
                        e(child, strArr, iArr);
                        try {
                            child.recycle();
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
        }
    }
}
