package x;

import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class z70 implements AutoCloseable {
    public final AccessibilityNodeInfo f;
    public final AccessibilityNodeInfo g;
    public final Rect h;
    public AccessibilityNodeInfo i;
    public final y70 j;
    public final HashMap k;
    public final /* synthetic */ a80 l;

    public z70(a80 a80Var, AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityNodeInfo accessibilityNodeInfo2, Rect rect) {
        this.l = a80Var;
        y70 y70Var = (y70) a80Var.b.get();
        this.j = y70Var;
        this.k = y70Var == null ? new HashMap() : y70Var.i;
        this.f = accessibilityNodeInfo;
        this.g = accessibilityNodeInfo2;
        this.h = rect;
    }

    public final we0 a() throws Throwable {
        AccessibilityNodeInfo accessibilityNodeInfo = this.i;
        if (accessibilityNodeInfo == null) {
            return null;
        }
        HashMap map = this.k;
        boolean z = map instanceof d80;
        a80 a80Var = this.l;
        if (!z) {
            return a80Var.a.T0(accessibilityNodeInfo, map);
        }
        d80 d80Var = (d80) map;
        we0 we0Var = (we0) d80Var.i.get(accessibilityNodeInfo);
        if (we0Var != null) {
            return we0Var;
        }
        we0 we0VarT0 = a80Var.a.T0(this.i, map);
        if (we0VarT0 != null) {
            AccessibilityNodeInfo accessibilityNodeInfo2 = this.i;
            HashMap map2 = d80Var.i;
            if (!map2.containsKey(accessibilityNodeInfo2)) {
                map2.put(AccessibilityNodeInfo.obtain(accessibilityNodeInfo2), we0VarT0);
            }
        }
        return we0VarT0;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.j == null) {
            HashMap map = this.k;
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                ((AccessibilityNodeInfo) it.next()).recycle();
            }
            map.clear();
        }
        AccessibilityNodeInfo accessibilityNodeInfo = this.f;
        AccessibilityNodeInfo accessibilityNodeInfo2 = this.g;
        if (accessibilityNodeInfo2 != null && accessibilityNodeInfo2 != accessibilityNodeInfo) {
            accessibilityNodeInfo2.recycle();
        }
        AccessibilityNodeInfo accessibilityNodeInfo3 = this.i;
        if (accessibilityNodeInfo3 == null || accessibilityNodeInfo3 == accessibilityNodeInfo2 || accessibilityNodeInfo3 == accessibilityNodeInfo) {
            return;
        }
        accessibilityNodeInfo3.recycle();
    }
}
