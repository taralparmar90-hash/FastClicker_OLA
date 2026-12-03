package x;

import android.os.Handler;
import android.view.accessibility.AccessibilityNodeInfo;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class id0 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ RideAutoAcceptService g;
    public final /* synthetic */ int h;
    public final /* synthetic */ we0 i;
    public final /* synthetic */ we0 j;

    public /* synthetic */ id0(int i, we0 we0Var, we0 we0Var2, RideAutoAcceptService rideAutoAcceptService) {
        this.f = 1;
        this.g = rideAutoAcceptService;
        this.h = i;
        this.i = we0Var;
        this.j = we0Var2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Handler handler;
        id0 id0Var;
        AccessibilityNodeInfo accessibilityNodeInfoF2;
        we0 we0Var = this.j;
        we0 we0Var2 = this.i;
        int i = this.h;
        int i2 = this.f;
        RideAutoAcceptService rideAutoAcceptService = this.g;
        switch (i2) {
            case 0:
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                rideAutoAcceptService.V7(i, we0Var2, we0Var);
                return;
            case 1:
                AtomicInteger atomicInteger = rideAutoAcceptService.C2;
                if (i == atomicInteger.get()) {
                    AtomicReference atomicReference = rideAutoAcceptService.D2;
                    if (atomicReference.get() == we0Var2) {
                        String strV2 = rideAutoAcceptService.V2("Ola", we0Var, 60000L);
                        if ("accepted".equals(strV2) || "missed".equals(strV2) || "filtered".equals(strV2) || "rejected".equals(strV2)) {
                            return;
                        }
                        if (rideAutoAcceptService.B3() || rideAutoAcceptService.G.get() || rideAutoAcceptService.Y2.get()) {
                            handler = rideAutoAcceptService.f;
                            if (handler == null) {
                                return;
                            } else {
                                id0Var = new id0(rideAutoAcceptService, we0Var, we0Var2, i, 2);
                            }
                        } else {
                            AccessibilityNodeInfo accessibilityNodeInfoC1 = null;
                            try {
                                accessibilityNodeInfoF2 = rideAutoAcceptService.f2();
                                if (accessibilityNodeInfoF2 != null) {
                                    try {
                                        accessibilityNodeInfoC1 = rideAutoAcceptService.C1(accessibilityNodeInfoF2);
                                    } catch (Throwable th) {
                                        th = th;
                                        if (accessibilityNodeInfoC1 != null && accessibilityNodeInfoC1 != accessibilityNodeInfoF2) {
                                            try {
                                                accessibilityNodeInfoC1.recycle();
                                                break;
                                            } catch (Throwable unused) {
                                            }
                                        }
                                        if (accessibilityNodeInfoF2 == null) {
                                            throw th;
                                        }
                                        try {
                                            accessibilityNodeInfoF2.recycle();
                                            throw th;
                                        } catch (Throwable unused2) {
                                            throw th;
                                        }
                                    }
                                }
                                if (accessibilityNodeInfoC1 != null && accessibilityNodeInfoC1.isVisibleToUser()) {
                                    Handler handler2 = rideAutoAcceptService.f;
                                    if (handler2 != null) {
                                        handler2.postDelayed(new id0(rideAutoAcceptService, we0Var, we0Var2, i, 3), 300L);
                                        break;
                                    }
                                    if (accessibilityNodeInfoC1 != accessibilityNodeInfoF2) {
                                        try {
                                            accessibilityNodeInfoC1.recycle();
                                            break;
                                        } catch (Throwable unused3) {
                                        }
                                    }
                                    if (accessibilityNodeInfoF2 != null) {
                                        try {
                                            accessibilityNodeInfoF2.recycle();
                                            return;
                                        } catch (Throwable unused4) {
                                            return;
                                        }
                                    }
                                    return;
                                }
                                if (accessibilityNodeInfoC1 != null && accessibilityNodeInfoC1 != accessibilityNodeInfoF2) {
                                    try {
                                        accessibilityNodeInfoC1.recycle();
                                        break;
                                    } catch (Throwable unused5) {
                                    }
                                }
                                if (accessibilityNodeInfoF2 != null) {
                                    try {
                                        accessibilityNodeInfoF2.recycle();
                                        break;
                                    } catch (Throwable unused6) {
                                    }
                                }
                                if (i != atomicInteger.get()) {
                                    return;
                                }
                                rideAutoAcceptService.P1(we0Var2, "Filter matched, but the ride card disappeared before Accept completed.");
                                if (rideAutoAcceptService.f == null || atomicReference.get() != we0Var2) {
                                    return;
                                }
                                handler = rideAutoAcceptService.f;
                                id0Var = new id0(rideAutoAcceptService, we0Var, we0Var2, i, 4);
                            } catch (Throwable th2) {
                                th = th2;
                                accessibilityNodeInfoF2 = null;
                            }
                        }
                        handler.postDelayed(id0Var, 300L);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                RideAutoAcceptService rideAutoAcceptService3 = RideAutoAcceptService.O4;
                rideAutoAcceptService.V7(i, we0Var2, we0Var);
                return;
            case LinkWire.F_EXIT /* 3 */:
                RideAutoAcceptService rideAutoAcceptService4 = RideAutoAcceptService.O4;
                rideAutoAcceptService.V7(i, we0Var2, we0Var);
                return;
            default:
                RideAutoAcceptService rideAutoAcceptService5 = RideAutoAcceptService.O4;
                rideAutoAcceptService.V7(i, we0Var2, we0Var);
                return;
        }
    }

    public /* synthetic */ id0(RideAutoAcceptService rideAutoAcceptService, we0 we0Var, we0 we0Var2, int i, int i2) {
        this.f = i2;
        this.g = rideAutoAcceptService;
        this.i = we0Var;
        this.j = we0Var2;
        this.h = i;
    }
}
