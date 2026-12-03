package x;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.HashSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class sz extends ViewGroup implements vy {
    public static final int[] K = {R.attr.state_checked};
    public static final int[] L = {-16842910};
    public int A;
    public boolean B;
    public int C;
    public int D;
    public int E;
    public tg0 F;
    public boolean G;
    public ColorStateList H;
    public uz I;
    public ay J;
    public final v7 f;
    public final q2 g;
    public final e40 h;
    public final SparseArray i;
    public int j;
    public qz[] k;
    public int l;
    public int m;
    public ColorStateList n;
    public int o;
    public ColorStateList p;
    public final ColorStateList q;
    public int r;
    public int s;
    public boolean t;
    public Drawable u;
    public ColorStateList v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final SparseArray f45x;
    public int y;
    public int z;

    public sz(Context context) {
        super(context);
        this.h = new e40(5);
        this.i = new SparseArray(5);
        this.l = 0;
        this.m = 0;
        this.f45x = new SparseArray(5);
        this.y = -1;
        this.z = -1;
        this.A = -1;
        this.G = false;
        this.q = c();
        if (isInEditMode()) {
            this.f = null;
        } else {
            v7 v7Var = new v7();
            this.f = v7Var;
            v7Var.O(0);
            v7Var.D(yn0.V(getContext(), com.fastclicker.R.attr.motionDurationMedium4, getResources().getInteger(com.fastclicker.R.integer.material_motion_duration_long_1)));
            v7Var.F(yn0.W(getContext(), com.fastclicker.R.attr.motionEasingStandard, m3.b));
            v7Var.L(new kk0());
        }
        this.g = new q2(3, this);
        WeakHashMap weakHashMap = lp0.a;
        setImportantForAccessibility(1);
    }

    private qz getNewItem() {
        qz qzVar = (qz) this.h.a();
        return qzVar == null ? new x8(getContext()) : qzVar;
    }

    private void setBadgeIfNeeded(qz qzVar) {
        a8 a8Var;
        int id = qzVar.getId();
        if (id == -1 || (a8Var = (a8) this.f45x.get(id)) == null) {
            return;
        }
        qzVar.setBadge(a8Var);
    }

    @Override // x.vy
    public final void a(ay ayVar) {
        this.J = ayVar;
    }

    public final void b() {
        removeAllViews();
        qz[] qzVarArr = this.k;
        if (qzVarArr != null) {
            for (qz qzVar : qzVarArr) {
                if (qzVar != null) {
                    this.h.b(qzVar);
                    qzVar.i(qzVar.s);
                    qzVar.y = null;
                    qzVar.E = 0.0f;
                    qzVar.f = false;
                }
            }
        }
        if (this.J.f.size() == 0) {
            this.l = 0;
            this.m = 0;
            this.k = null;
            return;
        }
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.J.f.size(); i++) {
            hashSet.add(Integer.valueOf(this.J.getItem(i).getItemId()));
        }
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.f45x;
            if (i2 >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i2);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                sparseArray.delete(iKeyAt);
            }
            i2++;
        }
        this.k = new qz[this.J.f.size()];
        int i3 = this.j;
        boolean z = i3 != -1 ? i3 == 0 : this.J.l().size() > 3;
        for (int i4 = 0; i4 < this.J.f.size(); i4++) {
            this.I.g = true;
            this.J.getItem(i4).setCheckable(true);
            this.I.g = false;
            qz newItem = getNewItem();
            this.k[i4] = newItem;
            newItem.setIconTintList(this.n);
            newItem.setIconSize(this.o);
            newItem.setTextColor(this.q);
            newItem.setTextAppearanceInactive(this.r);
            newItem.setTextAppearanceActive(this.s);
            newItem.setTextAppearanceActiveBoldEnabled(this.t);
            newItem.setTextColor(this.p);
            int i5 = this.y;
            if (i5 != -1) {
                newItem.setItemPaddingTop(i5);
            }
            int i6 = this.z;
            if (i6 != -1) {
                newItem.setItemPaddingBottom(i6);
            }
            int i7 = this.A;
            if (i7 != -1) {
                newItem.setActiveIndicatorLabelPadding(i7);
            }
            newItem.setActiveIndicatorWidth(this.C);
            newItem.setActiveIndicatorHeight(this.D);
            newItem.setActiveIndicatorMarginHorizontal(this.E);
            newItem.setActiveIndicatorDrawable(d());
            newItem.setActiveIndicatorResizeable(this.G);
            newItem.setActiveIndicatorEnabled(this.B);
            Drawable drawable = this.u;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.w);
            }
            newItem.setItemRippleColor(this.v);
            newItem.setShifting(z);
            newItem.setLabelVisibilityMode(this.j);
            fy fyVar = (fy) this.J.getItem(i4);
            newItem.c(fyVar);
            newItem.setItemPosition(i4);
            SparseArray sparseArray2 = this.i;
            int i8 = fyVar.a;
            newItem.setOnTouchListener((View.OnTouchListener) sparseArray2.get(i8));
            newItem.setOnClickListener(this.g);
            int i9 = this.l;
            if (i9 != 0 && i8 == i9) {
                this.m = i4;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int iMin = Math.min(this.J.f.size() - 1, this.m);
        this.m = iMin;
        this.J.getItem(iMin).setChecked(true);
    }

    public final ColorStateList c() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(R.attr.textColorSecondary, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListR = vt.r(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(com.fastclicker.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i = typedValue.data;
        int defaultColor = colorStateListR.getDefaultColor();
        int[] iArr = L;
        return new ColorStateList(new int[][]{iArr, K, ViewGroup.EMPTY_STATE_SET}, new int[]{colorStateListR.getColorForState(iArr, defaultColor), i, defaultColor});
    }

    public final ux d() {
        if (this.F == null || this.H == null) {
            return null;
        }
        ux uxVar = new ux(this.F);
        uxVar.l(this.H);
        return uxVar;
    }

    public int getActiveIndicatorLabelPadding() {
        return this.A;
    }

    public SparseArray<a8> getBadgeDrawables() {
        return this.f45x;
    }

    public ColorStateList getIconTintList() {
        return this.n;
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.H;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.B;
    }

    public int getItemActiveIndicatorHeight() {
        return this.D;
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.E;
    }

    public tg0 getItemActiveIndicatorShapeAppearance() {
        return this.F;
    }

    public int getItemActiveIndicatorWidth() {
        return this.C;
    }

    public Drawable getItemBackground() {
        qz[] qzVarArr = this.k;
        return (qzVarArr == null || qzVarArr.length <= 0) ? this.u : qzVarArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.w;
    }

    public int getItemIconSize() {
        return this.o;
    }

    public int getItemPaddingBottom() {
        return this.z;
    }

    public int getItemPaddingTop() {
        return this.y;
    }

    public ColorStateList getItemRippleColor() {
        return this.v;
    }

    public int getItemTextAppearanceActive() {
        return this.s;
    }

    public int getItemTextAppearanceInactive() {
        return this.r;
    }

    public ColorStateList getItemTextColor() {
        return this.p;
    }

    public int getLabelVisibilityMode() {
        return this.j;
    }

    public ay getMenu() {
        return this.J;
    }

    public int getSelectedItemId() {
        return this.l;
    }

    public int getSelectedItemPosition() {
        return this.m;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(1, this.J.l().size(), false, 1));
    }

    public void setActiveIndicatorLabelPadding(int i) {
        this.A = i;
        qz[] qzVarArr = this.k;
        if (qzVarArr != null) {
            for (qz qzVar : qzVarArr) {
                qzVar.setActiveIndicatorLabelPadding(i);
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.n = colorStateList;
        qz[] qzVarArr = this.k;
        if (qzVarArr != null) {
            for (qz qzVar : qzVarArr) {
                qzVar.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.H = colorStateList;
        qz[] qzVarArr = this.k;
        if (qzVarArr != null) {
            for (qz qzVar : qzVarArr) {
                qzVar.setActiveIndicatorDrawable(d());
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z) {
        this.B = z;
        qz[] qzVarArr = this.k;
        if (qzVarArr != null) {
            for (qz qzVar : qzVarArr) {
                qzVar.setActiveIndicatorEnabled(z);
            }
        }
    }

    public void setItemActiveIndicatorHeight(int i) {
        this.D = i;
        qz[] qzVarArr = this.k;
        if (qzVarArr != null) {
            for (qz qzVar : qzVarArr) {
                qzVar.setActiveIndicatorHeight(i);
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(int i) {
        this.E = i;
        qz[] qzVarArr = this.k;
        if (qzVarArr != null) {
            for (qz qzVar : qzVarArr) {
                qzVar.setActiveIndicatorMarginHorizontal(i);
            }
        }
    }

    public void setItemActiveIndicatorResizeable(boolean z) {
        this.G = z;
        qz[] qzVarArr = this.k;
        if (qzVarArr != null) {
            for (qz qzVar : qzVarArr) {
                qzVar.setActiveIndicatorResizeable(z);
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(tg0 tg0Var) {
        this.F = tg0Var;
        qz[] qzVarArr = this.k;
        if (qzVarArr != null) {
            for (qz qzVar : qzVarArr) {
                qzVar.setActiveIndicatorDrawable(d());
            }
        }
    }

    public void setItemActiveIndicatorWidth(int i) {
        this.C = i;
        qz[] qzVarArr = this.k;
        if (qzVarArr != null) {
            for (qz qzVar : qzVarArr) {
                qzVar.setActiveIndicatorWidth(i);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.u = drawable;
        qz[] qzVarArr = this.k;
        if (qzVarArr != null) {
            for (qz qzVar : qzVarArr) {
                qzVar.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i) {
        this.w = i;
        qz[] qzVarArr = this.k;
        if (qzVarArr != null) {
            for (qz qzVar : qzVarArr) {
                qzVar.setItemBackground(i);
            }
        }
    }

    public void setItemIconSize(int i) {
        this.o = i;
        qz[] qzVarArr = this.k;
        if (qzVarArr != null) {
            for (qz qzVar : qzVarArr) {
                qzVar.setIconSize(i);
            }
        }
    }

    public void setItemPaddingBottom(int i) {
        this.z = i;
        qz[] qzVarArr = this.k;
        if (qzVarArr != null) {
            for (qz qzVar : qzVarArr) {
                qzVar.setItemPaddingBottom(i);
            }
        }
    }

    public void setItemPaddingTop(int i) {
        this.y = i;
        qz[] qzVarArr = this.k;
        if (qzVarArr != null) {
            for (qz qzVar : qzVarArr) {
                qzVar.setItemPaddingTop(i);
            }
        }
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.v = colorStateList;
        qz[] qzVarArr = this.k;
        if (qzVarArr != null) {
            for (qz qzVar : qzVarArr) {
                qzVar.setItemRippleColor(colorStateList);
            }
        }
    }

    public void setItemTextAppearanceActive(int i) {
        this.s = i;
        qz[] qzVarArr = this.k;
        if (qzVarArr != null) {
            for (qz qzVar : qzVarArr) {
                qzVar.setTextAppearanceActive(i);
                ColorStateList colorStateList = this.p;
                if (colorStateList != null) {
                    qzVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z) {
        this.t = z;
        qz[] qzVarArr = this.k;
        if (qzVarArr != null) {
            for (qz qzVar : qzVarArr) {
                qzVar.setTextAppearanceActiveBoldEnabled(z);
            }
        }
    }

    public void setItemTextAppearanceInactive(int i) {
        this.r = i;
        qz[] qzVarArr = this.k;
        if (qzVarArr != null) {
            for (qz qzVar : qzVarArr) {
                qzVar.setTextAppearanceInactive(i);
                ColorStateList colorStateList = this.p;
                if (colorStateList != null) {
                    qzVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.p = colorStateList;
        qz[] qzVarArr = this.k;
        if (qzVarArr != null) {
            for (qz qzVar : qzVarArr) {
                qzVar.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i) {
        this.j = i;
    }

    public void setPresenter(uz uzVar) {
        this.I = uzVar;
    }
}
