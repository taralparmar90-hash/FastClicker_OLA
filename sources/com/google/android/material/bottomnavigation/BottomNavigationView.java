package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.fastclicker.R;
import x.a9;
import x.f0;
import x.m70;
import x.va0;
import x.y8;
import x.yn0;
import x.yz;
import x.z1;
import x.z8;

/* JADX INFO: loaded from: classes.dex */
public class BottomNavigationView extends yz {
    public BottomNavigationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        z1 z1VarX = va0.X(getContext(), attributeSet, m70.b, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView, new int[0]);
        setItemHorizontalTranslationEnabled(z1VarX.g(2, true));
        if (z1VarX.t(0)) {
            setMinimumHeight(z1VarX.j(0, 0));
        }
        z1VarX.g(1, true);
        z1VarX.z();
        yn0.u(this, new f0(this));
    }

    @Override // x.yz
    public int getMaxItemCount() {
        return 5;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        if (View.MeasureSpec.getMode(i2) != 1073741824 && suggestedMinimumHeight > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i2), getPaddingBottom() + getPaddingTop() + suggestedMinimumHeight), 1073741824);
        }
        super.onMeasure(i, i2);
    }

    public void setItemHorizontalTranslationEnabled(boolean z) {
        y8 y8Var = (y8) getMenuView();
        if (y8Var.Q != z) {
            y8Var.setItemHorizontalTranslationEnabled(z);
            getPresenter().m(false);
        }
    }

    @Deprecated
    public void setOnNavigationItemReselectedListener(z8 z8Var) {
        setOnItemReselectedListener(z8Var);
    }

    @Deprecated
    public void setOnNavigationItemSelectedListener(a9 a9Var) {
        setOnItemSelectedListener(a9Var);
    }
}
