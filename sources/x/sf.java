package x;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class sf extends AnimatorListenerAdapter {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ ma0 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ViewPropertyAnimator d;
    public final /* synthetic */ xf e;

    public sf(xf xfVar, ma0 ma0Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = xfVar;
        this.b = ma0Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                this.c.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        ma0 ma0Var = this.b;
        xf xfVar = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (i) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                xfVar.c(ma0Var);
                xfVar.q.remove(ma0Var);
                xfVar.i();
                break;
            default:
                viewPropertyAnimator.setListener(null);
                xfVar.c(ma0Var);
                xfVar.o.remove(ma0Var);
                xfVar.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i = this.a;
        xf xfVar = this.e;
        switch (i) {
            case 0:
                xfVar.getClass();
                break;
            default:
                xfVar.getClass();
                break;
        }
    }

    public sf(xf xfVar, ma0 ma0Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = xfVar;
        this.b = ma0Var;
        this.d = viewPropertyAnimator;
        this.c = view;
    }
}
