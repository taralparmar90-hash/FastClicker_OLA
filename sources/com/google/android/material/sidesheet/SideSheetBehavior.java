package com.google.android.material.sidesheet;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.PathInterpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.fastclicker.R;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import x.cp0;
import x.d0;
import x.e9;
import x.f;
import x.ih0;
import x.jh0;
import x.le;
import x.lp0;
import x.m70;
import x.oe;
import x.op0;
import x.r0;
import x.sg0;
import x.tg0;
import x.th0;
import x.ux;
import x.xs;
import x.yn0;

/* JADX INFO: loaded from: classes.dex */
public class SideSheetBehavior<V extends View> extends le {
    public xs a;
    public final ux b;
    public final ColorStateList c;
    public final tg0 d;
    public final e9 e;
    public final float f;
    public final boolean g;
    public int h;
    public op0 i;
    public boolean j;
    public final float k;
    public int l;
    public int m;
    public int n;
    public int o;
    public WeakReference p;
    public WeakReference q;
    public final int r;
    public VelocityTracker s;
    public int t;
    public final LinkedHashSet u;
    public final ih0 v;

    public SideSheetBehavior() {
        this.e = new e9(this);
        this.g = true;
        this.h = 5;
        this.k = 0.1f;
        this.r = -1;
        this.u = new LinkedHashSet();
        this.v = new ih0(this);
    }

    @Override // x.le
    public final void c(oe oeVar) {
        this.p = null;
        this.i = null;
    }

    @Override // x.le
    public final void e() {
        this.p = null;
        this.i = null;
    }

