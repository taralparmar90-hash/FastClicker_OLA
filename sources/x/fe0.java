package x;

import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;
import com.fastclicker.RideAutoAcceptService;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class fe0 implements ym0 {
    public final boolean f;
    public final Object g;
    public final Object h;
    public final Object i;

    public fe0(RideAutoAcceptService rideAutoAcceptService, ArrayList arrayList, AccessibilityNodeInfo accessibilityNodeInfo, boolean z) {
        this.i = rideAutoAcceptService;
        this.g = arrayList;
        this.h = accessibilityNodeInfo;
        this.f = z;
    }

    @Override // x.ym0
    public final void a(Object obj) {
        ((AccessibilityNodeInfo) obj).recycle();
    }

    @Override // x.ym0
    public final int b(Object obj) {
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
        Object obj2 = this.h;
        Object obj3 = this.g;
        Object obj4 = this.i;
        Objects.requireNonNull(accessibilityNodeInfo);
        CharSequence charSequenceW0 = oo0.W0(new lc0(24, accessibilityNodeInfo));
        CharSequence charSequenceW1 = oo0.W0(new lc0(25, accessibilityNodeInfo));
        boolean z = (charSequenceW0 != null && charSequenceW0.length() > 0) || (charSequenceW1 != null && charSequenceW1.length() > 0);
        try {
            if (((List) obj3) != null && z && accessibilityNodeInfo.isVisibleToUser()) {
                CharSequence packageName = ((AccessibilityNodeInfo) obj2).getPackageName();
                RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
                ((RideAutoAcceptService) obj4).getClass();
                if (RideAutoAcceptService.L7(accessibilityNodeInfo, packageName)) {
                    ((RideAutoAcceptService) obj4).getClass();
                    Rect rectA2 = RideAutoAcceptService.a2(accessibilityNodeInfo);
                    ((RideAutoAcceptService) obj4).getClass();
                    RideAutoAcceptService.p((List) obj3, charSequenceW0, rectA2);
                    ((RideAutoAcceptService) obj4).getClass();
                    RideAutoAcceptService.p((List) obj3, charSequenceW1, rectA2);
                }
            }
        } catch (RuntimeException unused) {
        }
        int iS = va0.s(charSequenceW0, charSequenceW1);
        if (iS < 0) {
            RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
            ((RideAutoAcceptService) obj4).getClass();
            if (RideAutoAcceptService.P2(accessibilityNodeInfo)) {
                iS = 3;
            }
        }
        if (iS < 0) {
            return -1;
        }
        AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj2;
        RideAutoAcceptService rideAutoAcceptService3 = RideAutoAcceptService.O4;
        boolean z2 = this.f;
        if (!((RideAutoAcceptService) obj4).B7(accessibilityNodeInfo, accessibilityNodeInfo2, z2) || !RideAutoAcceptService.A7(accessibilityNodeInfo, accessibilityNodeInfo2, z2)) {
            iS = -1;
        }
        return iS;
    }

    @Override // x.ym0
    public final int d(Object obj) {
        return ((AccessibilityNodeInfo) obj).getWindowId();
    }

    @Override // x.ym0
    public final void e(RuntimeException runtimeException) {
    }

    @Override // x.ym0
    public final AccessibilityNodeInfo g(Object obj) {
        return AccessibilityNodeInfo.obtain((AccessibilityNodeInfo) obj);
    }

    @Override // x.ym0
    public final void i() {
    }

    @Override // x.ym0
    public final List j(int i, Object obj) {
        RideAutoAcceptService rideAutoAcceptService = (RideAutoAcceptService) this.i;
        RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
        return rideAutoAcceptService.D7(i, (AccessibilityNodeInfo) obj);
    }
}
