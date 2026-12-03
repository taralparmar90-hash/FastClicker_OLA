package x;

import android.view.View;
import com.fastclicker.RideAutoAcceptService;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jb0 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;

    public /* synthetic */ jb0(int i, int i2, Object obj) {
        this.f = i2;
        this.h = obj;
        this.g = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f) {
            case 0:
                ((va0) this.h).Z(this.g);
                break;
            case 1:
                w00 w00Var = (w00) this.h;
                Pattern pattern = w00.h;
                w00Var.c("Filter matched, but the Accept button was not available before the ride disappeared.", this.g);
                break;
            case 2:
                RideAutoAcceptService rideAutoAcceptService = (RideAutoAcceptService) this.h;
                rideAutoAcceptService.getClass();
                Objects.toString(rideAutoAcceptService.z0);
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.h;
                View view = (View) sideSheetBehavior.p.get();
                if (view != null) {
                    sideSheetBehavior.t(view, this.g, false);
                }
                break;
        }
    }
}
