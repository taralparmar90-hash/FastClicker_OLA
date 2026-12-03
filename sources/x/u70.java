package x;

import android.graphics.Rect;
import com.fastclicker.RideAutoAcceptService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u70 implements Runnable {
    public final /* synthetic */ int f = 0;
    public final /* synthetic */ long g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ u70(long j, Rect rect, a80 a80Var, we0 we0Var) {
        this.h = a80Var;
        this.g = j;
        this.i = rect;
        this.j = we0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f) {
            case 0:
                a80 a80Var = (a80) this.h;
                Rect rect = (Rect) this.i;
                we0 we0Var = (we0) this.j;
                if (this.g == a80Var.n.get() && y10.j()) {
                    a80Var.q(rect, we0Var);
                    return;
                }
                return;
            default:
                RideAutoAcceptService rideAutoAcceptService = (RideAutoAcceptService) this.h;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.i;
                long j = this.g;
                Runnable runnable = (Runnable) this.j;
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                rideAutoAcceptService.getClass();
                if (atomicBoolean.compareAndSet(false, true)) {
                    synchronized (rideAutoAcceptService.u2) {
                        try {
                            if (j == rideAutoAcceptService.v2.get()) {
                                rideAutoAcceptService.u2.set(false);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ u70(RideAutoAcceptService rideAutoAcceptService, AtomicBoolean atomicBoolean, long j, t70 t70Var) {
        this.h = rideAutoAcceptService;
        this.i = atomicBoolean;
        this.g = j;
        this.j = t70Var;
    }
}
