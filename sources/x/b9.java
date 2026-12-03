package x;

import android.animation.ValueAnimator;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public final class b9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b9(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ux uxVar = ((BottomSheetBehavior) obj).i;
                if (uxVar != null) {
                    tx txVar = uxVar.f;
                    if (txVar.j != fFloatValue) {
                        txVar.j = fFloatValue;
                        uxVar.j = true;
                        uxVar.invalidateSelf();
                    }
                }
                break;
            default:
                ((TextInputLayout) obj).A0.k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
