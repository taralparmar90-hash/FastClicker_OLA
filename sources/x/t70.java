package x;

import android.os.SystemClock;
import com.fastclicker.RideAutoAcceptService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t70 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ long g;
    public final /* synthetic */ Object h;

    public /* synthetic */ t70(Object obj, long j, int i) {
        this.f = i;
        this.h = obj;
        this.g = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f) {
            case 0:
                a80 a80Var = (a80) this.h;
                a80Var.N(a80Var.l, this.g);
                break;
            default:
                RideAutoAcceptService rideAutoAcceptService = (RideAutoAcceptService) this.h;
                long j = this.g;
                if (rideAutoAcceptService.M1 != null && RideAutoAcceptService.O4 == rideAutoAcceptService && rideAutoAcceptService.I1 && rideAutoAcceptService.H1 < j && rideAutoAcceptService.O2()) {
                    rideAutoAcceptService.f3(SystemClock.elapsedRealtime());
                    break;
                }
                break;
        }
    }
}
