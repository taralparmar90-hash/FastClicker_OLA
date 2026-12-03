package x;

import com.fastclicker.RideAutoAcceptService;
import java.util.function.BooleanSupplier;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ac0 implements BooleanSupplier {
    public final /* synthetic */ RideAutoAcceptService a;
    public final /* synthetic */ int b;

    public /* synthetic */ ac0(RideAutoAcceptService rideAutoAcceptService, int i) {
        this.a = rideAutoAcceptService;
        this.b = i;
    }

    @Override // java.util.function.BooleanSupplier
    public final boolean getAsBoolean() {
        return this.a.P2 > this.b;
    }
}
