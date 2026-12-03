package x;

import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes.dex */
public final class r80 implements AutoCloseable {
    public final AccessibilityNodeInfo f;
    public final AccessibilityNodeInfo g;
    public final boolean h;
    public final AccessibilityNodeInfo i;
    public final Rect j;
    public final int k;
    public final List l;
    public we0 m;
    public Supplier n;

    public r80(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityNodeInfo accessibilityNodeInfo2, boolean z, AccessibilityNodeInfo accessibilityNodeInfo3, Rect rect, int i, ArrayList arrayList) {
        this.f = accessibilityNodeInfo;
        this.g = accessibilityNodeInfo2;
        this.h = z;
        this.i = accessibilityNodeInfo3;
        this.j = rect;
        this.k = i;
        this.l = arrayList;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f;
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.recycle();
        }
        AccessibilityNodeInfo accessibilityNodeInfo2 = this.g;
        if (accessibilityNodeInfo2 != null) {
            accessibilityNodeInfo2.recycle();
        }
        AccessibilityNodeInfo accessibilityNodeInfo3 = this.i;
        if (accessibilityNodeInfo3 != null) {
            accessibilityNodeInfo3.recycle();
        }
    }
}
