package x;

import com.fastclicker.RideAutoAcceptService;
import java.util.function.BooleanSupplier;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bc0 implements BooleanSupplier {
    public final /* synthetic */ int a;
    public final /* synthetic */ RideAutoAcceptService b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ bc0(RideAutoAcceptService rideAutoAcceptService, int i, int i2, int i3) {
        this.a = i3;
        this.b = rideAutoAcceptService;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.function.BooleanSupplier
    public final boolean getAsBoolean() {
        boolean zC5;
        switch (this.a) {
            case 0:
                RideAutoAcceptService rideAutoAcceptService = this.b;
                int i = this.c;
                int i2 = this.d;
                if (!(rideAutoAcceptService.P2 > i)) {
                    if (i != 1) {
                        return false;
                    }
                    synchronized (rideAutoAcceptService.K2) {
                        zC5 = rideAutoAcceptService.c5(i2);
                        break;
                    }
                    if (!zC5) {
                        return false;
                    }
                }
                return true;
            case 1:
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                return this.b.s3(this.c, this.d);
            default:
                RideAutoAcceptService rideAutoAcceptService3 = RideAutoAcceptService.O4;
                return this.b.s3(this.c, this.d);
        }
    }
}