    @Override // x.le
    public final boolean f(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        op0 op0Var;
        VelocityTracker velocityTracker;
        if ((!view.isShown() && lp0.d(view) == null) || !this.g) {
            this.j = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 && (velocityTracker = this.s) != null) {
            velocityTracker.recycle();
            this.s = null;
        }
        if (this.s == null) {
            this.s = VelocityTracker.obtain();
        }
        this.s.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.t = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.j) {
            this.j = false;
            return false;
        }
        return (this.j || (op0Var = this.i) == null || !op0Var.o(motionEvent)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0237  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:59:0x0119 A[PHI: r0 r4
  0x0119: PHI (r0v17 x.tg0) = (r0v12 x.tg0), (r0v21 x.tg0) binds: [B:75:0x0162, B:58:0x0117] A[DONT_GENERATE, DONT_INLINE]
  0x0119: PHI (r4v2 x.ux) = (r4v1 x.ux), (r4v3 x.ux) binds: [B:75:0x0162, B:58:0x0117] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:60:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x011f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0128  */
    /* JADX WARN: Code duplicated, block: B:74:0x014a  */
    @Override // x.le
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, int i) {
        tg0 tg0Var;
        oe oeVar;
        WeakReference weakReference;
        tg0 tg0VarA;
        ux uxVar;
        View view2;
        WeakReference weakReference2;
        View view3;
        int right;
        int left;
        int i2;
        int right2;
        int i3;
        View viewFindViewById;
        int i4;
        WeakHashMap weakHashMap = lp0.a;
        int i5 = 1;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        int iY1 = 0;
        if (this.p == null) {
            this.p = new WeakReference(view);
            Context context = view.getContext();
            yn0.W(context, R.attr.motionEasingStandardDecelerateInterpolator, new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f));
            yn0.V(context, R.attr.motionDurationMedium2, 300);
            yn0.V(context, R.attr.motionDurationShort3, 150);
            yn0.V(context, R.attr.motionDurationShort2, 100);
            Resources resources = view.getResources();
            resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_shrink);
            resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_grow);
            resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_y_distance);
            ux uxVar2 = this.b;
            if (uxVar2 != null) {
                view.setBackground(uxVar2);
                ux uxVar3 = this.b;
                float fE = this.f;
                if (fE == -1.0f) {
                    fE = cp0.e(view);
                }
                uxVar3.k(fE);
            } else {
                ColorStateList colorStateList = this.c;
                if (colorStateList != null) {
                    cp0.i(view, colorStateList);
                }
            }
            int i6 = this.h == 5 ? 4 : 0;
            if (view.getVisibility() != i6) {
                view.setVisibility(i6);
            }
            u();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
            if (lp0.d(view) == null) {
                lp0.m(view, view.getResources().getString(R.string.side_sheet_accessibility_pane_title));
            }
        }
        int i7 = Gravity.getAbsoluteGravity(((oe) view.getLayoutParams()).c, i) == 3 ? 1 : 0;
        xs xsVar = this.a;
        if (xsVar != null) {
            switch (xsVar.v) {
                case 0:
                    i4 = 1;
                    break;
                default:
                    i4 = 0;
                    break;
            }
            if (i4 != i7) {
                tg0Var = this.d;
                oeVar = null;
                if (i7 == 0) {
                    this.a = new xs(this, i5);
                    if (tg0Var != null) {
                        weakReference2 = this.p;
                        if (weakReference2 != null && (view3 = (View) weakReference2.get()) != null && (view3.getLayoutParams() instanceof oe)) {
                            oeVar = (oe) view3.getLayoutParams();
                        }
                        if (oeVar != null || ((ViewGroup.MarginLayoutParams) oeVar).rightMargin <= 0) {
                            sg0 sg0VarE = tg0Var.e();
                            sg0VarE.f = new f(0.0f);
                            sg0VarE.g = new f(0.0f);
                            tg0VarA = sg0VarE.a();
                            uxVar = this.b;
                            if (uxVar != null) {
                                uxVar.setShapeAppearanceModel(tg0VarA);
                            }
                        }
                    }
                } else {
                    if (i7 == 1) {
                        throw new IllegalArgumentException(th0.g("Invalid sheet edge position value: ", i7, ". Must be 0 or 1."));
                    }
                    this.a = new xs(this, iY1);
                    if (tg0Var != null) {
                        weakReference = this.p;
                        if (weakReference != null && (view2 = (View) weakReference.get()) != null && (view2.getLayoutParams() instanceof oe)) {
                            oeVar = (oe) view2.getLayoutParams();
                        }
                        if (oeVar != null || ((ViewGroup.MarginLayoutParams) oeVar).leftMargin <= 0) {
                            sg0 sg0VarE2 = tg0Var.e();
                            sg0VarE2.e = new f(0.0f);
                            sg0VarE2.h = new f(0.0f);
                            tg0VarA = sg0VarE2.a();
                            uxVar = this.b;
                            if (uxVar != null) {
                                uxVar.setShapeAppearanceModel(tg0VarA);
                            }
                        }
                    }
                }
            }
        } else {
            tg0Var = this.d;
            oeVar = null;
            if (i7 == 0) {
                this.a = new xs(this, i5);
                if (tg0Var != null) {
                    weakReference2 = this.p;
                    if (weakReference2 != null) {
                        oeVar = (oe) view3.getLayoutParams();
                    }
                    if (oeVar != null) {
                        sg0 sg0VarE3 = tg0Var.e();
                        sg0VarE3.f = new f(0.0f);
                        sg0VarE3.g = new f(0.0f);
                        tg0VarA = sg0VarE3.a();
                        uxVar = this.b;
                        if (uxVar != null) {
                            uxVar.setShapeAppearanceModel(tg0VarA);
                        }
                    } else {
                        sg0 sg0VarE4 = tg0Var.e();
                        sg0VarE4.f = new f(0.0f);
                        sg0VarE4.g = new f(0.0f);
                        tg0VarA = sg0VarE4.a();
                        uxVar = this.b;
                        if (uxVar != null) {
                            uxVar.setShapeAppearanceModel(tg0VarA);
                        }
                    }
                }
            } else {
                if (i7 == 1) {
                    throw new IllegalArgumentException(th0.g("Invalid sheet edge position value: ", i7, ". Must be 0 or 1."));
                }
                this.a = new xs(this, iY1);
                if (tg0Var != null) {
                    weakReference = this.p;
                    if (weakReference != null) {
                        oeVar = (oe) view2.getLayoutParams();
                    }
                    if (oeVar != null) {
                        sg0 sg0VarE5 = tg0Var.e();
                        sg0VarE5.e = new f(0.0f);
                        sg0VarE5.h = new f(0.0f);
                        tg0VarA = sg0VarE5.a();
                        uxVar = this.b;
                        if (uxVar != null) {
                            uxVar.setShapeAppearanceModel(tg0VarA);
                        }
                    } else {
                        sg0 sg0VarE6 = tg0Var.e();
                        sg0VarE6.e = new f(0.0f);
                        sg0VarE6.h = new f(0.0f);
                        tg0VarA = sg0VarE6.a();
                        uxVar = this.b;
                        if (uxVar != null) {
                            uxVar.setShapeAppearanceModel(tg0VarA);
                        }
                    }
                }
            }
        }
        if (this.i == null) {
            this.i = new op0(coordinatorLayout.getContext(), coordinatorLayout, this.v);
        }
        xs xsVar2 = this.a;
        int i8 = xsVar2.v;
        SideSheetBehavior sideSheetBehavior = xsVar2.w;
        switch (i8) {
            case 0:
                right = view.getRight() + sideSheetBehavior.o;
                break;
            default:
                right = view.getLeft() - sideSheetBehavior.o;
                break;
        }
        coordinatorLayout.p(view, i);
        this.m = coordinatorLayout.getWidth();
        switch (this.a.v) {
            case 0:
                left = coordinatorLayout.getLeft();
                break;
            default:
                left = coordinatorLayout.getRight();
                break;
        }
        this.n = left;
        this.l = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams != null) {
            switch (this.a.v) {
                case 0:
                    i2 = marginLayoutParams.leftMargin;
                    break;
                default:
                    i2 = marginLayoutParams.rightMargin;
                    break;
            }
        } else {
            i2 = 0;
        }
        this.o = i2;
        int i9 = this.h;
        if (i9 == 1 || i9 == 2) {
            xs xsVar3 = this.a;
            int i10 = xsVar3.v;
            SideSheetBehavior sideSheetBehavior2 = xsVar3.w;
            switch (i10) {
                case 0:
                    right2 = view.getRight() + sideSheetBehavior2.o;
                    break;
                default:
                    right2 = view.getLeft() - sideSheetBehavior2.o;
                    break;
            }
            iY1 = right - right2;
        } else if (i9 != 3) {
            if (i9 != 5) {
                throw new IllegalStateException("Unexpected value: " + this.h);
            }
            iY1 = this.a.y1();
        }
        view.offsetLeftAndRight(iY1);
        if (this.q == null && (i3 = this.r) != -1 && (viewFindViewById = coordinatorLayout.findViewById(i3)) != null) {
            this.q = new WeakReference(viewFindViewById);
        }
        Iterator it = this.u.iterator();
        while (it.hasNext()) {
            th0.n(it.next());
        }
        return true;
    }

    @Override // x.le
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    @Override // x.le
    public final void m(View view, Parcelable parcelable) {
        int i = ((jh0) parcelable).h;
        if (i == 1 || i == 2) {
            i = 5;
        }
        this.h = i;
    }

    @Override // x.le
    public final Parcelable n(View view) {
        return new jh0(View.BaseSavedState.EMPTY_STATE, this);
    }

    @Override // x.le
    public final boolean q(View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.h == 1 && actionMasked == 0) {
            return true;
        }
        if (s()) {
            this.i.i(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.s) != null) {
            velocityTracker.recycle();
            this.s = null;
        }
        if (this.s == null) {
            this.s = VelocityTracker.obtain();
        }
        this.s.addMovement(motionEvent);
        if (s() && actionMasked == 2 && !this.j && s()) {
            float fAbs = Math.abs(this.t - motionEvent.getX());
            op0 op0Var = this.i;
            if (fAbs > op0Var.b) {
                op0Var.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.j;
    }

    public final void r(int i) {
        View view;
        if (this.h == i) {
            return;
        }
        this.h = i;
        WeakReference weakReference = this.p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i2 = this.h == 5 ? 4 : 0;
        if (view.getVisibility() != i2) {
            view.setVisibility(i2);
        }
        Iterator it = this.u.iterator();
        if (it.hasNext()) {
            th0.n(it.next());
            throw null;
        }
        u();
    }

    public final boolean s() {
        return this.i != null && (this.g || this.h == 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        if (r1.n(r0, r3.getTop()) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        if (r3 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        r(2);
        r2.e.a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t(android.view.View r3, int r4, boolean r5) {
        /*
            r2 = this;
            r0 = 3
            if (r4 == r0) goto L19
            r0 = 5
            if (r4 != r0) goto Ld
            x.xs r0 = r2.a
            int r0 = r0.y1()
            goto L1f
        Ld:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Invalid state to get outer edge offset: "
            java.lang.String r4 = x.th0.f(r5, r4)
            r3.<init>(r4)
            throw r3
        L19:
            x.xs r0 = r2.a
            int r0 = r0.x1()
        L1f:
            x.op0 r1 = r2.i
            if (r1 == 0) goto L57
            if (r5 == 0) goto L30
            int r3 = r3.getTop()
            boolean r3 = r1.n(r0, r3)
            if (r3 == 0) goto L57
            goto L4d
        L30:
            int r5 = r3.getTop()
            r1.r = r3
            r3 = -1
            r1.c = r3
            r3 = 0
            boolean r3 = r1.h(r0, r5, r3, r3)
            if (r3 != 0) goto L4b
            int r5 = r1.a
            if (r5 != 0) goto L4b
            android.view.View r5 = r1.r
            if (r5 == 0) goto L4b
            r5 = 0
            r1.r = r5
        L4b:
            if (r3 == 0) goto L57
        L4d:
            r3 = 2
            r2.r(r3)
            x.e9 r3 = r2.e
            r3.a(r4)
            goto L5a
        L57:
            r2.r(r4)
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.sidesheet.SideSheetBehavior.t(android.view.View, int, boolean):void");
    }

    public final void u() {
        View view;
        WeakReference weakReference = this.p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        lp0.i(view, 262144);
        lp0.g(view, 0);
        lp0.i(view, 1048576);
        lp0.g(view, 0);
        final int i = 5;
        if (this.h != 5) {
            lp0.j(view, d0.j, new r0() { // from class: x.hh0
                /* JADX WARN: Code duplicated, block: B:19:0x003f  */
                @Override // x.r0
                public final boolean b(View view2) {
                    SideSheetBehavior sideSheetBehavior = this.f;
                    sideSheetBehavior.getClass();
                    int i2 = i;
                    if (i2 == 1 || i2 == 2) {
                        throw new IllegalArgumentException(th0.j(new StringBuilder("STATE_"), i2 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
                    }
                    WeakReference weakReference2 = sideSheetBehavior.p;
                    if (weakReference2 == null || weakReference2.get() == null) {
                        sideSheetBehavior.r(i2);
                    } else {
                        View view3 = (View) sideSheetBehavior.p.get();
                        jb0 jb0Var = new jb0(i2, 3, sideSheetBehavior);
                        ViewParent parent = view3.getParent();
                        if (parent == null || !parent.isLayoutRequested()) {
                            jb0Var.run();
                        } else {
                            WeakHashMap weakHashMap = lp0.a;
                            if (view3.isAttachedToWindow()) {
                                view3.post(jb0Var);
                            } else {
                                jb0Var.run();
                            }
                        }
                    }
                    return true;
                }
            });
        }
        final int i2 = 3;
        if (this.h != 3) {
            lp0.j(view, d0.h, new r0() { // from class: x.hh0
                /* JADX WARN: Code duplicated, block: B:19:0x003f  */
                @Override // x.r0
                public final boolean b(View view2) {
                    SideSheetBehavior sideSheetBehavior = this.f;
                    sideSheetBehavior.getClass();
                    int i3 = i2;
                    if (i3 == 1 || i3 == 2) {
                        throw new IllegalArgumentException(th0.j(new StringBuilder("STATE_"), i3 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
                    }
                    WeakReference weakReference2 = sideSheetBehavior.p;
                    if (weakReference2 == null || weakReference2.get() == null) {
                        sideSheetBehavior.r(i3);
                    } else {
                        View view3 = (View) sideSheetBehavior.p.get();
                        jb0 jb0Var = new jb0(i3, 3, sideSheetBehavior);
                        ViewParent parent = view3.getParent();
                        if (parent == null || !parent.isLayoutRequested()) {
                            jb0Var.run();
                        } else {
                            WeakHashMap weakHashMap = lp0.a;
                            if (view3.isAttachedToWindow()) {
                                view3.post(jb0Var);
                            } else {
                                jb0Var.run();
                            }
                        }
                    }
                    return true;
                }
            });
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        super(0);
        this.e = new e9(this);
        this.g = true;
        this.h = 5;
        this.k = 0.1f;
        this.r = -1;
        this.u = new LinkedHashSet();
        this.v = new ih0(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m70.A);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.c = yn0.y(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.d = tg0.b(context, attributeSet, 0, R.style.Widget_Material3_SideSheet).a();
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, -1);
            this.r = resourceId;
            WeakReference weakReference = this.q;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.q = null;
            WeakReference weakReference2 = this.p;
            if (weakReference2 != null) {
                View view = (View) weakReference2.get();
                if (resourceId != -1) {
                    WeakHashMap weakHashMap = lp0.a;
                    if (view.isLaidOut()) {
                        view.requestLayout();
                    }
                }
            }
        }
        tg0 tg0Var = this.d;
        if (tg0Var != null) {
            ux uxVar = new ux(tg0Var);
            this.b = uxVar;
            uxVar.j(context);
            ColorStateList colorStateList = this.c;
            if (colorStateList != null) {
                this.b.l(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.b.setTint(typedValue.data);
            }
        }
        this.f = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        this.g = typedArrayObtainStyledAttributes.getBoolean(4, true);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
