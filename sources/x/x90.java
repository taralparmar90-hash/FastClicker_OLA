package x;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class x90 {
    public db a;
    public RecyclerView b;
    public final sp0 c;
    public final sp0 d;
    public rt e;
    public boolean f;
    public boolean g;
    public final boolean h;
    public final boolean i;
    public int j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public int o;

    public x90() {
        f60 f60Var = new f60(0, this);
        f60 f60Var2 = new f60(1, this);
        this.c = new sp0(f60Var);
        this.d = new sp0(f60Var2);
        this.f = false;
        this.g = false;
        this.h = true;
        this.i = true;
    }

    public static int A(View view) {
        Rect rect = ((y90) view.getLayoutParams()).b;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    public static int H(View view) {
        return ((y90) view.getLayoutParams()).a.c();
    }

    public static w90 I(Context context, AttributeSet attributeSet, int i, int i2) {
        w90 w90Var = new w90();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l70.a, i, i2);
        w90Var.a = typedArrayObtainStyledAttributes.getInt(0, 1);
        w90Var.b = typedArrayObtainStyledAttributes.getInt(10, 1);
        w90Var.c = typedArrayObtainStyledAttributes.getBoolean(9, false);
        w90Var.d = typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
        return w90Var;
    }

    public static boolean M(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    public static void N(View view, int i, int i2, int i3, int i4) {
        y90 y90Var = (y90) view.getLayoutParams();
        Rect rect = y90Var.b;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) y90Var).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) y90Var).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) y90Var).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) y90Var).bottomMargin);
    }

    public static int g(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? Math.max(i2, i3) : size;
        }
        return Math.min(size, Math.max(i2, i3));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    /* JADX WARN: Code duplicated, block: B:5:0x0010  */
    public static int w(boolean z, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, i - i3);
        if (z) {
            if (i4 >= 0) {
                i2 = 1073741824;
            } else if (i4 != -1 || (i2 != Integer.MIN_VALUE && (i2 == 0 || i2 != 1073741824))) {
                i2 = 0;
                i4 = 0;
            } else {
                i4 = iMax;
            }
        } else if (i4 >= 0) {
            i2 = 1073741824;
        } else if (i4 == -1) {
            i4 = iMax;
        } else if (i4 != -2) {
            i2 = 0;
            i4 = 0;
        } else if (i2 == Integer.MIN_VALUE || i2 == 1073741824) {
            i4 = iMax;
            i2 = Integer.MIN_VALUE;
        } else {
            i4 = iMax;
            i2 = 0;
        }
        return View.MeasureSpec.makeMeasureSpec(i4, i2);
    }

    public static int z(View view) {
        Rect rect = ((y90) view.getLayoutParams()).b;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    public final int B() {
        RecyclerView recyclerView = this.b;
        p90 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.a();
        }
        return 0;
    }

    public final int C() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = lp0.a;
        return recyclerView.getLayoutDirection();
    }

    public final int D() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int E() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final int F() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int G() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int J(ea0 ea0Var, ja0 ja0Var) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || recyclerView.p == null || !e()) {
            return 1;
        }
        return this.b.p.a();
    }

    public final void K(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((y90) view.getLayoutParams()).b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.b.o;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public abstract boolean L();

    public void O(int i) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            int iE = recyclerView.j.e();
            for (int i2 = 0; i2 < iE; i2++) {
                recyclerView.j.d(i2).offsetLeftAndRight(i);
            }
        }
    }

    public void P(int i) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            int iE = recyclerView.j.e();
            for (int i2 = 0; i2 < iE; i2++) {
                recyclerView.j.d(i2).offsetTopAndBottom(i);
            }
        }
    }

    public void Q(RecyclerView recyclerView) {
    }

    public abstract void R(RecyclerView recyclerView);

    public abstract View S(View view, int i, ea0 ea0Var, ja0 ja0Var);

    public void T(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.b;
        ea0 ea0Var = recyclerView.g;
        ja0 ja0Var = recyclerView.h0;
        if (recyclerView == null || accessibilityEvent == null) {
            return;
        }
        boolean z = true;
        if (!recyclerView.canScrollVertically(1) && !this.b.canScrollVertically(-1) && !this.b.canScrollHorizontally(-1) && !this.b.canScrollHorizontally(1)) {
            z = false;
        }
        accessibilityEvent.setScrollable(z);
        p90 p90Var = this.b.p;
        if (p90Var != null) {
            accessibilityEvent.setItemCount(p90Var.a());
        }
    }

    public final void U(View view, g0 g0Var) {
        ma0 ma0VarI = RecyclerView.I(view);
        if (ma0VarI == null || ma0VarI.j() || this.a.c.contains(ma0VarI.a)) {
            return;
        }
        RecyclerView recyclerView = this.b;
        V(recyclerView.g, recyclerView.h0, view, g0Var);
    }

    public void V(ea0 ea0Var, ja0 ja0Var, View view, g0 g0Var) {
        g0Var.i(f0.e(e() ? H(view) : 0, 1, d() ? H(view) : 0, 1, false));
    }

    public void W(int i, int i2) {
    }

    public void X() {
    }

    public void Y(int i, int i2) {
    }

    public void Z(int i, int i2) {
    }

    public void a0(int i, int i2) {
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    public final void b(View view, int i, boolean z) {
        int iC;
        ma0 ma0VarI = RecyclerView.I(view);
        if (z || ma0VarI.j()) {
            this.b.k.a(ma0VarI);
        } else {
            this.b.k.l(ma0VarI);
        }
        y90 y90Var = (y90) view.getLayoutParams();
        if (ma0VarI.r() || ma0VarI.k()) {
            if (ma0VarI.k()) {
                ma0VarI.n.k(ma0VarI);
            } else {
                ma0VarI.j &= -33;
            }
            this.a.b(view, i, view.getLayoutParams(), false);
        } else {
            if (view.getParent() == this.b) {
                db dbVar = this.a;
                int iIndexOfChild = dbVar.a.a.indexOfChild(view);
                if (iIndexOfChild == -1) {
                    iC = -1;
                } else {
                    cb cbVar = dbVar.b;
                    if (cbVar.e(iIndexOfChild)) {
                        iC = -1;
                    } else {
                        iC = iIndexOfChild - cbVar.c(iIndexOfChild);
                    }
                }
                if (i == -1) {
                    i = this.a.e();
                }
                if (iC == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.b.indexOfChild(view) + this.b.y());
                }
                if (iC != i) {
                    x90 x90Var = this.b.q;
                    View viewU = x90Var.u(iC);
                    if (viewU == null) {
                        throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iC + x90Var.b.toString());
                    }
                    x90Var.u(iC);
                    x90Var.a.c(iC);
                    y90 y90Var2 = (y90) viewU.getLayoutParams();
                    ma0 ma0VarI2 = RecyclerView.I(viewU);
                    if (ma0VarI2.j()) {
                        x90Var.b.k.a(ma0VarI2);
                    } else {
                        x90Var.b.k.l(ma0VarI2);
                    }
                    x90Var.a.b(viewU, i, y90Var2, ma0VarI2.j());
                }
            } else {
                this.a.a(view, i, false);
                y90Var.c = true;
                rt rtVar = this.e;
                if (rtVar != null && rtVar.e) {
                    rtVar.b.getClass();
                    ma0 ma0VarI3 = RecyclerView.I(view);
                    if ((ma0VarI3 != null ? ma0VarI3.c() : -1) == rtVar.a) {
                        rtVar.f = view;
                    }
                }
            }
        }
        if (y90Var.d) {
            ma0VarI.a.invalidate();
            y90Var.d = false;
        }
    }

    public abstract void b0(ea0 ea0Var, ja0 ja0Var);

    public void c(String str) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.i(str);
        }
    }

    public abstract void c0(ja0 ja0Var);

    public abstract boolean d();

    public void d0(Parcelable parcelable) {
    }

    public abstract boolean e();

    public Parcelable e0() {
        return null;
    }

    public boolean f(y90 y90Var) {
        return y90Var != null;
    }

    public void f0(int i) {
    }

    public final void g0(ea0 ea0Var) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            if (!RecyclerView.I(u(iV)).q()) {
                View viewU = u(iV);
                j0(iV);
                ea0Var.g(viewU);
            }
        }
    }

    public void h(int i, int i2, ja0 ja0Var, hp hpVar) {
    }

    public final void h0(ea0 ea0Var) {
        ArrayList arrayList;
        int size = ea0Var.a.size();
        int i = size - 1;
        while (true) {
            arrayList = ea0Var.a;
            if (i < 0) {
                break;
            }
            View view = ((ma0) arrayList.get(i)).a;
            ma0 ma0VarI = RecyclerView.I(view);
            if (!ma0VarI.q()) {
                ma0VarI.p(false);
                if (ma0VarI.l()) {
                    this.b.removeDetachedView(view, false);
                }
                u90 u90Var = this.b.M;
                if (u90Var != null) {
                    u90Var.d(ma0VarI);
                }
                ma0VarI.p(true);
                ma0 ma0VarI2 = RecyclerView.I(view);
                ma0VarI2.n = null;
                ma0VarI2.o = false;
                ma0VarI2.j &= -33;
                ea0Var.h(ma0VarI2);
            }
            i--;
        }
        arrayList.clear();
        ArrayList arrayList2 = ea0Var.b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.b.invalidate();
        }
    }

    public void i(int i, hp hpVar) {
    }

    public final void i0(View view, ea0 ea0Var) {
        db dbVar = this.a;
        o90 o90Var = dbVar.a;
        int iIndexOfChild = o90Var.a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            if (dbVar.b.i(iIndexOfChild)) {
                dbVar.k(view);
            }
            o90Var.h(iIndexOfChild);
        }
        ea0Var.g(view);
    }

    public abstract int j(ja0 ja0Var);

    public final void j0(int i) {
        if (u(i) != null) {
            db dbVar = this.a;
            int iF = dbVar.f(i);
            o90 o90Var = dbVar.a;
            View childAt = o90Var.a.getChildAt(iF);
            if (childAt == null) {
                return;
            }
            if (dbVar.b.i(iF)) {
                dbVar.k(childAt);
            }
            o90Var.h(iF);
        }
    }

    public abstract int k(ja0 ja0Var);

    /* JADX WARN: Code duplicated, block: B:27:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b2  */
    public boolean k0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        int iE = E();
        int iG = G();
        int iF = this.n - F();
        int iD = this.o - D();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int iWidth = rect.width() + left;
        int iHeight = rect.height() + top;
        int i = left - iE;
        int iMin = Math.min(0, i);
        int i2 = top - iG;
        int iMin2 = Math.min(0, i2);
        int i3 = iWidth - iF;
        int iMax = Math.max(0, i3);
        int iMax2 = Math.max(0, iHeight - iD);
        if (C() != 1) {
            if (iMin == 0) {
                iMin = Math.min(i, iMax);
            }
            iMax = iMin;
        } else if (iMax == 0) {
            iMax = Math.max(iMin, i3);
        }
        if (iMin2 == 0) {
            iMin2 = Math.min(i2, iMax2);
        }
        if (z2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild != null) {
                int iE2 = E();
                int iG2 = G();
                int iF2 = this.n - F();
                int iD2 = this.o - D();
                Rect rect2 = this.b.m;
                y(rect2, focusedChild);
                if (rect2.left - iMax < iF2 && rect2.right - iMax > iE2 && rect2.top - iMin2 < iD2 && rect2.bottom - iMin2 > iG2) {
                    if (iMax == 0) {
                    }
                    if (z) {
                        recyclerView.scrollBy(iMax, iMin2);
                    } else {
                        recyclerView.b0(iMax, iMin2, false);
                    }
                    return true;
                }
            }
        } else if (iMax == 0 || iMin2 != 0) {
            if (z) {
                recyclerView.scrollBy(iMax, iMin2);
            } else {
                recyclerView.b0(iMax, iMin2, false);
            }
            return true;
        }
        return false;
    }

    public abstract int l(ja0 ja0Var);

    public final void l0() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public abstract int m(ja0 ja0Var);

    public abstract int m0(int i, ea0 ea0Var, ja0 ja0Var);

    public abstract int n(ja0 ja0Var);

    public abstract void n0(int i);

    public abstract int o(ja0 ja0Var);

    public abstract int o0(int i, ea0 ea0Var, ja0 ja0Var);

    public final void p(ea0 ea0Var) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            ma0 ma0VarI = RecyclerView.I(viewU);
            if (!ma0VarI.q()) {
                if (!ma0VarI.h() || ma0VarI.j() || this.b.p.b) {
                    u(iV);
                    this.a.c(iV);
                    ea0Var.i(viewU);
                    this.b.k.l(ma0VarI);
                } else {
                    j0(iV);
                    ea0Var.h(ma0VarI);
                }
            }
        }
    }

    public final void p0(RecyclerView recyclerView) {
        q0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public View q(int i) {
        int iV = v();
        for (int i2 = 0; i2 < iV; i2++) {
            View viewU = u(i2);
            ma0 ma0VarI = RecyclerView.I(viewU);
            if (ma0VarI != null && ma0VarI.c() == i && !ma0VarI.q() && (this.b.h0.g || !ma0VarI.j())) {
                return viewU;
            }
        }
        return null;
    }

    public final void q0(int i, int i2) {
        this.n = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        this.l = mode;
        if (mode == 0) {
            int[] iArr = RecyclerView.x0;
        }
        this.o = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.m = mode2;
        if (mode2 == 0) {
            int[] iArr2 = RecyclerView.x0;
        }
    }

    public abstract y90 r();

    public void r0(Rect rect, int i, int i2) {
        int iF = F() + E() + rect.width();
        int iD = D() + G() + rect.height();
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = lp0.a;
        this.b.setMeasuredDimension(g(i, iF, recyclerView.getMinimumWidth()), g(i2, iD, this.b.getMinimumHeight()));
    }

    public y90 s(Context context, AttributeSet attributeSet) {
        return new y90(context, attributeSet);
    }

    public final void s0(int i, int i2) {
        int iV = v();
        if (iV == 0) {
            this.b.n(i, i2);
            return;
        }
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < iV; i7++) {
            View viewU = u(i7);
            Rect rect = this.b.m;
            y(rect, viewU);
            int i8 = rect.left;
            if (i8 < i6) {
                i6 = i8;
            }
            int i9 = rect.right;
            if (i9 > i3) {
                i3 = i9;
            }
            int i10 = rect.top;
            if (i10 < i4) {
                i4 = i10;
            }
            int i11 = rect.bottom;
            if (i11 > i5) {
                i5 = i11;
            }
        }
        this.b.m.set(i6, i4, i3, i5);
        r0(this.b.m, i, i2);
    }

    public y90 t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof y90) {
            return new y90((y90) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new y90((ViewGroup.MarginLayoutParams) layoutParams) : new y90(layoutParams);
    }

    public final void t0(RecyclerView recyclerView) {
        int height;
        if (recyclerView == null) {
            this.b = null;
            this.a = null;
            height = 0;
            this.n = 0;
        } else {
            this.b = recyclerView;
            this.a = recyclerView.j;
            this.n = recyclerView.getWidth();
            height = recyclerView.getHeight();
        }
        this.o = height;
        this.l = 1073741824;
        this.m = 1073741824;
    }

    public final View u(int i) {
        db dbVar = this.a;
        if (dbVar != null) {
            return dbVar.d(i);
        }
        return null;
    }

    public final boolean u0(View view, int i, int i2, y90 y90Var) {
        return (!view.isLayoutRequested() && this.h && M(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) y90Var).width) && M(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) y90Var).height)) ? false : true;
    }

    public final int v() {
        db dbVar = this.a;
        if (dbVar != null) {
            return dbVar.e();
        }
        return 0;
    }

    public boolean v0() {
        return false;
    }

    public final boolean w0(View view, int i, int i2, y90 y90Var) {
        return (this.h && M(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) y90Var).width) && M(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) y90Var).height)) ? false : true;
    }

    public int x(ea0 ea0Var, ja0 ja0Var) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || recyclerView.p == null || !d()) {
            return 1;
        }
        return this.b.p.a();
    }

    public abstract void x0(RecyclerView recyclerView, int i);

    public void y(Rect rect, View view) {
        int[] iArr = RecyclerView.x0;
        y90 y90Var = (y90) view.getLayoutParams();
        Rect rect2 = y90Var.b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) y90Var).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) y90Var).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) y90Var).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) y90Var).bottomMargin);
    }

    public final void y0(rt rtVar) {
        rt rtVar2 = this.e;
        if (rtVar2 != null && rtVar != rtVar2 && rtVar2.e) {
            rtVar2.i();
        }
        this.e = rtVar;
        RecyclerView recyclerView = this.b;
        la0 la0Var = recyclerView.e0;
        la0Var.l.removeCallbacks(la0Var);
        la0Var.h.abortAnimation();
        rtVar.b = recyclerView;
        rtVar.c = this;
        int i = rtVar.a;
        if (i == -1) {
            throw new IllegalArgumentException("Invalid target position");
        }
        recyclerView.h0.a = i;
        rtVar.e = true;
        rtVar.d = true;
        rtVar.f = recyclerView.q.q(i);
        rtVar.b.e0.a();
    }

    public boolean z0() {
        return false;
    }
}
