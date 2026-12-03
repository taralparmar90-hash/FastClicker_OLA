package x;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class kk0 extends tl0 {
    @Override // x.tl0
    public final void e(cm0 cm0Var) {
        View view = cm0Var.b;
        if (view instanceof TextView) {
            cm0Var.a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // x.tl0
    public final void h(cm0 cm0Var) {
        View view = cm0Var.b;
        if (view instanceof TextView) {
            cm0Var.a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // x.tl0
    public final Animator l(ViewGroup viewGroup, cm0 cm0Var, cm0 cm0Var2) {
        if (cm0Var == null || cm0Var2 == null || !(cm0Var.b instanceof TextView)) {
            return null;
        }
        View view = cm0Var2.b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        HashMap map = cm0Var.a;
        HashMap map2 = cm0Var2.a;
        float fFloatValue = map.get("android:textscale:scale") != null ? ((Float) map.get("android:textscale:scale")).floatValue() : 1.0f;
        float fFloatValue2 = map2.get("android:textscale:scale") != null ? ((Float) map2.get("android:textscale:scale")).floatValue() : 1.0f;
        if (fFloatValue == fFloatValue2) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fFloatValue2);
        valueAnimatorOfFloat.addUpdateListener(new jk0(this, textView));
        return valueAnimatorOfFloat;
    }
}
