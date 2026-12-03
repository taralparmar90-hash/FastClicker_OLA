package x;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class wk implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ xk a;

    public wk(xk xkVar) {
        this.a = xkVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
        xk xkVar = this.a;
        xkVar.c.setAlpha(iFloatValue);
        xkVar.d.setAlpha(iFloatValue);
        xkVar.s.invalidate();
    }
}
