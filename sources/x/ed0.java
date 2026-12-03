package x;

import com.fastclicker.RideAutoAcceptService;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ed0 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ RideAutoAcceptService g;
    public final /* synthetic */ String h;
    public final /* synthetic */ we0 i;
    public final /* synthetic */ we0 j;
    public final /* synthetic */ String k;
    public final /* synthetic */ int l;

    public /* synthetic */ ed0(RideAutoAcceptService rideAutoAcceptService, String str, we0 we0Var, we0 we0Var2, String str2, int i, int i2) {
        this.f = i2;
        this.g = rideAutoAcceptService;
        this.h = str;
        this.i = we0Var;
        this.j = we0Var2;
        this.k = str2;
        this.l = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f) {
            case 0:
                String str = this.h;
                we0 we0Var = this.i;
                we0 we0Var2 = this.j;
                String str2 = this.k;
                int i = this.l;
                RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
                RideAutoAcceptService rideAutoAcceptService2 = this.g;
                rideAutoAcceptService2.getClass();
                try {
                    rideAutoAcceptService2.I0(str, new ed0(rideAutoAcceptService2, str, we0Var, we0Var2, str2, i, 1));
                } catch (RejectedExecutionException unused) {
                    RideAutoAcceptService.l(str);
                    return;
                }
                break;
            default:
                RideAutoAcceptService rideAutoAcceptService3 = this.g;
                String str3 = this.h;
                we0 we0Var3 = this.i;
                we0 we0Var4 = this.j;
                String str4 = this.k;
                RideAutoAcceptService rideAutoAcceptService4 = RideAutoAcceptService.O4;
                rideAutoAcceptService3.I4(str3, we0Var3, we0Var4, str4, this.l + 1);
                break;
        }
    }
}
