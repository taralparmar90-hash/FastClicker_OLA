package x;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.fastclicker.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k1 implements ty {
    public g1 A;
    public f1 B;
    public int D;
    public final Context f;
    public Context g;
    public ay h;
    public final LayoutInflater i;
    public sy j;
    public vy m;
    public int n;
    public i1 o;
    public Drawable p;
    public boolean q;
    public boolean r;
    public boolean s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public e1 y;
    public e1 z;
    public final int k = R.layout.abc_action_menu_layout;
    public final int l = R.layout.abc_action_menu_item_layout;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final SparseBooleanArray f26x = new SparseBooleanArray();
    public final vs C = new vs(4, this);

    public k1(Context context) {
        this.f = context;
        this.i = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View a(fy fyVar, View view, ViewGroup viewGroup) {
        View actionView = fyVar.getActionView();
        if (actionView == null || fyVar.e()) {
            uy uyVar = view instanceof uy ? (uy) view : (uy) this.i.inflate(this.l, viewGroup, false);
            uyVar.c(fyVar);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) uyVar;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.m);
            if (this.B == null) {
                this.B = new f1(this);
            }
            actionMenuItemView.setPopupCallback(this.B);
            actionView = (View) uyVar;
        }
        actionView.setVisibility(fyVar.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!((ActionMenuView) viewGroup).checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(ActionMenuView.k(layoutParams));
        }
        return actionView;
    }

    @Override // x.ty
    public final void b(ay ayVar, boolean z) {
        g();
        e1 e1Var = this.z;
        if (e1Var != null && e1Var.b()) {
            e1Var.j.dismiss();
        }
        sy syVar = this.j;
        if (syVar != null) {
            syVar.b(ayVar, z);
        }
    }

    @Override // x.ty
    public final int c() {
        return this.n;
    }

    @Override // x.ty
    public final /* bridge */ /* synthetic */ boolean d(fy fyVar) {
        return false;
    }

    @Override // x.ty
    public final boolean e() {
        int size;
        ArrayList arrayListL;
        int i;
        boolean z;
        ay ayVar = this.h;
        if (ayVar != null) {
            arrayListL = ayVar.l();
            size = arrayListL.size();
        } else {
            size = 0;
            arrayListL = null;
        }
        int i2 = this.v;
        int i3 = this.u;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) this.m;
        int i4 = 0;
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 2;
            z = true;
            if (i4 >= size) {
                break;
            }
            fy fyVar = (fy) arrayListL.get(i4);
            int i7 = fyVar.y;
            if ((i7 & 2) == 2) {
                i5++;
            } else if ((i7 & 1) == 1) {
                i6++;
            } else {
                z2 = true;
            }
            if (this.w && fyVar.C) {
                i2 = 0;
            }
            i4++;
        }
        if (this.r && (z2 || i6 + i5 > i2)) {
            i2--;
        }
        int i8 = i2 - i5;
        SparseBooleanArray sparseBooleanArray = this.f26x;
        sparseBooleanArray.clear();
        int i9 = 0;
        int i10 = 0;
        while (i9 < size) {
            fy fyVar2 = (fy) arrayListL.get(i9);
            int i11 = fyVar2.y;
            boolean z3 = (i11 & 2) == i ? z : false;
            int i12 = fyVar2.b;
            if (z3) {
                View viewA = a(fyVar2, null, viewGroup);
                viewA.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewA.getMeasuredWidth();
                i3 -= measuredWidth;
                if (i10 == 0) {
                    i10 = measuredWidth;
                }
                if (i12 != 0) {
                    sparseBooleanArray.put(i12, z);
                }
                fyVar2.h(z);
            } else {
                if ((i11 & 1) == z) {
                    boolean z4 = sparseBooleanArray.get(i12);
                    boolean z5 = ((i8 > 0 || z4) && i3 > 0) ? z : false;
                    if (z5) {
                        View viewA2 = a(fyVar2, null, viewGroup);
                        viewA2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewA2.getMeasuredWidth();
                        i3 -= measuredWidth2;
                        if (i10 == 0) {
                            i10 = measuredWidth2;
                        }
                        z5 &= i3 + i10 > 0;
                    }
                    if (z5 && i12 != 0) {
                        sparseBooleanArray.put(i12, true);
                    } else if (z4) {
                        sparseBooleanArray.put(i12, false);
                        for (int i13 = 0; i13 < i9; i13++) {
                            fy fyVar3 = (fy) arrayListL.get(i13);
                            if (fyVar3.b == i12) {
                                if (fyVar3.f()) {
                                    i8++;
                                }
                                fyVar3.h(false);
                            }
                        }
                    }
                    if (z5) {
                        i8--;
                    }
                    fyVar2.h(z5);
                } else {
                    fyVar2.h(false);
                }
                i9++;
                i = 2;
                z = true;
            }
            i9++;
            i = 2;
            z = true;
        }
        return z;
    }

    @Override // x.ty
    public final Parcelable f() {
        j1 j1Var = new j1();
        j1Var.f = this.D;
        return j1Var;
    }

    public final boolean g() {
        Object obj;
        g1 g1Var = this.A;
        if (g1Var != null && (obj = this.m) != null) {
            ((View) obj).removeCallbacks(g1Var);
            this.A = null;
            return true;
        }
        e1 e1Var = this.y;
        if (e1Var == null) {
            return false;
        }
        if (e1Var.b()) {
            e1Var.j.dismiss();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // x.ty
    public final boolean h(yi0 yi0Var) {
        boolean z;
        if (!yi0Var.hasVisibleItems()) {
            return false;
        }
        yi0 yi0Var2 = yi0Var;
        while (true) {
            ay ayVar = yi0Var2.z;
            if (ayVar == this.h) {
                break;
            }
            yi0Var2 = (yi0) ayVar;
        }
        ViewGroup viewGroup = (ViewGroup) this.m;
        View view = null;
        view = null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if ((childAt instanceof uy) && ((uy) childAt).getItemData() == yi0Var2.A) {
                    view = childAt;
                    break;
                }
            }
        }
        if (view == null) {
            return false;
        }
        this.D = yi0Var.A.a;
        int size = yi0Var.f.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                z = false;
                break;
            }
            MenuItem item = yi0Var.getItem(i2);
            if (item.isVisible() && item.getIcon() != null) {
                z = true;
                break;
            }
            i2++;
        }
        e1 e1Var = new e1(this, this.g, yi0Var, view);
        this.z = e1Var;
        e1Var.h = z;
        ly lyVar = e1Var.j;
        if (lyVar != null) {
            lyVar.r(z);
        }
        e1 e1Var2 = this.z;
        if (!e1Var2.b()) {
            if (e1Var2.f == null) {
                throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
            }
            e1Var2.d(0, 0, false, false);
        }
        sy syVar = this.j;
        if (syVar != null) {
            syVar.s(yi0Var);
        }
        return true;
    }

    @Override // x.ty
    public final /* bridge */ /* synthetic */ boolean i(fy fyVar) {
        return false;
    }

    @Override // x.ty
    public final void j(Parcelable parcelable) {
        int i;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof j1) && (i = ((j1) parcelable).f) > 0 && (menuItemFindItem = this.h.findItem(i)) != null) {
            h((yi0) menuItemFindItem.getSubMenu());
        }
    }

    @Override // x.ty
    public final void k(sy syVar) {
        this.j = syVar;
    }

    public final boolean l() {
        e1 e1Var = this.y;
        return e1Var != null && e1Var.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // x.ty
    public final void m(boolean z) {
        int size;
        int i;
        ViewGroup viewGroup = (ViewGroup) this.m;
        ArrayList arrayList = null;
        if (viewGroup != null) {
            ay ayVar = this.h;
            if (ayVar != null) {
                ayVar.i();
                ArrayList arrayListL = this.h.l();
                int size2 = arrayListL.size();
                i = 0;
                for (int i2 = 0; i2 < size2; i2++) {
                    fy fyVar = (fy) arrayListL.get(i2);
                    if (fyVar.f()) {
                        View childAt = viewGroup.getChildAt(i);
                        fy itemData = childAt instanceof uy ? ((uy) childAt).getItemData() : null;
                        View viewA = a(fyVar, childAt, viewGroup);
                        if (fyVar != itemData) {
                            viewA.setPressed(false);
                            viewA.jumpDrawablesToCurrentState();
                        }
                        if (viewA != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewA.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewA);
                            }
                            ((ViewGroup) this.m).addView(viewA, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.o) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.m).requestLayout();
        ay ayVar2 = this.h;
        if (ayVar2 != null) {
            ayVar2.i();
            ArrayList arrayList2 = ayVar2.i;
            int size3 = arrayList2.size();
            for (int i3 = 0; i3 < size3; i3++) {
                gy gyVar = ((fy) arrayList2.get(i3)).A;
            }
        }
        ay ayVar3 = this.h;
        if (ayVar3 != null) {
            ayVar3.i();
            arrayList = ayVar3.j;
        }
        if (!this.r || arrayList == null || ((size = arrayList.size()) != 1 ? size <= 0 : !(!((fy) arrayList.get(0)).C))) {
            i1 i1Var = this.o;
            if (i1Var != null) {
                Object parent = i1Var.getParent();
                Object obj = this.m;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.o);
                }
            }
        } else {
            if (this.o == null) {
                this.o = new i1(this, this.f);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.o.getParent();
            if (viewGroup3 != this.m) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.o);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.m;
                i1 i1Var2 = this.o;
                actionMenuView.getClass();
                m1 m1VarJ = ActionMenuView.j();
                m1VarJ.a = true;
                actionMenuView.addView(i1Var2, m1VarJ);
            }
        }
        ((ActionMenuView) this.m).setOverflowReserved(this.r);
    }

    @Override // x.ty
    public final void n(Context context, ay ayVar) {
        this.g = context;
        LayoutInflater.from(context);
        this.h = ayVar;
        Resources resources = context.getResources();
        if (!this.s) {
            this.r = true;
        }
        int i = 2;
        this.t = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.v = i;
        int measuredWidth = this.t;
        if (this.r) {
            if (this.o == null) {
                i1 i1Var = new i1(this, this.f);
                this.o = i1Var;
                if (this.q) {
                    i1Var.setImageDrawable(this.p);
                    this.p = null;
                    this.q = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.o.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.o.getMeasuredWidth();
        } else {
            this.o = null;
        }
        this.u = measuredWidth;
        float f = resources.getDisplayMetrics().density;
    }

    public final boolean o() {
        ay ayVar;
        int i = 0;
        if (this.r && !l() && (ayVar = this.h) != null && this.m != null && this.A == null) {
            ayVar.i();
            if (!ayVar.j.isEmpty()) {
                g1 g1Var = new g1(this, i, new e1(this, this.g, this.h, this.o));
                this.A = g1Var;
                ((View) this.m).post(g1Var);
                return true;
            }
        }
        return false;
    }
}
