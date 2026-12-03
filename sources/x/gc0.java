package x;

import com.fastclicker.RideAutoAcceptService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gc0 implements ThreadFactory {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gc0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.a) {
            case 0:
                RideAutoAcceptService rideAutoAcceptService = (RideAutoAcceptService) this.b;
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                rideAutoAcceptService.getClass();
                Thread thread = new Thread(new p10(3, runnable), "Ola-EventInput");
                thread.setDaemon(true);
                thread.setPriority(10);
                rideAutoAcceptService.X1 = thread;
                return thread;
            default:
                String str = (String) this.b;
                RideAutoAcceptService rideAutoAcceptService3 = RideAutoAcceptService.O4;
                Thread thread2 = new Thread(new p10(6, runnable), th0.h(str, "-CardLog"));
                thread2.setDaemon(true);
                return thread2;
        }
    }
}
