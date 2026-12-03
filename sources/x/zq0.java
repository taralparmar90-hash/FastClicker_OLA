package x;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import com.fastclicker.R;

/* JADX INFO: loaded from: classes.dex */
public final class zq0 extends AnimatorListenerAdapter implements rl0 {
    public final ViewGroup a;
    public final View b;
    public final View c;
    public boolean d = true;
    public final /* synthetic */ nk e;

    public zq0(nk nkVar, ViewGroup viewGroup, View view, View view2) {
        this.e = nkVar;
        this.a = viewGroup;
        this.b = view;
        this.c = view2;
    }

    @Override // x.rl0
    public final void a(tl0 tl0Var) {
        if (this.d) {
            g();
        }
    }

    @Override // x.rl0
    public final void b(tl0 tl0Var) {
        tl0Var.z(this);
    }

    @Override // x.rl0
    public final void c(tl0 tl0Var) {
    }

    @Override // x.rl0
    public final void d() {
    }

    @Override // x.rl0
    public final void f() {
    }

    public final void g() {
        this.c.setTag(R.id.save_overlay_view, null);
        this.a.getOverlay().remove(this.b);
        this.d = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        g();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        this.a.getOverlay().remove(this.b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        View view = this.b;
        if (view.getParent() == null) {
            this.a.getOverlay().add(view);
        } else {
            this.e.d();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z) {
        if (z) {
            View view = this.c;
            View view2 = this.b;
            view.setTag(R.id.save_overlay_view, view2);
            this.a.getOverlay().add(view2);
            this.d = true;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        if (z) {
            return;
        }
        g();
    }
}
