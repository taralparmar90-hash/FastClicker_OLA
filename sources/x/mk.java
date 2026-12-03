package x;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.fastclicker.R;

/* JADX INFO: loaded from: classes.dex */
public final class mk extends AnimatorListenerAdapter implements rl0 {
    public final View a;
    public boolean b = false;

    public mk(View view) {
        this.a = view;
    }

    @Override // x.rl0
    public final void a(tl0 tl0Var) {
    }

    @Override // x.rl0
    public final void b(tl0 tl0Var) {
    }

    @Override // x.rl0
    public final void c(tl0 tl0Var) {
    }

    @Override // x.rl0
    public final void d() {
        View view = this.a;
        view.setTag(R.id.transition_pause_alpha, Float.valueOf(view.getVisibility() == 0 ? kq0.a.T(view) : 0.0f));
    }

    @Override // x.rl0
    public final void e(tl0 tl0Var) {
    }

    @Override // x.rl0
    public final void f() {
        this.a.setTag(R.id.transition_pause_alpha, null);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        kq0.a.g1(this.a, 1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        View view = this.a;
        if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
            this.b = true;
            view.setLayerType(2, null);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        boolean z2 = this.b;
        View view = this.a;
        if (z2) {
            view.setLayerType(0, null);
        }
        if (z) {
            return;
        }
        tq0 tq0Var = kq0.a;
        tq0Var.g1(view, 1.0f);
        tq0Var.getClass();
    }
}
