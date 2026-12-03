package x;

import android.widget.LinearLayout;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ud0 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ RideAutoAcceptService g;
    public final /* synthetic */ LinearLayout h;

    public /* synthetic */ ud0(RideAutoAcceptService rideAutoAcceptService, LinearLayout linearLayout, int i) {
        this.f = i;
        this.g = rideAutoAcceptService;
        this.h = linearLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        LinearLayout linearLayout = this.h;
        RideAutoAcceptService rideAutoAcceptService = this.g;
        switch (i) {
            case 0:
                if (rideAutoAcceptService.p == linearLayout) {
                    linearLayout.animate().alpha(0.0f).translationY(-rideAutoAcceptService.y0(18)).setDuration(90L).withEndAction(new ud0(rideAutoAcceptService, linearLayout, 7)).start();
                    rideAutoAcceptService.f.postDelayed(new ud0(rideAutoAcceptService, linearLayout, 8), 160L);
                }
                break;
            case 1:
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                rideAutoAcceptService.T5(linearLayout);
                break;
            case 2:
                RideAutoAcceptService rideAutoAcceptService3 = RideAutoAcceptService.O4;
                rideAutoAcceptService.T5(linearLayout);
                break;
            case LinkWire.F_EXIT /* 3 */:
                RideAutoAcceptService rideAutoAcceptService4 = RideAutoAcceptService.O4;
                rideAutoAcceptService.T5(linearLayout);
                break;
            case LinkWire.F_ERROR /* 4 */:
                RideAutoAcceptService rideAutoAcceptService5 = RideAutoAcceptService.O4;
                rideAutoAcceptService.T5(linearLayout);
                break;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                RideAutoAcceptService rideAutoAcceptService6 = RideAutoAcceptService.O4;
                rideAutoAcceptService.T5(linearLayout);
                break;
            case LinkWire.F_DESTROY /* 6 */:
                RideAutoAcceptService rideAutoAcceptService7 = RideAutoAcceptService.O4;
                rideAutoAcceptService.T5(linearLayout);
                break;
            case 7:
                RideAutoAcceptService rideAutoAcceptService8 = RideAutoAcceptService.O4;
                rideAutoAcceptService.T5(linearLayout);
                break;
            default:
                RideAutoAcceptService rideAutoAcceptService9 = RideAutoAcceptService.O4;
                rideAutoAcceptService.T5(linearLayout);
                break;
        }
    }
}
