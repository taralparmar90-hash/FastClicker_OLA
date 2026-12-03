package x;

import android.view.View;
import android.widget.Toast;
import com.fastclicker.link.PowerLinkActivity;
import com.fastclicker.link.PowerLinkKeeperService;

/* JADX INFO: loaded from: classes.dex */
public final class a50 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ PowerLinkActivity g;

    public /* synthetic */ a50(PowerLinkActivity powerLinkActivity, int i) {
        this.f = i;
        this.g = powerLinkActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f;
        PowerLinkActivity powerLinkActivity = this.g;
        switch (i) {
            case 0:
                powerLinkActivity.finish();
                break;
            case 1:
                Runnable runnable = powerLinkActivity.r;
                if (runnable != null) {
                    runnable.run();
                }
                break;
            default:
                int i2 = PowerLinkActivity.v;
                powerLinkActivity.getClass();
                boolean zM = v50.m();
                boolean z = v50.s(powerLinkActivity) || v50.l(powerLinkActivity) || l2.d(powerLinkActivity) || v50.f(powerLinkActivity);
                if (zM || z) {
                    v50.J(powerLinkActivity);
                    if (!zM && !v50.R(powerLinkActivity)) {
                        Toast.makeText(powerLinkActivity, "After a phone restart Power Link needs Wi-Fi once. Turn Wi-Fi on", 1).show();
                        powerLinkActivity.e();
                    } else if (zM || v50.f(powerLinkActivity)) {
                        Toast.makeText(powerLinkActivity, "Connecting… If your phone asks, tap Allow", 1).show();
                    } else {
                        Toast.makeText(powerLinkActivity, "Turn on \"Wireless debugging\" and, if asked, tap Allow. FastClicker connects by itself.", 1).show();
                        PowerLinkKeeperService.a(powerLinkActivity);
                        v50.w(powerLinkActivity);
                    }
                    powerLinkActivity.f();
                } else {
                    Toast.makeText(powerLinkActivity, "This phone is not paired yet. Enter the pairing code once", 1).show();
                    powerLinkActivity.h();
                }
                break;
        }
    }
}
