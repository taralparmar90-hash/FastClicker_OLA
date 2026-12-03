package x;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class c9 extends af0 {
    public final /* synthetic */ BottomSheetBehavior s;

    public c9(BottomSheetBehavior bottomSheetBehavior) {
        this.s = bottomSheetBehavior;
    }

    @Override // x.af0
    public final boolean H(View view, int i) {
        BottomSheetBehavior bottomSheetBehavior = this.s;
        int i2 = bottomSheetBehavior.L;
        if (i2 == 1 || bottomSheetBehavior.a0) {
            return false;
        }
        if (i2 == 3 && bottomSheetBehavior.Y == i) {
            WeakReference weakReference = bottomSheetBehavior.V;
            View view2 = weakReference != null ? (View) weakReference.get() : null;
            if (view2 != null && view2.canScrollVertically(-1)) {
                return false;
            }
        }
        System.currentTimeMillis();
        WeakReference weakReference2 = bottomSheetBehavior.U;
        return weakReference2 != null && weakReference2.get() == view;
    }

    @Override // x.af0
    public final int c(View view, int i) {
        return view.getLeft();
    }

    @Override // x.af0
    public final int d(View view, int i) {
        return vt.h(i, this.s.x(), l());
    }

    @Override // x.af0
    public final int l() {
        BottomSheetBehavior bottomSheetBehavior = this.s;
        return bottomSheetBehavior.I ? bottomSheetBehavior.T : bottomSheetBehavior.G;
    }

    @Override // x.af0
    public final void r(int i) {
        if (i == 1) {
            BottomSheetBehavior bottomSheetBehavior = this.s;
            if (bottomSheetBehavior.K) {
                bottomSheetBehavior.C(1);
            }
        }
    }

    @Override // x.af0
    public final void s(View view, int i, int i2) {
        this.s.u(i2);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0049  */
    /* JADX WARN: Code duplicated, block: B:34:0x0082  */
    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    @Override // x.af0
    public final void t(View view, float f, float f2) {
        int i = 6;
        BottomSheetBehavior bottomSheetBehavior = this.s;
        if (f2 < 0.0f) {
            if (bottomSheetBehavior.b) {
                i = 3;
            } else {
                int top = view.getTop();
                System.currentTimeMillis();
                if (top <= bottomSheetBehavior.E) {
                    i = 3;
                }
            }
        } else if (bottomSheetBehavior.I && bottomSheetBehavior.D(view, f2)) {
            if (Math.abs(f) >= Math.abs(f2) || f2 <= bottomSheetBehavior.d) {
                if (view.getTop() > (bottomSheetBehavior.x() + bottomSheetBehavior.T) / 2) {
                    i = 5;
                } else if (bottomSheetBehavior.b || Math.abs(view.getTop() - bottomSheetBehavior.x()) < Math.abs(view.getTop() - bottomSheetBehavior.E)) {
                    i = 3;
                }
            } else {
                i = 5;
            }
        } else if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
            int top2 = view.getTop();
            if (!bottomSheetBehavior.b) {
                int i2 = bottomSheetBehavior.E;
                if (top2 < i2) {
                    if (top2 < Math.abs(top2 - bottomSheetBehavior.G)) {
                        i = 3;
                    }
                } else if (Math.abs(top2 - i2) >= Math.abs(top2 - bottomSheetBehavior.G)) {
                    i = 4;
                }
            } else if (Math.abs(top2 - bottomSheetBehavior.D) < Math.abs(top2 - bottomSheetBehavior.G)) {
                i = 3;
            } else {
                i = 4;
            }
        } else if (bottomSheetBehavior.b) {
            i = 4;
        } else {
            int top3 = view.getTop();
            if (Math.abs(top3 - bottomSheetBehavior.E) >= Math.abs(top3 - bottomSheetBehavior.G)) {
                i = 4;
            }
        }
        bottomSheetBehavior.getClass();
        bottomSheetBehavior.E(view, i, true);
    }
}
