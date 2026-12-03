package x;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class ur0 implements Runnable {
    public final /* synthetic */ View f;
    public final /* synthetic */ z4 g;
    public final /* synthetic */ ValueAnimator h;

    public ur0(View view, bs0 bs0Var, z4 z4Var, ValueAnimator valueAnimator) {
        this.f = view;
        this.g = z4Var;
        this.h = valueAnimator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wr0.h(this.f, this.g);
        this.h.start();
    }
}
