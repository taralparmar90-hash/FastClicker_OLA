package x;

import com.fastclicker.RideAutoAcceptService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kd0 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ RideAutoAcceptService g;

    public /* synthetic */ kd0(RideAutoAcceptService rideAutoAcceptService, int i) {
        this.f = i;
        this.g = rideAutoAcceptService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        RideAutoAcceptService rideAutoAcceptService = this.g;
        switch (i) {
            case 0:
                RideAutoAcceptService.b(rideAutoAcceptService);
                break;
            case 1:
                RideAutoAcceptService.b(rideAutoAcceptService);
                break;
            case 2:
                RideAutoAcceptService.b(rideAutoAcceptService);
                break;
            default:
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                if (rideAutoAcceptService.N6() && rideAutoAcceptService.A4()) {
                    rideAutoAcceptService.d6("uber:data-rescan");
                    break;
                }
                break;
        }
    }
}
