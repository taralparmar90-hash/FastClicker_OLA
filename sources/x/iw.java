package x;

import android.content.ContextWrapper;
import android.widget.Toast;
import com.fastclicker.MainActivity;
import com.fastclicker.RideAutoAcceptService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class iw implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ ContextWrapper i;

    public /* synthetic */ iw(ContextWrapper contextWrapper, boolean z, boolean z2, int i) {
        this.f = i;
        this.i = contextWrapper;
        this.g = z;
        this.h = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        int i = this.f;
        boolean z = this.h;
        boolean z2 = this.g;
        ContextWrapper contextWrapper = this.i;
        switch (i) {
            case 0:
                MainActivity mainActivity = (MainActivity) contextWrapper;
                int i2 = MainActivity.Q3;
                mainActivity.getClass();
                if (z2) {
                    str = z ? "Developer Options hidden." : "Developer Options restored.";
                } else {
                    str = "Command failed. Check the Power Link status.";
                }
                Toast.makeText(mainActivity, str, 0).show();
                break;
            default:
                RideAutoAcceptService rideAutoAcceptService = (RideAutoAcceptService) contextWrapper;
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                rideAutoAcceptService.getClass();
                if (z2 && z && rideAutoAcceptService.g.getBoolean("autoAccept", false)) {
                    str2 = "FastClicker online";
                } else {
                    str2 = (z2 && z) ? "FastClicker paused" : "Plan required - FastClicker locked";
                }
                rideAutoAcceptService.U7(str2, (z2 && z) ? rideAutoAcceptService.a8() : "Buy or activate a plan to start auto-accept");
                break;
        }
    }
}
