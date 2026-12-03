package x;

import com.fastclicker.RideAutoAcceptService;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rc0 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ RideAutoAcceptService g;
    public final /* synthetic */ String h;
    public final /* synthetic */ Runnable i;

    public /* synthetic */ rc0(RideAutoAcceptService rideAutoAcceptService, String str, Runnable runnable, int i) {
        this.f = i;
        this.g = rideAutoAcceptService;
        this.h = str;
        this.i = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        RideAutoAcceptService rideAutoAcceptService = this.g;
        Runnable runnable = this.i;
        String str = this.h;
        switch (i) {
            case 0:
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                rideAutoAcceptService.getClass();
                try {
                    rideAutoAcceptService.I0(str, runnable);
                } catch (RejectedExecutionException unused) {
                    RideAutoAcceptService.l(str);
                    return;
                }
                break;
            default:
                RideAutoAcceptService rideAutoAcceptService3 = RideAutoAcceptService.O4;
                rideAutoAcceptService.getClass();
                try {
                    rideAutoAcceptService.I0(str, runnable);
                } catch (RejectedExecutionException unused2) {
                    RideAutoAcceptService.l(str);
                }
                break;
        }
    }
}
