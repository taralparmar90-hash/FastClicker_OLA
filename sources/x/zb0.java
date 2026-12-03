package x;

import com.fastclicker.RideAutoAcceptService;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zb0 implements Function {
    public final /* synthetic */ RideAutoAcceptService a;
    public final /* synthetic */ aj0 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ v80 d;

    public /* synthetic */ zb0(RideAutoAcceptService rideAutoAcceptService, aj0 aj0Var, boolean z, v80 v80Var) {
        this.a = rideAutoAcceptService;
        this.b = aj0Var;
        this.c = z;
        this.d = v80Var;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
        RideAutoAcceptService rideAutoAcceptService2 = this.a;
        rideAutoAcceptService2.getClass();
        we0 we0Var = (we0) this.b.p((List) obj);
        if (!this.c) {
            if (!RideAutoAcceptService.b5(we0Var)) {
                return null;
            }
            if (we0Var.f < 0.0f && !this.d.f53x) {
                return null;
            }
        }
        if (!rideAutoAcceptService2.z1(we0Var)) {
            we0Var = null;
        }
        return we0Var;
    }
}
