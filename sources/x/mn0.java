package x;

import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class mn0 implements AutoCloseable {
    public final AccessibilityNodeInfo f;
    public final AccessibilityNodeInfo g;
    public final Rect h;
    public final List i;

    public mn0(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityNodeInfo accessibilityNodeInfo2, Rect rect, Rect rect2, List list) {
        this.f = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
        this.g = AccessibilityNodeInfo.obtain(accessibilityNodeInfo2);
        new Rect(rect);
        this.h = new Rect(rect2);
        this.i = Collections.unmodifiableList(list);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f.recycle();
        this.g.recycle();
    }
}
