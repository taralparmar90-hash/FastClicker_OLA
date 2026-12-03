package x;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ag extends AnimatorListenerAdapter {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ View b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ bi0 d;
    public final /* synthetic */ eg e;

    public ag(ViewGroup viewGroup, View view, boolean z, bi0 bi0Var, eg egVar) {
        this.a = viewGroup;
        this.b = view;
        this.c = z;
        this.d = bi0Var;
        this.e = egVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.a;
        View view = this.b;
        viewGroup.endViewTransition(view);
        boolean z = this.c;
        bi0 bi0Var = this.d;
        if (z) {
            th0.a(bi0Var.a, view);
        }
        this.e.b();
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(bi0Var);
        }
    }
}
