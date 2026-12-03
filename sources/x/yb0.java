package x;

import com.fastclicker.RideAutoAcceptService;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yb0 implements Function {
    public final /* synthetic */ int a;
    public final /* synthetic */ RideAutoAcceptService b;

    public /* synthetic */ yb0(RideAutoAcceptService rideAutoAcceptService, int i) {
        this.a = i;
        this.b = rideAutoAcceptService;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.a;
        RideAutoAcceptService rideAutoAcceptService = this.b;
        switch (i) {
            case 0:
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                return rideAutoAcceptService.m4((List) obj);
            case 1:
                RideAutoAcceptService rideAutoAcceptService3 = RideAutoAcceptService.O4;
                return rideAutoAcceptService.q4((List) obj);
            default:
                return Integer.valueOf(rideAutoAcceptService.g.getInt("smartMethod.rapido.confirmedBurst." + ((String) obj), 0));
        }
    }
}
