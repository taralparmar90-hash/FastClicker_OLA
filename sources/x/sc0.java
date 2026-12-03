package x;

import android.os.SystemClock;
import com.fastclicker.RideAutoAcceptService;
import java.util.function.BooleanSupplier;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sc0 implements BooleanSupplier {
    public final /* synthetic */ int a;
    public final /* synthetic */ RideAutoAcceptService b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ String f;
    public final /* synthetic */ long g;

    public /* synthetic */ sc0(long j, long j2, long j3, long j4, RideAutoAcceptService rideAutoAcceptService, String str) {
        this.a = 0;
        this.b = rideAutoAcceptService;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.g = j4;
        this.f = str;
    }

    @Override // java.util.function.BooleanSupplier
    public final boolean getAsBoolean() {
        int i = this.a;
        long j = this.g;
        String str = this.f;
        long j2 = this.e;
        long j3 = this.d;
        long j4 = this.c;
        RideAutoAcceptService rideAutoAcceptService = this.b;
        switch (i) {
            case 0:
                return j4 == rideAutoAcceptService.y2.get() && j3 == rideAutoAcceptService.D.get() && j2 == rideAutoAcceptService.w2.get() && j == rideAutoAcceptService.X.get() && str.equals(rideAutoAcceptService.g1()) && rideAutoAcceptService.f5();
            case 1:
                return rideAutoAcceptService.c0.get() && j4 == rideAutoAcceptService.i0.get() && rideAutoAcceptService.S3.get() != j4 && j3 == rideAutoAcceptService.O3.get() && j2 == rideAutoAcceptService.Q3.get() && str.equals(rideAutoAcceptService.g1()) && rideAutoAcceptService.N6() && rideAutoAcceptService.A4() && oo0.K(0, j, SystemClock.uptimeMillis());
            default:
                return rideAutoAcceptService.c0.get() && j4 == rideAutoAcceptService.i0.get() && j3 == rideAutoAcceptService.O3.get() && j2 == rideAutoAcceptService.Q3.get() && str.equals(rideAutoAcceptService.g1()) && rideAutoAcceptService.N6() && rideAutoAcceptService.A4() && oo0.K(0, j, SystemClock.uptimeMillis());
        }
    }

    public /* synthetic */ sc0(RideAutoAcceptService rideAutoAcceptService, long j, long j2, long j3, String str, long j4, int i) {
        this.a = i;
        this.b = rideAutoAcceptService;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = str;
        this.g = j4;
    }
}
