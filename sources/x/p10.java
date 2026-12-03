package x;

import android.os.Process;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p10 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Runnable g;

    public /* synthetic */ p10(int i, Runnable runnable) {
        this.f = i;
        this.g = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        Runnable runnable = this.g;
        switch (i) {
            case 0:
                try {
                    Process.setThreadPriority(-8);
                    break;
                } catch (Throwable unused) {
                }
                runnable.run();
                break;
            case 1:
                RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
                try {
                    Process.setThreadPriority(-8);
                    break;
                } catch (Throwable unused2) {
                }
                runnable.run();
                break;
            case 2:
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                try {
                    Process.setThreadPriority(-8);
                    break;
                } catch (Throwable unused3) {
                }
                runnable.run();
                break;
            case LinkWire.F_EXIT /* 3 */:
                RideAutoAcceptService rideAutoAcceptService3 = RideAutoAcceptService.O4;
                try {
                    Process.setThreadPriority(-8);
                    break;
                } catch (Throwable unused4) {
                }
                runnable.run();
                break;
            case LinkWire.F_ERROR /* 4 */:
                RideAutoAcceptService rideAutoAcceptService4 = RideAutoAcceptService.O4;
                try {
                    Process.setThreadPriority(-8);
                    break;
                } catch (Throwable unused5) {
                }
                runnable.run();
                break;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                RideAutoAcceptService rideAutoAcceptService5 = RideAutoAcceptService.O4;
                try {
                    Process.setThreadPriority(10);
                    break;
                } catch (Throwable unused6) {
                }
                runnable.run();
                break;
            default:
                RideAutoAcceptService rideAutoAcceptService6 = RideAutoAcceptService.O4;
                try {
                    Process.setThreadPriority(10);
                    break;
                } catch (Throwable unused7) {
                }
                runnable.run();
                break;
        }
    }
}
