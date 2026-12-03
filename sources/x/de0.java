package x;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import com.fastclicker.RideAutoAcceptService;

/* JADX INFO: loaded from: classes.dex */
public final class de0 extends AccessibilityService.GestureResultCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ se0 g;
    public final /* synthetic */ long h;
    public final /* synthetic */ Runnable i;
    public final /* synthetic */ RideAutoAcceptService j;

    public de0(int i, int i2, int i3, int i4, long j, se0 se0Var, RideAutoAcceptService rideAutoAcceptService, Runnable runnable, Runnable runnable2, boolean z) {
        this.j = rideAutoAcceptService;
        this.a = i;
        this.b = z;
        this.c = runnable;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = se0Var;
        this.h = j;
        this.i = runnable2;
    }

    @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
    public final void onCancelled(GestureDescription gestureDescription) {
        Runnable runnable;
        this.c.run();
        if (this.h != this.j.v2.get() || (runnable = this.i) == null) {
            return;
        }
        runnable.run();
    }

    @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
    public final void onCompleted(GestureDescription gestureDescription) {
        int i;
        boolean z = this.b;
        Runnable runnable = this.c;
        if (z || (i = this.a) <= 0) {
            runnable.run();
            return;
        }
        try {
            RideAutoAcceptService rideAutoAcceptService = this.j;
            int i2 = this.d;
            int i3 = this.e;
            int i4 = this.f;
            int i5 = i - 1;
            se0 se0Var = this.g;
            Runnable runnable2 = this.c;
            long j = this.h;
            Runnable runnable3 = this.i;
            RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
            rideAutoAcceptService.r0(i2, i3, i4, i5, se0Var, true, runnable2, j, runnable3);
        } catch (RuntimeException unused) {
            runnable.run();
        }
    }
}
