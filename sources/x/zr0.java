package x;

import android.view.WindowInsetsAnimation;

/* JADX INFO: loaded from: classes.dex */
public final class zr0 extends as0 {
    public final WindowInsetsAnimation e;

    public zr0(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    @Override // x.as0
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // x.as0
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // x.as0
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // x.as0
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
