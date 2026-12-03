package x;

import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;
import com.fastclicker.RideAutoAcceptService;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f20 implements Predicate {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ AccessibilityNodeInfo b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ f20(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityNodeInfo[] accessibilityNodeInfoArr, AccessibilityNodeInfo[] accessibilityNodeInfoArr2) {
        this.b = accessibilityNodeInfo;
        this.c = accessibilityNodeInfoArr;
        this.d = accessibilityNodeInfoArr2;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.a;
        AccessibilityNodeInfo accessibilityNodeInfo = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (i) {
            case 0:
                AccessibilityNodeInfo[] accessibilityNodeInfoArr = (AccessibilityNodeInfo[]) obj3;
                AccessibilityNodeInfo[] accessibilityNodeInfoArr2 = (AccessibilityNodeInfo[]) obj2;
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                if (!accessibilityNodeInfo2.isVisibleToUser()) {
                    return false;
                }
                if (accessibilityNodeInfo != null && accessibilityNodeInfo2.equals(accessibilityNodeInfo)) {
                    return false;
                }
                String strA = m20.a(accessibilityNodeInfo2);
                boolean z = !b20.c(strA).isEmpty();
                if ((!z && !b20.b(strA)) || m20.b(accessibilityNodeInfo2).isEmpty()) {
                    return false;
                }
                if (z && accessibilityNodeInfo2.isEnabled()) {
                    accessibilityNodeInfoArr[0] = AccessibilityNodeInfo.obtain(accessibilityNodeInfo2);
                    return true;
                }
                if (accessibilityNodeInfoArr2[0] != null) {
                    return false;
                }
                accessibilityNodeInfoArr2[0] = AccessibilityNodeInfo.obtain(accessibilityNodeInfo2);
                return false;
            default:
                c5 c5Var = (c5) obj2;
                AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) obj;
                RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
                ((RideAutoAcceptService) obj3).getClass();
                if (c5Var != null && accessibilityNodeInfo3 != accessibilityNodeInfo) {
                    if (accessibilityNodeInfo3.getWindowId() != c5Var.b) {
                        return false;
                    }
                    Rect rectA2 = RideAutoAcceptService.a2(accessibilityNodeInfo3);
                    if (!rectA2.isEmpty() && !Rect.intersects((Rect) c5Var.e, rectA2)) {
                        return false;
                    }
                }
                return true;
        }
    }

    public /* synthetic */ f20(RideAutoAcceptService rideAutoAcceptService, c5 c5Var, AccessibilityNodeInfo accessibilityNodeInfo) {
        this.c = rideAutoAcceptService;
        this.d = c5Var;
        this.b = accessibilityNodeInfo;
    }
}
