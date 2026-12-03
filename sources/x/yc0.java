package x;

import com.fastclicker.RideAutoAcceptService;
import java.util.function.BooleanSupplier;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yc0 implements BooleanSupplier {
    public final /* synthetic */ RideAutoAcceptService a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;

    public /* synthetic */ yc0(RideAutoAcceptService rideAutoAcceptService, boolean z, int i) {
        this.a = rideAutoAcceptService;
        this.b = z;
        this.c = i;
    }

    @Override // java.util.function.BooleanSupplier
    public final boolean getAsBoolean() {
        RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
        RideAutoAcceptService rideAutoAcceptService2 = this.a;
        rideAutoAcceptService2.getClass();
        return Thread.currentThread().isInterrupted() || (!this.b && rideAutoAcceptService2.v2(this.c));
    }
}
