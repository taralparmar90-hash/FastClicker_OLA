package x;

import android.app.AlertDialog;
import android.view.accessibility.AccessibilityNodeInfo;
import com.fastclicker.MainActivity;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sg implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ sg(int i, int i2, Object obj, Object obj2) {
        this.f = i2;
        this.i = obj;
        this.g = i;
        this.h = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        we0 we0VarU2;
        int i = this.f;
        int i2 = this.g;
        Object obj = this.h;
        Object obj2 = this.i;
        switch (i) {
            case 0:
                ((tg) obj2).b.i(i2, obj);
                return;
            case 1:
                ((y60) obj2).i(i2, obj);
                return;
            case 2:
                MainActivity mainActivity = (MainActivity) obj2;
                Runnable runnable = (Runnable) obj;
                AlertDialog alertDialog = mainActivity.B3;
                if (alertDialog == null || !alertDialog.isShowing() || mainActivity.E3) {
                    return;
                }
                mainActivity.D3 = (mainActivity.D3 + 1) % i2;
                runnable.run();
                mainActivity.f2(i2, runnable);
                return;
            case LinkWire.F_EXIT /* 3 */:
                RideAutoAcceptService rideAutoAcceptService = (RideAutoAcceptService) obj2;
                String str = (String) obj;
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                if (rideAutoAcceptService.t1()) {
                    return;
                }
                AccessibilityNodeInfo accessibilityNodeInfo = null;
                try {
                    if ((!"com.olacabs.oladriver".equals(str) || (!rideAutoAcceptService.B3() && !rideAutoAcceptService.Y2.get() && !rideAutoAcceptService.c2.get())) && (!"com.olacabs.oladriver".equals(str) || i2 == rideAutoAcceptService.U.get())) {
                        AccessibilityNodeInfo accessibilityNodeInfoK0 = rideAutoAcceptService.K0(str);
                        if (accessibilityNodeInfoK0 != null) {
                            try {
                                we0 we0VarH4 = rideAutoAcceptService.h4(accessibilityNodeInfoK0, str);
                                if (we0VarH4 != null && ((we0VarU2 = rideAutoAcceptService.U2(str)) == null || RideAutoAcceptService.C(we0VarU2, we0VarH4))) {
                                    we0 we0VarN3 = RideAutoAcceptService.n3(rideAutoAcceptService.g3(we0VarU2, we0VarH4), RideAutoAcceptService.J(str), null);
                                    rideAutoAcceptService.O5(RideAutoAcceptService.n3(we0VarN3, RideAutoAcceptService.J(str), null), str);
                                    if (we0VarU2 != null && RideAutoAcceptService.y2(we0VarN3)) {
                                        rideAutoAcceptService.i1(str, we0VarU2, we0VarN3);
                                    }
                                }
                            } catch (Throwable unused) {
                                accessibilityNodeInfo = accessibilityNodeInfoK0;
                                if (accessibilityNodeInfo == null) {
                                    return;
                                }
                            }
                        }
                        accessibilityNodeInfo = accessibilityNodeInfoK0;
                    }
                    if (accessibilityNodeInfo == null) {
                        return;
                    }
                    break;
                } catch (Throwable unused2) {
                }
                try {
                    accessibilityNodeInfo.recycle();
                    return;
                } catch (Throwable unused3) {
                    return;
                }
            default:
                RideAutoAcceptService rideAutoAcceptService3 = (RideAutoAcceptService) obj2;
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                AtomicBoolean atomicBoolean = rideAutoAcceptService3.J2;
                try {
                    if (rideAutoAcceptService3.E0() && !rideAutoAcceptService3.F.get()) {
                        rideAutoAcceptService3.C5(i2, accessibilityNodeInfo2);
                        break;
                    }
                    return;
                } finally {
                    accessibilityNodeInfo2.recycle();
                    atomicBoolean.set(false);
                }
        }
    }

    public /* synthetic */ sg(RideAutoAcceptService rideAutoAcceptService, Object obj, int i, int i2) {
        this.f = i2;
        this.i = rideAutoAcceptService;
        this.h = obj;
        this.g = i;
    }
}
