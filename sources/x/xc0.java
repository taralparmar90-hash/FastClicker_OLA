package x;

import com.fastclicker.RideAutoAcceptService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xc0 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ RideAutoAcceptService g;
    public final /* synthetic */ we0 h;
    public final /* synthetic */ String i;
    public final /* synthetic */ int j;
    public final /* synthetic */ int k;

    public /* synthetic */ xc0(int i, int i2, int i3, we0 we0Var, RideAutoAcceptService rideAutoAcceptService, String str) {
        this.f = i3;
        this.g = rideAutoAcceptService;
        this.h = we0Var;
        this.i = str;
        this.j = i;
        this.k = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f) {
            case 0:
                RideAutoAcceptService rideAutoAcceptService = this.g;
                we0 we0Var = this.h;
                String str = this.i;
                int i = this.j;
                int i2 = this.k;
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                rideAutoAcceptService.W7(i, i2, 0, we0Var, str);
                break;
            case 1:
                RideAutoAcceptService rideAutoAcceptService3 = this.g;
                we0 we0Var2 = this.h;
                String str2 = this.i;
                int i3 = this.j;
                int i4 = this.k;
                RideAutoAcceptService rideAutoAcceptService4 = RideAutoAcceptService.O4;
                rideAutoAcceptService3.W7(i3, i4, 0, we0Var2, str2);
                break;
            default:
                RideAutoAcceptService rideAutoAcceptService5 = this.g;
                we0 we0Var3 = this.h;
                String str3 = this.i;
                int i5 = this.j;
                RideAutoAcceptService rideAutoAcceptService6 = RideAutoAcceptService.O4;
                rideAutoAcceptService5.W7(i5, 0, this.k + 1, we0Var3, str3);
                break;
        }
    }
}
