package x;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class b60 implements ValueAnimator.AnimatorUpdateListener {
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        c60 c60Var = d60.f;
        if (c60Var != null) {
            c60Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        }
        c60 c60Var2 = d60.f;
        if (c60Var2 != null) {
            c60Var2.invalidate();
        }
    }
}
