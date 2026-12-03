package x;

import android.os.Handler;
import android.os.Looper;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class j60 {
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static volatile boolean b;
    public static volatile boolean c;

    public static boolean a(AccessibilityNodeInfo accessibilityNodeInfo) {
        ArrayList arrayList = new ArrayList();
        String[] strArr = af0.j;
        for (int i = 0; i < 12; i++) {
            arrayList.add(strArr[i].toLowerCase(Locale.ROOT));
        }
        String[] strArr2 = af0.o;
        for (int i2 = 0; i2 < 8; i2++) {
            arrayList.add(strArr2[i2].toLowerCase(Locale.ROOT));
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(accessibilityNodeInfo);
        int i3 = 0;
        while (!arrayDeque.isEmpty()) {
            int i4 = i3 + 1;
            if (i3 >= 300) {
                return false;
            }
            AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) arrayDeque.poll();
            if (accessibilityNodeInfo2.isClickable() && accessibilityNodeInfo2.isEnabled() && accessibilityNodeInfo2.getText() != null && arrayList.contains(accessibilityNodeInfo2.getText().toString().trim().toLowerCase(Locale.ROOT))) {
                return accessibilityNodeInfo2.performAction(16);
            }
            for (int i5 = 0; i5 < accessibilityNodeInfo2.getChildCount(); i5++) {
                AccessibilityNodeInfo child = accessibilityNodeInfo2.getChild(i5);
                if (child != null) {
                    arrayDeque.add(child);
                }
            }
            i3 = i4;
        }
        return false;
    }

    public static boolean b(AccessibilityNodeInfo accessibilityNodeInfo) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(accessibilityNodeInfo);
        int i = 0;
        while (!arrayDeque.isEmpty()) {
            int i2 = i + 1;
            if (i >= 300) {
                return false;
            }
            AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) arrayDeque.poll();
            if (accessibilityNodeInfo2.isCheckable() && !accessibilityNodeInfo2.isChecked() && accessibilityNodeInfo2.isEnabled() && accessibilityNodeInfo2.isVisibleToUser()) {
                AccessibilityNodeInfo parent = accessibilityNodeInfo2;
                for (int i3 = 0; parent != null && i3 < 4; i3++) {
                    if (parent.isClickable() && parent.isEnabled()) {
                        return parent.performAction(16);
                    }
                    parent = parent.getParent();
                }
            }
            for (int i4 = 0; i4 < accessibilityNodeInfo2.getChildCount(); i4++) {
                AccessibilityNodeInfo child = accessibilityNodeInfo2.getChild(i4);
                if (child != null) {
                    arrayDeque.add(child);
                }
            }
            i = i2;
        }
        return false;
    }
}
