package com.google.android.material.floatingactionbutton;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import x.le;
import x.m70;
import x.oe;
import x.th0;

/* JADX INFO: loaded from: classes.dex */
public class ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior<T> extends le {
    public ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior() {
    }

    @Override // x.le
    public final /* bridge */ /* synthetic */ boolean a(View view) {
        th0.r(view);
        throw null;
    }

    @Override // x.le
    public final void c(oe oeVar) {
        if (oeVar.h == 0) {
            oeVar.h = 80;
        }
    }

    @Override // x.le
    public final boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        th0.r(view);
        throw null;
    }

    @Override // x.le
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, int i) {
        th0.r(view);
        throw null;
    }

    public ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior(Context context, AttributeSet attributeSet) {
        super(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m70.h);
        typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.getBoolean(1, true);
        typedArrayObtainStyledAttributes.recycle();
    }
}
