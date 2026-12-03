package x;

import android.os.SystemClock;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final class jh implements Runnable {
    public final /* synthetic */ long f;
    public final /* synthetic */ float g;
    public final /* synthetic */ float h;
    public final /* synthetic */ nh i;

    public jh(nh nhVar, long j, float f, float f2) {
        this.i = nhVar;
        this.f = j;
        this.g = f;
        this.h = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float fMin = Math.min(1.0f, (SystemClock.uptimeMillis() - this.f) / 220.0f);
        float f = 1.0f - fMin;
        nh nhVar = this.i;
        FrameLayout frameLayout = nhVar.d;
        float f2 = this.h;
        float f3 = this.g;
        frameLayout.setX(((f2 - f3) * (1.0f - (f * f))) + f3);
        if (fMin < 1.0f) {
            nhVar.c.postDelayed(this, 16L);
        }
    }
}
