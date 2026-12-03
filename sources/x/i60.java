package x;

import android.accessibilityservice.AccessibilityService;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityNodeInfo;
import com.fastclicker.RideAutoAcceptService;
import java.util.function.BooleanSupplier;

/* JADX INFO: loaded from: classes.dex */
public final class i60 implements Runnable {
    public final /* synthetic */ BooleanSupplier f;
    public final /* synthetic */ long g;
    public final /* synthetic */ Runnable h;
    public final /* synthetic */ AccessibilityService i;
    public final /* synthetic */ boolean j;

    public i60(BooleanSupplier booleanSupplier, long j, fh fhVar, RideAutoAcceptService rideAutoAcceptService, boolean z) {
        this.f = booleanSupplier;
        this.g = j;
        this.h = fhVar;
        this.i = rideAutoAcceptService;
        this.j = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (!this.f.getAsBoolean() && !j60.c && SystemClock.elapsedRealtime() - this.g <= 14000) {
                AccessibilityNodeInfo rootInActiveWindow = this.i.getRootInActiveWindow();
                if (rootInActiveWindow != null) {
                    try {
                        if (rootInActiveWindow.getPackageName() != null && !this.i.getPackageName().contentEquals(rootInActiveWindow.getPackageName())) {
                            boolean zA = this.j ? j60.a(rootInActiveWindow) : j60.b(rootInActiveWindow);
                            AccessibilityService accessibilityService = this.i;
                            StringBuilder sb = new StringBuilder("doctor screen ");
                            sb.append((Object) rootInActiveWindow.getPackageName());
                            sb.append(zA ? ": pressed" : ": nothing to press");
                            wt.a(accessibilityService, sb.toString());
                        }
                        rootInActiveWindow.recycle();
                    } catch (Throwable th) {
                        try {
                            rootInActiveWindow.recycle();
                        } catch (Throwable unused) {
                        }
                        throw th;
                    }
                }
                j60.a.postDelayed(this, 650L);
                return;
            }
            j60.b = false;
            Runnable runnable = this.h;
            if (runnable != null) {
                runnable.run();
            }
        } catch (Throwable unused2) {
        }
    }
}
