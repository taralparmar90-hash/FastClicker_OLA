package x;

import com.fastclicker.RideAutoAcceptService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nc0 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ RideAutoAcceptService g;
    public final /* synthetic */ we0 h;
    public final /* synthetic */ String i;

    public /* synthetic */ nc0(RideAutoAcceptService rideAutoAcceptService, we0 we0Var, String str, int i) {
        this.f = i;
        this.g = rideAutoAcceptService;
        this.h = we0Var;
        this.i = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        String str = this.i;
        we0 we0Var = this.h;
        RideAutoAcceptService rideAutoAcceptService = this.g;
        switch (i) {
            case 0:
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                rideAutoAcceptService.d(we0Var, str);
                break;
            case 1:
                RideAutoAcceptService rideAutoAcceptService3 = RideAutoAcceptService.O4;
                if (!rideAutoAcceptService.x5(we0Var, -1, null) && !"accepted".equals(rideAutoAcceptService.V2("Ola", we0Var, 60000L))) {
                    we0 we0VarK1 = rideAutoAcceptService.k1(we0Var, "com.olacabs.oladriver");
                    if (we0VarK1 == null || (we0VarK1.f < 0.0f && !RideAutoAcceptService.y2(we0VarK1))) {
                        rideAutoAcceptService.F5(we0Var, "com.olacabs.oladriver", false);
                    } else if (rideAutoAcceptService.m(we0VarK1, "Ola", "missed", str)) {
                        rideAutoAcceptService.d8(we0VarK1, "Ola");
                        rideAutoAcceptService.Y6(we0VarK1, "Ola");
                        rideAutoAcceptService.U7("Ola ride missed", str);
                    }
                }
                break;
            default:
                RideAutoAcceptService rideAutoAcceptService4 = RideAutoAcceptService.O4;
                rideAutoAcceptService.A5(we0Var, "missed", str);
                break;
        }
    }

    public /* synthetic */ nc0(we0 we0Var, RideAutoAcceptService rideAutoAcceptService, String str) {
        this.f = 0;
        this.g = rideAutoAcceptService;
        this.i = str;
        this.h = we0Var;
    }
}
