package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import x.ay;
import x.fy;
import x.vy;
import x.z1;
import x.zx;

/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements zx, vy, AdapterView.OnItemClickListener {
    public static final int[] g = {R.attr.background, R.attr.divider};
    public ay f;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        z1 z1Var = new z1(context, context.obtainStyledAttributes(attributeSet, g, R.attr.listViewStyle, 0));
        if (z1Var.t(0)) {
            setBackgroundDrawable(z1Var.k(0));
        }
        if (z1Var.t(1)) {
            setDivider(z1Var.k(1));
        }
        z1Var.z();
    }

    @Override // x.vy
    public final void a(ay ayVar) {
        this.f = ayVar;
    }

    @Override // x.zx
    public final boolean b(fy fyVar) {
        return this.f.q(fyVar, null, 0);
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        b((fy) getAdapter().getItem(i));
    }
}
