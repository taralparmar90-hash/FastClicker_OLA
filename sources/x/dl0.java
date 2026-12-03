package x;

import android.content.Context;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class dl0 implements ty {
    public ay f;
    public fy g;
    public final /* synthetic */ Toolbar h;

    public dl0(Toolbar toolbar) {
        this.h = toolbar;
    }

    @Override // x.ty
    public final void b(ay ayVar, boolean z) {
    }

    @Override // x.ty
    public final int c() {
        return 0;
    }

    @Override // x.ty
    public final boolean d(fy fyVar) {
        Toolbar toolbar = this.h;
        KeyEvent.Callback callback = toolbar.n;
        if (callback instanceof ac) {
            ((hy) ((ac) callback)).f.onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.n);
        toolbar.removeView(toolbar.m);
        toolbar.n = null;
        ArrayList arrayList = toolbar.J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.g = null;
        toolbar.requestLayout();
        fyVar.C = false;
        fyVar.n.p(false);
        toolbar.u();
        return true;
    }

    @Override // x.ty
    public final boolean e() {
        return false;
    }

    @Override // x.ty
    public final Parcelable f() {
        return null;
    }

    @Override // x.ty
    public final boolean h(yi0 yi0Var) {
        return false;
    }

    @Override // x.ty
    public final boolean i(fy fyVar) {
        Toolbar toolbar = this.h;
        toolbar.c();
        ViewParent parent = toolbar.m.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.m);
            }
            toolbar.addView(toolbar.m);
        }
        View actionView = fyVar.getActionView();
        toolbar.n = actionView;
        this.g = fyVar;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.n);
            }
            el0 el0VarH = Toolbar.h();
            el0VarH.a = (toolbar.s & 112) | 8388611;
            el0VarH.b = 2;
            toolbar.n.setLayoutParams(el0VarH);
            toolbar.addView(toolbar.n);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((el0) childAt.getLayoutParams()).b != 2 && childAt != toolbar.f) {
                toolbar.removeViewAt(childCount);
                toolbar.J.add(childAt);
            }
        }
        toolbar.requestLayout();
        fyVar.C = true;
        fyVar.n.p(false);
        KeyEvent.Callback callback = toolbar.n;
        if (callback instanceof ac) {
            ((hy) ((ac) callback)).f.onActionViewExpanded();
        }
        toolbar.u();
        return true;
    }

    @Override // x.ty
    public final void j(Parcelable parcelable) {
    }

    @Override // x.ty
    public final void m(boolean z) {
        if (this.g != null) {
            ay ayVar = this.f;
            if (ayVar != null) {
                int size = ayVar.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.f.getItem(i) == this.g) {
                        return;
                    }
                }
            }
            d(this.g);
        }
    }

    @Override // x.ty
    public final void n(Context context, ay ayVar) {
        fy fyVar;
        ay ayVar2 = this.f;
        if (ayVar2 != null && (fyVar = this.g) != null) {
            ayVar2.d(fyVar);
        }
        this.f = ayVar;
    }
}
