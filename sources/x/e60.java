package x;

import com.fastclicker.link.PowerLinkPairingService;

/* JADX INFO: loaded from: classes.dex */
public final class e60 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ PowerLinkPairingService g;

    public /* synthetic */ e60(PowerLinkPairingService powerLinkPairingService, int i) {
        this.f = i;
        this.g = powerLinkPairingService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        PowerLinkPairingService powerLinkPairingService = this.g;
        switch (i) {
            case 0:
                boolean z = PowerLinkPairingService.m;
                powerLinkPairingService.l();
                break;
            default:
                if (powerLinkPairingService.i) {
                    i2 i2Var = powerLinkPairingService.h;
                    if (i2Var != null) {
                        i2Var.c();
                    }
                    powerLinkPairingService.d();
                    powerLinkPairingService.j.postDelayed(this, 20000L);
                    break;
                }
                break;
        }
    }
}
