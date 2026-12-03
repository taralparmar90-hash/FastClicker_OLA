package x;

import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c10 implements ThreadFactory {
    public final /* synthetic */ int a;

    public /* synthetic */ c10(int i) {
        this.a = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int i = 1;
        switch (this.a) {
            case 0:
                Thread thread = new Thread(runnable, "fc-ola-index-" + e10.d.incrementAndGet());
                thread.setDaemon(true);
                thread.setPriority(10);
                return thread;
            case 1:
                String[] strArr = y10.a;
                Thread thread2 = new Thread(new p10(0, runnable), "fastclicker-ola-input");
                thread2.setDaemon(true);
                thread2.setPriority(10);
                return thread2;
            case 2:
                String[] strArr2 = y10.a;
                Thread thread3 = new Thread(runnable, "FC-OlaTapWatchdog");
                thread3.setDaemon(true);
                return thread3;
            case LinkWire.F_EXIT /* 3 */:
                String[] strArr3 = y10.a;
                Thread thread4 = new Thread(runnable, "FC-ShizukuStandby");
                thread4.setDaemon(true);
                return thread4;
            case LinkWire.F_ERROR /* 4 */:
                String[] strArr4 = y10.a;
                Thread thread5 = new Thread(runnable, "FC-OlaShellWarm");
                thread5.setDaemon(true);
                return thread5;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                String[] strArr5 = y10.a;
                Thread thread6 = new Thread(runnable, "FC-UberInput");
                thread6.setDaemon(true);
                thread6.setPriority(10);
                return thread6;
            case LinkWire.F_DESTROY /* 6 */:
                String[] strArr6 = y10.a;
                Thread thread7 = new Thread(runnable, "FC-UberOfferInput");
                thread7.setDaemon(true);
                thread7.setPriority(10);
                return thread7;
            case 7:
                String[] strArr7 = y10.a;
                Thread thread8 = new Thread(runnable, "fastclicker-rapido-shell");
                thread8.setDaemon(true);
                return thread8;
            case 8:
                String[] strArr8 = y10.a;
                Thread thread9 = new Thread(runnable, "fastclicker-uber-porter-input");
                thread9.setDaemon(true);
                thread9.setPriority(10);
                return thread9;
            case 9:
                String[] strArr9 = y10.a;
                Thread thread10 = new Thread(runnable, "fastclicker-shizuku-probe");
                thread10.setDaemon(true);
                thread10.setPriority(1);
                return thread10;
            case LinkWire.IN_TAP /* 10 */:
                String[] strArr10 = y10.a;
                Thread thread11 = new Thread(runnable, "fastclicker-survival");
                thread11.setDaemon(true);
                thread11.setPriority(1);
                return thread11;
            case LinkWire.IN_TAP_DIRECT /* 11 */:
                String[] strArr11 = y10.a;
                Thread thread12 = new Thread(runnable, "FC-OlaTap");
                thread12.setDaemon(true);
                thread12.setPriority(10);
                return thread12;
            case LinkWire.IN_SWIPE /* 12 */:
                String[] strArr12 = y10.a;
                Thread thread13 = new Thread(runnable, "FC-OlaReadyInput");
                thread13.setDaemon(true);
                thread13.setPriority(10);
                return thread13;
            case LinkWire.IN_PING /* 13 */:
                AtomicLong atomicLong = a20.a;
                Thread thread14 = new Thread(runnable, "Ola-helper-io");
                thread14.setDaemon(true);
                return thread14;
            case 14:
                AtomicLong atomicLong2 = a20.a;
                Thread thread15 = new Thread(runnable, "Ola-helper-deadline");
                thread15.setDaemon(true);
                return thread15;
            case 15:
                AtomicLong atomicLong3 = a20.a;
                Thread thread16 = new Thread(runnable, "Ola-helper-close");
                thread16.setDaemon(true);
                return thread16;
            case 16:
                AtomicInteger atomicInteger = p20.l;
                Thread thread17 = new Thread(runnable, "FC-OlaPipeCleanup");
                thread17.setDaemon(true);
                return thread17;
            case 17:
                AtomicInteger atomicInteger2 = p20.l;
                Thread thread18 = new Thread(runnable, "FC-OlaSubmittedPipe");
                thread18.setDaemon(true);
                return thread18;
            case 18:
                RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
                Thread thread19 = new Thread(new p10(4, runnable), "Ola-SinglePassEvent");
                thread19.setDaemon(true);
                thread19.setPriority(10);
                return thread19;
            case 19:
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                Thread thread20 = new Thread(new p10(i, runnable), "Ola-PreparedInput");
                thread20.setDaemon(true);
                thread20.setPriority(10);
                return thread20;
            case 20:
                RideAutoAcceptService rideAutoAcceptService3 = RideAutoAcceptService.O4;
                Thread thread21 = new Thread(runnable, "Ola-Outcome");
                thread21.setDaemon(true);
                return thread21;
            case 21:
                RideAutoAcceptService rideAutoAcceptService4 = RideAutoAcceptService.O4;
                Thread thread22 = new Thread(new p10(5, runnable), "Ola-FastCapture");
                thread22.setDaemon(true);
                return thread22;
            case 22:
                RideAutoAcceptService rideAutoAcceptService5 = RideAutoAcceptService.O4;
                Thread thread23 = new Thread(runnable, "Ola-Verify");
                thread23.setDaemon(true);
                return thread23;
            default:
                RideAutoAcceptService rideAutoAcceptService6 = RideAutoAcceptService.O4;
                Thread thread24 = new Thread(new p10(2, runnable), "Uber-Input");
                thread24.setDaemon(true);
                return thread24;
        }
    }
}
