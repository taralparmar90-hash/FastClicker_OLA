package x;

import com.fastclicker.RideAutoAcceptService;
import java.util.function.BooleanSupplier;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uc0 implements BooleanSupplier {
    public final /* synthetic */ int a;
    public final /* synthetic */ RideAutoAcceptService b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ uc0(RideAutoAcceptService rideAutoAcceptService, long j, Object obj, int i) {
        this.a = i;
        this.b = rideAutoAcceptService;
        this.c = j;
        this.d = obj;
    }

    @Override // java.util.function.BooleanSupplier
    public final boolean getAsBoolean() {
        int i = this.a;
        long j = this.c;
        RideAutoAcceptService rideAutoAcceptService = this.b;
        Object obj = this.d;
        switch (i) {
            case 0:
                return j == rideAutoAcceptService.D.get() && rideAutoAcceptService.F.get() && ((ze0) rideAutoAcceptService.W.b.get()) == ((ze0) obj);
            default:
                return rideAutoAcceptService.r3.get() == j && ((BooleanSupplier) obj).getAsBoolean();
        }
    }
}
