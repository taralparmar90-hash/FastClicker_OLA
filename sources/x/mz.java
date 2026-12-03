package x;

import android.view.accessibility.AccessibilityNodeInfo;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class mz {
    public static final AtomicBoolean a = new AtomicBoolean(false);

    public static AccessibilityNodeInfo a(AccessibilityNodeInfo accessibilityNodeInfo) {
        AccessibilityNodeInfo parent;
        if (accessibilityNodeInfo == null) {
            return null;
        }
        if (accessibilityNodeInfo.isClickable()) {
            return accessibilityNodeInfo;
        }
        int i = 0;
        AccessibilityNodeInfo accessibilityNodeInfo2 = accessibilityNodeInfo;
        while (i < 6 && (parent = accessibilityNodeInfo2.getParent()) != null) {
            if (accessibilityNodeInfo2 != accessibilityNodeInfo) {
                accessibilityNodeInfo2.recycle();
            }
            if (parent.isClickable()) {
                return parent;
            }
            i++;
            accessibilityNodeInfo2 = parent;
        }
        if (accessibilityNodeInfo2 != accessibilityNodeInfo) {
            accessibilityNodeInfo2.recycle();
        }
        return accessibilityNodeInfo;
    }
}
