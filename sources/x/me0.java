package x;

import android.os.Build;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes.dex */
public final class me0 implements jn0 {
    public final /* synthetic */ AccessibilityEvent f;

    public me0(AccessibilityEvent accessibilityEvent) {
        this.f = accessibilityEvent;
    }

    @Override // x.jn0
    public final AccessibilityNodeInfo c() {
        return this.f.getSource();
    }

    @Override // x.jn0
    public final AccessibilityNodeInfo h() {
        AccessibilityEvent accessibilityEvent = this.f;
        accessibilityEvent.getWindowId();
        return Build.VERSION.SDK_INT >= 33 ? accessibilityEvent.getSource(0) : accessibilityEvent.getSource();
    }
}
