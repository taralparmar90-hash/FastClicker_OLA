package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import x.ay;
import x.e1;
import x.fy;
import x.i1;
import x.k1;
import x.l1;
import x.li;
import x.lq0;
import x.lt;
import x.m1;
import x.mt;
import x.n1;
import x.sy;
import x.vs;
import x.vy;
import x.yx;
import x.zx;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends mt implements zx, vy {
    public yx A;
    public boolean B;
    public int C;
    public final int D;
    public final int E;
    public n1 F;
    public ay u;
    public Context v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f2x;
    public k1 y;
    public sy z;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.D = (int) (56.0f * f);
        this.E = (int) (f * 4.0f);
        this.v = context;
        this.w = 0;
    }

    public static m1 j() {
        m1 m1Var = new m1(-2, -2);
        m1Var.a = false;
        ((LinearLayout.LayoutParams) m1Var).gravity = 16;
        return m1Var;
    }

    public static m1 k(ViewGroup.LayoutParams layoutParams) {
        m1 m1Var;
        if (layoutParams == null) {
            return j();
        }
        if (layoutParams instanceof m1) {
            m1 m1Var2 = (m1) layoutParams;
            m1Var = new m1(m1Var2);
            m1Var.a = m1Var2.a;
        } else {
            m1Var = new m1(layoutParams);
        }
        if (((LinearLayout.LayoutParams) m1Var).gravity <= 0) {
            ((LinearLayout.LayoutParams) m1Var).gravity = 16;
        }
        return m1Var;
    }

    @Override // x.vy
    public final void a(ay ayVar) {
        this.u = ayVar;
    }

    @Override // x.zx
    public final boolean b(fy fyVar) {
        return this.u.q(fyVar, null, 0);
    }

    @Override // x.mt, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof m1;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // x.mt
    /* JADX INFO: renamed from: f */
    public final /* bridge */ /* synthetic */ lt generateDefaultLayoutParams() {
        return j();
    }

    @Override // x.mt
    /* JADX INFO: renamed from: g */
    public final lt generateLayoutParams(AttributeSet attributeSet) {
        return new m1(getContext(), attributeSet);
    }

    @Override // x.mt, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return j();
    }

    @Override // x.mt, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new m1(getContext(), attributeSet);
    }

    public Menu getMenu() {
        if (this.u == null) {
            Context context = getContext();
            ay ayVar = new ay(context);
            this.u = ayVar;
            ayVar.e = new vs(5, this);
            k1 k1Var = new k1(context);
            this.y = k1Var;
            k1Var.r = true;
            k1Var.s = true;
            sy liVar = this.z;
            if (liVar == null) {
                liVar = new li(4);
            }
            k1Var.j = liVar;
            this.u.b(k1Var, this.v);
            k1 k1Var2 = this.y;
            k1Var2.m = this;
            this.u = k1Var2.h;
        }
        return this.u;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        k1 k1Var = this.y;
        i1 i1Var = k1Var.o;
        if (i1Var != null) {
            return i1Var.getDrawable();
        }
        if (k1Var.q) {
            return k1Var.p;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.w;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // x.mt
    /* JADX INFO: renamed from: h */
    public final /* bridge */ /* synthetic */ lt generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return k(layoutParams);
    }

    public final boolean l(int i) {
        boolean zA = false;
        if (i == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i - 1);
        KeyEvent.Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof l1)) {
            zA = ((l1) childAt).a();
        }
        return (i <= 0 || !(childAt2 instanceof l1)) ? zA : zA | ((l1) childAt2).b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        k1 k1Var = this.y;
        if (k1Var != null) {
            k1Var.m(false);
            if (this.y.l()) {
                this.y.g();
                this.y.o();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k1 k1Var = this.y;
        if (k1Var != null) {
            k1Var.g();
            e1 e1Var = k1Var.z;
            if (e1Var == null || !e1Var.b()) {
                return;
            }
            e1Var.j.dismiss();
        }
    }

    @Override // x.mt, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        int paddingLeft;
        if (!this.B) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i5 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i6 = i3 - i;
        int paddingRight = (i6 - getPaddingRight()) - getPaddingLeft();
        boolean z2 = lq0.a;
        boolean z3 = getLayoutDirection() == 1;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                m1 m1Var = (m1) childAt.getLayoutParams();
                if (m1Var.a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (l(i9)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z3) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) m1Var).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) m1Var).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i10 = i5 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i10, width, measuredHeight + i10);
                    paddingRight -= measuredWidth;
                    i7 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) m1Var).leftMargin) + ((LinearLayout.LayoutParams) m1Var).rightMargin;
                    l(i9);
                    i8++;
                }
            }
        }
        if (childCount == 1 && i7 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i11 = (i6 / 2) - (measuredWidth2 / 2);
            int i12 = i5 - (measuredHeight2 / 2);
            childAt2.layout(i11, i12, measuredWidth2 + i11, measuredHeight2 + i12);
            return;
        }
        int i13 = i8 - (i7 ^ 1);
        int iMax = Math.max(0, i13 > 0 ? paddingRight / i13 : 0);
        if (z3) {
            int width2 = getWidth() - getPaddingRight();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt3 = getChildAt(i14);
                m1 m1Var2 = (m1) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !m1Var2.a) {
                    int i15 = width2 - ((LinearLayout.LayoutParams) m1Var2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i16 = i5 - (measuredHeight3 / 2);
                    childAt3.layout(i15 - measuredWidth3, i16, i15, measuredHeight3 + i16);
                    width2 = i15 - ((measuredWidth3 + ((LinearLayout.LayoutParams) m1Var2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt4 = getChildAt(i17);
            m1 m1Var3 = (m1) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !m1Var3.a) {
                int i18 = paddingLeft2 + ((LinearLayout.LayoutParams) m1Var3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i19 = i5 - (measuredHeight4 / 2);
                childAt4.layout(i18, i19, i18 + measuredWidth4, measuredHeight4 + i19);
                paddingLeft2 = measuredWidth4 + ((LinearLayout.LayoutParams) m1Var3).rightMargin + iMax + i18;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v26 */
    @Override // x.mt, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        ?? r1;
        int i7;
        ay ayVar;
        boolean z2 = this.B;
        boolean z3 = View.MeasureSpec.getMode(i) == 1073741824;
        this.B = z3;
        if (z2 != z3) {
            this.C = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.B && (ayVar = this.u) != null && size != this.C) {
            this.C = size;
            ayVar.p(true);
        }
        int childCount = getChildCount();
        if (!this.B || childCount <= 0) {
            for (int i8 = 0; i8 < childCount; i8++) {
                m1 m1Var = (m1) getChildAt(i8).getLayoutParams();
                ((LinearLayout.LayoutParams) m1Var).rightMargin = 0;
                ((LinearLayout.LayoutParams) m1Var).leftMargin = 0;
            }
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(i2);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingBottom, -2);
        int i9 = size2 - paddingRight;
        int i10 = this.D;
        int i11 = i9 / i10;
        int i12 = i9 % i10;
        if (i11 == 0) {
            setMeasuredDimension(i9, 0);
            return;
        }
        int i13 = (i12 / i11) + i10;
        int childCount2 = getChildCount();
        int i14 = 0;
        int iMax = 0;
        int i15 = 0;
        boolean z4 = false;
        int i16 = 0;
        int iMax2 = 0;
        long j = 0;
        while (true) {
            i3 = this.E;
            if (i15 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i15);
            int i17 = size3;
            if (childAt.getVisibility() != 8) {
                boolean z5 = childAt instanceof ActionMenuItemView;
                int i18 = i14 + 1;
                if (z5) {
                    childAt.setPadding(i3, 0, i3, 0);
                }
                m1 m1Var2 = (m1) childAt.getLayoutParams();
                m1Var2.f = false;
                m1Var2.c = 0;
                m1Var2.b = 0;
                m1Var2.d = false;
                ((LinearLayout.LayoutParams) m1Var2).leftMargin = 0;
                ((LinearLayout.LayoutParams) m1Var2).rightMargin = 0;
                m1Var2.e = z5 && (TextUtils.isEmpty(((ActionMenuItemView) childAt).getText()) ^ true);
                int i19 = m1Var2.a ? 1 : i11;
                m1 m1Var3 = (m1) childAt.getLayoutParams();
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - paddingBottom, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z5 ? (ActionMenuItemView) childAt : null;
                boolean z6 = actionMenuItemView != null && (TextUtils.isEmpty(actionMenuItemView.getText()) ^ true);
                if (i19 <= 0 || (z6 && i19 < 2)) {
                    i7 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i19 * i13, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i7 = measuredWidth / i13;
                    if (measuredWidth % i13 != 0) {
                        i7++;
                    }
                    if (z6 && i7 < 2) {
                        i7 = 2;
                    }
                }
                m1Var3.d = !m1Var3.a && z6;
                m1Var3.b = i7;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i7 * i13, 1073741824), iMakeMeasureSpec);
                iMax = Math.max(iMax, i7);
                if (m1Var2.d) {
                    i16++;
                }
                if (m1Var2.a) {
                    z4 = true;
                }
                i11 -= i7;
                iMax2 = Math.max(iMax2, childAt.getMeasuredHeight());
                if (i7 == 1) {
                    j |= (long) (1 << i15);
                }
                i14 = i18;
            }
            i15++;
            size3 = i17;
            paddingBottom = paddingBottom;
            i9 = i9;
        }
        int i20 = i9;
        int i21 = size3;
        int i22 = iMax2;
        boolean z7 = z4 && i14 == 2;
        boolean z8 = false;
        while (true) {
            if (i16 <= 0 || i11 <= 0) {
                i4 = i22;
                z = z8;
                break;
            }
            int i23 = Integer.MAX_VALUE;
            int i24 = 0;
            int i25 = 0;
            long j2 = 0;
            while (i25 < childCount2) {
                int i26 = i22;
                m1 m1Var4 = (m1) getChildAt(i25).getLayoutParams();
                boolean z9 = z8;
                if (m1Var4.d) {
                    int i27 = m1Var4.b;
                    if (i27 < i23) {
                        j2 = 1 << i25;
                        i23 = i27;
                        i24 = 1;
                    } else if (i27 == i23) {
                        i24++;
                        j2 |= 1 << i25;
                    }
                }
                i25++;
                z8 = z9;
                i22 = i26;
            }
            i4 = i22;
            z = z8;
            j |= j2;
            if (i24 > i11) {
                break;
            }
            int i28 = i23 + 1;
            int i29 = 0;
            while (i29 < childCount2) {
                View childAt2 = getChildAt(i29);
                m1 m1Var5 = (m1) childAt2.getLayoutParams();
                int i30 = mode;
                int i31 = childMeasureSpec;
                int i32 = childCount2;
                long j3 = 1 << i29;
                if ((j2 & j3) != 0) {
                    if (z7 && m1Var5.e) {
                        r1 = 1;
                        r1 = 1;
                        if (i11 == 1) {
                            childAt2.setPadding(i3 + i13, 0, i3, 0);
                        }
                    } else {
                        r1 = 1;
                    }
                    m1Var5.b += r1;
                    m1Var5.f = r1;
                    i11--;
                } else if (m1Var5.b == i28) {
                    j |= j3;
                }
                i29++;
                childMeasureSpec = i31;
                mode = i30;
                childCount2 = i32;
            }
            i22 = i4;
            z8 = true;
        }
        int i33 = childMeasureSpec;
        int i34 = childCount2;
        boolean z10 = !z4 && i14 == 1;
        if (i11 <= 0 || j == 0 || (i11 >= i14 - 1 && !z10 && iMax <= 1)) {
            i5 = i34;
        } else {
            float fBitCount = Long.bitCount(j);
            if (!z10) {
                if ((j & 1) != 0 && !((m1) getChildAt(0).getLayoutParams()).e) {
                    fBitCount -= 0.5f;
                }
                int i35 = i34 - 1;
                if ((j & ((long) (1 << i35))) != 0 && !((m1) getChildAt(i35).getLayoutParams()).e) {
                    fBitCount -= 0.5f;
                }
            }
            int i36 = fBitCount > 0.0f ? (int) ((i11 * i13) / fBitCount) : 0;
            i5 = i34;
            for (int i37 = 0; i37 < i5; i37++) {
                if ((j & ((long) (1 << i37))) != 0) {
                    View childAt3 = getChildAt(i37);
                    m1 m1Var6 = (m1) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        m1Var6.c = i36;
                        m1Var6.f = true;
                        if (i37 == 0 && !m1Var6.e) {
                            ((LinearLayout.LayoutParams) m1Var6).leftMargin = (-i36) / 2;
                        }
                        z = true;
                    } else if (m1Var6.a) {
                        m1Var6.c = i36;
                        m1Var6.f = true;
                        ((LinearLayout.LayoutParams) m1Var6).rightMargin = (-i36) / 2;
                        z = true;
                    } else {
                        if (i37 != 0) {
                            ((LinearLayout.LayoutParams) m1Var6).leftMargin = i36 / 2;
                        }
                        if (i37 != i5 - 1) {
                            ((LinearLayout.LayoutParams) m1Var6).rightMargin = i36 / 2;
                        }
                    }
                }
            }
        }
        if (z) {
            int i38 = 0;
            while (i38 < i5) {
                View childAt4 = getChildAt(i38);
                m1 m1Var7 = (m1) childAt4.getLayoutParams();
                if (m1Var7.f) {
                    i6 = i33;
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((m1Var7.b * i13) + m1Var7.c, 1073741824), i6);
                } else {
                    i6 = i33;
                }
                i38++;
                i33 = i6;
            }
        }
        setMeasuredDimension(i20, mode != 1073741824 ? i4 : i21);
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.y.w = z;
    }

    public void setOnMenuItemClickListener(n1 n1Var) {
        this.F = n1Var;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        k1 k1Var = this.y;
        i1 i1Var = k1Var.o;
        if (i1Var != null) {
            i1Var.setImageDrawable(drawable);
        } else {
            k1Var.q = true;
            k1Var.p = drawable;
        }
    }

    public void setOverflowReserved(boolean z) {
        this.f2x = z;
    }

    public void setPopupTheme(int i) {
        if (this.w != i) {
            this.w = i;
            if (i == 0) {
                this.v = getContext();
            } else {
                this.v = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPresenter(k1 k1Var) {
        this.y = k1Var;
        k1Var.m = this;
        this.u = k1Var.h;
    }

    @Override // x.mt, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return k(layoutParams);
    }
}
