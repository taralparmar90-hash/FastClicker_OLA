package x;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.os.Handler;
import android.os.Looper;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.BaseInterpolator;
import android.view.animation.OvershootInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import com.fastclicker.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class o60 {
    public static final PathInterpolator d;
    public final float a;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();

    static {
        new PathInterpolator(0.2f, 0.0f, 0.0f, 1.0f);
        d = new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f);
    }

    public o60(View view) {
        new ArrayList();
        new Handler(Looper.getMainLooper());
        this.a = view.getResources().getDisplayMetrics().density;
    }

    public static AnimatorSet b(View view, float f, long j, BaseInterpolator baseInterpolator) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, f));
        animatorSet.setDuration(j);
        animatorSet.setInterpolator(baseInterpolator);
        return animatorSet;
    }

    public final void a(View view, int... iArr) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        if (id != -1) {
            for (int i : iArr) {
                if (id == i) {
                    return;
                }
            }
        }
        if (view instanceof BottomNavigationView) {
            return;
        }
        if (view.isClickable() && !(view instanceof EditText) && !(view instanceof SeekBar) && (!(view instanceof CompoundButton) ? !(!(view instanceof Button) && (view.getBackground() == null || (!(view instanceof ViewGroup) && !(view instanceof TextView)))) : !(view.getBackground() == null || (view instanceof Switch) || (view instanceof kj0))) && view.getTag(R.id.luxe_press) == null) {
            float f = (view.getWidth() <= 0 || ((float) view.getWidth()) >= 120.0f * this.a) ? 0.975f : 0.94f;
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled}, b(view, f, 110L, d));
            stateListAnimator.addState(new int[0], b(view, 1.0f, 280L, new OvershootInterpolator(1.8f)));
            view.setStateListAnimator(stateListAnimator);
            view.setTag(R.id.luxe_press, Boolean.TRUE);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                a(viewGroup.getChildAt(i2), iArr);
            }
        }
    }
}
