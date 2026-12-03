package x;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class za extends tl0 {
    public static final String[] G = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final ij0 H = new ij0(PointF.class, "topLeft", 1);
    public static final ij0 I = new ij0(PointF.class, "bottomRight", 2);
    public static final ij0 J = new ij0(PointF.class, "bottomRight", 3);
    public static final ij0 K = new ij0(PointF.class, "topLeft", 4);
    public static final ij0 L = new ij0(PointF.class, "position", 5);

    public static void L(cm0 cm0Var) {
        View view = cm0Var.b;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        HashMap map = cm0Var.a;
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", cm0Var.b.getParent());
    }

    @Override // x.tl0
    public final void e(cm0 cm0Var) {
        L(cm0Var);
    }

    @Override // x.tl0
    public final void h(cm0 cm0Var) {
        L(cm0Var);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0120  */
    @Override // x.tl0
    public final Animator l(ViewGroup viewGroup, cm0 cm0Var, cm0 cm0Var2) {
        int i;
        Path pathY;
        ij0 ij0Var;
        Animator animatorA;
        if (cm0Var == null || cm0Var2 == null) {
            return null;
        }
        HashMap map = cm0Var.a;
        HashMap map2 = cm0Var2.a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        Rect rect = (Rect) map.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
        int i2 = rect.left;
        int i3 = rect2.left;
        int i4 = rect.top;
        int i5 = rect2.top;
        int i6 = rect.right;
        int i7 = rect2.right;
        int i8 = rect.bottom;
        int i9 = rect2.bottom;
        int i10 = i6 - i2;
        int i11 = i8 - i4;
        int i12 = i7 - i3;
        int i13 = i9 - i5;
        Rect rect3 = (Rect) map.get("android:changeBounds:clip");
        Rect rect4 = (Rect) map2.get("android:changeBounds:clip");
        if ((i10 == 0 || i11 == 0) && (i12 == 0 || i13 == 0)) {
            i = 0;
        } else {
            i = (i2 == i3 && i4 == i5) ? 0 : 1;
            if (i6 != i7 || i8 != i9) {
                i++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i++;
        }
        int i14 = i;
        if (i14 <= 0) {
            return null;
        }
        View view = cm0Var2.b;
        kq0.a(view, i2, i4, i6, i8);
        if (i14 == 2) {
            if (i10 == i12 && i11 == i13) {
                this.B.getClass();
                pathY = vf0.y(i2, i4, i3, i5);
                ij0Var = L;
            } else {
                ya yaVar = new ya(view);
                this.B.getClass();
                ObjectAnimator objectAnimatorA = r00.a(yaVar, H, vf0.y(i2, i4, i3, i5));
                this.B.getClass();
                ObjectAnimator objectAnimatorA2 = r00.a(yaVar, I, vf0.y(i6, i8, i7, i9));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorA, objectAnimatorA2);
                animatorSet.addListener(new wa(yaVar));
                animatorA = animatorSet;
            }
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                yn0.h0(viewGroup4, true);
                p().a(new xa(viewGroup4));
            }
            return animatorA;
        }
        if (i2 == i3 && i4 == i5) {
            this.B.getClass();
            pathY = vf0.y(i6, i8, i7, i9);
            ij0Var = J;
        } else {
            this.B.getClass();
            pathY = vf0.y(i2, i4, i3, i5);
            ij0Var = K;
        }
        animatorA = r00.a(view, ij0Var, pathY);
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup5 = (ViewGroup) view.getParent();
            yn0.h0(viewGroup5, true);
            p().a(new xa(viewGroup5));
        }
        return animatorA;
    }

    @Override // x.tl0
    public final String[] r() {
        return G;
    }
}
