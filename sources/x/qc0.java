package x;

import com.fastclicker.RideAutoAcceptService;
import java.util.function.BooleanSupplier;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qc0 implements BooleanSupplier {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qc0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.function.BooleanSupplier
    public final boolean getAsBoolean() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
                return ((RideAutoAcceptService) obj).P7();
            case 1:
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                return ((RideAutoAcceptService) obj).P7();
            default:
                BooleanSupplier booleanSupplier = (BooleanSupplier) obj;
                RideAutoAcceptService rideAutoAcceptService3 = RideAutoAcceptService.O4;
                return Thread.currentThread().isInterrupted() || booleanSupplier.getAsBoolean();
        }
    }
}
