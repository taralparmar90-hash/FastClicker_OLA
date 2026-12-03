package x;

import android.view.accessibility.AccessibilityNodeInfo;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e20 implements Predicate {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;

    public /* synthetic */ e20(int i, int i2) {
        this.a = i2;
        this.b = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.a;
        int i2 = this.b;
        switch (i) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                return m20.k(accessibilityNodeInfo) && accessibilityNodeInfo.getWindowId() == i2;
            case 1:
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                return m20.k(accessibilityNodeInfo2) && accessibilityNodeInfo2.getWindowId() == i2;
            case 2:
                AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) obj;
                return m20.k(accessibilityNodeInfo3) && accessibilityNodeInfo3.getWindowId() == i2;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo4 = (AccessibilityNodeInfo) obj;
                return m20.k(accessibilityNodeInfo4) && accessibilityNodeInfo4.getWindowId() == i2;
        }
    }
}
