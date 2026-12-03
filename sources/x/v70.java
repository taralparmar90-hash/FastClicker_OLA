package x;

import android.os.Handler;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityNodeInfo;
import com.fastclicker.RideAutoAcceptService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v70 implements Runnable {
    public final /* synthetic */ int f = 0;
    public final /* synthetic */ a80 g;
    public final /* synthetic */ we0 h;
    public final /* synthetic */ long i;
    public final /* synthetic */ long j;
    public final /* synthetic */ int k;

    public /* synthetic */ v70(a80 a80Var, long j, long j2, we0 we0Var, int i) {
        this.g = a80Var;
        this.i = j;
        this.j = j2;
        this.h = we0Var;
        this.k = i;
    }

    /* JADX WARN: Code duplicated, block: B:92:0x014b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        boolean z;
        AccessibilityNodeInfo accessibilityNodeInfo;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        switch (this.f) {
            case 0:
                a80 a80Var = this.g;
                long j = this.i;
                long j2 = this.j;
                we0 we0Var = this.h;
                int i = this.k;
                if (a80Var.g != j) {
                    return;
                }
                if (!a80Var.a.E0()) {
                    a80Var.P();
                    return;
                }
                a80Var.a.O6("rapido");
                boolean z2 = SystemClock.uptimeMillis() - j2 >= 3000;
                RideAutoAcceptService rideAutoAcceptService = a80Var.a;
                synchronized (rideAutoAcceptService.K2) {
                    try {
                        z = (rideAutoAcceptService.M2 == null && rideAutoAcceptService.L2 == null) ? false : true;
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                long jUptimeMillis = SystemClock.uptimeMillis() - j2;
                if ((a80Var.d == null || a80Var.d.isEmpty()) && z && jUptimeMillis >= 0 && jUptimeMillis < 3000) {
                    RideAutoAcceptService rideAutoAcceptService2 = a80Var.a;
                    v70 v70Var = new v70(a80Var, we0Var, j, j2, i);
                    Handler handler = rideAutoAcceptService2.n1;
                    if (handler != null) {
                        handler.postDelayed(v70Var, Math.max(0L, 1L));
                        return;
                    }
                    return;
                }
                AccessibilityNodeInfo accessibilityNodeInfoK0 = a80Var.a.K0("com.rapido.rider");
                AccessibilityNodeInfo accessibilityNodeInfo3 = null;
                if (accessibilityNodeInfoK0 == null) {
                    if (!a80Var.a.p2("com.rapido.rider", true)) {
                        if (z2) {
                            a80Var.p(we0Var, "Rapido screen changed before trip screen confirmation.");
                            return;
                        } else {
                            a80Var.T(i + 1, j, j2, we0Var);
                            return;
                        }
                    }
                    a80Var.g = 0L;
                    a80Var.c = null;
                    a80Var.d = null;
                    RideAutoAcceptService rideAutoAcceptService3 = a80Var.a;
                    rideAutoAcceptService3.F0();
                    rideAutoAcceptService3.b0(we0Var);
                    return;
                }
                try {
                    AccessibilityNodeInfo accessibilityNodeInfoJ = a80Var.j(a80Var.d, accessibilityNodeInfoK0);
                    if (accessibilityNodeInfoJ == null) {
                        try {
                            if (a80Var.B(accessibilityNodeInfoK0)) {
                                a80Var.g = 0L;
                                a80Var.c = null;
                                a80Var.d = null;
                                RideAutoAcceptService rideAutoAcceptService4 = a80Var.a;
                                rideAutoAcceptService4.F0();
                                rideAutoAcceptService4.b0(we0Var);
                                if (accessibilityNodeInfoJ != null) {
                                    try {
                                        accessibilityNodeInfoJ.recycle();
                                        break;
                                    } catch (Exception unused) {
                                    }
                                }
                                accessibilityNodeInfoK0.recycle();
                                return;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            accessibilityNodeInfo = accessibilityNodeInfoK0;
                            accessibilityNodeInfo3 = accessibilityNodeInfoJ;
                            if (accessibilityNodeInfo3 != null) {
                                try {
                                    accessibilityNodeInfo3.recycle();
                                    break;
                                } catch (Exception unused2) {
                                }
                            }
                            accessibilityNodeInfo.recycle();
                            throw th;
                        }
                    }
                    if (accessibilityNodeInfoJ == null || i >= 32) {
                        accessibilityNodeInfo = accessibilityNodeInfoK0;
                        accessibilityNodeInfo2 = accessibilityNodeInfoJ;
                    } else {
                        try {
                            accessibilityNodeInfo = accessibilityNodeInfoK0;
                            accessibilityNodeInfo2 = accessibilityNodeInfoJ;
                            try {
                                a80Var.Q(accessibilityNodeInfoJ, a80Var.K(accessibilityNodeInfoJ), we0Var, j);
                            } catch (Throwable th3) {
                                th = th3;
                                accessibilityNodeInfo3 = accessibilityNodeInfo2;
                                if (accessibilityNodeInfo3 != null) {
                                    accessibilityNodeInfo3.recycle();
                                    break;
                                }
                                accessibilityNodeInfo.recycle();
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            accessibilityNodeInfo = accessibilityNodeInfoK0;
                            accessibilityNodeInfo2 = accessibilityNodeInfoJ;
                        }
                    }
                    if (z2) {
                        a80Var.p(we0Var, accessibilityNodeInfo2 == null ? "Rapido offer disappeared without an acceptance confirmation." : "Accept button stayed visible after click.");
                    } else {
                        a80Var.T(i + 1, j, j2, we0Var);
                    }
                    if (accessibilityNodeInfo2 != null) {
                        try {
                            accessibilityNodeInfo2.recycle();
                            break;
                        } catch (Exception unused3) {
                        }
                    }
                    accessibilityNodeInfo.recycle();
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    accessibilityNodeInfo = accessibilityNodeInfoK0;
                }
                break;
            default:
                this.g.T(this.k, this.i, this.j, this.h);
                return;
        }
    }

    public /* synthetic */ v70(a80 a80Var, we0 we0Var, long j, long j2, int i) {
        this.g = a80Var;
        this.h = we0Var;
        this.i = j;
        this.j = j2;
        this.k = i;
    }
}
