package x;

import android.os.Handler;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rd0 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ RideAutoAcceptService g;
    public final /* synthetic */ we0 h;
    public final /* synthetic */ String i;
    public final /* synthetic */ int j;
    public final /* synthetic */ int k;
    public final /* synthetic */ int l;

    public /* synthetic */ rd0(int i, int i2, int i3, we0 we0Var, RideAutoAcceptService rideAutoAcceptService, String str) {
        this.f = 0;
        this.g = rideAutoAcceptService;
        this.j = i;
        this.h = we0Var;
        this.i = str;
        this.k = i2;
        this.l = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Handler handler;
        int i = this.l;
        switch (this.f) {
            case 0:
                int i2 = this.j;
                we0 we0Var = this.h;
                String str = this.i;
                int i3 = this.k;
                RideAutoAcceptService rideAutoAcceptService = this.g;
                if (rideAutoAcceptService.G.get() && i2 == rideAutoAcceptService.U.get()) {
                    try {
                        rideAutoAcceptService.X7(i2, i3, i, we0Var, str);
                        break;
                    } catch (RuntimeException unused) {
                        if (i >= 8 || (handler = rideAutoAcceptService.f) == null) {
                            rideAutoAcceptService.g7();
                            return;
                        } else {
                            handler.postDelayed(new rd0(rideAutoAcceptService, we0Var, str, i2, i3, i, 2), 8L);
                            return;
                        }
                    }
                }
                break;
            case 1:
                RideAutoAcceptService rideAutoAcceptService2 = this.g;
                we0 we0Var2 = this.h;
                String str2 = this.i;
                int i4 = this.j;
                int i5 = this.k;
                RideAutoAcceptService rideAutoAcceptService3 = RideAutoAcceptService.O4;
                rideAutoAcceptService2.W7(i4, i5, i, we0Var2, str2);
                break;
            case 2:
                RideAutoAcceptService rideAutoAcceptService4 = this.g;
                we0 we0Var3 = this.h;
                String str3 = this.i;
                int i6 = this.j;
                int i7 = this.k;
                RideAutoAcceptService rideAutoAcceptService5 = RideAutoAcceptService.O4;
                rideAutoAcceptService4.W7(i6, i7, i + 1, we0Var3, str3);
                break;
            case LinkWire.F_EXIT /* 3 */:
                RideAutoAcceptService rideAutoAcceptService6 = this.g;
                we0 we0Var4 = this.h;
                String str4 = this.i;
                int i8 = this.j;
                int i9 = this.k;
                RideAutoAcceptService rideAutoAcceptService7 = RideAutoAcceptService.O4;
                rideAutoAcceptService6.W7(i8, i9, i + 1, we0Var4, str4);
                break;
            case LinkWire.F_ERROR /* 4 */:
                RideAutoAcceptService rideAutoAcceptService8 = this.g;
                we0 we0Var5 = this.h;
                String str5 = this.i;
                int i10 = this.j;
                int i11 = this.k;
                RideAutoAcceptService rideAutoAcceptService9 = RideAutoAcceptService.O4;
                rideAutoAcceptService8.W7(i10, i11, i + 1, we0Var5, str5);
                break;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                RideAutoAcceptService rideAutoAcceptService10 = this.g;
                we0 we0Var6 = this.h;
                String str6 = this.i;
                int i12 = this.j;
                int i13 = this.k;
                RideAutoAcceptService rideAutoAcceptService11 = RideAutoAcceptService.O4;
                rideAutoAcceptService10.W7(i12, i13, i + 1, we0Var6, str6);
                break;
            default:
                RideAutoAcceptService rideAutoAcceptService12 = this.g;
                we0 we0Var7 = this.h;
                String str7 = this.i;
                int i14 = this.j;
                int i15 = this.k;
                RideAutoAcceptService rideAutoAcceptService13 = RideAutoAcceptService.O4;
                rideAutoAcceptService12.W7(i14, i15, i + 1, we0Var7, str7);
                break;
        }
    }

    public /* synthetic */ rd0(RideAutoAcceptService rideAutoAcceptService, we0 we0Var, String str, int i, int i2, int i3, int i4) {
        this.f = i4;
        this.g = rideAutoAcceptService;
        this.h = we0Var;
        this.i = str;
        this.j = i;
        this.k = i2;
        this.l = i3;
    }
}
