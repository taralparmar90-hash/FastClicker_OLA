package x;

import android.content.Intent;
import android.os.Handler;
import android.os.SystemClock;
import com.fastclicker.RideAutoAcceptService;
import java.util.function.BooleanSupplier;

/* JADX INFO: loaded from: classes.dex */
public final class j50 implements Runnable {
    public final /* synthetic */ Intent f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ BooleanSupplier h;
    public final /* synthetic */ Runnable[] i;

    public j50(Intent intent, boolean z, i50 i50Var, Runnable[] runnableArr) {
        this.f = intent;
        this.g = z;
        this.h = i50Var;
        this.i = runnableArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n50.d = "Fixing on the screen";
        Intent intent = this.f;
        boolean z = this.g;
        BooleanSupplier booleanSupplier = this.h;
        fh fhVar = new fh(2, this);
        RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
        if (rideAutoAcceptService != null) {
            Handler handler = j60.a;
            synchronized (j60.class) {
                if (!j60.b) {
                    j60.b = true;
                    j60.c = false;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        rideAutoAcceptService.startActivity(intent.addFlags(268435456));
                        j60.a.postDelayed(new i60(booleanSupplier, jElapsedRealtime, fhVar, rideAutoAcceptService, z), 1100L);
                        return;
                    } catch (Throwable unused) {
                        j60.b = false;
                    }
                }
            }
        }
        this.i[0].run();
    }
}
