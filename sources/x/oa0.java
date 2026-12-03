package x;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class oa0 extends v {
    public final RecyclerView d;
    public final na0 e;

    public oa0(RecyclerView recyclerView) {
        this.d = recyclerView;
        na0 na0Var = this.e;
        this.e = na0Var == null ? new na0(this) : na0Var;
    }

    @Override // x.v
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        super.c(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || this.d.K()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().T(accessibilityEvent);
        }
    }

    @Override // x.v
    public final void d(View view, g0 g0Var) {
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        AccessibilityNodeInfo accessibilityNodeInfo = g0Var.a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        RecyclerView recyclerView = this.d;
        if (recyclerView.K() || recyclerView.getLayoutManager() == null) {
            return;
        }
        x90 layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.b;
        ea0 ea0Var = recyclerView2.g;
        if (recyclerView2.canScrollVertically(-1) || layoutManager.b.canScrollHorizontally(-1)) {
            g0Var.a(8192);
            accessibilityNodeInfo.setScrollable(true);
        }
        if (layoutManager.b.canScrollVertically(1) || layoutManager.b.canScrollHorizontally(1)) {
            g0Var.a(4096);
            accessibilityNodeInfo.setScrollable(true);
        }
        ja0 ja0Var = recyclerView2.h0;
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(layoutManager.J(ea0Var, ja0Var), layoutManager.x(ea0Var, ja0Var), false, 0));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0056 A[PHI: r0
  0x0056: PHI (r0v8 int) = (r0v4 int), (r0v12 int) binds: [B:27:0x0073, B:19:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // x.v
    public final boolean g(View view, int i, Bundle bundle) {
        int iG;
        int iE;
        if (super.g(view, i, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.d;
        if (recyclerView.K() || recyclerView.getLayoutManager() == null) {
            return false;
        }
        x90 layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.b;
        ea0 ea0Var = recyclerView2.g;
        if (i == 4096) {
            iG = recyclerView2.canScrollVertically(1) ? (layoutManager.o - layoutManager.G()) - layoutManager.D() : 0;
            if (layoutManager.b.canScrollHorizontally(1)) {
                iE = (layoutManager.n - layoutManager.E()) - layoutManager.F();
            } else {
                iE = 0;
            }
        } else if (i != 8192) {
            iE = 0;
            iG = 0;
        } else {
            iG = recyclerView2.canScrollVertically(-1) ? -((layoutManager.o - layoutManager.G()) - layoutManager.D()) : 0;
            if (layoutManager.b.canScrollHorizontally(-1)) {
                iE = -((layoutManager.n - layoutManager.E()) - layoutManager.F());
            } else {
                iE = 0;
            }
        }
        if (iG == 0 && iE == 0) {
            return false;
        }
        layoutManager.b.b0(iE, iG, true);
        return true;
    }
}
