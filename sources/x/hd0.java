package x;

import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;
import com.fastclicker.RideAutoAcceptService;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hd0 implements Predicate {
    public final /* synthetic */ int a;
    public final /* synthetic */ RideAutoAcceptService b;
    public final /* synthetic */ AccessibilityNodeInfo c;
    public final /* synthetic */ c5 d;
    public final /* synthetic */ Rect e;
    public final /* synthetic */ AccessibilityNodeInfo[] f;

    public /* synthetic */ hd0(RideAutoAcceptService rideAutoAcceptService, AccessibilityNodeInfo accessibilityNodeInfo, c5 c5Var, Rect rect, AccessibilityNodeInfo[] accessibilityNodeInfoArr, int i) {
        this.a = i;
        this.b = rideAutoAcceptService;
        this.c = accessibilityNodeInfo;
        this.d = c5Var;
        this.e = rect;
        this.f = accessibilityNodeInfoArr;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.a;
        AccessibilityNodeInfo[] accessibilityNodeInfoArr = this.f;
        Rect rect = this.e;
        c5 c5Var = this.d;
        AccessibilityNodeInfo accessibilityNodeInfo = this.c;
        RideAutoAcceptService rideAutoAcceptService = this.b;
        switch (i) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                rideAutoAcceptService.getClass();
                if (!RideAutoAcceptService.a4(accessibilityNodeInfo, accessibilityNodeInfo2, c5Var, rect)) {
                    return false;
                }
                accessibilityNodeInfoArr[0] = AccessibilityNodeInfo.obtain(accessibilityNodeInfo2);
                return true;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) obj;
                RideAutoAcceptService rideAutoAcceptService3 = RideAutoAcceptService.O4;
                if (accessibilityNodeInfo3 != accessibilityNodeInfo) {
                    rideAutoAcceptService.getClass();
                    if (RideAutoAcceptService.a4(accessibilityNodeInfo, accessibilityNodeInfo3, c5Var, rect)) {
                        accessibilityNodeInfoArr[0] = AccessibilityNodeInfo.obtain(accessibilityNodeInfo3);
                        return true;
                    }
                } else {
                    rideAutoAcceptService.getClass();
                }
                return false;
        }
    }
}
