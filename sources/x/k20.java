package x;

import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class k20 implements AutoCloseable {
    public final AccessibilityNodeInfo f;
    public final Rect g;
    public final Rect h;
    public final int i;
    public final boolean j;
    public final List k;
    public final List l;
    public final List m;
    public final List n;
    public final List o;
    public final List p;

    public k20(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect, boolean z, boolean z2, ArrayList arrayList, List list, List list2, List list3, List list4, List list5) {
        this.f = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
        this.g = m20.b(accessibilityNodeInfo);
        this.h = new Rect(rect);
        this.i = accessibilityNodeInfo.getWindowId();
        this.j = z;
        this.k = Collections.unmodifiableList(arrayList);
        this.l = Collections.unmodifiableList(list);
        this.m = Collections.unmodifiableList(list2);
        this.n = Collections.unmodifiableList(list3);
        this.o = Collections.unmodifiableList(list4);
        this.p = Collections.unmodifiableList(list5);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f.recycle();
    }
}
