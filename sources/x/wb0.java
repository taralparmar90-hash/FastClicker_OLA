package x;

import com.fastclicker.RideAutoAcceptService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wb0 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ RideAutoAcceptService g;
    public final /* synthetic */ String h;
    public final /* synthetic */ long i;
    public final /* synthetic */ long j;

    public /* synthetic */ wb0(RideAutoAcceptService rideAutoAcceptService, long j, String str, long j2) {
        this.f = 0;
        this.g = rideAutoAcceptService;
        this.i = j;
        this.h = str;
        this.j = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        boolean zN6;
        boolean zA4;
        int i = this.f;
        RideAutoAcceptService rideAutoAcceptService = this.g;
        long j2 = this.j;
        String str = this.h;
        switch (i) {
            case 0:
                if (this.i == rideAutoAcceptService.N.get() && rideAutoAcceptService.N6() && rideAutoAcceptService.z4()) {
                    rideAutoAcceptService.c6(str + ":render+" + j2, true);
                    return;
                }
                return;
            default:
                AtomicLong atomicLong = rideAutoAcceptService.h2;
                AtomicBoolean atomicBoolean = rideAutoAcceptService.i2;
                try {
                    rideAutoAcceptService.C6(str);
                    if (j != j2) {
                        if (zN6) {
                            if (!zA4) {
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                } catch (RuntimeException unused) {
                    if (j == j2) {
                        return;
                    }
                    if (!zN6) {
                        return;
                    } else {
                        if (!zA4) {
                            return;
                        }
                    }
                } finally {
                    atomicBoolean.set(false);
                    if (atomicLong.get() != j2 && rideAutoAcceptService.N6() && rideAutoAcceptService.A4()) {
                        rideAutoAcceptService.d6("coalesced:uber-native-windows");
                    }
                }
                break;
        }
    }

    public /* synthetic */ wb0(RideAutoAcceptService rideAutoAcceptService, String str, long j) {
        this.f = 1;
        this.g = rideAutoAcceptService;
        this.h = str;
        this.i = 0L;
        this.j = j;
    }
}
