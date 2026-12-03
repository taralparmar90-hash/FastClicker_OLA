package x;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class uf extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ vf b;
    public final /* synthetic */ ViewPropertyAnimator c;
    public final /* synthetic */ View d;
    public final /* synthetic */ xf e;

    public /* synthetic */ uf(xf xfVar, vf vfVar, ViewPropertyAnimator viewPropertyAnimator, View view, int i) {
        this.a = i;
        this.e = xfVar;
        this.b = vfVar;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        xf xfVar = this.e;
        vf vfVar = this.b;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        switch (i) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                xfVar.c(vfVar.a);
                xfVar.r.remove(vfVar.a);
                xfVar.i();
                break;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                xfVar.c(vfVar.b);
                xfVar.r.remove(vfVar.b);
                xfVar.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i = this.a;
        xf xfVar = this.e;
        vf vfVar = this.b;
        switch (i) {
            case 0:
                ma0 ma0Var = vfVar.a;
                xfVar.getClass();
                break;
            default:
                ma0 ma0Var2 = vfVar.b;
                xfVar.getClass();
                break;
        }
    }
}
