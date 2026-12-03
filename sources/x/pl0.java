package x;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class pl0 extends AnimatorListenerAdapter {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pl0(Object obj, e7 e7Var) {
        this.b = obj;
        this.a = e7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ((e7) this.a).remove(animator);
        ((tl0) this.b).s.remove(animator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        ((tl0) this.b).s.add(animator);
    }
}
