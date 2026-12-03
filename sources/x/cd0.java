package x;

import android.os.SystemClock;
import com.fastclicker.RideAutoAcceptService;
import java.util.function.BooleanSupplier;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cd0 implements BooleanSupplier {
    public final /* synthetic */ RideAutoAcceptService a;
    public final /* synthetic */ BooleanSupplier b;
    public final /* synthetic */ ze0 c;
    public final /* synthetic */ String d;

    public /* synthetic */ cd0(RideAutoAcceptService rideAutoAcceptService, BooleanSupplier booleanSupplier, ze0 ze0Var, String str) {
        this.a = rideAutoAcceptService;
        this.b = booleanSupplier;
        this.c = ze0Var;
        this.d = str;
    }

    @Override // java.util.function.BooleanSupplier
    public final boolean getAsBoolean() {
        RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
        RideAutoAcceptService rideAutoAcceptService2 = this.a;
        rideAutoAcceptService2.getClass();
        if (this.b.getAsBoolean() && SystemClock.uptimeMillis() < this.c.c) {
            if (this.d.equals(rideAutoAcceptService2.g1()) && rideAutoAcceptService2.f5() && !rideAutoAcceptService2.a1()) {
                return true;
            }
        }
        return false;
    }
}
