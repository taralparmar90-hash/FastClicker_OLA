package x;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.res.ColorStateList;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.fastclicker.link.core.LinkWire;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.transformation.ExpandableTransformationBehavior;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class v0 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.b;
                actionBarOverlayLayout.B = null;
                actionBarOverlayLayout.o = false;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.B = null;
                actionBarOverlayLayout.o = false;
                return;
            case 1:
                ((tl0) obj).n();
                animator.removeListener(this);
                return;
            case 2:
                l3 l3Var = (l3) obj;
                ArrayList arrayList = new ArrayList(l3Var.j);
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ColorStateList colorStateList = ((mx) arrayList.get(i2)).b.t;
                    if (colorStateList != null) {
                        l3Var.setTintList(colorStateList);
                    }
                }
                return;
            case LinkWire.F_EXIT /* 3 */:
                ((HideBottomViewOnScrollBehavior) obj).h = null;
                return;
            case LinkWire.F_ERROR /* 4 */:
            default:
                ((ExpandableTransformationBehavior) obj).getClass();
                return;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                th0.n(obj);
                throw null;
            case LinkWire.F_DESTROY /* 6 */:
                fi fiVar = (fi) obj;
                fiVar.q();
                fiVar.r.start();
                return;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 2:
                l3 l3Var = (l3) obj;
                ArrayList arrayList = new ArrayList(l3Var.j);
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ox oxVar = ((mx) arrayList.get(i2)).b;
                    ColorStateList colorStateList = oxVar.t;
                    if (colorStateList != null) {
                        l3Var.setTint(colorStateList.getColorForState(oxVar.f35x, colorStateList.getDefaultColor()));
                    }
                }
                return;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                th0.n(obj);
                throw null;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
