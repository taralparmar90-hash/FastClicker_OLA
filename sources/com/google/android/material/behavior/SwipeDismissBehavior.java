package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.WeakHashMap;
import x.d0;
import x.f0;
import x.hj0;
import x.le;
import x.lp0;
import x.op0;

/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends le {
    public op0 a;
    public boolean b;
    public boolean c;
    public int d = 2;
    public final float e = 0.5f;
    public float f = 0.0f;
    public float g = 0.5f;
    public final hj0 h = new hj0(this);

    @Override // x.le
    public boolean f(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zN = this.b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zN = coordinatorLayout.n(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.b = zN;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.b = false;
        }
        if (!zN) {
            return false;
        }
        if (this.a == null) {
            this.a = new op0(coordinatorLayout.getContext(), coordinatorLayout, this.h);
        }
        return !this.c && this.a.o(motionEvent);
    }

    @Override // x.le
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, int i) {
        WeakHashMap weakHashMap = lp0.a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
            lp0.i(view, 1048576);
            lp0.g(view, 0);
            if (r(view)) {
                lp0.j(view, d0.j, new f0(this));
            }
        }
        return false;
    }

    @Override // x.le
    public final boolean q(View view, MotionEvent motionEvent) {
        if (this.a == null) {
            return false;
        }
        if (this.c && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.a.i(motionEvent);
        return true;
    }

    public boolean r(View view) {
        return true;
    }
}
