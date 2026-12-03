package x;

import android.view.View;
import android.view.ViewParent;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class hj0 extends af0 {
    public int s;
    public int t = -1;
    public final /* synthetic */ SwipeDismissBehavior u;

    public hj0(SwipeDismissBehavior swipeDismissBehavior) {
        this.u = swipeDismissBehavior;
    }

    @Override // x.af0
    public final boolean H(View view, int i) {
        int i2 = this.t;
        return (i2 == -1 || i2 == i) && this.u.r(view);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    @Override // x.af0
    public final int c(View view, int i) {
        int width;
        int width2;
        WeakHashMap weakHashMap = lp0.a;
        boolean z = view.getLayoutDirection() == 1;
        int i2 = this.u.d;
        if (i2 == 0) {
            if (z) {
                width = this.s - view.getWidth();
                width2 = this.s;
            } else {
                width = this.s;
                width2 = view.getWidth() + width;
            }
        } else if (i2 != 1) {
            width = this.s - view.getWidth();
            width2 = view.getWidth() + this.s;
        } else if (z) {
            width = this.s;
            width2 = view.getWidth() + width;
        } else {
            width = this.s - view.getWidth();
            width2 = this.s;
        }
        return Math.min(Math.max(width, i), width2);
    }

    @Override // x.af0
    public final int d(View view, int i) {
        return view.getTop();
    }

    @Override // x.af0
    public final int k(View view) {
        return view.getWidth();
    }

    @Override // x.af0
    public final void q(View view, int i) {
        this.t = i;
        this.s = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            SwipeDismissBehavior swipeDismissBehavior = this.u;
            swipeDismissBehavior.c = true;
            parent.requestDisallowInterceptTouchEvent(true);
            swipeDismissBehavior.c = false;
        }
    }

    @Override // x.af0
    public final void r(int i) {
        this.u.getClass();
    }

    @Override // x.af0
    public final void s(View view, int i, int i2) {
        float width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.u;
        float f = width * swipeDismissBehavior.f;
        float width2 = view.getWidth() * swipeDismissBehavior.g;
        float fAbs = Math.abs(i - this.s);
        if (fAbs <= f) {
            view.setAlpha(1.0f);
        } else if (fAbs >= width2) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((fAbs - f) / (width2 - f))), 1.0f));
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:34:0x0066  */
    @Override // x.af0
    public final void t(View view, float f, float f2) {
        int i;
        int left;
        int i2;
        this.t = -1;
        int width = view.getWidth();
        boolean z = true;
        SwipeDismissBehavior swipeDismissBehavior = this.u;
        if (f != 0.0f) {
            WeakHashMap weakHashMap = lp0.a;
            boolean z2 = view.getLayoutDirection() == 1;
            int i3 = swipeDismissBehavior.d;
            if (i3 != 2 && (i3 != 0 ? i3 != 1 || (!z2 ? f < 0.0f : f > 0.0f) : !z2 ? f > 0.0f : f < 0.0f)) {
                i = this.s;
                z = false;
            } else if (f >= 0.0f) {
                left = view.getLeft();
                i2 = this.s;
                if (left < i2) {
                    i = this.s - width;
                } else {
                    i = i2 + width;
                }
            } else {
                i = this.s - width;
            }
        } else {
            if (Math.abs(view.getLeft() - this.s) < Math.round(view.getWidth() * swipeDismissBehavior.e)) {
                i = this.s;
                z = false;
            } else if (f >= 0.0f) {
                left = view.getLeft();
                i2 = this.s;
                if (left < i2) {
                    i = this.s - width;
                } else {
                    i = i2 + width;
                }
            } else {
                i = this.s - width;
            }
        }
        if (swipeDismissBehavior.a.n(i, view.getTop())) {
            g50 g50Var = new g50(swipeDismissBehavior, view, z);
            WeakHashMap weakHashMap2 = lp0.a;
            view.postOnAnimation(g50Var);
        }
    }
}
