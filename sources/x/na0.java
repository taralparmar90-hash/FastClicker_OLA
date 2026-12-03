package x;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class na0 extends v {
    public final oa0 d;
    public final WeakHashMap e = new WeakHashMap();

    public na0(oa0 oa0Var) {
        this.d = oa0Var;
    }

    @Override // x.v
    public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
        v vVar = (v) this.e.get(view);
        return vVar != null ? vVar.a(view, accessibilityEvent) : this.a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // x.v
    public final vs b(View view) {
        v vVar = (v) this.e.get(view);
        return vVar != null ? vVar.b(view) : super.b(view);
    }

    @Override // x.v
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        v vVar = (v) this.e.get(view);
        if (vVar != null) {
            vVar.c(view, accessibilityEvent);
        } else {
            super.c(view, accessibilityEvent);
        }
    }

    @Override // x.v
    public final void d(View view, g0 g0Var) {
        oa0 oa0Var = this.d;
        boolean zK = oa0Var.d.K();
        AccessibilityNodeInfo accessibilityNodeInfo = g0Var.a;
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        if (!zK) {
            RecyclerView recyclerView = oa0Var.d;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().U(view, g0Var);
                v vVar = (v) this.e.get(view);
                if (vVar != null) {
                    vVar.d(view, g0Var);
                    return;
                }
            }
        }
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
    }

    @Override // x.v
    public final void e(View view, AccessibilityEvent accessibilityEvent) {
        v vVar = (v) this.e.get(view);
        if (vVar != null) {
            vVar.e(view, accessibilityEvent);
        } else {
            super.e(view, accessibilityEvent);
        }
    }

    @Override // x.v
    public final boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        v vVar = (v) this.e.get(viewGroup);
        return vVar != null ? vVar.f(viewGroup, view, accessibilityEvent) : this.a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // x.v
    public final boolean g(View view, int i, Bundle bundle) {
        oa0 oa0Var = this.d;
        if (!oa0Var.d.K()) {
            RecyclerView recyclerView = oa0Var.d;
            if (recyclerView.getLayoutManager() != null) {
                v vVar = (v) this.e.get(view);
                if (vVar != null) {
                    if (vVar.g(view, i, bundle)) {
                        return true;
                    }
                } else if (super.g(view, i, bundle)) {
                    return true;
                }
                ea0 ea0Var = recyclerView.getLayoutManager().b.g;
                return false;
            }
        }
        return super.g(view, i, bundle);
    }

    @Override // x.v
    public final void h(View view, int i) {
        v vVar = (v) this.e.get(view);
        if (vVar != null) {
            vVar.h(view, i);
        } else {
            super.h(view, i);
        }
    }

    @Override // x.v
    public final void i(View view, AccessibilityEvent accessibilityEvent) {
        v vVar = (v) this.e.get(view);
        if (vVar != null) {
            vVar.i(view, accessibilityEvent);
        } else {
            super.i(view, accessibilityEvent);
        }
    }
}
