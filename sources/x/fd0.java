package x;

import com.fastclicker.RideAutoAcceptService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fd0 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ RideAutoAcceptService g;
    public final /* synthetic */ we0 h;
    public final /* synthetic */ int i;
    public final /* synthetic */ long j;

    public /* synthetic */ fd0(RideAutoAcceptService rideAutoAcceptService, we0 we0Var, int i, long j, int i2) {
        this.f = i2;
        this.g = rideAutoAcceptService;
        this.h = we0Var;
        this.i = i;
        this.j = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        RideAutoAcceptService rideAutoAcceptService = this.g;
        long j = this.j;
        int i2 = this.i;
        we0 we0Var = this.h;
        switch (i) {
            case 0:
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                if (!rideAutoAcceptService.m(we0Var, "Rapido", "filtered", "Not clicked: Accept detected, but required filter fields were unavailable from accessibility; retrying live card.")) {
                    rideAutoAcceptService.I2.h(i2, j);
                }
                break;
            default:
                cb cbVar = rideAutoAcceptService.J3;
                try {
                    if (!rideAutoAcceptService.m(we0Var, "Uber", "filtered", "Not clicked: Uber ride action detected, but required fare/route details are not yet captured. Retrying live card; filter result is unknown.")) {
                        cbVar.h(i2, j);
                    }
                } catch (RuntimeException unused) {
                    cbVar.h(i2, j);
                }
                break;
        }
    }
}
