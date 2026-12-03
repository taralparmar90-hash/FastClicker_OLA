package x;

import android.R;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.widget.Toast;
import com.fastclicker.MainActivity;
import com.fastclicker.RideAutoAcceptService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jc0 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ RideAutoAcceptService g;
    public final /* synthetic */ String h;

    public /* synthetic */ jc0(RideAutoAcceptService rideAutoAcceptService, String str, int i) {
        this.f = i;
        this.g = rideAutoAcceptService;
        this.h = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = true;
        switch (this.f) {
            case 0:
                RideAutoAcceptService rideAutoAcceptService = this.g;
                String str = this.h;
                synchronized (rideAutoAcceptService.K2) {
                    if (rideAutoAcceptService.L2 == null && rideAutoAcceptService.M2 == null) {
                        rideAutoAcceptService.L.set(true);
                        long j = rideAutoAcceptService.w2.get();
                        long j2 = rideAutoAcceptService.y2.get();
                        long j3 = rideAutoAcceptService.x2.get();
                        try {
                            rideAutoAcceptService.w6(str);
                            rideAutoAcceptService.M.set(0L);
                            rideAutoAcceptService.L.set(false);
                            if (rideAutoAcceptService.J.getAndSet(false)) {
                                boolean andSet = rideAutoAcceptService.K.getAndSet(false);
                                synchronized (rideAutoAcceptService.K2) {
                                    try {
                                        if (rideAutoAcceptService.L2 == null && rideAutoAcceptService.M2 == null) {
                                            z = false;
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                    break;
                                }
                                if (andSet || z || j3 == rideAutoAcceptService.x2.get() || j != rideAutoAcceptService.w2.get() || j2 != rideAutoAcceptService.y2.get()) {
                                    rideAutoAcceptService.c6("coalesced", andSet);
                                    return;
                                }
                                return;
                            }
                            return;
                        } catch (Throwable th2) {
                            rideAutoAcceptService.M.set(0L);
                            rideAutoAcceptService.L.set(false);
                            if (rideAutoAcceptService.J.getAndSet(false)) {
                                boolean andSet2 = rideAutoAcceptService.K.getAndSet(false);
                                synchronized (rideAutoAcceptService.K2) {
                                    try {
                                        if (rideAutoAcceptService.L2 == null && rideAutoAcceptService.M2 == null) {
                                            z = false;
                                        }
                                        if (andSet2 || z || j3 == rideAutoAcceptService.x2.get() || j != rideAutoAcceptService.w2.get() || j2 != rideAutoAcceptService.y2.get()) {
                                            rideAutoAcceptService.c6("coalesced", andSet2);
                                        }
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                }
                            }
                            throw th2;
                        }
                    }
                    rideAutoAcceptService.M.set(0L);
                    rideAutoAcceptService.J.set(false);
                    rideAutoAcceptService.K.set(false);
                    rideAutoAcceptService.C4();
                    return;
                }
            case 1:
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                RideAutoAcceptService rideAutoAcceptService3 = this.g;
                rideAutoAcceptService3.e6();
                String str2 = this.h;
                rideAutoAcceptService3.U7("Plan required - FastClicker locked", str2);
                Intent intent = new Intent(rideAutoAcceptService3, (Class<?>) MainActivity.class);
                intent.addFlags(805306368);
                PendingIntent activity = PendingIntent.getActivity(rideAutoAcceptService3, 32, intent, 201326592);
                k00 k00Var = new k00(rideAutoAcceptService3, "fc_alerts");
                k00Var.q.icon = R.drawable.ic_dialog_info;
                k00Var.e = k00.c("Trial completed - Choose a plan");
                k00Var.f = k00.c(str2);
                i00 i00Var = new i00();
                i00Var.b = k00.c(str2);
                k00Var.e(i00Var);
                k00Var.h = 1;
                k00Var.d(16, true);
                k00Var.g = activity;
                NotificationManager notificationManager = (NotificationManager) rideAutoAcceptService3.getSystemService("notification");
                if (notificationManager != null) {
                    notificationManager.notify(1004, k00Var.b());
                    return;
                }
                return;
            default:
                RideAutoAcceptService rideAutoAcceptService4 = RideAutoAcceptService.O4;
                Toast.makeText(this.g.getApplicationContext(), this.h, 1).show();
                return;
        }
    }
}
