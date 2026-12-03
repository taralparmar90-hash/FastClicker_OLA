package x;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class oz implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ qz b;

    public oz(qz qzVar, float f) {
        this.b = qzVar;
        this.a = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.b.e(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.a);
    }
}
