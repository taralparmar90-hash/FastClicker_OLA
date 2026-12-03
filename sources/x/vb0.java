package x;

import android.os.Handler;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vb0 implements Thread.UncaughtExceptionHandler {
    public final /* synthetic */ int a;
    public final /* synthetic */ RideAutoAcceptService b;

    public /* synthetic */ vb0(RideAutoAcceptService rideAutoAcceptService, int i) {
        this.a = i;
        this.b = rideAutoAcceptService;
    }

    private final void a(Thread thread, Throwable th) {
        RideAutoAcceptService rideAutoAcceptService = this.b;
        RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
        synchronized (rideAutoAcceptService) {
            try {
                if (rideAutoAcceptService.q1 != thread) {
                    return;
                }
                rideAutoAcceptService.q1 = null;
                rideAutoAcceptService.r1 = null;
                synchronized (rideAutoAcceptService.u2) {
                    rideAutoAcceptService.v2.incrementAndGet();
                    rideAutoAcceptService.u2.set(false);
                }
                th.getClass();
                Handler handler = rideAutoAcceptService.f;
                if (handler != null) {
                    handler.post(new ub0(rideAutoAcceptService, 26));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private final void b(Thread thread, Throwable th) {
        RideAutoAcceptService rideAutoAcceptService = this.b;
        RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
        synchronized (rideAutoAcceptService) {
            try {
                if (rideAutoAcceptService.o1 != thread) {
                    return;
                }
                rideAutoAcceptService.o1 = null;
                rideAutoAcceptService.p1 = null;
                rideAutoAcceptService.t1.set(false);
                synchronized (rideAutoAcceptService.K2) {
                    rideAutoAcceptService.R2 = false;
                    rideAutoAcceptService.s1.set(rideAutoAcceptService.P2 == 4);
                }
                th.getClass();
                Handler handler = rideAutoAcceptService.f;
                if (handler != null) {
                    handler.post(new ub0(rideAutoAcceptService, 14));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        switch (this.a) {
            case 0:
                RideAutoAcceptService rideAutoAcceptService = this.b;
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                rideAutoAcceptService.getClass();
                th.getMessage();
                Arrays.toString(th.getStackTrace());
                rideAutoAcceptService.d0.set(null);
                rideAutoAcceptService.i2.set(false);
                rideAutoAcceptService.w1.set(false);
                rideAutoAcceptService.u1 = null;
                rideAutoAcceptService.l1 = null;
                Handler handler = rideAutoAcceptService.f;
                if (handler != null) {
                    handler.postDelayed(new ub0(rideAutoAcceptService, 11), 500L);
                    return;
                }
                return;
            case 1:
                a(thread, th);
                return;
            case 2:
                b(thread, th);
                return;
            case LinkWire.F_EXIT /* 3 */:
                RideAutoAcceptService rideAutoAcceptService3 = this.b;
                RideAutoAcceptService rideAutoAcceptService4 = RideAutoAcceptService.O4;
                rideAutoAcceptService3.getClass();
                th.getClass();
                synchronized (rideAutoAcceptService3) {
                    try {
                        if (rideAutoAcceptService3.m1 != thread) {
                            return;
                        }
                        rideAutoAcceptService3.n1 = null;
                        rideAutoAcceptService3.m1 = null;
                        synchronized (rideAutoAcceptService3.K2) {
                            rideAutoAcceptService3.R2 = false;
                            break;
                        }
                        rideAutoAcceptService3.M.set(0L);
                        rideAutoAcceptService3.L.set(false);
                        rideAutoAcceptService3.I.set(false);
                        Handler handler2 = rideAutoAcceptService3.f;
                        if (handler2 != null) {
                            handler2.post(new ub0(rideAutoAcceptService3, 25));
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            default:
                RideAutoAcceptService rideAutoAcceptService5 = this.b;
                RideAutoAcceptService rideAutoAcceptService6 = RideAutoAcceptService.O4;
                synchronized (rideAutoAcceptService5) {
                    try {
                        if (rideAutoAcceptService5.m2 != thread) {
                            return;
                        }
                        rideAutoAcceptService5.m2 = null;
                        rideAutoAcceptService5.l2 = null;
                        synchronized (rideAutoAcceptService5.x3) {
                            rideAutoAcceptService5.A3 = false;
                            break;
                        }
                        rideAutoAcceptService5.r3.set(0L);
                        th.getClass();
                        Handler handler3 = rideAutoAcceptService5.f;
                        if (handler3 != null) {
                            handler3.post(new ub0(rideAutoAcceptService5, 12));
                            return;
                        }
                        return;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
        }
    }
}
