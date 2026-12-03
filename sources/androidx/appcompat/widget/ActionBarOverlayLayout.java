package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import com.fastclicker.R;
import java.util.WeakHashMap;
import x.ap0;
import x.ay;
import x.cp0;
import x.cs0;
import x.dl0;
import x.ds0;
import x.e00;
import x.eq;
import x.eq0;
import x.es0;
import x.f00;
import x.fs;
import x.fs0;
import x.g00;
import x.h4;
import x.il0;
import x.k1;
import x.lp0;
import x.ls0;
import x.mf;
import x.nf;
import x.ns0;
import x.sr0;
import x.v0;
import x.vs;
import x.w0;
import x.x0;
import x.y0;
import x.z0;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements mf, e00, f00 {
    public static final int[] H = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public static final ns0 I;
    public static final Rect J;
    public OverScroller A;
    public ViewPropertyAnimator B;
    public final v0 C;
    public final w0 D;
    public final w0 E;
    public final g00 F;
    public final z0 G;
    public int f;
    public int g;
    public ContentFrameLayout h;
    public ActionBarContainer i;
    public nf j;
    public Drawable k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public final Rect r;
    public final Rect s;
    public final Rect t;
    public final Rect u;
    public ns0 v;
    public ns0 w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ns0 f1x;
    public ns0 y;
    public x0 z;

    static {
        vs vsVar = new vs(14);
        ((fs0) vsVar.g).g(fs.b(0, 1, 0, 1));
        I = ((fs0) vsVar.g).b();
        J = new Rect();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = 0;
        this.r = new Rect();
        this.s = new Rect();
        this.t = new Rect();
        this.u = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        ns0 ns0Var = ns0.b;
        this.v = ns0Var;
        this.w = ns0Var;
        this.f1x = ns0Var;
        this.y = ns0Var;
        this.C = new v0(0, this);
        this.D = new w0(this, 0);
        this.E = new w0(this, 1);
        i(context);
        this.F = new g00();
        z0 z0Var = new z0(context);
        z0Var.setWillNotDraw(true);
        this.G = z0Var;
        addView(z0Var);
    }

    public static boolean g(FrameLayout frameLayout, Rect rect, boolean z) {
        boolean z2;
        y0 y0Var = (y0) frameLayout.getLayoutParams();
        int i = ((ViewGroup.MarginLayoutParams) y0Var).leftMargin;
        int i2 = rect.left;
        if (i != i2) {
            ((ViewGroup.MarginLayoutParams) y0Var).leftMargin = i2;
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = ((ViewGroup.MarginLayoutParams) y0Var).topMargin;
        int i4 = rect.top;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) y0Var).topMargin = i4;
            z2 = true;
        }
        int i5 = ((ViewGroup.MarginLayoutParams) y0Var).rightMargin;
        int i6 = rect.right;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) y0Var).rightMargin = i6;
            z2 = true;
        }
        if (z) {
            int i7 = ((ViewGroup.MarginLayoutParams) y0Var).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) y0Var).bottomMargin = i8;
                return true;
            }
        }
        return z2;
    }

    @Override // x.e00
    public final void a(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // x.e00
    public final void b(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // x.e00
    public final void c(View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            onNestedPreScroll(view, i, i2, iArr);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof y0;
    }

    @Override // x.f00
    public final void d(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        e(view, i, i2, i3, i4, i5);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.k != null) {
            if (this.i.getVisibility() == 0) {
                translationY = (int) (this.i.getTranslationY() + this.i.getBottom() + 0.5f);
            } else {
                translationY = 0;
            }
            this.k.setBounds(0, translationY, getWidth(), this.k.getIntrinsicHeight() + translationY);
            this.k.draw(canvas);
        }
    }

    @Override // x.e00
    public final void e(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // x.e00
    public final boolean f(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new y0(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new y0(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.i;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        g00 g00Var = this.F;
        return g00Var.b | g00Var.a;
    }

    public CharSequence getTitle() {
        k();
        return ((il0) this.j).a.getTitle();
    }

    public final void h() {
        removeCallbacks(this.D);
        removeCallbacks(this.E);
        ViewPropertyAnimator viewPropertyAnimator = this.B;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void i(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(H);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.k = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.A = new OverScroller(context);
    }

    public final void j(int i) {
        k();
        if (i == 2 || i == 5) {
            this.j.getClass();
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    public final void k() {
        nf wrapper;
        if (this.h == null) {
            this.h = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.i = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof nf) {
                wrapper = (nf) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.j = wrapper;
        }
    }

    public final void l(ay ayVar, h4 h4Var) {
        k();
        il0 il0Var = (il0) this.j;
        k1 k1Var = il0Var.m;
        Toolbar toolbar = il0Var.a;
        if (k1Var == null) {
            k1 k1Var2 = new k1(toolbar.getContext());
            il0Var.m = k1Var2;
            k1Var2.n = R.id.action_menu_presenter;
        }
        k1 k1Var3 = il0Var.m;
        k1Var3.j = h4Var;
        if (ayVar == null && toolbar.f == null) {
            return;
        }
        toolbar.f();
        ay ayVar2 = toolbar.f.u;
        if (ayVar2 == ayVar) {
            return;
        }
        if (ayVar2 != null) {
            ayVar2.r(toolbar.P);
            ayVar2.r(toolbar.Q);
        }
        if (toolbar.Q == null) {
            toolbar.Q = new dl0(toolbar);
        }
        k1Var3.w = true;
        if (ayVar != null) {
            ayVar.b(k1Var3, toolbar.o);
            ayVar.b(toolbar.Q, toolbar.o);
        } else {
            k1Var3.n(toolbar.o, null);
            toolbar.Q.n(toolbar.o, null);
            k1Var3.m(true);
            toolbar.Q.m(true);
        }
        toolbar.f.setPopupTheme(toolbar.p);
        toolbar.f.setPresenter(k1Var3);
        toolbar.P = k1Var3;
        toolbar.u();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        k();
        ns0 ns0VarG = ns0.g(this, windowInsets);
        boolean zG = g(this.i, new Rect(ns0VarG.b(), ns0VarG.d(), ns0VarG.c(), ns0VarG.a()), false);
        WeakHashMap weakHashMap = lp0.a;
        Rect rect = this.r;
        cp0.b(this, ns0VarG, rect);
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        ls0 ls0Var = ns0VarG.a;
        ns0 ns0VarL = ls0Var.l(i, i2, i3, i4);
        this.v = ns0VarL;
        if (!this.w.equals(ns0VarL)) {
            this.w = this.v;
            zG = true;
        }
        Rect rect2 = this.s;
        if (rect2.equals(rect)) {
            if (zG) {
            }
            return ls0Var.a().a.c().a.b().f();
        }
        rect2.set(rect);
        requestLayout();
        return ls0Var.a().a.c().a.b().f();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i(getContext());
        WeakHashMap weakHashMap = lp0.a;
        ap0.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                y0 y0Var = (y0) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) y0Var).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) y0Var).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:26:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:28:0x00da  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e0  */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredHeight;
        ns0 ns0Var;
        int i3;
        fs0 cs0Var;
        ns0 ns0VarB;
        k();
        measureChildWithMargins(this.i, i, 0, i2, 0);
        y0 y0Var = (y0) this.i.getLayoutParams();
        int iMax = Math.max(0, this.i.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) y0Var).leftMargin + ((ViewGroup.MarginLayoutParams) y0Var).rightMargin);
        int iMax2 = Math.max(0, this.i.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) y0Var).topMargin + ((ViewGroup.MarginLayoutParams) y0Var).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.i.getMeasuredState());
        WeakHashMap weakHashMap = lp0.a;
        boolean z = (getWindowSystemUiVisibility() & 256) != 0;
        if (z) {
            measuredHeight = this.f;
            if (this.m && this.i.getTabContainer() != null) {
                measuredHeight += this.f;
            }
        } else {
            measuredHeight = this.i.getVisibility() != 8 ? this.i.getMeasuredHeight() : 0;
        }
        Rect rect = this.r;
        Rect rect2 = this.t;
        rect2.set(rect);
        this.f1x = this.v;
        if (this.l || z) {
            fs fsVarB = fs.b(this.f1x.b(), this.f1x.d() + measuredHeight, this.f1x.c(), this.f1x.a());
            ns0Var = this.f1x;
            i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                cs0Var = new es0(ns0Var);
            } else if (i3 >= 29) {
                cs0Var = new ds0(ns0Var);
            } else {
                cs0Var = new cs0(ns0Var);
            }
            cs0Var.g(fsVarB);
            ns0VarB = cs0Var.b();
        } else {
            z0 z0Var = this.G;
            ns0 ns0Var2 = I;
            Rect rect3 = this.u;
            cp0.b(z0Var, ns0Var2, rect3);
            if (!rect3.equals(J)) {
                rect2.top += measuredHeight;
                rect2.bottom = rect2.bottom;
                ns0VarB = this.f1x.a.l(0, measuredHeight, 0, 0);
            } else {
                fs fsVarB2 = fs.b(this.f1x.b(), this.f1x.d() + measuredHeight, this.f1x.c(), this.f1x.a());
                ns0Var = this.f1x;
                i3 = Build.VERSION.SDK_INT;
                if (i3 >= 30) {
                    cs0Var = new es0(ns0Var);
                } else if (i3 >= 29) {
                    cs0Var = new ds0(ns0Var);
                } else {
                    cs0Var = new cs0(ns0Var);
                }
                cs0Var.g(fsVarB2);
                ns0VarB = cs0Var.b();
            }
        }
        this.f1x = ns0VarB;
        g(this.h, rect2, true);
        if (!this.y.equals(this.f1x)) {
            ns0 ns0Var3 = this.f1x;
            this.y = ns0Var3;
            ContentFrameLayout contentFrameLayout = this.h;
            WindowInsets windowInsetsF = ns0Var3.f();
            if (windowInsetsF != null) {
                WindowInsets windowInsetsA = ap0.a(contentFrameLayout, windowInsetsF);
                if (!windowInsetsA.equals(windowInsetsF)) {
                    ns0.g(contentFrameLayout, windowInsetsA);
                }
            }
        }
        measureChildWithMargins(this.h, i, 0, i2, 0);
        y0 y0Var2 = (y0) this.h.getLayoutParams();
        int iMax3 = Math.max(iMax, this.h.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) y0Var2).leftMargin + ((ViewGroup.MarginLayoutParams) y0Var2).rightMargin);
        int iMax4 = Math.max(iMax2, this.h.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) y0Var2).topMargin + ((ViewGroup.MarginLayoutParams) y0Var2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.h.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.n || !z) {
            return false;
        }
        this.A.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.A.getFinalY() > this.i.getHeight()) {
            h();
            this.E.run();
        } else {
            h();
            this.D.run();
        }
        this.o = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.p + i2;
        this.p = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        sr0 sr0Var;
        eq0 eq0Var;
        this.F.a = i;
        this.p = getActionBarHideOffset();
        h();
        x0 x0Var = this.z;
        if (x0Var == null || (eq0Var = (sr0Var = (sr0) x0Var).N) == null) {
            return;
        }
        eq0Var.a();
        sr0Var.N = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.i.getVisibility() != 0) {
            return false;
        }
        return this.n;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.n || this.o) {
            return;
        }
        if (this.p <= this.i.getHeight()) {
            h();
            postDelayed(this.D, 600L);
        } else {
            h();
            postDelayed(this.E, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        k();
        int i2 = this.q ^ i;
        this.q = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        x0 x0Var = this.z;
        if (x0Var != null) {
            ((sr0) x0Var).J = !z2;
            if (z || !z2) {
                sr0 sr0Var = (sr0) x0Var;
                if (sr0Var.K) {
                    sr0Var.K = false;
                    sr0Var.C1(true);
                }
            } else {
                sr0 sr0Var2 = (sr0) x0Var;
                if (!sr0Var2.K) {
                    sr0Var2.K = true;
                    sr0Var2.C1(true);
                }
            }
        }
        if ((i2 & 256) == 0 || this.z == null) {
            return;
        }
        WeakHashMap weakHashMap = lp0.a;
        ap0.c(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.g = i;
        x0 x0Var = this.z;
        if (x0Var != null) {
            ((sr0) x0Var).I = i;
        }
    }

    public void setActionBarHideOffset(int i) {
        h();
        this.i.setTranslationY(-Math.max(0, Math.min(i, this.i.getHeight())));
    }

    public void setActionBarVisibilityCallback(x0 x0Var) {
        this.z = x0Var;
        if (getWindowToken() != null) {
            ((sr0) this.z).I = this.g;
            int i = this.q;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                WeakHashMap weakHashMap = lp0.a;
                ap0.c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.m = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.n) {
            this.n = z;
            if (z) {
                return;
            }
            h();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        k();
        il0 il0Var = (il0) this.j;
        il0Var.d = i != 0 ? eq.t(il0Var.a.getContext(), i) : null;
        il0Var.c();
    }

    public void setLogo(int i) {
        k();
        il0 il0Var = (il0) this.j;
        il0Var.e = i != 0 ? eq.t(il0Var.a.getContext(), i) : null;
        il0Var.c();
    }

    public void setOverlayMode(boolean z) {
        this.l = z;
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    @Override // x.mf
    public void setWindowCallback(Window.Callback callback) {
        k();
        ((il0) this.j).k = callback;
    }

    @Override // x.mf
    public void setWindowTitle(CharSequence charSequence) {
        k();
        il0 il0Var = (il0) this.j;
        if (il0Var.g) {
            return;
        }
        il0Var.h = charSequence;
        if ((il0Var.b & 8) != 0) {
            Toolbar toolbar = il0Var.a;
            toolbar.setTitle(charSequence);
            if (il0Var.g) {
                lp0.m(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new y0(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        k();
        il0 il0Var = (il0) this.j;
        il0Var.d = drawable;
        il0Var.c();
    }
}
