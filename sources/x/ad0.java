package x;

import com.fastclicker.RideAutoAcceptService;
import java.util.function.BooleanSupplier;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ad0 implements BooleanSupplier {
    public final /* synthetic */ int a;
    public final /* synthetic */ RideAutoAcceptService b;
    public final /* synthetic */ c5 c;

    public /* synthetic */ ad0(int i, c5 c5Var, RideAutoAcceptService rideAutoAcceptService) {
        this.a = i;
        this.b = rideAutoAcceptService;
        this.c = c5Var;
    }

    @Override // java.util.function.BooleanSupplier
    public final boolean getAsBoolean() {
        int i = this.a;
        c5 c5Var = this.c;
        RideAutoAcceptService rideAutoAcceptService = this.b;
        switch (i) {
            case 0:
                if (c5Var != null) {
                    return rideAutoAcceptService.G.get();
                }
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                return rideAutoAcceptService.Y3();
            default:
                RideAutoAcceptService rideAutoAcceptService3 = RideAutoAcceptService.O4;
                rideAutoAcceptService.getClass();
                return Thread.currentThread().isInterrupted() || rideAutoAcceptService.G.get() || rideAutoAcceptService.v2(c5Var.b);
        }
    }
}
