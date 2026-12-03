package x;

import android.os.Build;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public final class bs0 {
    public as0 a;

    public bs0(int i, Interpolator interpolator, long j) {
        this.a = Build.VERSION.SDK_INT >= 30 ? new zr0(a0.m(i, interpolator, j)) : new wr0(i, interpolator, j);
    }
}
