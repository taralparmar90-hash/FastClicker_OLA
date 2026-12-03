package x;

import android.os.Handler;
import com.fastclicker.RideAutoAcceptService;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cc0 implements Runnable {
    public final /* synthetic */ int f = 0;
    public final /* synthetic */ RideAutoAcceptService g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ String i;
    public final /* synthetic */ we0 j;
    public final /* synthetic */ long k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ cc0(RideAutoAcceptService rideAutoAcceptService, CompletableFuture completableFuture, we0 we0Var, long j, String str, String str2, boolean z) {
        this.g = rideAutoAcceptService;
        this.l = completableFuture;
        this.j = we0Var;
        this.k = j;
        this.i = str;
        this.m = str2;
        this.h = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        final RideAutoAcceptService rideAutoAcceptService = this.g;
        Object obj = this.m;
        Object obj2 = this.l;
        switch (i) {
            case 0:
                final we0 we0Var = this.j;
                final long j = this.k;
                final String str = this.i;
                final String str2 = (String) obj;
                final boolean z = this.h;
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                rideAutoAcceptService.getClass();
                Consumer consumer = new Consumer() { // from class: x.oc0
                    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj3) {
                        int iNumberOfTrailingZeros;
                        Integer num;
                        we0 we0Var2 = we0Var;
                        j80 j80Var = (j80) obj3;
                        RideAutoAcceptService rideAutoAcceptService3 = RideAutoAcceptService.O4;
                        RideAutoAcceptService rideAutoAcceptService4 = rideAutoAcceptService;
                        rideAutoAcceptService4.getClass();
                        int i2 = j80Var.a;
                        int i3 = j80Var.b;
                        if (i2 == 0 && i3 == -1) {
                            return;
                        }
                        AtomicLong atomicLong = rideAutoAcceptService4.D;
                        long j2 = atomicLong.get();
                        long j3 = j;
                        if (j3 == j2) {
                            boolean z2 = z;
                            if (z2 || rideAutoAcceptService4.F.get()) {
                                String strG1 = rideAutoAcceptService4.g1();
                                String str3 = str;
                                if (str3.equals(strG1)) {
                                    if (str2.equals(rideAutoAcceptService4.g.getString("planId", "")) && rideAutoAcceptService4.f5()) {
                                        if (i3 == -1) {
                                            int i4 = j80Var.a;
                                            if (Integer.bitCount(i4) == 1) {
                                                iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i4);
                                            } else {
                                                iNumberOfTrailingZeros = -1;
                                            }
                                        } else {
                                            iNumberOfTrailingZeros = -1;
                                        }
                                        if (iNumberOfTrailingZeros != -1 && !str3.isEmpty() && ((num = (Integer) rideAutoAcceptService4.Y.put(str3, Integer.valueOf(iNumberOfTrailingZeros))) == null || num.intValue() != iNumberOfTrailingZeros)) {
                                            rideAutoAcceptService4.g.edit().putInt("smartMethod.rapido.confirmedBurst.".concat(str3), iNumberOfTrailingZeros).apply();
                                        }
                                        if (z2) {
                                            return;
                                        }
                                        try {
                                            rideAutoAcceptService4.b0(we0Var2);
                                        } finally {
                                            if (j3 == atomicLong.get()) {
                                                rideAutoAcceptService4.F0();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                };
                final Handler handler = rideAutoAcceptService.f;
                Objects.requireNonNull(handler);
                ((CompletableFuture) obj2).thenAcceptAsync(consumer, new Executor() { // from class: x.pc0
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable) {
                        handler.post(runnable);
                    }
                });
                break;
            default:
                ze0 ze0Var = (ze0) obj;
                RideAutoAcceptService rideAutoAcceptService3 = RideAutoAcceptService.O4;
                rideAutoAcceptService.getClass();
                if (((BooleanSupplier) obj2).getAsBoolean() && rideAutoAcceptService.W.a(ze0Var)) {
                    if (this.h) {
                        if (this.i.equals(rideAutoAcceptService.g1()) && rideAutoAcceptService.f5()) {
                            rideAutoAcceptService.m(this.j, "Rapido", "missed", "No booking confirmation after input submission.");
                        }
                    }
                    if (this.k == rideAutoAcceptService.D.get()) {
                        rideAutoAcceptService.F0();
                    }
                    break;
                }
                break;
        }
    }

    public /* synthetic */ cc0(RideAutoAcceptService rideAutoAcceptService, uc0 uc0Var, ze0 ze0Var, boolean z, String str, we0 we0Var, long j) {
        this.g = rideAutoAcceptService;
        this.l = uc0Var;
        this.m = ze0Var;
        this.h = z;
        this.i = str;
        this.j = we0Var;
        this.k = j;
    }
}
