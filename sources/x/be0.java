package x;

import android.os.Handler;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;

/* JADX INFO: loaded from: classes.dex */
public final class be0 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ RideAutoAcceptService g;

    public /* synthetic */ be0(RideAutoAcceptService rideAutoAcceptService, int i) {
        this.f = i;
        this.g = rideAutoAcceptService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RideAutoAcceptService rideAutoAcceptService;
        be0 be0Var;
        RideAutoAcceptService rideAutoAcceptService2;
        long j;
        long jMin;
        try {
            switch (this.f) {
                case 0:
                    RideAutoAcceptService.f(this.g);
                    if (this.g.f != null) {
                        if (be0Var != null) {
                            rideAutoAcceptService2 = this.g;
                            Handler handler = rideAutoAcceptService2.f;
                        }
                    }
                    return;
                case 1:
                    if (this.g.i1 == this && this.g.N6()) {
                        if (this.g.x4()) {
                            y10.k();
                        } else {
                            y10.E();
                        }
                        if (this.g.z4()) {
                            y10.l();
                        } else {
                            y10.F();
                        }
                        RideAutoAcceptService rideAutoAcceptService3 = this.g;
                        if (rideAutoAcceptService3.f == null || rideAutoAcceptService3.i1 != this) {
                            return;
                        }
                        this.g.f.postDelayed(this, 10000L);
                        return;
                    }
                    return;
                case 2:
                    this.g.z1 = System.currentTimeMillis();
                    try {
                        try {
                            RideAutoAcceptService rideAutoAcceptService4 = this.g;
                            if (rideAutoAcceptService4.g == null || !rideAutoAcceptService4.N6()) {
                                j = 1000;
                            } else {
                                boolean zZ4 = this.g.z4();
                                boolean zX4 = this.g.x4();
                                boolean zY4 = this.g.y4();
                                boolean zA4 = this.g.A4();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                boolean z = jCurrentTimeMillis < Math.max(this.g.C1, this.g.x1) + 3500;
                                if (zZ4) {
                                    System.currentTimeMillis();
                                    long j2 = this.g.C1;
                                    RideAutoAcceptService rideAutoAcceptService5 = this.g;
                                    System.currentTimeMillis();
                                    rideAutoAcceptService5.getClass();
                                }
                                if (zY4) {
                                    RideAutoAcceptService rideAutoAcceptService6 = this.g;
                                    if (rideAutoAcceptService6.P0 != null && !z && jCurrentTimeMillis - rideAutoAcceptService6.C1 < 15000 && jCurrentTimeMillis - this.g.B1 >= 2000) {
                                        this.g.B1 = jCurrentTimeMillis;
                                        this.g.b6("scanner-hot");
                                    }
                                }
                                if (zA4 && !z && jCurrentTimeMillis - this.g.C1 < 15000 && jCurrentTimeMillis - this.g.A1 >= 2000) {
                                    this.g.A1 = jCurrentTimeMillis;
                                    this.g.d6("scanner-hot");
                                }
                                long jMax = Math.max(this.g.C1, this.g.x1) + 3500;
                                if (zZ4 || zX4 || zY4 || zA4) {
                                    boolean z2 = System.currentTimeMillis() < jMax;
                                    long j3 = 5;
                                    if (z2 && zZ4) {
                                        switch (this.g.M0()) {
                                            case 1:
                                                j3 = 40;
                                                break;
                                            case 2:
                                                j3 = 32;
                                                break;
                                            case LinkWire.F_EXIT /* 3 */:
                                                j3 = 26;
                                                break;
                                            case LinkWire.F_ERROR /* 4 */:
                                                j3 = 20;
                                                break;
                                            case LinkWire.F_STDIN_CLOSE /* 5 */:
                                                j3 = 16;
                                                break;
                                            case LinkWire.F_DESTROY /* 6 */:
                                                j3 = 13;
                                                break;
                                            case 7:
                                            default:
                                                j3 = 10;
                                                break;
                                            case 8:
                                                j3 = 7;
                                                break;
                                            case 9:
                                                break;
                                            case LinkWire.IN_TAP /* 10 */:
                                                j3 = 3;
                                                break;
                                            case LinkWire.IN_TAP_DIRECT /* 11 */:
                                                j3 = 2;
                                                break;
                                            case LinkWire.IN_SWIPE /* 12 */:
                                            case LinkWire.IN_PING /* 13 */:
                                            case 14:
                                                j3 = 1;
                                                break;
                                        }
                                        jMin = Math.max(j3, 20L);
                                    } else if (z2) {
                                        j = 20;
                                    } else if (zY4 || zA4) {
                                        switch (this.g.M0()) {
                                            case 1:
                                                j3 = 500;
                                                break;
                                            case 2:
                                                j3 = 400;
                                                break;
                                            case LinkWire.F_EXIT /* 3 */:
                                                j3 = 320;
                                                break;
                                            case LinkWire.F_ERROR /* 4 */:
                                                j3 = 250;
                                                break;
                                            case LinkWire.F_STDIN_CLOSE /* 5 */:
                                                j3 = 200;
                                                break;
                                            case LinkWire.F_DESTROY /* 6 */:
                                                j3 = 160;
                                                break;
                                            case 7:
                                            default:
                                                j3 = 120;
                                                break;
                                            case 8:
                                                j3 = 80;
                                                break;
                                            case 9:
                                                j3 = 50;
                                                break;
                                            case LinkWire.IN_TAP /* 10 */:
                                                j3 = 30;
                                                break;
                                            case LinkWire.IN_TAP_DIRECT /* 11 */:
                                                j3 = 18;
                                                break;
                                            case LinkWire.IN_SWIPE /* 12 */:
                                                j3 = 10;
                                                break;
                                            case LinkWire.IN_PING /* 13 */:
                                                break;
                                            case 14:
                                                j3 = 3;
                                                break;
                                        }
                                        jMin = Math.min(j3, 500L);
                                    } else {
                                        jMin = 500;
                                    }
                                    j = jMin;
                                } else {
                                    j = 450;
                                }
                            }
                            Handler handler2 = this.g.u1;
                            if (!this.g.w1.get() || handler2 == null) {
                                return;
                            }
                            handler2.postDelayed(this, j);
                            return;
                        } catch (Exception e) {
                            e.getMessage();
                            Handler handler3 = this.g.u1;
                            if (!this.g.w1.get() || handler3 == null) {
                                return;
                            }
                            handler3.postDelayed(this, 300L);
                            return;
                        }
                    } catch (Throwable th) {
                        Handler handler4 = this.g.u1;
                        if (this.g.w1.get() && handler4 != null) {
                            handler4.postDelayed(this, 1000L);
                        }
                        throw th;
                    }
                case LinkWire.F_EXIT /* 3 */:
                    RideAutoAcceptService.b7();
                    return;
                case LinkWire.F_ERROR /* 4 */:
                    if (this.g.M1 == this) {
                        RideAutoAcceptService rideAutoAcceptService7 = RideAutoAcceptService.O4;
                        RideAutoAcceptService rideAutoAcceptService8 = this.g;
                        if (rideAutoAcceptService7 != rideAutoAcceptService8) {
                            return;
                        }
                        try {
                            RideAutoAcceptService.g(rideAutoAcceptService8);
                            break;
                        } catch (RuntimeException unused) {
                        }
                        RideAutoAcceptService rideAutoAcceptService9 = this.g;
                        Handler handler5 = rideAutoAcceptService9.f;
                        if (handler5 == null || rideAutoAcceptService9.M1 != this) {
                            return;
                        }
                        handler5.postDelayed(this, 4000L);
                        return;
                    }
                    return;
                default:
                    RideAutoAcceptService rideAutoAcceptService10 = RideAutoAcceptService.O4;
                    RideAutoAcceptService rideAutoAcceptService11 = this.g;
                    if (!rideAutoAcceptService11.N6() && !rideAutoAcceptService11.a7()) {
                        rideAutoAcceptService11.h = null;
                        return;
                    }
                    new Thread(new gl(6, this), "fc-update-live").start();
                    long j4 = rideAutoAcceptService11.g.getLong("planVerifiedAt", 0L);
                    if (!rideAutoAcceptService11.N6() || System.currentTimeMillis() - j4 >= 180000) {
                        rideAutoAcceptService11.W5();
                    }
                    if (rideAutoAcceptService11.h == this) {
                        rideAutoAcceptService11.f.postDelayed(this, 60000L);
                        return;
                    }
                    return;
            }
        } catch (Exception e2) {
            e2.getMessage();
            if (this.g.f != null) {
                if (be0Var != null) {
                    rideAutoAcceptService2 = this.g;
                }
            }
        } finally {
            rideAutoAcceptService = this.g;
            if (rideAutoAcceptService.f != null) {
                this.g.f.postDelayed(this, 500L);
            }
        }
        rideAutoAcceptService = this.g;
        if (rideAutoAcceptService.f != null && rideAutoAcceptService.g1 != null) {
            this.g.f.postDelayed(this, 500L);
        }
    }
}
