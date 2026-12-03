package x;

import com.fastclicker.link.PowerLinkActivity;
import com.fastclicker.link.core.LinkWire;

/* JADX INFO: loaded from: classes.dex */
public final class z40 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ PowerLinkActivity g;

    public /* synthetic */ z40(PowerLinkActivity powerLinkActivity, int i) {
        this.f = i;
        this.g = powerLinkActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        PowerLinkActivity powerLinkActivity = this.g;
        switch (i) {
            case 0:
                h50.u(powerLinkActivity, "stopped by the user");
                int i2 = PowerLinkActivity.v;
                powerLinkActivity.f();
                break;
            case 1:
                int i3 = PowerLinkActivity.v;
                powerLinkActivity.e();
                break;
            case 2:
                v50.J(powerLinkActivity);
                powerLinkActivity.f();
                break;
            case LinkWire.F_EXIT /* 3 */:
                int i4 = PowerLinkActivity.v;
                powerLinkActivity.e();
                break;
            case LinkWire.F_ERROR /* 4 */:
                v50.u(powerLinkActivity);
                break;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                String[] strArr = new String[1];
                int i5 = PowerLinkActivity.v;
                powerLinkActivity.getClass();
                strArr[0] = v50.e() == 1 ? "permission monitoring" : "Security settings";
                v50.v(powerLinkActivity, null, strArr);
                break;
            case LinkWire.F_DESTROY /* 6 */:
                v50.v(powerLinkActivity, "enable_adb", "USB debugging");
                break;
            case 7:
                v50.w(powerLinkActivity);
                break;
            case 8:
                v50.v(powerLinkActivity, "adb_authorization_timeout", "authori");
                break;
            case 9:
                int i6 = PowerLinkActivity.v;
                powerLinkActivity.f();
                powerLinkActivity.f.postDelayed(this, 500L);
                break;
            case LinkWire.IN_TAP /* 10 */:
                int i7 = PowerLinkActivity.v;
                powerLinkActivity.h();
                break;
            default:
                int i8 = PowerLinkActivity.v;
                powerLinkActivity.f();
                break;
        }
    }
}
