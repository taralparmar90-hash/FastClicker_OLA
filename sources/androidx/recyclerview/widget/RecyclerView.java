package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;
import x.aa0;
import x.ba0;
import x.c2;
import x.ca0;
import x.cp0;
import x.d00;
import x.d2;
import x.da0;
import x.db;
import x.ea0;
import x.ek;
import x.fa0;
import x.fp0;
import x.ga0;
import x.hp;
import x.ia0;
import x.ja0;
import x.ji;
import x.jp;
import x.ka0;
import x.kh0;
import x.l70;
import x.la0;
import x.lp0;
import x.m00;
import x.ma0;
import x.mp0;
import x.n30;
import x.n90;
import x.np0;
import x.o90;
import x.oa0;
import x.ol0;
import x.p90;
import x.r30;
import x.r90;
import x.rp0;
import x.rt;
import x.s30;
import x.s90;
import x.sp0;
import x.t90;
import x.u90;
import x.v90;
import x.wu;
import x.x90;
import x.xf;
import x.xk;
import x.y90;
import x.z90;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup {
    public static final int[] x0 = {R.attr.nestedScrollingEnabled};
    public static final Class[] y0;
    public static final np0 z0;
    public boolean A;
    public int B;
    public final AccessibilityManager C;
    public boolean D;
    public boolean E;
    public int F;
    public int G;
    public s90 H;
    public EdgeEffect I;
    public EdgeEffect J;
    public EdgeEffect K;
    public EdgeEffect L;
    public u90 M;
    public int N;
    public int O;
    public VelocityTracker P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public z90 V;
    public final int W;
    public final int a0;
    public final float b0;
    public final float c0;
    public boolean d0;
    public final la0 e0;
    public final ek f;
    public jp f0;
    public final ea0 g;
    public final hp g0;
    public ga0 h;
    public final ja0 h0;
    public final d2 i;
    public ba0 i0;
    public final db j;
    public ArrayList j0;
    public final sp0 k;
    public boolean k0;
    public boolean l;
    public boolean l0;
    public final Rect m;
    public final o90 m0;
    public final Rect n;
    public boolean n0;
    public final RectF o;
    public oa0 o0;
    public p90 p;
    public final int[] p0;
    public x90 q;
    public d00 q0;
    public final ArrayList r;
    public final int[] r0;
    public final ArrayList s;
    public final int[] s0;
    public aa0 t;
    public final int[] t0;
    public boolean u;
    public final ArrayList u0;
    public boolean v;
    public final n90 v0;
    public boolean w;
    public final o90 w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f7x;
    public boolean y;
    public boolean z;

    static {
        Class cls = Integer.TYPE;
        y0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        z0 = new np0(1);
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.fastclicker.R.attr.recyclerViewStyle);
    }

    public static RecyclerView D(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView recyclerViewD = D(viewGroup.getChildAt(i));
            if (recyclerViewD != null) {
                return recyclerViewD;
            }
        }
        return null;
    }

    public static ma0 I(View view) {
        if (view == null) {
            return null;
        }
        return ((y90) view.getLayoutParams()).a;
    }

    private d00 getScrollingChildHelper() {
        if (this.q0 == null) {
            this.q0 = new d00(this);
        }
        return this.q0;
    }

    public static void j(ma0 ma0Var) {
        WeakReference weakReference = ma0Var.b;
        if (weakReference == null) {
            return;
        }
        Object parent = weakReference.get();
        while (true) {
            View view = (View) parent;
            while (true) {
                if (view == null) {
                    ma0Var.b = null;
                    return;
                } else {
                    if (view == ma0Var.a) {
                        return;
                    }
                    parent = view.getParent();
                    if (parent instanceof View) {
                        break;
                    } else {
                        view = null;
                    }
                }
            }
        }
    }

    public final View A(View view) {
        Object parent;
        while (true) {
            parent = view.getParent();
            if (parent == null || parent == this || !(parent instanceof View)) {
                break;
            }
            view = (View) parent;
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0060  */
    public final boolean B(MotionEvent motionEvent) {
        boolean z;
        int action = motionEvent.getAction();
        ArrayList arrayList = this.s;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            aa0 aa0Var = (aa0) arrayList.get(i);
            xk xkVar = (xk) aa0Var;
            int i2 = xkVar.v;
            if (i2 == 1) {
                boolean zD = xkVar.d(motionEvent.getX(), motionEvent.getY());
                boolean zC = xkVar.c(motionEvent.getX(), motionEvent.getY());
                if (motionEvent.getAction() == 0 && (zD || zC)) {
                    if (zC) {
                        xkVar.w = 1;
                        xkVar.p = (int) motionEvent.getX();
                    } else if (zD) {
                        xkVar.w = 2;
                        xkVar.m = (int) motionEvent.getY();
                    }
                    xkVar.f(2);
                    z = true;
                } else {
                    z = false;
                }
            } else if (i2 == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z && action != 3) {
                this.t = aa0Var;
                return true;
            }
        }
        return false;
    }

    public final void C(int[] iArr) {
        int iE = this.j.e();
        if (iE == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < iE; i3++) {
            ma0 ma0VarI = I(this.j.d(i3));
            if (!ma0VarI.q()) {
                int iC = ma0VarI.c();
                if (iC < i) {
                    i = iC;
                }
                if (iC > i2) {
                    i2 = iC;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    public final ma0 E(int i) {
        ma0 ma0Var = null;
        if (this.D) {
            return null;
        }
        int iH = this.j.h();
        for (int i2 = 0; i2 < iH; i2++) {
            ma0 ma0VarI = I(this.j.g(i2));
            if (ma0VarI != null && !ma0VarI.j() && F(ma0VarI) == i) {
                if (!this.j.j(ma0VarI.a)) {
                    return ma0VarI;
                }
                ma0Var = ma0VarI;
            }
        }
        return ma0Var;
    }

    public final int F(ma0 ma0Var) {
        if (ma0Var.e(524) || !ma0Var.g()) {
            return -1;
        }
        d2 d2Var = this.i;
        int i = ma0Var.c;
        ArrayList arrayList = d2Var.b;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            c2 c2Var = (c2) arrayList.get(i2);
            int i3 = c2Var.a;
            if (i3 != 1) {
                if (i3 == 2) {
                    int i4 = c2Var.b;
                    if (i4 <= i) {
                        int i5 = c2Var.d;
                        if (i4 + i5 > i) {
                            return -1;
                        }
                        i -= i5;
                    } else {
                        continue;
                    }
                } else if (i3 == 8) {
                    int i6 = c2Var.b;
                    if (i6 == i) {
                        i = c2Var.d;
                    } else {
                        if (i6 < i) {
                            i--;
                        }
                        if (c2Var.d <= i) {
                            i++;
                        }
                    }
                }
            } else if (c2Var.b <= i) {
                i += c2Var.d;
            }
        }
        return i;
    }

    public final long G(ma0 ma0Var) {
        return this.p.b ? ma0Var.e : ma0Var.c;
    }

    public final ma0 H(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return I(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public final Rect J(View view) {
        y90 y90Var = (y90) view.getLayoutParams();
        boolean z = y90Var.c;
        Rect rect = y90Var.b;
        if (!z) {
            return rect;
        }
        if (this.h0.g && (y90Var.a.m() || y90Var.a.h())) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Rect rect2 = this.m;
            rect2.set(0, 0, 0, 0);
            ((v90) arrayList.get(i)).getClass();
            ((y90) view.getLayoutParams()).a.c();
            rect2.set(0, 0, 0, 0);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        y90Var.c = false;
        return rect;
    }

    public final boolean K() {
        return !this.w || this.D || this.i.g();
    }

    public final boolean L() {
        return this.F > 0;
    }

    public final void M(int i) {
        if (this.q == null) {
            return;
        }
        setScrollState(2);
        this.q.n0(i);
        awakenScrollBars();
    }

    public final void N() {
        int iH = this.j.h();
        for (int i = 0; i < iH; i++) {
            ((y90) this.j.g(i).getLayoutParams()).c = true;
        }
        ArrayList arrayList = this.g.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            y90 y90Var = (y90) ((ma0) arrayList.get(i2)).a.getLayoutParams();
            if (y90Var != null) {
                y90Var.c = true;
            }
        }
    }

    public final void O(int i, int i2, boolean z) {
        int i3 = i + i2;
        int iH = this.j.h();
        for (int i4 = 0; i4 < iH; i4++) {
            ma0 ma0VarI = I(this.j.g(i4));
            if (ma0VarI != null && !ma0VarI.q()) {
                int i5 = ma0VarI.c;
                ja0 ja0Var = this.h0;
                if (i5 >= i3) {
                    ma0VarI.n(-i2, z);
                    ja0Var.f = true;
                } else if (i5 >= i) {
                    ma0VarI.b(8);
                    ma0VarI.n(-i2, z);
                    ma0VarI.c = i - 1;
                    ja0Var.f = true;
                }
            }
        }
        ea0 ea0Var = this.g;
        ArrayList arrayList = ea0Var.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ma0 ma0Var = (ma0) arrayList.get(size);
            if (ma0Var != null) {
                int i6 = ma0Var.c;
                if (i6 >= i3) {
                    ma0Var.n(-i2, z);
                } else if (i6 >= i) {
                    ma0Var.b(8);
                    ea0Var.f(size);
                }
            }
        }
        requestLayout();
    }

    public final void P() {
        this.F++;
    }

    public final void Q(boolean z) {
        int i;
        AccessibilityManager accessibilityManager;
        int i2 = this.F - 1;
        this.F = i2;
        if (i2 < 1) {
            this.F = 0;
            if (z) {
                int i3 = this.B;
                this.B = 0;
                if (i3 != 0 && (accessibilityManager = this.C) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(2048);
                    accessibilityEventObtain.setContentChangeTypes(i3);
                    sendAccessibilityEventUnchecked(accessibilityEventObtain);
                }
                ArrayList arrayList = this.u0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ma0 ma0Var = (ma0) arrayList.get(size);
                    if (ma0Var.a.getParent() == this && !ma0Var.q() && (i = ma0Var.q) != -1) {
                        WeakHashMap weakHashMap = lp0.a;
                        ma0Var.a.setImportantForAccessibility(i);
                        ma0Var.q = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public final void R(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.O) {
            int i = actionIndex == 0 ? 1 : 0;
            this.O = motionEvent.getPointerId(i);
            int x2 = (int) (motionEvent.getX(i) + 0.5f);
            this.S = x2;
            this.Q = x2;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.T = y;
            this.R = y;
        }
    }

    public final void S() {
        if (this.n0 || !this.u) {
            return;
        }
        WeakHashMap weakHashMap = lp0.a;
        postOnAnimation(this.v0);
        this.n0 = true;
    }

    public final void T() {
        boolean z;
        if (this.D) {
            d2 d2Var = this.i;
            d2Var.k(d2Var.b);
            d2Var.k(d2Var.c);
            if (this.E) {
                this.q.X();
            }
        }
        if (this.M == null || !this.q.z0()) {
            this.i.c();
        } else {
            this.i.j();
        }
        boolean z2 = this.k0 || this.l0;
        boolean z3 = this.w && this.M != null && ((z = this.D) || z2 || this.q.f) && (!z || this.p.b);
        ja0 ja0Var = this.h0;
        ja0Var.j = z3;
        ja0Var.k = z3 && z2 && !this.D && this.M != null && this.q.z0();
    }

    public final void U(boolean z) {
        this.E = z | this.E;
        this.D = true;
        int iH = this.j.h();
        for (int i = 0; i < iH; i++) {
            ma0 ma0VarI = I(this.j.g(i));
            if (ma0VarI != null && !ma0VarI.q()) {
                ma0VarI.b(6);
            }
        }
        N();
        ea0 ea0Var = this.g;
        ArrayList arrayList = ea0Var.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ma0 ma0Var = (ma0) arrayList.get(i2);
            if (ma0Var != null) {
                ma0Var.b(6);
                ma0Var.a(null);
            }
        }
        p90 p90Var = ea0Var.h.p;
        if (p90Var == null || !p90Var.b) {
            ea0Var.e();
        }
    }

    public final void V(ma0 ma0Var, t90 t90Var) {
        ma0Var.j &= -8193;
        boolean z = this.h0.h;
        sp0 sp0Var = this.k;
        if (z && ma0Var.m() && !ma0Var.j() && !ma0Var.q()) {
            ((wu) sp0Var.c).e(G(ma0Var), ma0Var);
        }
        sp0Var.c(ma0Var, t90Var);
    }

    public final void W(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.m;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof y90) {
            y90 y90Var = (y90) layoutParams;
            if (!y90Var.c) {
                int i = rect.left;
                Rect rect2 = y90Var.b;
                rect.left = i - rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.q.k0(this, view, this.m, !this.w, view2 == null);
    }

    public final void X() {
        VelocityTracker velocityTracker = this.P;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        e0(0);
        EdgeEffect edgeEffect = this.I;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.I.isFinished();
        }
        EdgeEffect edgeEffect2 = this.J;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.J.isFinished();
        }
        EdgeEffect edgeEffect3 = this.K;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.K.isFinished();
        }
        EdgeEffect edgeEffect4 = this.L;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.L.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = lp0.a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:35:0x0101  */
    public final boolean Y(int i, int i2, MotionEvent motionEvent) {
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        EdgeEffect edgeEffect;
        float width;
        float height;
        m();
        p90 p90Var = this.p;
        int[] iArr = this.t0;
        if (p90Var != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            Z(i, i2, iArr);
            int i7 = iArr[0];
            int i8 = iArr[1];
            i3 = i7;
            i4 = i8;
            i5 = i - i7;
            i6 = i2 - i8;
        } else {
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
        }
        if (!this.r.isEmpty()) {
            invalidate();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        s(i3, i4, i5, i6, this.r0, 0, iArr);
        int i9 = iArr[0];
        int i10 = i5 - i9;
        int i11 = iArr[1];
        int i12 = i6 - i11;
        boolean z2 = (i9 == 0 && i11 == 0) ? false : true;
        int i13 = this.S;
        int[] iArr2 = this.r0;
        int i14 = iArr2[0];
        this.S = i13 - i14;
        int i15 = this.T;
        int i16 = iArr2[1];
        this.T = i15 - i16;
        int[] iArr3 = this.s0;
        iArr3[0] = iArr3[0] + i14;
        iArr3[1] = iArr3[1] + i16;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && (motionEvent.getSource() & 8194) != 8194) {
                float x2 = motionEvent.getX();
                float f = i10;
                float y = motionEvent.getY();
                float f2 = i12;
                if (f < 0.0f) {
                    v();
                    edgeEffect = this.I;
                    width = (-f) / getWidth();
                    height = 1.0f - (y / getHeight());
                } else {
                    if (f > 0.0f) {
                        w();
                        edgeEffect = this.K;
                        width = f / getWidth();
                        height = y / getHeight();
                    } else {
                        z = false;
                    }
                    if (f2 < 0.0f) {
                        x();
                        ji.a(this.J, (-f2) / getHeight(), x2 / getWidth());
                    } else if (f2 > 0.0f) {
                        u();
                        ji.a(this.L, f2 / getHeight(), 1.0f - (x2 / getWidth()));
                    } else if (!z || f != 0.0f || f2 != 0.0f) {
                    }
                    WeakHashMap weakHashMap = lp0.a;
                    postInvalidateOnAnimation();
                }
                ji.a(edgeEffect, width, height);
                z = true;
                if (f2 < 0.0f) {
                    x();
                    ji.a(this.J, (-f2) / getHeight(), x2 / getWidth());
                } else if (f2 > 0.0f) {
                    u();
                    ji.a(this.L, f2 / getHeight(), 1.0f - (x2 / getWidth()));
                } else if (!z) {
                }
                WeakHashMap weakHashMap2 = lp0.a;
                postInvalidateOnAnimation();
            }
            l(i, i2);
        }
        if (i3 != 0 || i4 != 0) {
            t(i3, i4);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z2 && i3 == 0 && i4 == 0) ? false : true;
    }

    public final void Z(int i, int i2, int[] iArr) {
        ma0 ma0Var;
        c0();
        P();
        int i3 = ol0.a;
        Trace.beginSection("RV Scroll");
        ja0 ja0Var = this.h0;
        z(ja0Var);
        ea0 ea0Var = this.g;
        int iM0 = i != 0 ? this.q.m0(i, ea0Var, ja0Var) : 0;
        int iO0 = i2 != 0 ? this.q.o0(i2, ea0Var, ja0Var) : 0;
        Trace.endSection();
        int iE = this.j.e();
        for (int i4 = 0; i4 < iE; i4++) {
            View viewD = this.j.d(i4);
            ma0 ma0VarH = H(viewD);
            if (ma0VarH != null && (ma0Var = ma0VarH.i) != null) {
                int left = viewD.getLeft();
                int top = viewD.getTop();
                View view = ma0Var.a;
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        Q(true);
        d0(false);
        if (iArr != null) {
            iArr[0] = iM0;
            iArr[1] = iO0;
        }
    }

    public final void a0(int i) {
        rt rtVar;
        if (this.z) {
            return;
        }
        setScrollState(0);
        la0 la0Var = this.e0;
        la0Var.l.removeCallbacks(la0Var);
        la0Var.h.abortAnimation();
        x90 x90Var = this.q;
        if (x90Var != null && (rtVar = x90Var.e) != null) {
            rtVar.i();
        }
        x90 x90Var2 = this.q;
        if (x90Var2 == null) {
            return;
        }
        x90Var2.n0(i);
        awakenScrollBars();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        x90 x90Var = this.q;
        if (x90Var != null) {
            x90Var.getClass();
        }
        super.addFocusables(arrayList, i, i2);
    }

    public final void b0(int i, int i2, boolean z) {
        x90 x90Var = this.q;
        if (x90Var == null || this.z) {
            return;
        }
        if (!x90Var.d()) {
            i = 0;
        }
        if (!this.q.e()) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        if (z) {
            int i3 = i != 0 ? 1 : 0;
            if (i2 != 0) {
                i3 |= 2;
            }
            getScrollingChildHelper().h(i3, 1);
        }
        this.e0.b(i, i2, Integer.MIN_VALUE, null);
    }

    public final void c0() {
        int i = this.f7x + 1;
        this.f7x = i;
        if (i != 1 || this.z) {
            return;
        }
        this.y = false;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof y90) && this.q.f((y90) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        x90 x90Var = this.q;
        if (x90Var != null && x90Var.d()) {
            return this.q.j(this.h0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        x90 x90Var = this.q;
        if (x90Var != null && x90Var.d()) {
            return this.q.k(this.h0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        x90 x90Var = this.q;
        if (x90Var != null && x90Var.d()) {
            return this.q.l(this.h0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        x90 x90Var = this.q;
        if (x90Var != null && x90Var.e()) {
            return this.q.m(this.h0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        x90 x90Var = this.q;
        if (x90Var != null && x90Var.e()) {
            return this.q.n(this.h0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        x90 x90Var = this.q;
        if (x90Var != null && x90Var.e()) {
            return this.q.o(this.h0);
        }
        return 0;
    }

    public final void d0(boolean z) {
        if (this.f7x < 1) {
            this.f7x = 1;
        }
        if (!z && !this.z) {
            this.y = false;
        }
        if (this.f7x == 1) {
            if (z && this.y && !this.z && this.q != null && this.p != null) {
                o();
            }
            if (!this.z) {
                this.y = false;
            }
        }
        this.f7x--;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().a(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().b(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().e(i, i2, i3, i4, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z;
        float paddingRight;
        float paddingBottom;
        super.draw(canvas);
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            ((v90) arrayList.get(i)).b(canvas, this);
        }
        EdgeEffect edgeEffect = this.I;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom2 = this.l ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom2, 0.0f);
            EdgeEffect edgeEffect2 = this.I;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.J;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.l) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.J;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.K;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.l ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.K;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.L;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.l) {
                paddingRight = getPaddingRight() + (-getWidth());
                paddingBottom = getPaddingBottom() + (-getHeight());
            } else {
                paddingRight = -getWidth();
                paddingBottom = -getHeight();
            }
            canvas.translate(paddingRight, paddingBottom);
            EdgeEffect edgeEffect8 = this.L;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(iSave4);
        }
        if ((z || this.M == null || arrayList.size() <= 0 || !this.M.f()) && !z) {
            return;
        }
        WeakHashMap weakHashMap = lp0.a;
        postInvalidateOnAnimation();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e0(int i) {
        getScrollingChildHelper().i(i);
    }

    public final void f(ma0 ma0Var) {
        View view = ma0Var.a;
        boolean z = view.getParent() == this;
        this.g.k(H(view));
        if (ma0Var.l()) {
            this.j.b(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z) {
            this.j.a(view, -1, true);
            return;
        }
        db dbVar = this.j;
        int iIndexOfChild = dbVar.a.a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            dbVar.b.k(iIndexOfChild);
            dbVar.i(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        View viewS;
        int i2;
        byte b;
        boolean z;
        this.q.getClass();
        boolean z2 = (this.p == null || this.q == null || L() || this.z) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        ja0 ja0Var = this.h0;
        ea0 ea0Var = this.g;
        if (z2 && (i == 2 || i == 1)) {
            if (this.q.e()) {
                if (focusFinder.findNextFocus(this, view, i == 2 ? 130 : 33) == null) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (!z && this.q.d()) {
                z = focusFinder.findNextFocus(this, view, (this.q.C() == 1) ^ (i == 2) ? 66 : 17) == null;
            }
            if (z) {
                m();
                if (A(view) == null) {
                    return null;
                }
                c0();
                this.q.S(view, i, ea0Var, ja0Var);
                d0(false);
            }
            viewS = focusFinder.findNextFocus(this, view, i);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i);
            if (viewFindNextFocus == null && z2) {
                m();
                if (A(view) == null) {
                    return null;
                }
                c0();
                viewS = this.q.S(view, i, ea0Var, ja0Var);
                d0(false);
            } else {
                viewS = viewFindNextFocus;
            }
        }
        if (viewS != null && !viewS.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i);
            }
            W(viewS, null);
            return view;
        }
        if (viewS != null && viewS != this && A(viewS) != null) {
            if (view == null || A(view) == null) {
                return viewS;
            }
            int width = view.getWidth();
            int height = view.getHeight();
            Rect rect = this.m;
            rect.set(0, 0, width, height);
            int width2 = viewS.getWidth();
            int height2 = viewS.getHeight();
            Rect rect2 = this.n;
            rect2.set(0, 0, width2, height2);
            offsetDescendantRectToMyCoords(view, rect);
            offsetDescendantRectToMyCoords(viewS, rect2);
            int i3 = this.q.C() == 1 ? -1 : 1;
            int i4 = rect.left;
            int i5 = rect2.left;
            if ((i4 < i5 || rect.right <= i5) && rect.right < rect2.right) {
                i2 = 1;
            } else {
                int i6 = rect.right;
                int i7 = rect2.right;
                i2 = ((i6 > i7 || i4 >= i7) && i4 > i5) ? -1 : 0;
            }
            int i8 = rect.top;
            int i9 = rect2.top;
            if ((i8 < i9 || rect.bottom <= i9) && rect.bottom < rect2.bottom) {
                b = 1;
            } else {
                int i10 = rect.bottom;
                int i11 = rect2.bottom;
                b = ((i10 > i11 || i8 >= i11) && i8 > i9) ? (byte) -1 : (byte) 0;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 17) {
                        if (i != 33) {
                            if (i != 66) {
                                if (i != 130) {
                                    throw new IllegalArgumentException("Invalid direction: " + i + y());
                                }
                                if (b > 0) {
                                    return viewS;
                                }
                            } else if (i2 > 0) {
                                return viewS;
                            }
                        } else if (b < 0) {
                            return viewS;
                        }
                    } else if (i2 < 0) {
                        return viewS;
                    }
                } else {
                    if (b > 0) {
                        return viewS;
                    }
                    if (b == 0 && i2 * i3 >= 0) {
                        return viewS;
                    }
                }
            } else {
                if (b < 0) {
                    return viewS;
                }
                if (b == 0 && i2 * i3 <= 0) {
                    return viewS;
                }
            }
        }
        return super.focusSearch(view, i);
    }

    public final void g(v90 v90Var) {
        x90 x90Var = this.q;
        if (x90Var != null) {
            x90Var.c("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.r;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(v90Var);
        N();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        x90 x90Var = this.q;
        if (x90Var != null) {
            return x90Var.r();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + y());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        x90 x90Var = this.q;
        if (x90Var != null) {
            return x90Var.s(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + y());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public p90 getAdapter() {
        return this.p;
    }

    @Override // android.view.View
    public int getBaseline() {
        x90 x90Var = this.q;
        if (x90Var == null) {
            return super.getBaseline();
        }
        x90Var.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        return super.getChildDrawingOrder(i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.l;
    }

    public oa0 getCompatAccessibilityDelegate() {
        return this.o0;
    }

    public s90 getEdgeEffectFactory() {
        return this.H;
    }

    public u90 getItemAnimator() {
        return this.M;
    }

    public int getItemDecorationCount() {
        return this.r.size();
    }

    public x90 getLayoutManager() {
        return this.q;
    }

    public int getMaxFlingVelocity() {
        return this.a0;
    }

    public int getMinFlingVelocity() {
        return this.W;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public z90 getOnFlingListener() {
        return this.V;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.d0;
    }

    public da0 getRecycledViewPool() {
        return this.g.c();
    }

    public int getScrollState() {
        return this.N;
    }

    public final void h(ba0 ba0Var) {
        if (this.j0 == null) {
            this.j0 = new ArrayList();
        }
        this.j0.add(ba0Var);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().g(0);
    }

    public final void i(String str) {
        if (L()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + y());
        }
        if (this.G > 0) {
            new IllegalStateException("" + y());
        }
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.u;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.z;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().d;
    }

    public final void k() {
        int iH = this.j.h();
        for (int i = 0; i < iH; i++) {
            ma0 ma0VarI = I(this.j.g(i));
            if (!ma0VarI.q()) {
                ma0VarI.d = -1;
                ma0VarI.g = -1;
            }
        }
        ea0 ea0Var = this.g;
        ArrayList arrayList = ea0Var.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ma0 ma0Var = (ma0) arrayList.get(i2);
            ma0Var.d = -1;
            ma0Var.g = -1;
        }
        ArrayList arrayList2 = ea0Var.a;
        int size2 = arrayList2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ma0 ma0Var2 = (ma0) arrayList2.get(i3);
            ma0Var2.d = -1;
            ma0Var2.g = -1;
        }
        ArrayList arrayList3 = ea0Var.b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                ma0 ma0Var3 = (ma0) ea0Var.b.get(i4);
                ma0Var3.d = -1;
                ma0Var3.g = -1;
            }
        }
    }

    public final void l(int i, int i2) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.I;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            zIsFinished = false;
        } else {
            this.I.onRelease();
            zIsFinished = this.I.isFinished();
        }
        EdgeEffect edgeEffect2 = this.K;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.K.onRelease();
            zIsFinished |= this.K.isFinished();
        }
        EdgeEffect edgeEffect3 = this.J;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.J.onRelease();
            zIsFinished |= this.J.isFinished();
        }
        EdgeEffect edgeEffect4 = this.L;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.L.onRelease();
            zIsFinished |= this.L.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = lp0.a;
            postInvalidateOnAnimation();
        }
    }

    public final void m() {
        if (!this.w || this.D) {
            int i = ol0.a;
            Trace.beginSection("RV FullInvalidate");
            o();
            Trace.endSection();
            return;
        }
        if (this.i.g()) {
            this.i.getClass();
            if (this.i.g()) {
                int i2 = ol0.a;
                Trace.beginSection("RV FullInvalidate");
                o();
                Trace.endSection();
            }
        }
    }

    public final void n(int i, int i2) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = lp0.a;
        setMeasuredDimension(x90.g(i, paddingRight, getMinimumWidth()), x90.g(i2, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    /* JADX WARN: Code duplicated, block: B:147:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:166:0x0321  */
    /* JADX WARN: Code duplicated, block: B:168:0x0324  */
    /* JADX WARN: Code duplicated, block: B:174:0x0339  */
    /* JADX WARN: Code duplicated, block: B:176:0x0341  */
    /* JADX WARN: Code duplicated, block: B:178:0x0345  */
    /* JADX WARN: Code duplicated, block: B:181:0x034d  */
    /* JADX WARN: Code duplicated, block: B:184:0x0354  */
    /* JADX WARN: Code duplicated, block: B:187:0x035e A[LOOP:4: B:180:0x034b->B:187:0x035e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:190:0x0369  */
    /* JADX WARN: Code duplicated, block: B:193:0x0370  */
    /* JADX WARN: Code duplicated, block: B:196:0x037a A[LOOP:5: B:189:0x0367->B:196:0x037a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:198:0x037f  */
    /* JADX WARN: Code duplicated, block: B:229:0x0361 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x0361 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x035c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x0378 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x037d A[EDGE_INSN: B:234:0x037d->B:197:0x037d BREAK  A[LOOP:5: B:189:0x0367->B:196:0x037a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0186  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b4  */
    public final void o() {
        long j;
        ma0 ma0Var;
        int i;
        int iB;
        int i2;
        int iMin;
        ma0 ma0VarE;
        View view;
        ma0 ma0VarE2;
        View view2;
        int i3;
        View viewFindViewById;
        ArrayList arrayList;
        View view3;
        boolean z;
        t90 t90Var;
        if (this.p == null || this.q == null) {
            return;
        }
        ja0 ja0Var = this.h0;
        ja0Var.i = false;
        if (ja0Var.d == 1) {
            p();
            this.q.p0(this);
            q();
        } else {
            d2 d2Var = this.i;
            if ((d2Var.c.isEmpty() || d2Var.b.isEmpty()) && this.q.n == getWidth() && this.q.o == getHeight()) {
                this.q.p0(this);
            } else {
                this.q.p0(this);
                q();
            }
        }
        ja0Var.a(4);
        c0();
        P();
        ja0Var.d = 1;
        boolean z2 = ja0Var.j;
        ea0 ea0Var = this.g;
        sp0 sp0Var = this.k;
        if (z2) {
            for (int iE = this.j.e() - 1; iE >= 0; iE--) {
                ma0 ma0VarI = I(this.j.d(iE));
                if (!ma0VarI.q()) {
                    long jG = G(ma0VarI);
                    this.M.getClass();
                    t90 t90Var2 = new t90();
                    t90Var2.a(ma0VarI);
                    ma0 ma0Var2 = (ma0) ((wu) sp0Var.c).c(jG);
                    if (ma0Var2 == null || ma0Var2.q()) {
                        sp0Var.b(ma0VarI, t90Var2);
                    } else {
                        rp0 rp0Var = (rp0) ((kh0) sp0Var.b).get(ma0Var2);
                        boolean z3 = (rp0Var == null || (rp0Var.a & 1) == 0) ? false : true;
                        rp0 rp0Var2 = (rp0) ((kh0) sp0Var.b).get(ma0VarI);
                        boolean z4 = (rp0Var2 == null || (rp0Var2.a & 1) == 0) ? false : true;
                        if (z3 && ma0Var2 == ma0VarI) {
                            sp0Var.b(ma0VarI, t90Var2);
                        } else {
                            t90 t90VarK = sp0Var.k(ma0Var2, 4);
                            sp0Var.b(ma0VarI, t90Var2);
                            t90 t90VarK2 = sp0Var.k(ma0VarI, 8);
                            if (t90VarK == null) {
                                int iE2 = this.j.e();
                                for (int i4 = 0; i4 < iE2; i4++) {
                                    ma0 ma0VarI2 = I(this.j.d(i4));
                                    if (ma0VarI2 != ma0VarI && G(ma0VarI2) == jG) {
                                        p90 p90Var = this.p;
                                        if (p90Var == null || !p90Var.b) {
                                            throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + ma0VarI2 + " \n View Holder 2:" + ma0VarI + y());
                                        }
                                        throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + ma0VarI2 + " \n View Holder 2:" + ma0VarI + y());
                                    }
                                }
                                Objects.toString(ma0Var2);
                                Objects.toString(ma0VarI);
                                y();
                            } else {
                                ma0Var2.p(false);
                                if (z3) {
                                    f(ma0Var2);
                                }
                                if (ma0Var2 != ma0VarI) {
                                    if (z4) {
                                        f(ma0VarI);
                                    }
                                    ma0Var2.h = ma0VarI;
                                    f(ma0Var2);
                                    ea0Var.k(ma0Var2);
                                    ma0VarI.p(false);
                                    ma0VarI.i = ma0Var2;
                                }
                                if (this.M.a(ma0Var2, ma0VarI, t90VarK, t90VarK2)) {
                                    S();
                                }
                            }
                        }
                    }
                }
            }
            for (int i5 = ((kh0) sp0Var.b).h - 1; i5 >= 0; i5--) {
                ma0 ma0Var3 = (ma0) ((kh0) sp0Var.b).f(i5);
                rp0 rp0Var3 = (rp0) ((kh0) sp0Var.b).g(i5);
                int i6 = rp0Var3.a;
                int i7 = i6 & 3;
                o90 o90Var = this.w0;
                if (i7 != 3) {
                    if ((i6 & 1) != 0) {
                        t90 t90Var3 = rp0Var3.b;
                        if (t90Var3 == null) {
                            RecyclerView recyclerView = o90Var.a;
                            recyclerView.q.i0(ma0Var3.a, recyclerView.g);
                        } else {
                            o90Var.g(ma0Var3, t90Var3, rp0Var3.c);
                        }
                    } else if ((i6 & 14) == 14) {
                        o90Var.f(ma0Var3, rp0Var3.b, rp0Var3.c);
                    } else if ((i6 & 12) == 12) {
                        t90 t90Var4 = rp0Var3.b;
                        t90 t90Var5 = rp0Var3.c;
                        o90Var.getClass();
                        ma0Var3.p(false);
                        RecyclerView recyclerView2 = o90Var.a;
                        if (!recyclerView2.D) {
                            xf xfVar = (xf) recyclerView2.M;
                            xfVar.getClass();
                            int i8 = t90Var4.a;
                            int i9 = t90Var5.a;
                            if (i8 == i9 && t90Var4.b == t90Var5.b) {
                                xfVar.c(ma0Var3);
                            } else if (xfVar.g(ma0Var3, i8, t90Var4.b, i9, t90Var5.b)) {
                                recyclerView2.S();
                            }
                        } else if (recyclerView2.M.a(ma0Var3, ma0Var3, t90Var4, t90Var5)) {
                            recyclerView2.S();
                        }
                    } else if ((i6 & 4) != 0) {
                        t90Var = null;
                        o90Var.g(ma0Var3, rp0Var3.b, null);
                    } else {
                        t90Var = null;
                        if ((i6 & 8) != 0) {
                            o90Var.f(ma0Var3, rp0Var3.b, rp0Var3.c);
                        }
                    }
                    t90Var = null;
                } else {
                    RecyclerView recyclerView3 = o90Var.a;
                    recyclerView3.q.i0(ma0Var3.a, recyclerView3.g);
                    t90Var = null;
                }
                rp0Var3.a = 0;
                rp0Var3.b = t90Var;
                rp0Var3.c = t90Var;
                rp0.d.b(rp0Var3);
            }
        }
        View view4 = null;
        this.q.h0(ea0Var);
        ja0Var.b = ja0Var.e;
        this.D = false;
        this.E = false;
        ja0Var.j = false;
        ja0Var.k = false;
        this.q.f = false;
        ArrayList arrayList2 = ea0Var.b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        x90 x90Var = this.q;
        if (x90Var.k) {
            x90Var.j = 0;
            x90Var.k = false;
            ea0Var.l();
        }
        this.q.c0(ja0Var);
        Q(true);
        d0(false);
        sp0Var.d();
        int[] iArr = this.p0;
        int i10 = iArr[0];
        int i11 = iArr[1];
        C(iArr);
        if (iArr[0] != i10 || iArr[1] != i11) {
            t(0, 0);
        }
        if (this.d0 && this.p != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (isFocused()) {
                j = ja0Var.m;
                if (j == -1) {
                    ma0Var = null;
                } else {
                    ma0Var = null;
                }
                if (ma0Var != null) {
                    arrayList = this.j.c;
                    view3 = ma0Var.a;
                    if (!arrayList.contains(view3)) {
                        if (this.j.e() > 0) {
                            int i12 = ja0Var.l;
                            if (i12 != -1) {
                            }
                            iB = ja0Var.b();
                            i2 = i;
                            while (true) {
                                if (i2 < iB) {
                                    ma0VarE2 = E(i2);
                                    if (ma0VarE2 != null) {
                                        view2 = ma0VarE2.a;
                                        if (view2.hasFocusable()) {
                                            view4 = view2;
                                        } else {
                                            i2++;
                                        }
                                    }
                                }
                                for (iMin = Math.min(iB, i) - 1; iMin >= 0; iMin--) {
                                    ma0VarE = E(iMin);
                                    if (ma0VarE == null) {
                                        break;
                                        break;
                                    }
                                    view = ma0VarE.a;
                                    if (view.hasFocusable()) {
                                        view4 = view;
                                        break;
                                    }
                                }
                            }
                        }
                    } else if (this.j.e() > 0) {
                        int i13 = ja0Var.l;
                        if (i13 != -1) {
                        }
                        iB = ja0Var.b();
                        i2 = i;
                        while (true) {
                            if (i2 < iB) {
                                ma0VarE2 = E(i2);
                                if (ma0VarE2 != null) {
                                    view2 = ma0VarE2.a;
                                    if (view2.hasFocusable()) {
                                        view4 = view2;
                                    } else {
                                        i2++;
                                    }
                                }
                            }
                            while (iMin >= 0) {
                                ma0VarE = E(iMin);
                                if (ma0VarE == null) {
                                    break;
                                    break;
                                }
                                view = ma0VarE.a;
                                if (view.hasFocusable()) {
                                    view4 = view;
                                    break;
                                }
                            }
                        }
                    }
                } else if (this.j.e() > 0) {
                    int i14 = ja0Var.l;
                    if (i14 != -1) {
                    }
                    iB = ja0Var.b();
                    i2 = i;
                    while (true) {
                        if (i2 < iB) {
                            ma0VarE2 = E(i2);
                            if (ma0VarE2 != null) {
                                view2 = ma0VarE2.a;
                                if (view2.hasFocusable()) {
                                    view4 = view2;
                                } else {
                                    i2++;
                                }
                            }
                        }
                        while (iMin >= 0) {
                            ma0VarE = E(iMin);
                            if (ma0VarE == null) {
                                break;
                                break;
                            }
                            view = ma0VarE.a;
                            if (view.hasFocusable()) {
                                view4 = view;
                                break;
                            }
                        }
                    }
                }
                if (view4 != null) {
                    i3 = ja0Var.n;
                    if (i3 != -1) {
                        view4 = viewFindViewById;
                    }
                    view4.requestFocus();
                }
            } else if (this.j.c.contains(getFocusedChild())) {
                j = ja0Var.m;
                if (j == -1 && (z = this.p.b) && z) {
                    int iH = this.j.h();
                    ma0Var = null;
                    for (int i15 = 0; i15 < iH; i15++) {
                        ma0 ma0VarI3 = I(this.j.g(i15));
                        if (ma0VarI3 != null && !ma0VarI3.j() && ma0VarI3.e == j) {
                            if (!this.j.c.contains(ma0VarI3.a)) {
                                ma0Var = ma0VarI3;
                                break;
                            }
                            ma0Var = ma0VarI3;
                        }
                    }
                } else {
                    ma0Var = null;
                }
                if (ma0Var != null) {
                    arrayList = this.j.c;
                    view3 = ma0Var.a;
                    if (!arrayList.contains(view3) && view3.hasFocusable()) {
                        view4 = view3;
                    } else if (this.j.e() > 0) {
                        int i16 = ja0Var.l;
                        i = i16 != -1 ? i16 : 0;
                        iB = ja0Var.b();
                        i2 = i;
                        while (true) {
                            if (i2 < iB) {
                                ma0VarE2 = E(i2);
                                if (ma0VarE2 != null) {
                                    view2 = ma0VarE2.a;
                                    if (view2.hasFocusable()) {
                                        view4 = view2;
                                    } else {
                                        i2++;
                                    }
                                }
                            }
                            while (iMin >= 0) {
                                ma0VarE = E(iMin);
                                if (ma0VarE == null) {
                                    break;
                                }
                                view = ma0VarE.a;
                                if (view.hasFocusable()) {
                                    view4 = view;
                                    break;
                                }
                            }
                        }
                    }
                } else if (this.j.e() > 0) {
                    int i17 = ja0Var.l;
                    if (i17 != -1) {
                    }
                    iB = ja0Var.b();
                    i2 = i;
                    while (true) {
                        if (i2 < iB) {
                            ma0VarE2 = E(i2);
                            if (ma0VarE2 != null) {
                                view2 = ma0VarE2.a;
                                if (view2.hasFocusable()) {
                                    view4 = view2;
                                } else {
                                    i2++;
                                }
                            }
                        }
                        while (iMin >= 0) {
                            ma0VarE = E(iMin);
                            if (ma0VarE == null) {
                                break;
                                break;
                            }
                            view = ma0VarE.a;
                            if (view.hasFocusable()) {
                                view4 = view;
                                break;
                            }
                        }
                    }
                }
                if (view4 != null) {
                    i3 = ja0Var.n;
                    if (i3 != -1 && (viewFindViewById = view4.findViewById(i3)) != null && viewFindViewById.isFocusable()) {
                        view4 = viewFindViewById;
                    }
                    view4.requestFocus();
                }
            }
        }
        ja0Var.m = -1L;
        ja0Var.l = -1;
        ja0Var.n = -1;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.F = 0;
        this.u = true;
        this.w = this.w && !isLayoutRequested();
        x90 x90Var = this.q;
        if (x90Var != null) {
            x90Var.g = true;
            x90Var.Q(this);
        }
        this.n0 = false;
        ThreadLocal threadLocal = jp.j;
        jp jpVar = (jp) threadLocal.get();
        this.f0 = jpVar;
        if (jpVar == null) {
            jp jpVar2 = new jp();
            jpVar2.f = new ArrayList();
            jpVar2.i = new ArrayList();
            this.f0 = jpVar2;
            WeakHashMap weakHashMap = lp0.a;
            Display display = getDisplay();
            if (isInEditMode() || display == null) {
                refreshRate = 60.0f;
            } else {
                refreshRate = display.getRefreshRate();
                if (refreshRate < 30.0f) {
                    refreshRate = 60.0f;
                }
            }
            jp jpVar3 = this.f0;
            jpVar3.h = (long) (1.0E9f / refreshRate);
            threadLocal.set(jpVar3);
        }
        this.f0.f.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        rt rtVar;
        super.onDetachedFromWindow();
        u90 u90Var = this.M;
        if (u90Var != null) {
            u90Var.e();
        }
        setScrollState(0);
        la0 la0Var = this.e0;
        la0Var.l.removeCallbacks(la0Var);
        la0Var.h.abortAnimation();
        x90 x90Var = this.q;
        if (x90Var != null && (rtVar = x90Var.e) != null) {
            rtVar.i();
        }
        this.u = false;
        x90 x90Var2 = this.q;
        if (x90Var2 != null) {
            x90Var2.g = false;
            x90Var2.R(this);
        }
        this.u0.clear();
        removeCallbacks(this.v0);
        this.k.getClass();
        while (rp0.d.a() != null) {
        }
        jp jpVar = this.f0;
        if (jpVar != null) {
            jpVar.f.remove(this);
            this.f0 = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((v90) arrayList.get(i)).a(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        float axisValue;
        if (this.q != null && !this.z && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f = this.q.e() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.q.d() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.q.e()) {
                    f = -axisValue2;
                } else if (this.q.d()) {
                    axisValue = axisValue2;
                    f = 0.0f;
                } else {
                    f = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f = 0.0f;
                axisValue = 0.0f;
            }
            if (f != 0.0f || axisValue != 0.0f) {
                Y((int) (axisValue * this.b0), (int) (f * this.c0), motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.z) {
            return false;
        }
        this.t = null;
        if (B(motionEvent)) {
            X();
            setScrollState(0);
            return true;
        }
        x90 x90Var = this.q;
        if (x90Var == null) {
            return false;
        }
        boolean zD = x90Var.d();
        boolean zE = this.q.e();
        if (this.P == null) {
            this.P = VelocityTracker.obtain();
        }
        this.P.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.A) {
                this.A = false;
            }
            this.O = motionEvent.getPointerId(0);
            int x2 = (int) (motionEvent.getX() + 0.5f);
            this.S = x2;
            this.Q = x2;
            int y = (int) (motionEvent.getY() + 0.5f);
            this.T = y;
            this.R = y;
            if (this.N == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                e0(1);
            }
            int[] iArr = this.s0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i = zD;
            if (zE) {
                i = (zD ? 1 : 0) | 2;
            }
            getScrollingChildHelper().h(i, 0);
        } else if (actionMasked == 1) {
            this.P.clear();
            e0(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.O);
            if (iFindPointerIndex < 0) {
                return false;
            }
            int x3 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.N != 1) {
                int i2 = x3 - this.Q;
                int i3 = y2 - this.R;
                if (!zD || Math.abs(i2) <= this.U) {
                    z = false;
                } else {
                    this.S = x3;
                    z = true;
                }
                if (zE && Math.abs(i3) > this.U) {
                    this.T = y2;
                } else if (z) {
                }
                setScrollState(1);
            }
        } else if (actionMasked == 3) {
            X();
            setScrollState(0);
        } else if (actionMasked == 5) {
            this.O = motionEvent.getPointerId(actionIndex);
            int x4 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.S = x4;
            this.Q = x4;
            int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.T = y3;
            this.R = y3;
        } else if (actionMasked == 6) {
            R(motionEvent);
        }
        return this.N == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = ol0.a;
        Trace.beginSection("RV OnLayout");
        o();
        Trace.endSection();
        this.w = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        x90 x90Var = this.q;
        if (x90Var == null) {
            n(i, i2);
            return;
        }
        boolean zL = x90Var.L();
        ja0 ja0Var = this.h0;
        if (!zL) {
            if (this.v) {
                this.q.b.n(i, i2);
                return;
            }
            if (ja0Var.k) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            p90 p90Var = this.p;
            if (p90Var != null) {
                ja0Var.e = p90Var.a();
            } else {
                ja0Var.e = 0;
            }
            c0();
            this.q.b.n(i, i2);
            d0(false);
            ja0Var.g = false;
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.q.b.n(i, i2);
        if ((mode == 1073741824 && mode2 == 1073741824) || this.p == null) {
            return;
        }
        if (ja0Var.d == 1) {
            p();
        }
        this.q.q0(i, i2);
        ja0Var.i = true;
        q();
        this.q.s0(i, i2);
        if (this.q.v0()) {
            this.q.q0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            ja0Var.i = true;
            q();
            this.q.s0(i, i2);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (L()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof ga0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ga0 ga0Var = (ga0) parcelable;
        this.h = ga0Var;
        super.onRestoreInstanceState(ga0Var.f);
        x90 x90Var = this.q;
        if (x90Var == null || (parcelable2 = this.h.h) == null) {
            return;
        }
        x90Var.d0(parcelable2);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ga0 ga0Var = new ga0(super.onSaveInstanceState());
        ga0 ga0Var2 = this.h;
        if (ga0Var2 != null) {
            ga0Var.h = ga0Var2.h;
        } else {
            x90 x90Var = this.q;
            ga0Var.h = x90Var != null ? x90Var.e0() : null;
        }
        return ga0Var;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        this.L = null;
        this.J = null;
        this.K = null;
        this.I = null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:145:0x022d  */
    /* JADX WARN: Code duplicated, block: B:208:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:210:0x02f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:211:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:214:0x0322  */
    /* JADX WARN: Code duplicated, block: B:216:0x0344  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cf A[PHI: r0
  0x00cf: PHI (r0v57 int) = (r0v44 int), (r0v61 int) binds: [B:42:0x00ba, B:47:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RecyclerView recyclerView;
        boolean z;
        int i;
        RecyclerView recyclerView2;
        MotionEvent motionEvent2;
        MotionEvent motionEvent3;
        RecyclerView recyclerView3;
        la0 la0Var;
        RecyclerView recyclerView4;
        Interpolator interpolator;
        np0 np0Var;
        int minFlingVelocity;
        boolean z2;
        n30 n30VarD;
        int iH;
        PointF pointFA;
        int i2;
        boolean z3;
        int i3 = 0;
        if (this.z || this.A) {
            return false;
        }
        aa0 aa0Var = this.t;
        if (aa0Var != null) {
            recyclerView = this;
            xk xkVar = (xk) aa0Var;
            if (xkVar.v != 0) {
                if (motionEvent.getAction() == 0) {
                    boolean zD = xkVar.d(motionEvent.getX(), motionEvent.getY());
                    boolean zC = xkVar.c(motionEvent.getX(), motionEvent.getY());
                    if (zD || zC) {
                        if (zC) {
                            xkVar.w = 1;
                            xkVar.p = (int) motionEvent.getX();
                        } else {
                            if (zD) {
                                i = 2;
                                xkVar.w = 2;
                                xkVar.m = (int) motionEvent.getY();
                            }
                            xkVar.f(i);
                        }
                        i = 2;
                        xkVar.f(i);
                    }
                } else if (motionEvent.getAction() == 1 && xkVar.v == 2) {
                    xkVar.m = 0.0f;
                    xkVar.p = 0.0f;
                    xkVar.f(1);
                    xkVar.w = 0;
                } else if (motionEvent.getAction() == 2 && xkVar.v == 2) {
                    xkVar.g();
                    int i4 = xkVar.w;
                    int i5 = xkVar.b;
                    if (i4 == 1) {
                        float x2 = motionEvent.getX();
                        int[] iArr = xkVar.y;
                        iArr[0] = i5;
                        int i6 = xkVar.q - i5;
                        iArr[1] = i6;
                        float fMax = Math.max(i5, Math.min(i6, x2));
                        if (Math.abs(xkVar.o - fMax) >= 2.0f) {
                            int iE = xk.e(xkVar.p, fMax, iArr, xkVar.s.computeHorizontalScrollRange(), xkVar.s.computeHorizontalScrollOffset(), xkVar.q);
                            if (iE != 0) {
                                xkVar.s.scrollBy(iE, 0);
                            }
                            xkVar.p = fMax;
                        }
                    }
                    if (xkVar.w == 2) {
                        float y = motionEvent.getY();
                        int[] iArr2 = xkVar.f60x;
                        iArr2[0] = i5;
                        int i7 = xkVar.r - i5;
                        iArr2[1] = i7;
                        float fMax2 = Math.max(i5, Math.min(i7, y));
                        if (Math.abs(xkVar.l - fMax2) >= 2.0f) {
                            int iE2 = xk.e(xkVar.m, fMax2, iArr2, xkVar.s.computeVerticalScrollRange(), xkVar.s.computeVerticalScrollOffset(), xkVar.r);
                            if (iE2 != 0) {
                                xkVar.s.scrollBy(0, iE2);
                            }
                            xkVar.m = fMax2;
                        }
                    }
                }
            }
            int action = motionEvent.getAction();
            z = true;
            if (action == 3 || action == 1) {
                recyclerView.t = null;
            }
        } else {
            if (motionEvent.getAction() == 0 || !B(motionEvent)) {
                x90 x90Var = this.q;
                if (x90Var == null) {
                    return false;
                }
                boolean zD2 = x90Var.d();
                boolean zE = this.q.e();
                if (this.P == null) {
                    this.P = VelocityTracker.obtain();
                }
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                int[] iArr3 = this.s0;
                if (actionMasked == 0) {
                    iArr3[1] = 0;
                    iArr3[0] = 0;
                }
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.offsetLocation(iArr3[0], iArr3[1]);
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked == 2) {
                            int iFindPointerIndex = motionEvent.findPointerIndex(this.O);
                            if (iFindPointerIndex < 0) {
                                return false;
                            }
                            int x3 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                            int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                            int iMax = this.S - x3;
                            int iMax2 = this.T - y2;
                            if (this.N != 1) {
                                if (zD2) {
                                    int i8 = this.U;
                                    iMax = iMax > 0 ? Math.max(0, iMax - i8) : Math.min(0, iMax + i8);
                                    if (iMax != 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                } else {
                                    z3 = false;
                                }
                                if (zE) {
                                    int i9 = this.U;
                                    iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - i9) : Math.min(0, iMax2 + i9);
                                    if (iMax2 != 0) {
                                        z3 = true;
                                    }
                                }
                                if (z3) {
                                    setScrollState(1);
                                }
                            }
                            int i10 = iMax;
                            int i11 = iMax2;
                            if (this.N == 1) {
                                int[] iArr4 = this.t0;
                                iArr4[0] = 0;
                                iArr4[1] = 0;
                                boolean zR = r(zD2 ? i10 : 0, zE ? i11 : 0, 0, iArr4, this.r0);
                                int[] iArr5 = this.r0;
                                if (zR) {
                                    i10 -= iArr4[0];
                                    i11 -= iArr4[1];
                                    iArr3[0] = iArr3[0] + iArr5[0];
                                    iArr3[1] = iArr3[1] + iArr5[1];
                                    getParent().requestDisallowInterceptTouchEvent(true);
                                }
                                int i12 = i10;
                                int i13 = i11;
                                this.S = x3 - iArr5[0];
                                this.T = y2 - iArr5[1];
                                if (Y(zD2 ? i12 : 0, zE ? i13 : 0, motionEvent)) {
                                    getParent().requestDisallowInterceptTouchEvent(true);
                                }
                                jp jpVar = this.f0;
                                if (jpVar != null && (i12 != 0 || i13 != 0)) {
                                    jpVar.a(this, i12, i13);
                                }
                            }
                        } else if (actionMasked == 3) {
                            X();
                            setScrollState(0);
                        } else if (actionMasked == 5) {
                            this.O = motionEvent.getPointerId(actionIndex);
                            int x4 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                            this.S = x4;
                            this.Q = x4;
                            int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                            this.T = y3;
                            this.R = y3;
                        } else if (actionMasked == 6) {
                            R(motionEvent);
                        }
                        recyclerView2 = this;
                    } else {
                        this.P.addMovement(motionEventObtain);
                        VelocityTracker velocityTracker = this.P;
                        int i14 = this.a0;
                        velocityTracker.computeCurrentVelocity(1000, i14);
                        float f = zD2 ? -this.P.getXVelocity(this.O) : 0.0f;
                        float f2 = zE ? -this.P.getYVelocity(this.O) : 0.0f;
                        if (f == 0.0f && f2 == 0.0f) {
                            recyclerView3 = this;
                            i2 = 0;
                            motionEvent3 = motionEventObtain;
                        } else {
                            int i15 = (int) f;
                            int i16 = (int) f2;
                            x90 x90Var2 = this.q;
                            if (x90Var2 == null || this.z) {
                                recyclerView3 = this;
                                motionEvent3 = motionEventObtain;
                                i2 = 0;
                            } else {
                                int iD = x90Var2.d();
                                boolean zE2 = this.q.e();
                                int i17 = this.W;
                                if (iD == 0 || Math.abs(i15) < i17) {
                                    i15 = 0;
                                }
                                if (!zE2 || Math.abs(i16) < i17) {
                                    i16 = 0;
                                }
                                if (i15 == 0 && i16 == 0) {
                                    recyclerView3 = this;
                                    motionEvent3 = motionEventObtain;
                                    i2 = 0;
                                } else {
                                    float f3 = i15;
                                    float f4 = i16;
                                    if (dispatchNestedPreFling(f3, f4)) {
                                        recyclerView3 = this;
                                        motionEvent3 = motionEventObtain;
                                    } else {
                                        boolean z4 = iD != 0 || zE2;
                                        dispatchNestedFling(f3, f4, z4);
                                        z90 z90Var = this.V;
                                        if (z90Var != null) {
                                            s30 s30Var = (s30) z90Var;
                                            x90 layoutManager = s30Var.a.getLayoutManager();
                                            if (layoutManager == 0 || s30Var.a.getAdapter() == null || ((Math.abs(i16) <= (minFlingVelocity = s30Var.a.getMinFlingVelocity()) && Math.abs(i15) <= minFlingVelocity) || !((z2 = layoutManager instanceof ia0)))) {
                                                motionEvent3 = motionEventObtain;
                                                if (z4) {
                                                    if (zE2) {
                                                        iD = (iD == true ? 1 : 0) | 2;
                                                    }
                                                    getScrollingChildHelper().h(iD, 1);
                                                    int i18 = -i14;
                                                    int iMax3 = Math.max(i18, Math.min(i15, i14));
                                                    int iMax4 = Math.max(i18, Math.min(i16, i14));
                                                    la0Var = this.e0;
                                                    recyclerView4 = la0Var.l;
                                                    recyclerView4.setScrollState(2);
                                                    la0Var.g = 0;
                                                    la0Var.f = 0;
                                                    interpolator = la0Var.i;
                                                    np0Var = z0;
                                                    if (interpolator != np0Var) {
                                                        la0Var.i = np0Var;
                                                        la0Var.h = new OverScroller(recyclerView4.getContext(), np0Var);
                                                    }
                                                    la0Var.h.fling(0, 0, iMax3, iMax4, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                                    la0Var.a();
                                                } else {
                                                    recyclerView3 = this;
                                                }
                                            } else {
                                                r30 r30Var = !z2 ? null : new r30(s30Var, s30Var.a.getContext(), i3);
                                                if (r30Var == null) {
                                                    motionEvent3 = motionEventObtain;
                                                } else {
                                                    int iB = layoutManager.B();
                                                    if (iB != 0) {
                                                        if (layoutManager.e()) {
                                                            n30VarD = s30Var.e(layoutManager);
                                                        } else {
                                                            n30VarD = layoutManager.d() ? s30Var.d(layoutManager) : null;
                                                        }
                                                        if (n30VarD == null) {
                                                            motionEvent3 = motionEventObtain;
                                                        } else {
                                                            int iV = layoutManager.v();
                                                            motionEvent3 = motionEventObtain;
                                                            int i19 = Integer.MIN_VALUE;
                                                            int i20 = Integer.MAX_VALUE;
                                                            int i21 = 0;
                                                            View view = null;
                                                            View view2 = null;
                                                            while (i21 < iV) {
                                                                int i22 = iV;
                                                                View viewU = layoutManager.u(i21);
                                                                if (viewU != null) {
                                                                    int iB2 = s30.b(viewU, n30VarD);
                                                                    if (iB2 <= 0 && iB2 > i19) {
                                                                        i19 = iB2;
                                                                        view2 = viewU;
                                                                    }
                                                                    if (iB2 >= 0 && iB2 < i20) {
                                                                        i20 = iB2;
                                                                        view = viewU;
                                                                    }
                                                                }
                                                                i21++;
                                                                iV = i22;
                                                            }
                                                            boolean z5 = !layoutManager.d() ? i16 <= 0 : i15 <= 0;
                                                            if (z5 && view != null) {
                                                                iH = x90.H(view);
                                                            } else if (z5 || view2 == null) {
                                                                if (z5) {
                                                                    view = view2;
                                                                }
                                                                if (view != null) {
                                                                    int iH2 = ((z2 && (pointFA = ((ia0) layoutManager).a(layoutManager.B() - 1)) != null && ((pointFA.x > 0.0f ? 1 : (pointFA.x == 0.0f ? 0 : -1)) < 0 || (pointFA.y > 0.0f ? 1 : (pointFA.y == 0.0f ? 0 : -1)) < 0)) == z5 ? -1 : 1) + x90.H(view);
                                                                    if (iH2 >= 0 && iH2 < iB) {
                                                                        iH = iH2;
                                                                    }
                                                                }
                                                            } else {
                                                                iH = x90.H(view2);
                                                            }
                                                        }
                                                        iH = -1;
                                                    } else {
                                                        motionEvent3 = motionEventObtain;
                                                        iH = -1;
                                                    }
                                                    if (iH != -1) {
                                                        r30Var.a = iH;
                                                        layoutManager.y0(r30Var);
                                                    }
                                                }
                                                if (z4) {
                                                    if (zE2) {
                                                        iD = (iD == true ? 1 : 0) | 2;
                                                    }
                                                    getScrollingChildHelper().h(iD, 1);
                                                    int i110 = -i14;
                                                    int iMax5 = Math.max(i110, Math.min(i15, i14));
                                                    int iMax6 = Math.max(i110, Math.min(i16, i14));
                                                    la0Var = this.e0;
                                                    recyclerView4 = la0Var.l;
                                                    recyclerView4.setScrollState(2);
                                                    la0Var.g = 0;
                                                    la0Var.f = 0;
                                                    interpolator = la0Var.i;
                                                    np0Var = z0;
                                                    if (interpolator != np0Var) {
                                                        la0Var.i = np0Var;
                                                        la0Var.h = new OverScroller(recyclerView4.getContext(), np0Var);
                                                    }
                                                    la0Var.h.fling(0, 0, iMax5, iMax6, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                                    la0Var.a();
                                                } else {
                                                    recyclerView3 = this;
                                                }
                                            }
                                        } else {
                                            motionEvent3 = motionEventObtain;
                                            if (z4) {
                                                if (zE2) {
                                                    iD = (iD == true ? 1 : 0) | 2;
                                                }
                                                getScrollingChildHelper().h(iD, 1);
                                                int i111 = -i14;
                                                int iMax7 = Math.max(i111, Math.min(i15, i14));
                                                int iMax8 = Math.max(i111, Math.min(i16, i14));
                                                la0Var = this.e0;
                                                recyclerView4 = la0Var.l;
                                                recyclerView4.setScrollState(2);
                                                la0Var.g = 0;
                                                la0Var.f = 0;
                                                interpolator = la0Var.i;
                                                np0Var = z0;
                                                if (interpolator != np0Var) {
                                                    la0Var.i = np0Var;
                                                    la0Var.h = new OverScroller(recyclerView4.getContext(), np0Var);
                                                }
                                                la0Var.h.fling(0, 0, iMax7, iMax8, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                                la0Var.a();
                                            } else {
                                                recyclerView3 = this;
                                            }
                                        }
                                    }
                                    i2 = 0;
                                }
                            }
                            X();
                            motionEvent2 = motionEvent3;
                        }
                        recyclerView3.setScrollState(i2);
                        X();
                        motionEvent2 = motionEvent3;
                    }
                    motionEvent2.recycle();
                    return true;
                }
                recyclerView2 = this;
                recyclerView2.O = motionEvent.getPointerId(0);
                int x5 = (int) (motionEvent.getX() + 0.5f);
                recyclerView2.S = x5;
                recyclerView2.Q = x5;
                int y4 = (int) (motionEvent.getY() + 0.5f);
                recyclerView2.T = y4;
                recyclerView2.R = y4;
                int i23 = zD2;
                if (zE) {
                    i23 = (zD2 ? 1 : 0) | 2;
                }
                getScrollingChildHelper().h(i23, 0);
                motionEvent2 = motionEventObtain;
                recyclerView2.P.addMovement(motionEvent2);
                motionEvent2.recycle();
                return true;
            }
            recyclerView = this;
            z = true;
        }
        X();
        recyclerView.setScrollState(0);
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    public final void p() {
        int iF;
        int id;
        rp0 rp0Var;
        View viewA;
        ja0 ja0Var = this.h0;
        ja0Var.a(1);
        z(ja0Var);
        ja0Var.i = false;
        c0();
        sp0 sp0Var = this.k;
        sp0Var.d();
        P();
        T();
        ma0 ma0VarH = null;
        View focusedChild = (this.d0 && hasFocus() && this.p != null) ? getFocusedChild() : null;
        if (focusedChild != null && (viewA = A(focusedChild)) != null) {
            ma0VarH = H(viewA);
        }
        if (ma0VarH == null) {
            ja0Var.m = -1L;
            ja0Var.l = -1;
            ja0Var.n = -1;
        } else {
            ja0Var.m = this.p.b ? ma0VarH.e : -1L;
            if (this.D) {
                iF = -1;
            } else if (ma0VarH.j()) {
                iF = ma0VarH.d;
            } else {
                RecyclerView recyclerView = ma0VarH.r;
                if (recyclerView == null) {
                    iF = -1;
                } else {
                    iF = recyclerView.F(ma0VarH);
                }
            }
            ja0Var.l = iF;
            View focusedChild2 = ma0VarH.a;
            loop3: while (true) {
                id = focusedChild2.getId();
                while (true) {
                    if (focusedChild2.isFocused() || !(focusedChild2 instanceof ViewGroup) || !focusedChild2.hasFocus()) {
                        break loop3;
                    }
                    focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                    if (focusedChild2.getId() != -1) {
                    }
                }
            }
            ja0Var.n = id;
        }
        ja0Var.h = ja0Var.j && this.l0;
        this.l0 = false;
        this.k0 = false;
        ja0Var.g = ja0Var.k;
        ja0Var.e = this.p.a();
        C(this.p0);
        if (ja0Var.j) {
            int iE = this.j.e();
            for (int i = 0; i < iE; i++) {
                ma0 ma0VarI = I(this.j.d(i));
                if (!ma0VarI.q() && (!ma0VarI.h() || this.p.b)) {
                    u90 u90Var = this.M;
                    u90.b(ma0VarI);
                    ma0VarI.d();
                    u90Var.getClass();
                    t90 t90Var = new t90();
                    t90Var.a(ma0VarI);
                    sp0Var.c(ma0VarI, t90Var);
                    if (ja0Var.h && ma0VarI.m() && !ma0VarI.j() && !ma0VarI.q() && !ma0VarI.h()) {
                        ((wu) sp0Var.c).e(G(ma0VarI), ma0VarI);
                    }
                }
            }
        }
        if (ja0Var.k) {
            int iH = this.j.h();
            for (int i2 = 0; i2 < iH; i2++) {
                ma0 ma0VarI2 = I(this.j.g(i2));
                if (!ma0VarI2.q() && ma0VarI2.d == -1) {
                    ma0VarI2.d = ma0VarI2.c;
                }
            }
            boolean z = ja0Var.f;
            ja0Var.f = false;
            this.q.b0(this.g, ja0Var);
            ja0Var.f = z;
            for (int i3 = 0; i3 < this.j.e(); i3++) {
                ma0 ma0VarI3 = I(this.j.d(i3));
                if (!ma0VarI3.q() && ((rp0Var = (rp0) ((kh0) sp0Var.b).get(ma0VarI3)) == null || (rp0Var.a & 4) == 0)) {
                    u90.b(ma0VarI3);
                    boolean zE = ma0VarI3.e(8192);
                    u90 u90Var2 = this.M;
                    ma0VarI3.d();
                    u90Var2.getClass();
                    t90 t90Var2 = new t90();
                    t90Var2.a(ma0VarI3);
                    if (zE) {
                        V(ma0VarI3, t90Var2);
                    } else {
                        rp0 rp0VarA = (rp0) ((kh0) sp0Var.b).get(ma0VarI3);
                        if (rp0VarA == null) {
                            rp0VarA = rp0.a();
                            ((kh0) sp0Var.b).put(ma0VarI3, rp0VarA);
                        }
                        rp0VarA.a |= 2;
                        rp0VarA.b = t90Var2;
                    }
                }
            }
        }
        k();
        Q(true);
        d0(false);
        ja0Var.d = 2;
    }

    public final void q() {
        c0();
        P();
        ja0 ja0Var = this.h0;
        ja0Var.a(6);
        this.i.c();
        ja0Var.e = this.p.a();
        ja0Var.c = 0;
        ja0Var.g = false;
        this.q.b0(this.g, ja0Var);
        ja0Var.f = false;
        this.h = null;
        ja0Var.j = ja0Var.j && this.M != null;
        ja0Var.d = 4;
        Q(true);
        d0(false);
    }

    public final boolean r(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, i3, iArr, iArr2);
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        ma0 ma0VarI = I(view);
        if (ma0VarI != null) {
            if (ma0VarI.l()) {
                ma0VarI.j &= -257;
            } else if (!ma0VarI.q()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + ma0VarI + y());
            }
        }
        view.clearAnimation();
        I(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        rt rtVar = this.q.e;
        if ((rtVar == null || !rtVar.e) && !L() && view2 != null) {
            W(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.q.k0(this, view, rect, z, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ArrayList arrayList = this.s;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((aa0) arrayList.get(i)).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f7x != 0 || this.z) {
            this.y = true;
        } else {
            super.requestLayout();
        }
    }

    public final void s(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        getScrollingChildHelper().e(i, i2, i3, i4, iArr, i5, iArr2);
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        x90 x90Var = this.q;
        if (x90Var == null || this.z) {
            return;
        }
        boolean zD = x90Var.d();
        boolean zE = this.q.e();
        if (zD || zE) {
            if (!zD) {
                i = 0;
            }
            if (!zE) {
                i2 = 0;
            }
            Y(i, i2, null);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!L()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.B |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(oa0 oa0Var) {
        this.o0 = oa0Var;
        lp0.l(this, oa0Var);
    }

    public void setAdapter(p90 p90Var) {
        setLayoutFrozen(false);
        p90 p90Var2 = this.p;
        ek ekVar = this.f;
        if (p90Var2 != null) {
            p90Var2.a.unregisterObserver(ekVar);
            this.p.getClass();
        }
        u90 u90Var = this.M;
        if (u90Var != null) {
            u90Var.e();
        }
        x90 x90Var = this.q;
        ea0 ea0Var = this.g;
        if (x90Var != null) {
            x90Var.g0(ea0Var);
            this.q.h0(ea0Var);
        }
        ea0Var.a.clear();
        ea0Var.e();
        d2 d2Var = this.i;
        d2Var.k(d2Var.b);
        d2Var.k(d2Var.c);
        p90 p90Var3 = this.p;
        this.p = p90Var;
        if (p90Var != null) {
            p90Var.a.registerObserver(ekVar);
        }
        p90 p90Var4 = this.p;
        ea0Var.a.clear();
        ea0Var.e();
        da0 da0VarC = ea0Var.c();
        if (p90Var3 != null) {
            da0VarC.b--;
        }
        if (da0VarC.b == 0) {
            int i = 0;
            while (true) {
                SparseArray sparseArray = da0VarC.a;
                if (i >= sparseArray.size()) {
                    break;
                }
                ((ca0) sparseArray.valueAt(i)).a.clear();
                i++;
            }
        }
        if (p90Var4 != null) {
            da0VarC.b++;
        }
        this.h0.f = true;
        U(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(r90 r90Var) {
        if (r90Var == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.l) {
            this.L = null;
            this.J = null;
            this.K = null;
            this.I = null;
        }
        this.l = z;
        super.setClipToPadding(z);
        if (this.w) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(s90 s90Var) {
        s90Var.getClass();
        this.H = s90Var;
        this.L = null;
        this.J = null;
        this.K = null;
        this.I = null;
    }

    public void setHasFixedSize(boolean z) {
        this.v = z;
    }

    public void setItemAnimator(u90 u90Var) {
        u90 u90Var2 = this.M;
        if (u90Var2 != null) {
            u90Var2.e();
            this.M.a = null;
        }
        this.M = u90Var;
        if (u90Var != null) {
            u90Var.a = this.m0;
        }
    }

    public void setItemViewCacheSize(int i) {
        ea0 ea0Var = this.g;
        ea0Var.e = i;
        ea0Var.l();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(x90 x90Var) {
        o90 o90Var;
        rt rtVar;
        if (x90Var == this.q) {
            return;
        }
        setScrollState(0);
        la0 la0Var = this.e0;
        la0Var.l.removeCallbacks(la0Var);
        la0Var.h.abortAnimation();
        x90 x90Var2 = this.q;
        if (x90Var2 != null && (rtVar = x90Var2.e) != null) {
            rtVar.i();
        }
        x90 x90Var3 = this.q;
        ea0 ea0Var = this.g;
        if (x90Var3 != null) {
            u90 u90Var = this.M;
            if (u90Var != null) {
                u90Var.e();
            }
            this.q.g0(ea0Var);
            this.q.h0(ea0Var);
            ea0Var.a.clear();
            ea0Var.e();
            if (this.u) {
                x90 x90Var4 = this.q;
                x90Var4.g = false;
                x90Var4.R(this);
            }
            this.q.t0(null);
            this.q = null;
        } else {
            ea0Var.a.clear();
            ea0Var.e();
        }
        db dbVar = this.j;
        dbVar.b.j();
        ArrayList arrayList = dbVar.c;
        int size = arrayList.size() - 1;
        while (true) {
            o90Var = dbVar.a;
            if (size < 0) {
                break;
            }
            View view = (View) arrayList.get(size);
            o90Var.getClass();
            ma0 ma0VarI = I(view);
            if (ma0VarI != null) {
                int i = ma0VarI.p;
                RecyclerView recyclerView = o90Var.a;
                if (recyclerView.L()) {
                    ma0VarI.q = i;
                    recyclerView.u0.add(ma0VarI);
                } else {
                    WeakHashMap weakHashMap = lp0.a;
                    ma0VarI.a.setImportantForAccessibility(i);
                }
                ma0VarI.p = 0;
            }
            arrayList.remove(size);
            size--;
        }
        RecyclerView recyclerView2 = o90Var.a;
        int childCount = recyclerView2.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView2.getChildAt(i2);
            I(childAt);
            childAt.clearAnimation();
        }
        recyclerView2.removeAllViews();
        this.q = x90Var;
        if (x90Var != null) {
            if (x90Var.b != null) {
                throw new IllegalArgumentException("LayoutManager " + x90Var + " is already attached to a RecyclerView:" + x90Var.b.y());
            }
            x90Var.t0(this);
            if (this.u) {
                x90 x90Var5 = this.q;
                x90Var5.g = true;
                x90Var5.Q(this);
            }
        }
        ea0Var.l();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        d00 scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.d) {
            WeakHashMap weakHashMap = lp0.a;
            cp0.n(scrollingChildHelper.c);
        }
        scrollingChildHelper.d = z;
    }

    public void setOnFlingListener(z90 z90Var) {
        this.V = z90Var;
    }

    @Deprecated
    public void setOnScrollListener(ba0 ba0Var) {
        this.i0 = ba0Var;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.d0 = z;
    }

    public void setRecycledViewPool(da0 da0Var) {
        ea0 ea0Var = this.g;
        da0 da0Var2 = ea0Var.g;
        if (da0Var2 != null) {
            da0Var2.b--;
        }
        ea0Var.g = da0Var;
        if (da0Var == null || ea0Var.h.getAdapter() == null) {
            return;
        }
        ea0Var.g.b++;
    }

    public void setRecyclerListener(fa0 fa0Var) {
    }

    public void setScrollState(int i) {
        rt rtVar;
        if (i == this.N) {
            return;
        }
        this.N = i;
        if (i != 2) {
            la0 la0Var = this.e0;
            la0Var.l.removeCallbacks(la0Var);
            la0Var.h.abortAnimation();
            x90 x90Var = this.q;
            if (x90Var != null && (rtVar = x90Var.e) != null) {
                rtVar.i();
            }
        }
        x90 x90Var2 = this.q;
        if (x90Var2 != null) {
            x90Var2.f0(i);
        }
        ba0 ba0Var = this.i0;
        if (ba0Var != null) {
            ba0Var.a(this, i);
        }
        ArrayList arrayList = this.j0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((ba0) this.j0.get(size)).a(this, i);
            }
        }
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.U = i != 1 ? viewConfiguration.getScaledTouchSlop() : viewConfiguration.getScaledPagingTouchSlop();
    }

    public void setViewCacheExtension(ka0 ka0Var) {
        this.g.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return getScrollingChildHelper().h(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().i(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        rt rtVar;
        if (z != this.z) {
            i("Do not suppressLayout in layout or scroll");
            if (!z) {
                this.z = false;
                if (this.y && this.q != null && this.p != null) {
                    requestLayout();
                }
                this.y = false;
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
            this.z = true;
            this.A = true;
            setScrollState(0);
            la0 la0Var = this.e0;
            la0Var.l.removeCallbacks(la0Var);
            la0Var.h.abortAnimation();
            x90 x90Var = this.q;
            if (x90Var == null || (rtVar = x90Var.e) == null) {
                return;
            }
            rtVar.i();
        }
    }

    public final void t(int i, int i2) {
        this.G++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        ba0 ba0Var = this.i0;
        if (ba0Var != null) {
            ba0Var.b(this, i, i2);
        }
        ArrayList arrayList = this.j0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((ba0) this.j0.get(size)).b(this, i, i2);
            }
        }
        this.G--;
    }

    public final void u() {
        int measuredWidth;
        int measuredHeight;
        if (this.L != null) {
            return;
        }
        this.H.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.L = edgeEffect;
        if (this.l) {
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        edgeEffect.setSize(measuredWidth, measuredHeight);
    }

    public final void v() {
        int measuredHeight;
        int measuredWidth;
        if (this.I != null) {
            return;
        }
        this.H.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.I = edgeEffect;
        if (this.l) {
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        } else {
            measuredHeight = getMeasuredHeight();
            measuredWidth = getMeasuredWidth();
        }
        edgeEffect.setSize(measuredHeight, measuredWidth);
    }

    public final void w() {
        int measuredHeight;
        int measuredWidth;
        if (this.K != null) {
            return;
        }
        this.H.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.K = edgeEffect;
        if (this.l) {
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        } else {
            measuredHeight = getMeasuredHeight();
            measuredWidth = getMeasuredWidth();
        }
        edgeEffect.setSize(measuredHeight, measuredWidth);
    }

    public final void x() {
        int measuredWidth;
        int measuredHeight;
        if (this.J != null) {
            return;
        }
        this.H.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.J = edgeEffect;
        if (this.l) {
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        edgeEffect.setSize(measuredWidth, measuredHeight);
    }

    public final String y() {
        return " " + super.toString() + ", adapter:" + this.p + ", layout:" + this.q + ", context:" + getContext();
    }

    public final void z(ja0 ja0Var) {
        if (getScrollState() != 2) {
            ja0Var.getClass();
            return;
        }
        OverScroller overScroller = this.e0.h;
        overScroller.getFinalX();
        overScroller.getCurrX();
        ja0Var.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    /* JADX WARN: Code duplicated, block: B:55:0x02af A[Catch: ClassCastException -> 0x02b8, IllegalAccessException -> 0x02bb, InstantiationException -> 0x02be, InvocationTargetException -> 0x02c1, ClassNotFoundException -> 0x02c4, TryCatch #5 {ClassCastException -> 0x02b8, ClassNotFoundException -> 0x02c4, IllegalAccessException -> 0x02bb, InstantiationException -> 0x02be, InvocationTargetException -> 0x02c1, blocks: (B:53:0x02a9, B:55:0x02af, B:67:0x02cb, B:68:0x02d5, B:70:0x02e0, B:78:0x02fe, B:76:0x02f7, B:80:0x030d, B:81:0x032d, B:66:0x02c7), top: B:104:0x02a9 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x02c7 A[Catch: ClassCastException -> 0x02b8, IllegalAccessException -> 0x02bb, InstantiationException -> 0x02be, InvocationTargetException -> 0x02c1, ClassNotFoundException -> 0x02c4, TryCatch #5 {ClassCastException -> 0x02b8, ClassNotFoundException -> 0x02c4, IllegalAccessException -> 0x02bb, InstantiationException -> 0x02be, InvocationTargetException -> 0x02c1, blocks: (B:53:0x02a9, B:55:0x02af, B:67:0x02cb, B:68:0x02d5, B:70:0x02e0, B:78:0x02fe, B:76:0x02f7, B:80:0x030d, B:81:0x032d, B:66:0x02c7), top: B:104:0x02a9 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x03c0  */
    public RecyclerView(Context context, AttributeSet attributeSet, int i) {
        float fA;
        int i2;
        char c;
        boolean z;
        StringBuilder sb;
        ClassLoader classLoader;
        Class<? extends U> clsAsSubclass;
        Constructor constructor;
        Object[] objArr;
        super(context, attributeSet, i);
        this.f = new ek(this);
        this.g = new ea0(this);
        this.k = new sp0(0);
        this.m = new Rect();
        this.n = new Rect();
        this.o = new RectF();
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.f7x = 0;
        this.D = false;
        this.E = false;
        this.F = 0;
        this.G = 0;
        this.H = new s90();
        xf xfVar = new xf();
        xfVar.a = null;
        xfVar.b = new ArrayList();
        xfVar.c = 120L;
        xfVar.d = 120L;
        xfVar.e = 250L;
        xfVar.f = 250L;
        xfVar.g = true;
        xfVar.h = new ArrayList();
        xfVar.i = new ArrayList();
        xfVar.j = new ArrayList();
        xfVar.k = new ArrayList();
        xfVar.l = new ArrayList();
        xfVar.m = new ArrayList();
        xfVar.n = new ArrayList();
        xfVar.o = new ArrayList();
        xfVar.p = new ArrayList();
        xfVar.q = new ArrayList();
        xfVar.r = new ArrayList();
        this.M = xfVar;
        this.N = 0;
        this.O = -1;
        this.b0 = Float.MIN_VALUE;
        this.c0 = Float.MIN_VALUE;
        this.d0 = true;
        this.e0 = new la0(this);
        this.g0 = new hp();
        ja0 ja0Var = new ja0();
        ja0Var.a = -1;
        ja0Var.b = 0;
        ja0Var.c = 0;
        ja0Var.d = 1;
        ja0Var.e = 0;
        ja0Var.f = false;
        ja0Var.g = false;
        ja0Var.h = false;
        ja0Var.i = false;
        ja0Var.j = false;
        ja0Var.k = false;
        this.h0 = ja0Var;
        this.k0 = false;
        this.l0 = false;
        o90 o90Var = new o90(this);
        this.m0 = o90Var;
        this.n0 = false;
        this.p0 = new int[2];
        this.r0 = new int[2];
        this.s0 = new int[2];
        this.t0 = new int[2];
        this.u0 = new ArrayList();
        this.v0 = new n90(this);
        this.w0 = new o90(this);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.U = viewConfiguration.getScaledTouchSlop();
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            Method method = mp0.a;
            fA = m00.c(viewConfiguration);
        } else {
            fA = mp0.a(viewConfiguration, context);
        }
        this.b0 = fA;
        this.c0 = i3 >= 26 ? m00.d(viewConfiguration) : mp0.a(viewConfiguration, context);
        this.W = viewConfiguration.getScaledMinimumFlingVelocity();
        this.a0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.M.a = o90Var;
        this.i = new d2(new o90(this));
        this.j = new db(new o90(this));
        WeakHashMap weakHashMap = lp0.a;
        if ((i3 < 26 || fp0.a(this) == 0) && i3 >= 26) {
            fp0.b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.C = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new oa0(this));
        int[] iArr = l70.a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        if (i3 >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        }
        String string = typedArrayObtainStyledAttributes.getString(8);
        if (typedArrayObtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.l = typedArrayObtainStyledAttributes.getBoolean(1, true);
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(6);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + y());
            }
            Resources resources = getContext().getResources();
            i2 = 4;
            c = 2;
            new xk(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.fastclicker.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(com.fastclicker.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(com.fastclicker.R.dimen.fastscroll_margin));
        } else {
            i2 = 4;
            c = 2;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (string != null) {
            String strTrim = string.trim();
            if (strTrim.isEmpty()) {
                z = true;
            } else {
                try {
                    try {
                        try {
                            if (strTrim.charAt(0) == '.') {
                                sb = new StringBuilder();
                                sb.append(context.getPackageName());
                            } else {
                                if (!strTrim.contains(".")) {
                                    sb = new StringBuilder();
                                    sb.append(RecyclerView.class.getPackage().getName());
                                    sb.append('.');
                                }
                                if (isInEditMode()) {
                                    classLoader = getClass().getClassLoader();
                                } else {
                                    classLoader = context.getClassLoader();
                                }
                                clsAsSubclass = Class.forName(strTrim, false, classLoader).asSubclass(x90.class);
                                constructor = clsAsSubclass.getConstructor(y0);
                                Object[] objArr2 = new Object[i2];
                                objArr2[0] = context;
                                z = true;
                                objArr2[1] = attributeSet;
                                objArr2[c] = Integer.valueOf(i);
                                objArr2[3] = 0;
                                objArr = objArr2;
                                constructor.setAccessible(z);
                                setLayoutManager((x90) constructor.newInstance(objArr));
                            }
                            objArr2[1] = attributeSet;
                            objArr2[c] = Integer.valueOf(i);
                            objArr2[3] = 0;
                            objArr = objArr2;
                        } catch (NoSuchMethodException e) {
                            e = e;
                            NoSuchMethodException noSuchMethodException = e;
                            try {
                                constructor = clsAsSubclass.getConstructor(new Class[0]);
                                objArr = null;
                            } catch (NoSuchMethodException e2) {
                                e2.initCause(noSuchMethodException);
                                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + strTrim, e2);
                            }
                        }
                        constructor = clsAsSubclass.getConstructor(y0);
                        Object[] objArr3 = new Object[i2];
                        objArr3[0] = context;
                        z = true;
                    } catch (NoSuchMethodException e3) {
                        e = e3;
                        z = true;
                    }
                    if (isInEditMode()) {
                        classLoader = getClass().getClassLoader();
                    } else {
                        classLoader = context.getClassLoader();
                    }
                    clsAsSubclass = Class.forName(strTrim, false, classLoader).asSubclass(x90.class);
                    constructor.setAccessible(z);
                    setLayoutManager((x90) constructor.newInstance(objArr));
                } catch (ClassCastException e4) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + strTrim, e4);
                } catch (ClassNotFoundException e5) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + strTrim, e5);
                } catch (IllegalAccessException e6) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + strTrim, e6);
                } catch (InstantiationException e7) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strTrim, e7);
                } catch (InvocationTargetException e8) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strTrim, e8);
                }
                sb.append(strTrim);
                strTrim = sb.toString();
            }
        } else {
            z = true;
        }
        int i4 = Build.VERSION.SDK_INT;
        int[] iArr2 = x0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
        if (i4 >= 29) {
            saveAttributeDataForStyleable(context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i, 0);
        }
        boolean z2 = typedArrayObtainStyledAttributes2.getBoolean(0, z);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        x90 x90Var = this.q;
        if (x90Var != null) {
            return x90Var.t(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + y());
    }
}
