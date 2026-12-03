package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.fastclicker.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import x.al0;
import x.ay;
import x.b5;
import x.bl0;
import x.cl0;
import x.cn;
import x.d5;
import x.dl0;
import x.dy;
import x.e6;
import x.el0;
import x.eq;
import x.ff0;
import x.fj0;
import x.fl0;
import x.fy;
import x.hl0;
import x.il0;
import x.k1;
import x.lp0;
import x.lq0;
import x.n70;
import x.nf;
import x.pc;
import x.q2;
import x.s0;
import x.u0;
import x.vt;
import x.z1;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup implements dy {
    public int A;
    public final int B;
    public CharSequence C;
    public CharSequence D;
    public ColorStateList E;
    public ColorStateList F;
    public boolean G;
    public boolean H;
    public final ArrayList I;
    public final ArrayList J;
    public final int[] K;
    public final z1 L;
    public ArrayList M;
    public final bl0 N;
    public il0 O;
    public k1 P;
    public dl0 Q;
    public boolean R;
    public OnBackInvokedCallback S;
    public OnBackInvokedDispatcher T;
    public boolean U;
    public final pc V;
    public ActionMenuView f;
    public e6 g;
    public e6 h;
    public b5 i;
    public d5 j;
    public final Drawable k;
    public final CharSequence l;
    public b5 m;
    public View n;
    public Context o;
    public int p;
    public int q;
    public int r;
    public final int s;
    public final int t;
    public int u;
    public int v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f3x;
    public ff0 y;
    public int z;

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new fj0(getContext());
    }

    public static el0 h() {
        el0 el0Var = new el0(-2, -2);
        el0Var.b = 0;
        el0Var.a = 8388627;
        return el0Var;
    }

    public static el0 i(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof el0) {
            el0 el0Var = (el0) layoutParams;
            el0 el0Var2 = new el0(el0Var);
            el0Var2.b = 0;
            el0Var2.b = el0Var.b;
            return el0Var2;
        }
        if (layoutParams instanceof s0) {
            el0 el0Var3 = new el0((s0) layoutParams);
            el0Var3.b = 0;
            return el0Var3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            el0 el0Var4 = new el0(layoutParams);
            el0Var4.b = 0;
            return el0Var4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        el0 el0Var5 = new el0(marginLayoutParams);
        el0Var5.b = 0;
        ((ViewGroup.MarginLayoutParams) el0Var5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) el0Var5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) el0Var5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) el0Var5).bottomMargin = marginLayoutParams.bottomMargin;
        return el0Var5;
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i, ArrayList arrayList) {
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        arrayList.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                el0 el0Var = (el0) childAt.getLayoutParams();
                if (el0Var.b == 0 && t(childAt)) {
                    int i3 = el0Var.a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i3, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i4 = childCount - 1; i4 >= 0; i4--) {
            View childAt2 = getChildAt(i4);
            el0 el0Var2 = (el0) childAt2.getLayoutParams();
            if (el0Var2.b == 0 && t(childAt2)) {
                int i5 = el0Var2.a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i5, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z) {
        el0 el0VarI;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            el0VarI = h();
        } else {
            el0VarI = !checkLayoutParams(layoutParams) ? i(layoutParams) : (el0) layoutParams;
        }
        el0VarI.b = 1;
        if (!z || this.n == null) {
            addView(view, el0VarI);
        } else {
            view.setLayoutParams(el0VarI);
            this.J.add(view);
        }
    }

    public final void c() {
        if (this.m == null) {
            b5 b5Var = new b5(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.m = b5Var;
            b5Var.setImageDrawable(this.k);
            this.m.setContentDescription(this.l);
            el0 el0VarH = h();
            el0VarH.a = (this.s & 112) | 8388611;
            el0VarH.b = 2;
            this.m.setLayoutParams(el0VarH);
            this.m.setOnClickListener(new q2(1, this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof el0);
    }

    public final void d() {
        if (this.y == null) {
            ff0 ff0Var = new ff0();
            ff0Var.a = 0;
            ff0Var.b = 0;
            ff0Var.c = Integer.MIN_VALUE;
            ff0Var.d = Integer.MIN_VALUE;
            ff0Var.e = 0;
            ff0Var.f = 0;
            ff0Var.g = false;
            ff0Var.h = false;
            this.y = ff0Var;
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.f;
        if (actionMenuView.u == null) {
            ay ayVar = (ay) actionMenuView.getMenu();
            if (this.Q == null) {
                this.Q = new dl0(this);
            }
            this.f.setExpandedActionViewsExclusive(true);
            ayVar.b(this.Q, this.o);
            u();
        }
    }

    public final void f() {
        if (this.f == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f = actionMenuView;
            actionMenuView.setPopupTheme(this.p);
            this.f.setOnMenuItemClickListener(this.N);
            ActionMenuView actionMenuView2 = this.f;
            bl0 bl0Var = new bl0(this);
            actionMenuView2.z = null;
            actionMenuView2.A = bl0Var;
            el0 el0VarH = h();
            el0VarH.a = (this.s & 112) | 8388613;
            this.f.setLayoutParams(el0VarH);
            b(this.f, false);
        }
    }

    public final void g() {
        if (this.i == null) {
            this.i = new b5(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            el0 el0VarH = h();
            el0VarH.a = (this.s & 112) | 8388611;
            this.i.setLayoutParams(el0VarH);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        el0 el0Var = new el0(context, attributeSet);
        el0Var.a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n70.b);
        el0Var.a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        el0Var.b = 0;
        return el0Var;
    }

    public CharSequence getCollapseContentDescription() {
        b5 b5Var = this.m;
        if (b5Var != null) {
            return b5Var.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        b5 b5Var = this.m;
        if (b5Var != null) {
            return b5Var.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        ff0 ff0Var = this.y;
        if (ff0Var != null) {
            return ff0Var.g ? ff0Var.a : ff0Var.b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.A;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        ff0 ff0Var = this.y;
        if (ff0Var != null) {
            return ff0Var.a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        ff0 ff0Var = this.y;
        if (ff0Var != null) {
            return ff0Var.b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        ff0 ff0Var = this.y;
        if (ff0Var != null) {
            return ff0Var.g ? ff0Var.b : ff0Var.a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.z;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        ay ayVar;
        ActionMenuView actionMenuView = this.f;
        return (actionMenuView == null || (ayVar = actionMenuView.u) == null || !ayVar.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.A, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.z, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        d5 d5Var = this.j;
        if (d5Var != null) {
            return d5Var.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        d5 d5Var = this.j;
        if (d5Var != null) {
            return d5Var.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.f.getMenu();
    }

    public View getNavButtonView() {
        return this.i;
    }

    public CharSequence getNavigationContentDescription() {
        b5 b5Var = this.i;
        if (b5Var != null) {
            return b5Var.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        b5 b5Var = this.i;
        if (b5Var != null) {
            return b5Var.getDrawable();
        }
        return null;
    }

    public k1 getOuterActionMenuPresenter() {
        return this.P;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.f.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.o;
    }

    public int getPopupTheme() {
        return this.p;
    }

    public CharSequence getSubtitle() {
        return this.D;
    }

    public final TextView getSubtitleTextView() {
        return this.h;
    }

    public CharSequence getTitle() {
        return this.C;
    }

    public int getTitleMarginBottom() {
        return this.f3x;
    }

    public int getTitleMarginEnd() {
        return this.v;
    }

    public int getTitleMarginStart() {
        return this.u;
    }

    public int getTitleMarginTop() {
        return this.w;
    }

    public final TextView getTitleTextView() {
        return this.g;
    }

    public nf getWrapper() {
        Drawable drawable;
        if (this.O == null) {
            il0 il0Var = new il0();
            il0Var.n = 0;
            il0Var.a = this;
            il0Var.h = getTitle();
            il0Var.i = getSubtitle();
            il0Var.g = il0Var.h != null;
            il0Var.f = getNavigationIcon();
            z1 z1VarV = z1.v(getContext(), null, n70.a, R.attr.actionBarStyle);
            il0Var.o = z1VarV.k(15);
            CharSequence charSequenceS = z1VarV.s(27);
            if (!TextUtils.isEmpty(charSequenceS)) {
                il0Var.g = true;
                il0Var.h = charSequenceS;
                if ((il0Var.b & 8) != 0) {
                    Toolbar toolbar = il0Var.a;
                    toolbar.setTitle(charSequenceS);
                    if (il0Var.g) {
                        lp0.m(toolbar.getRootView(), charSequenceS);
                    }
                }
            }
            CharSequence charSequenceS2 = z1VarV.s(25);
            if (!TextUtils.isEmpty(charSequenceS2)) {
                il0Var.i = charSequenceS2;
                if ((il0Var.b & 8) != 0) {
                    setSubtitle(charSequenceS2);
                }
            }
            Drawable drawableK = z1VarV.k(20);
            if (drawableK != null) {
                il0Var.e = drawableK;
                il0Var.c();
            }
            Drawable drawableK2 = z1VarV.k(17);
            if (drawableK2 != null) {
                il0Var.d = drawableK2;
                il0Var.c();
            }
            if (il0Var.f == null && (drawable = il0Var.o) != null) {
                il0Var.f = drawable;
                int i = il0Var.b & 4;
                Toolbar toolbar2 = il0Var.a;
                if (i != 0) {
                    toolbar2.setNavigationIcon(drawable);
                } else {
                    toolbar2.setNavigationIcon((Drawable) null);
                }
            }
            il0Var.a(z1VarV.n(10, 0));
            int iQ = z1VarV.q(9, 0);
            if (iQ != 0) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(iQ, (ViewGroup) this, false);
                View view = il0Var.c;
                if (view != null && (il0Var.b & 16) != 0) {
                    removeView(view);
                }
                il0Var.c = viewInflate;
                if (viewInflate != null && (il0Var.b & 16) != 0) {
                    addView(viewInflate);
                }
                il0Var.a(il0Var.b | 16);
            }
            int layoutDimension = ((TypedArray) z1VarV.h).getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int i2 = z1VarV.i(7, -1);
            int i3 = z1VarV.i(3, -1);
            if (i2 >= 0 || i3 >= 0) {
                int iMax = Math.max(i2, 0);
                int iMax2 = Math.max(i3, 0);
                d();
                this.y.a(iMax, iMax2);
            }
            int iQ2 = z1VarV.q(28, 0);
            if (iQ2 != 0) {
                Context context = getContext();
                this.q = iQ2;
                e6 e6Var = this.g;
                if (e6Var != null) {
                    e6Var.setTextAppearance(context, iQ2);
                }
            }
            int iQ3 = z1VarV.q(26, 0);
            if (iQ3 != 0) {
                Context context2 = getContext();
                this.r = iQ3;
                e6 e6Var2 = this.h;
                if (e6Var2 != null) {
                    e6Var2.setTextAppearance(context2, iQ3);
                }
            }
            int iQ4 = z1VarV.q(22, 0);
            if (iQ4 != 0) {
                setPopupTheme(iQ4);
            }
            z1VarV.z();
            if (R.string.abc_action_bar_up_description != il0Var.n) {
                il0Var.n = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i4 = il0Var.n;
                    il0Var.j = i4 != 0 ? getContext().getString(i4) : null;
                    il0Var.b();
                }
            }
            il0Var.j = getNavigationContentDescription();
            setNavigationOnClickListener(new u0(il0Var));
            this.O = il0Var;
        }
        return this.O;
    }

    public final int j(View view, int i) {
        el0 el0Var = (el0) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = el0Var.a & 112;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.B & 112;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) el0Var).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i4 = ((ViewGroup.MarginLayoutParams) el0Var).topMargin;
        if (iMax < i4) {
            iMax = i4;
        } else {
            int i5 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i6 = ((ViewGroup.MarginLayoutParams) el0Var).bottomMargin;
            if (i5 < i6) {
                iMax = Math.max(0, iMax - (i6 - i5));
            }
        }
        return paddingTop + iMax;
    }

    public void m(int i) {
        getMenuInflater().inflate(i, getMenu());
    }

    public final void n() {
        Iterator it = this.M.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenuInflater();
        Iterator it2 = ((CopyOnWriteArrayList) this.L.h).iterator();
        while (it2.hasNext()) {
            ((cn) it2.next()).a.j();
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.M = currentMenuItems2;
    }

    public final boolean o(View view) {
        return view.getParent() == this || this.J.contains(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        u();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.V);
        u();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.H = false;
        }
        if (!this.H) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.H = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.H = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x022c  */
    /* JADX WARN: Code duplicated, block: B:102:0x024f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0252  */
    /* JADX WARN: Code duplicated, block: B:105:0x0274  */
    /* JADX WARN: Code duplicated, block: B:107:0x0277  */
    /* JADX WARN: Code duplicated, block: B:110:0x0289 A[LOOP:0: B:109:0x0287->B:110:0x0289, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x02a5 A[LOOP:1: B:112:0x02a3->B:113:0x02a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:116:0x02c5 A[LOOP:2: B:115:0x02c3->B:116:0x02c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:120:0x0306 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x0308  */
    /* JADX WARN: Code duplicated, block: B:122:0x030c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0313 A[LOOP:3: B:124:0x0311->B:125:0x0313, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:48:0x0114  */
    /* JADX WARN: Code duplicated, block: B:53:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0123  */
    /* JADX WARN: Code duplicated, block: B:55:0x0126  */
    /* JADX WARN: Code duplicated, block: B:57:0x012a  */
    /* JADX WARN: Code duplicated, block: B:58:0x012d  */
    /* JADX WARN: Code duplicated, block: B:61:0x013d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0145 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x015e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0162  */
    /* JADX WARN: Code duplicated, block: B:74:0x0171  */
    /* JADX WARN: Code duplicated, block: B:75:0x0173  */
    /* JADX WARN: Code duplicated, block: B:77:0x017e  */
    /* JADX WARN: Code duplicated, block: B:79:0x018a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0196  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:88:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:89:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:92:0x020a  */
    /* JADX WARN: Code duplicated, block: B:94:0x020d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0213 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0215  */
    /* JADX WARN: Code duplicated, block: B:98:0x0219  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iP;
        int iQ;
        int iMax;
        int iMin;
        boolean zT;
        boolean zT2;
        int measuredHeight;
        e6 e6Var;
        e6 e6Var2;
        el0 el0Var;
        el0 el0Var2;
        boolean z2;
        int i5;
        int i6;
        int paddingTop;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int iMax2;
        int i13;
        int i14;
        int i15;
        int i16;
        ArrayList arrayList;
        int size;
        int iP2;
        int i17;
        int i18;
        int size2;
        int i19;
        int size3;
        int i20;
        int i21;
        int i22;
        int measuredWidth;
        int i23;
        int i24;
        int i25;
        int size4;
        d5 d5Var;
        View view;
        ActionMenuView actionMenuView;
        b5 b5Var;
        boolean z3 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i26 = width - paddingRight;
        int[] iArr = this.K;
        iArr[1] = 0;
        iArr[0] = 0;
        WeakHashMap weakHashMap = lp0.a;
        int minimumHeight = getMinimumHeight();
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i4 - i2) : 0;
        if (t(this.i)) {
            b5 b5Var2 = this.i;
            if (z3) {
                iQ = q(b5Var2, i26, iMin2, iArr);
                iP = paddingLeft;
            } else {
                iP = p(b5Var2, paddingLeft, iMin2, iArr);
            }
            if (t(this.m)) {
                b5Var = this.m;
                if (z3) {
                    iQ = q(b5Var, iQ, iMin2, iArr);
                } else {
                    iP = p(b5Var, iP, iMin2, iArr);
                }
            }
            if (t(this.f)) {
                actionMenuView = this.f;
                if (z3) {
                    iP = p(actionMenuView, iP, iMin2, iArr);
                } else {
                    iQ = q(actionMenuView, iQ, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iP);
            iArr[1] = Math.max(0, currentContentInsetRight - (i26 - iQ));
            iMax = Math.max(iP, currentContentInsetLeft);
            iMin = Math.min(iQ, i26 - currentContentInsetRight);
            if (t(this.n)) {
                view = this.n;
                if (z3) {
                    iMin = q(view, iMin, iMin2, iArr);
                } else {
                    iMax = p(view, iMax, iMin2, iArr);
                }
            }
            if (t(this.j)) {
                d5Var = this.j;
                if (z3) {
                    iMin = q(d5Var, iMin, iMin2, iArr);
                } else {
                    iMax = p(d5Var, iMax, iMin2, iArr);
                }
            }
            zT = t(this.g);
            zT2 = t(this.h);
            if (zT) {
                el0 el0Var3 = (el0) this.g.getLayoutParams();
                measuredHeight = ((ViewGroup.MarginLayoutParams) el0Var3).bottomMargin + this.g.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) el0Var3).topMargin;
            } else {
                measuredHeight = 0;
            }
            if (zT2) {
                el0 el0Var4 = (el0) this.h.getLayoutParams();
                measuredHeight += this.h.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) el0Var4).topMargin + ((ViewGroup.MarginLayoutParams) el0Var4).bottomMargin;
            }
            if (!zT || zT2) {
                if (zT) {
                    e6Var = this.g;
                } else {
                    e6Var = this.h;
                }
                if (zT2) {
                    e6Var2 = this.h;
                } else {
                    e6Var2 = this.g;
                }
                el0Var = (el0) e6Var.getLayoutParams();
                el0Var2 = (el0) e6Var2.getLayoutParams();
                z2 = (!zT && this.g.getMeasuredWidth() > 0) || (zT2 && this.h.getMeasuredWidth() > 0);
                i5 = this.B & 112;
                i6 = paddingLeft;
                if (i5 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) el0Var).topMargin + this.w;
                } else if (i5 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                    i13 = ((ViewGroup.MarginLayoutParams) el0Var).topMargin + this.w;
                    if (iMax2 < i13) {
                        iMax2 = i13;
                    } else {
                        i14 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                        i15 = ((ViewGroup.MarginLayoutParams) el0Var).bottomMargin;
                        i16 = this.f3x;
                        if (i14 < i15 + i16) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) el0Var2).bottomMargin + i16) - i14));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) el0Var2).bottomMargin) - this.f3x) - measuredHeight;
                }
                if (z3) {
                    if (z2) {
                        i10 = this.u;
                    } else {
                        i10 = 0;
                    }
                    int i27 = i10 - iArr[1];
                    iMin -= Math.max(0, i27);
                    iArr[1] = Math.max(0, -i27);
                    if (zT) {
                        el0 el0Var5 = (el0) this.g.getLayoutParams();
                        int measuredWidth2 = iMin - this.g.getMeasuredWidth();
                        int measuredHeight2 = this.g.getMeasuredHeight() + paddingTop;
                        this.g.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i11 = measuredWidth2 - this.v;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) el0Var5).bottomMargin;
                    } else {
                        i11 = iMin;
                    }
                    if (zT2) {
                        int i28 = paddingTop + ((ViewGroup.MarginLayoutParams) ((el0) this.h.getLayoutParams())).topMargin;
                        this.h.layout(iMin - this.h.getMeasuredWidth(), i28, iMin, this.h.getMeasuredHeight() + i28);
                        i12 = iMin - this.v;
                    } else {
                        i12 = iMin;
                    }
                    if (z2) {
                        iMin = Math.min(i11, i12);
                    }
                } else {
                    if (z2) {
                        i7 = this.u;
                    } else {
                        i7 = 0;
                    }
                    int i29 = i7 - iArr[0];
                    iMax += Math.max(0, i29);
                    iArr[0] = Math.max(0, -i29);
                    if (zT) {
                        el0 el0Var6 = (el0) this.g.getLayoutParams();
                        int measuredWidth3 = this.g.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.g.getMeasuredHeight() + paddingTop;
                        this.g.layout(iMax, paddingTop, measuredWidth3, measuredHeight3);
                        i8 = measuredWidth3 + this.v;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) el0Var6).bottomMargin;
                    } else {
                        i8 = iMax;
                    }
                    if (zT2) {
                        int i30 = paddingTop + ((ViewGroup.MarginLayoutParams) ((el0) this.h.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.h.getMeasuredWidth() + iMax;
                        this.h.layout(iMax, i30, measuredWidth4, this.h.getMeasuredHeight() + i30);
                        i9 = measuredWidth4 + this.v;
                    } else {
                        i9 = iMax;
                    }
                    if (z2) {
                        iMax = Math.max(i8, i9);
                    }
                }
            } else {
                i6 = paddingLeft;
                iMin2 = iMin2;
            }
            arrayList = this.I;
            a(3, arrayList);
            size = arrayList.size();
            iP2 = iMax;
            for (i17 = 0; i17 < size; i17++) {
                iP2 = p((View) arrayList.get(i17), iP2, iMin2, iArr);
            }
            i18 = iMin2;
            a(5, arrayList);
            size2 = arrayList.size();
            for (i19 = 0; i19 < size2; i19++) {
                iMin = q((View) arrayList.get(i19), iMin, i18, iArr);
            }
            a(1, arrayList);
            int i31 = iArr[0];
            int i32 = iArr[1];
            size3 = arrayList.size();
            i20 = i32;
            i21 = i31;
            i22 = 0;
            measuredWidth = 0;
            while (i22 < size3) {
                View view2 = (View) arrayList.get(i22);
                el0 el0Var7 = (el0) view2.getLayoutParams();
                int i33 = ((ViewGroup.MarginLayoutParams) el0Var7).leftMargin - i21;
                int i34 = ((ViewGroup.MarginLayoutParams) el0Var7).rightMargin - i20;
                int iMax3 = Math.max(0, i33);
                int iMax4 = Math.max(0, i34);
                int iMax5 = Math.max(0, -i33);
                int iMax6 = Math.max(0, -i34);
                measuredWidth += view2.getMeasuredWidth() + iMax3 + iMax4;
                i22++;
                i20 = iMax6;
                i21 = iMax5;
            }
            i24 = ((((width - i6) - paddingRight) / 2) + i6) - (measuredWidth / 2);
            i25 = measuredWidth + i24;
            if (i24 >= iP2) {
                if (i25 > iMin) {
                    iP2 = i24 - (i25 - iMin);
                } else {
                    iP2 = i24;
                }
            }
            size4 = arrayList.size();
            for (i23 = 0; i23 < size4; i23++) {
                iP2 = p((View) arrayList.get(i23), iP2, i18, iArr);
            }
            arrayList.clear();
        }
        iP = paddingLeft;
        iQ = i26;
        if (t(this.m)) {
            b5Var = this.m;
            if (z3) {
                iQ = q(b5Var, iQ, iMin2, iArr);
            } else {
                iP = p(b5Var, iP, iMin2, iArr);
            }
        }
        if (t(this.f)) {
            actionMenuView = this.f;
            if (z3) {
                iP = p(actionMenuView, iP, iMin2, iArr);
            } else {
                iQ = q(actionMenuView, iQ, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iP);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i26 - iQ));
        iMax = Math.max(iP, currentContentInsetLeft2);
        iMin = Math.min(iQ, i26 - currentContentInsetRight2);
        if (t(this.n)) {
            view = this.n;
            if (z3) {
                iMin = q(view, iMin, iMin2, iArr);
            } else {
                iMax = p(view, iMax, iMin2, iArr);
            }
        }
        if (t(this.j)) {
            d5Var = this.j;
            if (z3) {
                iMin = q(d5Var, iMin, iMin2, iArr);
            } else {
                iMax = p(d5Var, iMax, iMin2, iArr);
            }
        }
        zT = t(this.g);
        zT2 = t(this.h);
        if (zT) {
            el0 el0Var8 = (el0) this.g.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) el0Var8).bottomMargin + this.g.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) el0Var8).topMargin;
        } else {
            measuredHeight = 0;
        }
        if (zT2) {
            el0 el0Var9 = (el0) this.h.getLayoutParams();
            measuredHeight += this.h.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) el0Var9).topMargin + ((ViewGroup.MarginLayoutParams) el0Var9).bottomMargin;
        }
        if (zT) {
            if (zT) {
                e6Var = this.g;
            } else {
                e6Var = this.h;
            }
            if (zT2) {
                e6Var2 = this.h;
            } else {
                e6Var2 = this.g;
            }
            el0Var = (el0) e6Var.getLayoutParams();
            el0Var2 = (el0) e6Var2.getLayoutParams();
            if (zT) {
            }
            i5 = this.B & 112;
            i6 = paddingLeft;
            if (i5 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) el0Var).topMargin + this.w;
            } else if (i5 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i13 = ((ViewGroup.MarginLayoutParams) el0Var).topMargin + this.w;
                if (iMax2 < i13) {
                    iMax2 = i13;
                } else {
                    i14 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                    i15 = ((ViewGroup.MarginLayoutParams) el0Var).bottomMargin;
                    i16 = this.f3x;
                    if (i14 < i15 + i16) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) el0Var2).bottomMargin + i16) - i14));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) el0Var2).bottomMargin) - this.f3x) - measuredHeight;
            }
            if (z3) {
                if (z2) {
                    i10 = this.u;
                } else {
                    i10 = 0;
                }
                int i210 = i10 - iArr[1];
                iMin -= Math.max(0, i210);
                iArr[1] = Math.max(0, -i210);
                if (zT) {
                    el0 el0Var10 = (el0) this.g.getLayoutParams();
                    int measuredWidth5 = iMin - this.g.getMeasuredWidth();
                    int measuredHeight4 = this.g.getMeasuredHeight() + paddingTop;
                    this.g.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i11 = measuredWidth5 - this.v;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) el0Var10).bottomMargin;
                } else {
                    i11 = iMin;
                }
                if (zT2) {
                    int i211 = paddingTop + ((ViewGroup.MarginLayoutParams) ((el0) this.h.getLayoutParams())).topMargin;
                    this.h.layout(iMin - this.h.getMeasuredWidth(), i211, iMin, this.h.getMeasuredHeight() + i211);
                    i12 = iMin - this.v;
                } else {
                    i12 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i11, i12);
                }
            } else {
                if (z2) {
                    i7 = this.u;
                } else {
                    i7 = 0;
                }
                int i212 = i7 - iArr[0];
                iMax += Math.max(0, i212);
                iArr[0] = Math.max(0, -i212);
                if (zT) {
                    el0 el0Var11 = (el0) this.g.getLayoutParams();
                    int measuredWidth6 = this.g.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.g.getMeasuredHeight() + paddingTop;
                    this.g.layout(iMax, paddingTop, measuredWidth6, measuredHeight5);
                    i8 = measuredWidth6 + this.v;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) el0Var11).bottomMargin;
                } else {
                    i8 = iMax;
                }
                if (zT2) {
                    int i35 = paddingTop + ((ViewGroup.MarginLayoutParams) ((el0) this.h.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.h.getMeasuredWidth() + iMax;
                    this.h.layout(iMax, i35, measuredWidth7, this.h.getMeasuredHeight() + i35);
                    i9 = measuredWidth7 + this.v;
                } else {
                    i9 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i8, i9);
                }
            }
        } else {
            if (zT) {
                e6Var = this.g;
            } else {
                e6Var = this.h;
            }
            if (zT2) {
                e6Var2 = this.h;
            } else {
                e6Var2 = this.g;
            }
            el0Var = (el0) e6Var.getLayoutParams();
            el0Var2 = (el0) e6Var2.getLayoutParams();
            if (zT) {
            }
            i5 = this.B & 112;
            i6 = paddingLeft;
            if (i5 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) el0Var).topMargin + this.w;
            } else if (i5 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i13 = ((ViewGroup.MarginLayoutParams) el0Var).topMargin + this.w;
                if (iMax2 < i13) {
                    iMax2 = i13;
                } else {
                    i14 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                    i15 = ((ViewGroup.MarginLayoutParams) el0Var).bottomMargin;
                    i16 = this.f3x;
                    if (i14 < i15 + i16) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) el0Var2).bottomMargin + i16) - i14));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) el0Var2).bottomMargin) - this.f3x) - measuredHeight;
            }
            if (z3) {
                if (z2) {
                    i10 = this.u;
                } else {
                    i10 = 0;
                }
                int i213 = i10 - iArr[1];
                iMin -= Math.max(0, i213);
                iArr[1] = Math.max(0, -i213);
                if (zT) {
                    el0 el0Var12 = (el0) this.g.getLayoutParams();
                    int measuredWidth8 = iMin - this.g.getMeasuredWidth();
                    int measuredHeight6 = this.g.getMeasuredHeight() + paddingTop;
                    this.g.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i11 = measuredWidth8 - this.v;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) el0Var12).bottomMargin;
                } else {
                    i11 = iMin;
                }
                if (zT2) {
                    int i214 = paddingTop + ((ViewGroup.MarginLayoutParams) ((el0) this.h.getLayoutParams())).topMargin;
                    this.h.layout(iMin - this.h.getMeasuredWidth(), i214, iMin, this.h.getMeasuredHeight() + i214);
                    i12 = iMin - this.v;
                } else {
                    i12 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i11, i12);
                }
            } else {
                if (z2) {
                    i7 = this.u;
                } else {
                    i7 = 0;
                }
                int i215 = i7 - iArr[0];
                iMax += Math.max(0, i215);
                iArr[0] = Math.max(0, -i215);
                if (zT) {
                    el0 el0Var13 = (el0) this.g.getLayoutParams();
                    int measuredWidth9 = this.g.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.g.getMeasuredHeight() + paddingTop;
                    this.g.layout(iMax, paddingTop, measuredWidth9, measuredHeight7);
                    i8 = measuredWidth9 + this.v;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) el0Var13).bottomMargin;
                } else {
                    i8 = iMax;
                }
                if (zT2) {
                    int i36 = paddingTop + ((ViewGroup.MarginLayoutParams) ((el0) this.h.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.h.getMeasuredWidth() + iMax;
                    this.h.layout(iMax, i36, measuredWidth10, this.h.getMeasuredHeight() + i36);
                    i9 = measuredWidth10 + this.v;
                } else {
                    i9 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i8, i9);
                }
            }
        }
        arrayList = this.I;
        a(3, arrayList);
        size = arrayList.size();
        iP2 = iMax;
        while (i17 < size) {
            iP2 = p((View) arrayList.get(i17), iP2, iMin2, iArr);
        }
        i18 = iMin2;
        a(5, arrayList);
        size2 = arrayList.size();
        while (i19 < size2) {
            iMin = q((View) arrayList.get(i19), iMin, i18, iArr);
        }
        a(1, arrayList);
        int i37 = iArr[0];
        int i38 = iArr[1];
        size3 = arrayList.size();
        i20 = i38;
        i21 = i37;
        i22 = 0;
        measuredWidth = 0;
        while (i22 < size3) {
            View view3 = (View) arrayList.get(i22);
            el0 el0Var14 = (el0) view3.getLayoutParams();
            int i39 = ((ViewGroup.MarginLayoutParams) el0Var14).leftMargin - i21;
            int i310 = ((ViewGroup.MarginLayoutParams) el0Var14).rightMargin - i20;
            int iMax7 = Math.max(0, i39);
            int iMax8 = Math.max(0, i310);
            int iMax9 = Math.max(0, -i39);
            int iMax10 = Math.max(0, -i310);
            measuredWidth += view3.getMeasuredWidth() + iMax7 + iMax8;
            i22++;
            i20 = iMax10;
            i21 = iMax9;
        }
        i24 = ((((width - i6) - paddingRight) / 2) + i6) - (measuredWidth / 2);
        i25 = measuredWidth + i24;
        if (i24 >= iP2) {
            if (i25 > iMin) {
                iP2 = i24 - (i25 - iMin);
            } else {
                iP2 = i24;
            }
        }
        size4 = arrayList.size();
        while (i23 < size4) {
            iP2 = p((View) arrayList.get(i23), iP2, i18, iArr);
        }
        arrayList.clear();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        char c;
        char c2;
        int iK;
        int iMax;
        int iCombineMeasuredStates;
        int iK2;
        int iL;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean z = lq0.a;
        int i3 = 0;
        if (getLayoutDirection() == 1) {
            c2 = 1;
            c = 0;
        } else {
            c = 1;
            c2 = 0;
        }
        if (t(this.i)) {
            s(this.i, i, 0, i2, this.t);
            iK = k(this.i) + this.i.getMeasuredWidth();
            iMax = Math.max(0, l(this.i) + this.i.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.i.getMeasuredState());
        } else {
            iK = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (t(this.m)) {
            s(this.m, i, 0, i2, this.t);
            iK = k(this.m) + this.m.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.m) + this.m.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.m.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iK);
        int iMax4 = Math.max(0, currentContentInsetStart - iK);
        int[] iArr = this.K;
        iArr[c2] = iMax4;
        if (t(this.f)) {
            s(this.f, i, iMax3, i2, this.t);
            iK2 = k(this.f) + this.f.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.f) + this.f.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f.getMeasuredState());
        } else {
            iK2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = Math.max(currentContentInsetEnd, iK2) + iMax3;
        iArr[c] = Math.max(0, currentContentInsetEnd - iK2);
        if (t(this.n)) {
            iMax5 += r(this.n, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.n) + this.n.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.n.getMeasuredState());
        }
        if (t(this.j)) {
            iMax5 += r(this.j, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.j) + this.j.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.j.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (((el0) childAt.getLayoutParams()).b == 0 && t(childAt)) {
                iMax5 += r(childAt, i, iMax5, i2, 0, iArr);
                iMax = Math.max(iMax, l(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i5 = this.w + this.f3x;
        int i6 = this.u + this.v;
        if (t(this.g)) {
            r(this.g, i, iMax5 + i6, i2, i5, iArr);
            int iK3 = k(this.g) + this.g.getMeasuredWidth();
            iL = l(this.g) + this.g.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.g.getMeasuredState());
            iMax2 = iK3;
        } else {
            iL = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (t(this.h)) {
            iMax2 = Math.max(iMax2, r(this.h, i, iMax5 + i6, i2, iL + i5, iArr));
            iL += l(this.h) + this.h.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.h.getMeasuredState());
        }
        int iMax6 = Math.max(iMax, iL);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax6;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + iMax5 + iMax2, getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16);
        if (!this.R) {
            i3 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i7 = 0; i7 < childCount2; i7++) {
            View childAt2 = getChildAt(i7);
            if (t(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i3 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i3);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof hl0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        hl0 hl0Var = (hl0) parcelable;
        super.onRestoreInstanceState(hl0Var.f);
        ActionMenuView actionMenuView = this.f;
        ay ayVar = actionMenuView != null ? actionMenuView.u : null;
        int i = hl0Var.h;
        if (i != 0 && this.Q != null && ayVar != null && (menuItemFindItem = ayVar.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (hl0Var.i) {
            pc pcVar = this.V;
            removeCallbacks(pcVar);
            post(pcVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        int i2;
        super.onRtlPropertiesChanged(i);
        d();
        ff0 ff0Var = this.y;
        boolean z = i == 1;
        if (z == ff0Var.g) {
            return;
        }
        ff0Var.g = z;
        if (!ff0Var.h) {
            ff0Var.a = ff0Var.e;
            ff0Var.b = ff0Var.f;
            return;
        }
        if (z) {
            int i3 = ff0Var.d;
            if (i3 == Integer.MIN_VALUE) {
                i3 = ff0Var.e;
            }
            ff0Var.a = i3;
            i2 = ff0Var.c;
            if (i2 == Integer.MIN_VALUE) {
                i2 = ff0Var.f;
            }
        } else {
            int i4 = ff0Var.c;
            if (i4 == Integer.MIN_VALUE) {
                i4 = ff0Var.e;
            }
            ff0Var.a = i4;
            i2 = ff0Var.d;
            if (i2 == Integer.MIN_VALUE) {
                i2 = ff0Var.f;
            }
        }
        ff0Var.b = i2;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        k1 k1Var;
        fy fyVar;
        hl0 hl0Var = new hl0(super.onSaveInstanceState());
        dl0 dl0Var = this.Q;
        if (dl0Var != null && (fyVar = dl0Var.g) != null) {
            hl0Var.h = fyVar.a;
        }
        ActionMenuView actionMenuView = this.f;
        hl0Var.i = (actionMenuView == null || (k1Var = actionMenuView.y) == null || !k1Var.l()) ? false : true;
        return hl0Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.G = false;
        }
        if (!this.G) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.G = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.G = false;
        }
        return true;
    }

    public final int p(View view, int i, int i2, int[] iArr) {
        el0 el0Var = (el0) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) el0Var).leftMargin - iArr[0];
        int iMax = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int iJ = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iJ, iMax + measuredWidth, view.getMeasuredHeight() + iJ);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) el0Var).rightMargin + iMax;
    }

    public final int q(View view, int i, int i2, int[] iArr) {
        el0 el0Var = (el0) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) el0Var).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int iJ = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iJ, iMax, view.getMeasuredHeight() + iJ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) el0Var).leftMargin);
    }

    public final int r(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + iMax + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public final void s(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.U != z) {
            this.U = z;
            u();
        }
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(eq.t(getContext(), i));
    }

    public void setCollapsible(boolean z) {
        this.R = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.A) {
            this.A = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.z) {
            this.z = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i) {
        setLogo(eq.t(getContext(), i));
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(eq.t(getContext(), i));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.i.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(fl0 fl0Var) {
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.f.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.p != i) {
            this.p = i;
            if (i == 0) {
                this.o = getContext();
            } else {
                this.o = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitleMarginBottom(int i) {
        this.f3x = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.v = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.u = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.w = i;
        requestLayout();
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public final boolean t(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public final void u() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = cl0.a(this);
            dl0 dl0Var = this.Q;
            boolean z = false;
            int i = 1;
            if (((dl0Var == null || dl0Var.g == null) ? false : true) && onBackInvokedDispatcherA != null && isAttachedToWindow() && this.U) {
                z = true;
            }
            if (z && this.T == null) {
                if (this.S == null) {
                    this.S = cl0.b(new al0(this, i));
                }
                cl0.c(onBackInvokedDispatcherA, this.S);
            } else {
                if (z || (onBackInvokedDispatcher = this.T) == null) {
                    return;
                }
                cl0.d(onBackInvokedDispatcher, this.S);
                onBackInvokedDispatcherA = null;
            }
            this.T = onBackInvokedDispatcherA;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.B = 8388627;
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new int[2];
        this.L = new z1(new al0(this, 0));
        this.M = new ArrayList();
        this.N = new bl0(this);
        this.V = new pc(4, this);
        Context context2 = getContext();
        int[] iArr = n70.f33x;
        z1 z1VarV = z1.v(context2, attributeSet, iArr, R.attr.toolbarStyle);
        lp0.k(this, context, iArr, attributeSet, (TypedArray) z1VarV.h, R.attr.toolbarStyle);
        this.q = z1VarV.q(28, 0);
        this.r = z1VarV.q(19, 0);
        this.B = ((TypedArray) z1VarV.h).getInteger(0, 8388627);
        this.s = ((TypedArray) z1VarV.h).getInteger(2, 48);
        int i2 = z1VarV.i(22, 0);
        i2 = z1VarV.t(27) ? z1VarV.i(27, i2) : i2;
        this.f3x = i2;
        this.w = i2;
        this.v = i2;
        this.u = i2;
        int i3 = z1VarV.i(25, -1);
        if (i3 >= 0) {
            this.u = i3;
        }
        int i4 = z1VarV.i(24, -1);
        if (i4 >= 0) {
            this.v = i4;
        }
        int i5 = z1VarV.i(26, -1);
        if (i5 >= 0) {
            this.w = i5;
        }
        int i6 = z1VarV.i(23, -1);
        if (i6 >= 0) {
            this.f3x = i6;
        }
        this.t = z1VarV.j(13, -1);
        int i7 = z1VarV.i(9, Integer.MIN_VALUE);
        int i8 = z1VarV.i(5, Integer.MIN_VALUE);
        int iJ = z1VarV.j(7, 0);
        int iJ2 = z1VarV.j(8, 0);
        d();
        ff0 ff0Var = this.y;
        ff0Var.h = false;
        if (iJ != Integer.MIN_VALUE) {
            ff0Var.e = iJ;
            ff0Var.a = iJ;
        }
        if (iJ2 != Integer.MIN_VALUE) {
            ff0Var.f = iJ2;
            ff0Var.b = iJ2;
        }
        if (i7 != Integer.MIN_VALUE || i8 != Integer.MIN_VALUE) {
            ff0Var.a(i7, i8);
        }
        this.z = z1VarV.i(10, Integer.MIN_VALUE);
        this.A = z1VarV.i(6, Integer.MIN_VALUE);
        this.k = z1VarV.k(4);
        this.l = z1VarV.s(3);
        CharSequence charSequenceS = z1VarV.s(21);
        if (!TextUtils.isEmpty(charSequenceS)) {
            setTitle(charSequenceS);
        }
        CharSequence charSequenceS2 = z1VarV.s(18);
        if (!TextUtils.isEmpty(charSequenceS2)) {
            setSubtitle(charSequenceS2);
        }
        this.o = getContext();
        setPopupTheme(z1VarV.q(17, 0));
        Drawable drawableK = z1VarV.k(16);
        if (drawableK != null) {
            setNavigationIcon(drawableK);
        }
        CharSequence charSequenceS3 = z1VarV.s(15);
        if (!TextUtils.isEmpty(charSequenceS3)) {
            setNavigationContentDescription(charSequenceS3);
        }
        Drawable drawableK2 = z1VarV.k(11);
        if (drawableK2 != null) {
            setLogo(drawableK2);
        }
        CharSequence charSequenceS4 = z1VarV.s(12);
        if (!TextUtils.isEmpty(charSequenceS4)) {
            setLogoDescription(charSequenceS4);
        }
        if (z1VarV.t(29)) {
            setTitleTextColor(z1VarV.h(29));
        }
        if (z1VarV.t(20)) {
            setSubtitleTextColor(z1VarV.h(20));
        }
        if (z1VarV.t(14)) {
            m(z1VarV.q(14, 0));
        }
        z1VarV.z();
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        b5 b5Var = this.m;
        if (b5Var != null) {
            b5Var.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.m.setImageDrawable(drawable);
        } else {
            b5 b5Var = this.m;
            if (b5Var != null) {
                b5Var.setImageDrawable(this.k);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.j == null) {
                this.j = new d5(getContext(), null, 0);
            }
            if (!o(this.j)) {
                b(this.j, true);
            }
        } else {
            d5 d5Var = this.j;
            if (d5Var != null && o(d5Var)) {
                removeView(this.j);
                this.J.remove(this.j);
            }
        }
        d5 d5Var2 = this.j;
        if (d5Var2 != null) {
            d5Var2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.j == null) {
            this.j = new d5(getContext(), null, 0);
        }
        d5 d5Var = this.j;
        if (d5Var != null) {
            d5Var.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        b5 b5Var = this.i;
        if (b5Var != null) {
            b5Var.setContentDescription(charSequence);
            vt.L(this.i, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!o(this.i)) {
                b(this.i, true);
            }
        } else {
            b5 b5Var = this.i;
            if (b5Var != null && o(b5Var)) {
                removeView(this.i);
                this.J.remove(this.i);
            }
        }
        b5 b5Var2 = this.i;
        if (b5Var2 != null) {
            b5Var2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            e6 e6Var = this.h;
            if (e6Var != null && o(e6Var)) {
                removeView(this.h);
                this.J.remove(this.h);
            }
        } else {
            if (this.h == null) {
                Context context = getContext();
                e6 e6Var2 = new e6(context, null);
                this.h = e6Var2;
                e6Var2.setSingleLine();
                this.h.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.r;
                if (i != 0) {
                    this.h.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.F;
                if (colorStateList != null) {
                    this.h.setTextColor(colorStateList);
                }
            }
            if (!o(this.h)) {
                b(this.h, true);
            }
        }
        e6 e6Var3 = this.h;
        if (e6Var3 != null) {
            e6Var3.setText(charSequence);
        }
        this.D = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.F = colorStateList;
        e6 e6Var = this.h;
        if (e6Var != null) {
            e6Var.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            e6 e6Var = this.g;
            if (e6Var != null && o(e6Var)) {
                removeView(this.g);
                this.J.remove(this.g);
            }
        } else {
            if (this.g == null) {
                Context context = getContext();
                e6 e6Var2 = new e6(context, null);
                this.g = e6Var2;
                e6Var2.setSingleLine();
                this.g.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.q;
                if (i != 0) {
                    this.g.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.E;
                if (colorStateList != null) {
                    this.g.setTextColor(colorStateList);
                }
            }
            if (!o(this.g)) {
                b(this.g, true);
            }
        }
        e6 e6Var3 = this.g;
        if (e6Var3 != null) {
            e6Var3.setText(charSequence);
        }
        this.C = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.E = colorStateList;
        e6 e6Var = this.g;
        if (e6Var != null) {
            e6Var.setTextColor(colorStateList);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }
}
