package x;

import android.graphics.Rect;
import android.os.Build;
import android.os.Parcelable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ge0 implements jn0, ym0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ RideAutoAcceptService g;

    public /* synthetic */ ge0(RideAutoAcceptService rideAutoAcceptService, int i) {
        this.f = i;
        this.g = rideAutoAcceptService;
    }

    @Override // x.jn0, x.ym0
    public final void a(Object obj) {
        switch (this.f) {
            case 0:
                n((AccessibilityNodeInfo) obj);
                break;
            case 1:
                n((AccessibilityNodeInfo) obj);
                break;
            case 2:
                n((AccessibilityNodeInfo) obj);
                break;
            case LinkWire.F_EXIT /* 3 */:
                ((AccessibilityWindowInfo) obj).recycle();
                break;
            default:
                n((AccessibilityNodeInfo) obj);
                break;
        }
    }

    @Override // x.ym0
    public final int b(Object obj) {
        return va0.N(((AccessibilityNodeInfo) obj).getPackageName()) ? 0 : -1;
    }

    @Override // x.jn0
    public final AccessibilityNodeInfo c() {
        return this.g.getRootInActiveWindow();
    }

    @Override // x.ym0
    public final int d(Object obj) {
        int i = this.f;
        switch (i) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                switch (i) {
                    case 0:
                        return accessibilityNodeInfo.getWindowId();
                    case 1:
                        return accessibilityNodeInfo.getWindowId();
                    default:
                        return accessibilityNodeInfo.getWindowId();
                }
            case 1:
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                switch (i) {
                    case 0:
                        return accessibilityNodeInfo2.getWindowId();
                    case 1:
                        return accessibilityNodeInfo2.getWindowId();
                    default:
                        return accessibilityNodeInfo2.getWindowId();
                }
            default:
                AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) obj;
                switch (i) {
                    case 0:
                        return accessibilityNodeInfo3.getWindowId();
                    case 1:
                        return accessibilityNodeInfo3.getWindowId();
                    default:
                        return accessibilityNodeInfo3.getWindowId();
                }
        }
    }

    @Override // x.jn0
    public final boolean f(Object obj) {
        return RideAutoAcceptService.h(this.g, (AccessibilityNodeInfo) obj);
    }

    @Override // x.ym0
    public final AccessibilityNodeInfo g(Object obj) {
        int i = this.f;
        switch (i) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                switch (i) {
                    case 0:
                        return AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
                    case 1:
                        return AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
                    default:
                        return AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
                }
            case 1:
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                switch (i) {
                    case 0:
                        return AccessibilityNodeInfo.obtain(accessibilityNodeInfo2);
                    case 1:
                        return AccessibilityNodeInfo.obtain(accessibilityNodeInfo2);
                    default:
                        return AccessibilityNodeInfo.obtain(accessibilityNodeInfo2);
                }
            default:
                AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) obj;
                switch (i) {
                    case 0:
                        return AccessibilityNodeInfo.obtain(accessibilityNodeInfo3);
                    case 1:
                        return AccessibilityNodeInfo.obtain(accessibilityNodeInfo3);
                    default:
                        return AccessibilityNodeInfo.obtain(accessibilityNodeInfo3);
                }
        }
    }

    @Override // x.jn0
    public final AccessibilityNodeInfo h() {
        int i = Build.VERSION.SDK_INT;
        RideAutoAcceptService rideAutoAcceptService = this.g;
        return i >= 33 ? rideAutoAcceptService.getRootInActiveWindow(0) : rideAutoAcceptService.getRootInActiveWindow();
    }

    @Override // x.ym0
    public final List j(int i, Object obj) {
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
        if (!oo0.b0(accessibilityNodeInfo.getPackageName())) {
            return Collections.emptyList();
        }
        RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
        return this.g.D7(i, accessibilityNodeInfo);
    }

    public final on0 k(Parcelable parcelable) {
        RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
        this.g.getClass();
        Rect rectA2 = RideAutoAcceptService.a2((AccessibilityNodeInfo) parcelable);
        return new on0(rectA2.left, rectA2.top, rectA2.right, rectA2.bottom);
    }

    public final CharSequence l(Parcelable parcelable) {
        int i = this.f;
        switch (i) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) parcelable;
                switch (i) {
                    case 0:
                        return accessibilityNodeInfo.getPackageName();
                    default:
                        return accessibilityNodeInfo.getPackageName();
                }
            default:
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) parcelable;
                switch (i) {
                    case 0:
                        return accessibilityNodeInfo2.getPackageName();
                    default:
                        return accessibilityNodeInfo2.getPackageName();
                }
        }
    }

    public final Parcelable m(Object obj) {
        RideAutoAcceptService rideAutoAcceptService = this.g;
        int i = this.f;
        switch (i) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                switch (i) {
                    case 0:
                        return accessibilityNodeInfo.getParent();
                    default:
                        RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                        if (rideAutoAcceptService.P7()) {
                            return null;
                        }
                        return accessibilityNodeInfo.getParent();
                }
            case 1:
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                switch (i) {
                    case 0:
                        return accessibilityNodeInfo2.getParent();
                    default:
                        RideAutoAcceptService rideAutoAcceptService3 = RideAutoAcceptService.O4;
                        if (rideAutoAcceptService.P7()) {
                            return null;
                        }
                        return accessibilityNodeInfo2.getParent();
                }
            default:
                return ((AccessibilityWindowInfo) obj).getParent();
        }
    }

    public final void n(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.f) {
            case 0:
                accessibilityNodeInfo.recycle();
                break;
            case 1:
                accessibilityNodeInfo.recycle();
                break;
            case 2:
                accessibilityNodeInfo.recycle();
                break;
            default:
                accessibilityNodeInfo.recycle();
                break;
        }
    }
}
