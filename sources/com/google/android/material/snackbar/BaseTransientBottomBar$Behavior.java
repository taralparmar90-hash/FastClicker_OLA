package com.google.android.material.snackbar;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import x.aj0;
import x.f0;
import x.j8;
import x.th0;

/* JADX INFO: loaded from: classes.dex */
public class BaseTransientBottomBar$Behavior extends SwipeDismissBehavior<View> {
    public final f0 i;

    public BaseTransientBottomBar$Behavior() {
        f0 f0Var = new f0();
        this.f = Math.min(Math.max(0.0f, 0.1f), 1.0f);
        this.g = Math.min(Math.max(0.0f, 0.6f), 1.0f);
        this.d = 0;
        this.i = f0Var;
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior, x.le
    public final boolean f(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        f0 f0Var = this.i;
        f0Var.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                if (aj0.e == null) {
                    aj0.e = new aj0(9);
                }
                aj0 aj0Var = aj0.e;
                th0.n(f0Var.f);
                synchronized (aj0Var.a) {
                    th0.n(aj0Var.c);
                }
            }
        } else if (coordinatorLayout.n(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
            if (aj0.e == null) {
                aj0.e = new aj0(9);
            }
            aj0 aj0Var2 = aj0.e;
            th0.n(f0Var.f);
            synchronized (aj0Var2.a) {
                th0.n(aj0Var2.c);
            }
        }
        return super.f(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior
    public final boolean r(View view) {
        this.i.getClass();
        return view instanceof j8;
    }
}
