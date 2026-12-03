package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.fastclicker.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import x.aj0;
import x.ap0;
import x.cp0;
import x.e00;
import x.e40;
import x.f00;
import x.g00;
import x.i70;
import x.kh0;
import x.le;
import x.lp0;
import x.me;
import x.ne;
import x.ns0;
import x.oe;
import x.pe;
import x.qe;
import x.qp0;
import x.re;
import x.vs;

/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements e00, f00 {
    public static final ThreadLocal A;
    public static final re B;
    public static final e40 C;
    public static final String y;
    public static final Class[] z;
    public final ArrayList f;
    public final aj0 g;
    public final ArrayList h;
    public final ArrayList i;
    public final int[] j;
    public final int[] k;
    public boolean l;
    public boolean m;
    public final int[] n;
    public View o;
    public View p;
    public pe q;
    public boolean r;
    public ns0 s;
    public boolean t;
    public Drawable u;
    public ViewGroup.OnHierarchyChangeListener v;
    public vs w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final g00 f4x;

    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        y = r0 != null ? r0.getName() : null;
        B = new re(0);
        z = new Class[]{Context.class, AttributeSet.class};
        A = new ThreadLocal();
        C = new e40(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.coordinatorLayoutStyle);
        this.f = new ArrayList();
        this.g = new aj0(2);
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new int[2];
        this.k = new int[2];
        this.f4x = new g00();
        int[] iArr = i70.a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.coordinatorLayoutStyle, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, R.attr.coordinatorLayoutStyle, 0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            this.n = intArray;
            float f = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i = 0; i < length; i++) {
                int[] iArr2 = this.n;
                iArr2[i] = (int) (iArr2[i] * f);
            }
        }
        this.u = typedArrayObtainStyledAttributes.getDrawable(1);
        typedArrayObtainStyledAttributes.recycle();
        v();
        super.setOnHierarchyChangeListener(new ne(this));
        WeakHashMap weakHashMap = lp0.a;
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public static Rect g() {
        Rect rect = (Rect) C.a();
        return rect == null ? new Rect() : rect;
    }

    public static void l(int i, Rect rect, Rect rect2, oe oeVar, int i2, int i3) {
        int iWidth;
        int iHeight;
        int i4 = oeVar.c;
        if (i4 == 0) {
            i4 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i4, i);
        int i5 = oeVar.d;
        if ((i5 & 7) == 0) {
            i5 |= 8388611;
        }
        if ((i5 & 112) == 0) {
            i5 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i5, i);
        int i6 = absoluteGravity & 7;
        int i7 = absoluteGravity & 112;
        int i8 = absoluteGravity2 & 7;
        int i9 = absoluteGravity2 & 112;
        if (i8 != 1) {
            iWidth = i8 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i9 != 16) {
            iHeight = i9 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i6 == 1) {
            iWidth -= i2 / 2;
        } else if (i6 != 5) {
            iWidth -= i2;
        }
        if (i7 == 16) {
            iHeight -= i3 / 2;
        } else if (i7 != 80) {
            iHeight -= i3;
        }
        rect2.set(iWidth, iHeight, i2 + iWidth, i3 + iHeight);
    }

    public static oe m(View view) {
        oe oeVar = (oe) view.getLayoutParams();
        if (!oeVar.b) {
            me meVar = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                meVar = (me) superclass.getAnnotation(me.class);
                if (meVar != null) {
                    break;
                }
            }
            if (meVar != null) {
                try {
                    le leVar = (le) meVar.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    le leVar2 = oeVar.a;
                    if (leVar2 != leVar) {
                        if (leVar2 != null) {
                            leVar2.e();
                        }
                        oeVar.a = leVar;
                        oeVar.b = true;
                        if (leVar != null) {
                            leVar.c(oeVar);
                        }
                    }
                } catch (Exception unused) {
                    meVar.value().getClass();
                }
            }
            oeVar.b = true;
        }
        return oeVar;
    }

    public static void t(View view, int i) {
        oe oeVar = (oe) view.getLayoutParams();
        int i2 = oeVar.i;
        if (i2 != i) {
            WeakHashMap weakHashMap = lp0.a;
            view.offsetLeftAndRight(i - i2);
            oeVar.i = i;
        }
    }

    public static void u(View view, int i) {
        oe oeVar = (oe) view.getLayoutParams();
        int i2 = oeVar.j;
        if (i2 != i) {
            WeakHashMap weakHashMap = lp0.a;
            view.offsetTopAndBottom(i - i2);
            oeVar.j = i;
        }
    }

    @Override // x.e00
    public final void a(View view, View view2, int i, int i2) {
        g00 g00Var = this.f4x;
        if (i2 == 1) {
            g00Var.b = i;
        } else {
            g00Var.a = i;
        }
        this.p = view2;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            ((oe) getChildAt(i3).getLayoutParams()).getClass();
        }
    }

    @Override // x.e00
    public final void b(View view, int i) {
        g00 g00Var = this.f4x;
        if (i == 1) {
            g00Var.b = 0;
        } else {
            g00Var.a = 0;
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            oe oeVar = (oe) childAt.getLayoutParams();
            if (oeVar.a(i)) {
                le leVar = oeVar.a;
                if (leVar != null) {
                    leVar.p(childAt, view, i);
                }
                if (i == 0) {
                    oeVar.n = false;
                } else if (i == 1) {
                    oeVar.o = false;
                }
                oeVar.getClass();
            }
        }
        this.p = null;
    }

    @Override // x.e00
    public final void c(View view, int i, int i2, int[] iArr, int i3) {
        le leVar;
        int childCount = getChildCount();
        int iMax = 0;
        int iMax2 = 0;
        boolean z2 = false;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                oe oeVar = (oe) childAt.getLayoutParams();
                if (oeVar.a(i3) && (leVar = oeVar.a) != null) {
                    int[] iArr2 = this.j;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    leVar.j(childAt, view, i2, iArr2, i3);
                    iMax = i > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i2 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z2 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z2) {
            o(1);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof oe) && super.checkLayoutParams(layoutParams);
    }

    @Override // x.f00
    public final void d(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        le leVar;
        int childCount = getChildCount();
        boolean z2 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                oe oeVar = (oe) childAt.getLayoutParams();
                if (oeVar.a(i5) && (leVar = oeVar.a) != null) {
                    int[] iArr2 = this.j;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    leVar.k(this, childAt, i2, i3, i4, iArr2);
                    iMax = i3 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i4 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z2 = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z2) {
            o(1);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        le leVar = ((oe) view.getLayoutParams()).a;
        if (leVar != null) {
            leVar.getClass();
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.u;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidate();
        }
    }

    @Override // x.e00
    public final void e(View view, int i, int i2, int i3, int i4, int i5) {
        d(view, i, i2, i3, i4, 0, this.k);
    }

    @Override // x.e00
    public final boolean f(View view, View view2, int i, int i2) {
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                oe oeVar = (oe) childAt.getLayoutParams();
                le leVar = oeVar.a;
                if (leVar != null) {
                    boolean zO = leVar.o(childAt, i, i2);
                    z2 |= zO;
                    if (i2 == 0) {
                        oeVar.n = zO;
                    } else if (i2 == 1) {
                        oeVar.o = zO;
                    }
                } else if (i2 == 0) {
                    oeVar.n = false;
                } else if (i2 == 1) {
                    oeVar.o = false;
                }
            }
        }
        return z2;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new oe();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new oe(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        r();
        return Collections.unmodifiableList(this.f);
    }

    public final ns0 getLastWindowInsets() {
        return this.s;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        g00 g00Var = this.f4x;
        return g00Var.b | g00Var.a;
    }

    public Drawable getStatusBarBackground() {
        return this.u;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    public final void h(oe oeVar, Rect rect, int i, int i2) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) oeVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i) - ((ViewGroup.MarginLayoutParams) oeVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) oeVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i2) - ((ViewGroup.MarginLayoutParams) oeVar).bottomMargin));
        rect.set(iMax, iMax2, i + iMax, i2 + iMax2);
    }

    public final void i(View view, Rect rect, boolean z2) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z2) {
            k(rect, view);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public final ArrayList j(View view) {
        aj0 aj0Var = this.g;
        int i = ((kh0) aj0Var.d).h;
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < i; i2++) {
            ArrayList arrayList2 = (ArrayList) ((kh0) aj0Var.d).i(i2);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(((kh0) aj0Var.d).f(i2));
            }
        }
        ArrayList arrayList3 = this.i;
        arrayList3.clear();
        if (arrayList != null) {
            arrayList3.addAll(arrayList);
        }
        return arrayList3;
    }

    public final void k(Rect rect, View view) {
        ThreadLocal threadLocal = qp0.a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal threadLocal2 = qp0.a;
        Matrix matrix = (Matrix) threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        qp0.a(this, view, matrix);
        ThreadLocal threadLocal3 = qp0.b;
        RectF rectF = (RectF) threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    public final boolean n(View view, int i, int i2) {
        e40 e40Var = C;
        Rect rectG = g();
        k(rectG, view);
        try {
            return rectG.contains(i, i2);
        } finally {
            rectG.setEmpty();
            e40Var.b(rectG);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0283  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ea  */
    public final void o(int i) {
        int i2;
        Rect rect;
        int i3;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        int width;
        int i4;
        int i5;
        int i6;
        int height;
        int i7;
        int i8;
        int i9;
        View view;
        e40 e40Var;
        le leVar;
        WeakHashMap weakHashMap = lp0.a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList2 = this.f;
        int size = arrayList2.size();
        Rect rectG = g();
        Rect rectG2 = g();
        Rect rectG3 = g();
        int i10 = 0;
        while (true) {
            e40 e40Var2 = C;
            if (i10 >= size) {
                Rect rect2 = rectG3;
                rectG.setEmpty();
                e40Var2.b(rectG);
                rectG2.setEmpty();
                e40Var2.b(rectG2);
                rect2.setEmpty();
                e40Var2.b(rect2);
                return;
            }
            View view2 = (View) arrayList2.get(i10);
            oe oeVar = (oe) view2.getLayoutParams();
            if (i == 0 && view2.getVisibility() == 8) {
                arrayList = arrayList2;
                i3 = size;
                rect = rectG3;
                i2 = i10;
            } else {
                int i11 = 0;
                while (i11 < i10) {
                    if (oeVar.l == ((View) arrayList2.get(i11))) {
                        oe oeVar2 = (oe) view2.getLayoutParams();
                        if (oeVar2.k != null) {
                            Rect rectG4 = g();
                            Rect rectG5 = g();
                            Rect rectG6 = g();
                            k(rectG4, oeVar2.k);
                            i(view2, rectG5, false);
                            int measuredWidth = view2.getMeasuredWidth();
                            int measuredHeight = view2.getMeasuredHeight();
                            view = view2;
                            e40Var = e40Var2;
                            l(layoutDirection, rectG4, rectG6, oeVar2, measuredWidth, measuredHeight);
                            boolean z4 = (rectG6.left == rectG5.left && rectG6.top == rectG5.top) ? false : true;
                            h(
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x00af: INVOKE 
                                  (r25v0 'this' androidx.coordinatorlayout.widget.CoordinatorLayout A[IMMUTABLE_TYPE, THIS])
                                  (r16v3 x.oe)
                                  (r9v6 'rectG6' android.graphics.Rect)
                                  (r5v17 'measuredWidth' int)
                                  (r10v9 'measuredHeight' int)
                                 VIRTUAL call: androidx.coordinatorlayout.widget.CoordinatorLayout.h(x.oe, android.graphics.Rect, int, int):void A[MD:(x.oe, android.graphics.Rect, int, int):void (m)] (LINE:176) in method: androidx.coordinatorlayout.widget.CoordinatorLayout.o(int):void, file: classes.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:226)
                                	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:175)
                                	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                                	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                                	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                                	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r16v3 x.oe
                                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                */
                            /*
                                Method dump skipped, instruction units count: 745
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.o(int):void");
                        }

                        @Override // android.view.ViewGroup, android.view.View
                        public final void onAttachedToWindow() {
                            super.onAttachedToWindow();
                            s(false);
                            if (this.r) {
                                if (this.q == null) {
                                    this.q = new pe(this);
                                }
                                getViewTreeObserver().addOnPreDrawListener(this.q);
                            }
                            if (this.s == null) {
                                WeakHashMap weakHashMap = lp0.a;
                                if (getFitsSystemWindows()) {
                                    ap0.c(this);
                                }
                            }
                            this.m = true;
                        }

                        @Override // android.view.ViewGroup, android.view.View
                        public final void onDetachedFromWindow() {
                            super.onDetachedFromWindow();
                            s(false);
                            if (this.r && this.q != null) {
                                getViewTreeObserver().removeOnPreDrawListener(this.q);
                            }
                            View view = this.p;
                            if (view != null) {
                                onStopNestedScroll(view);
                            }
                            this.m = false;
                        }

                        @Override // android.view.View
                        public final void onDraw(Canvas canvas) {
                            super.onDraw(canvas);
                            if (!this.t || this.u == null) {
                                return;
                            }
                            ns0 ns0Var = this.s;
                            int iD = ns0Var != null ? ns0Var.d() : 0;
                            if (iD > 0) {
                                this.u.setBounds(0, 0, getWidth(), iD);
                                this.u.draw(canvas);
                            }
                        }

                        @Override // android.view.ViewGroup
                        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                s(true);
                            }
                            boolean zQ = q(motionEvent, 0);
                            if (actionMasked == 1 || actionMasked == 3) {
                                s(true);
                            }
                            return zQ;
                        }

                        @Override // android.view.ViewGroup, android.view.View
                        public final void onLayout(boolean z2, int i, int i2, int i3, int i4) {
                            le leVar;
                            WeakHashMap weakHashMap = lp0.a;
                            int layoutDirection = getLayoutDirection();
                            ArrayList arrayList = this.f;
                            int size = arrayList.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                View view = (View) arrayList.get(i5);
                                if (view.getVisibility() != 8 && ((leVar = ((oe) view.getLayoutParams()).a) == null || !leVar.g(this, view, layoutDirection))) {
                                    p(view, layoutDirection);
                                }
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:62:0x010d  */
                        /* JADX WARN: Code duplicated, block: B:71:0x012e A[ADDED_TO_REGION] */
                        /* JADX WARN: Code duplicated, block: B:72:0x0130  */
                        /* JADX WARN: Code duplicated, block: B:80:0x0149  */
                        /* JADX WARN: Code duplicated, block: B:83:0x017a  */
                        /* JADX WARN: Code duplicated, block: B:86:0x0182  */
                        /* JADX WARN: Code duplicated, block: B:89:0x01a7  */
                        @Override // android.view.View
                        public final void onMeasure(int i, int i2) {
                            boolean z2;
                            int i3;
                            int i4;
                            int iMax;
                            int iMakeMeasureSpec;
                            int iMakeMeasureSpec2;
                            le leVar;
                            int i5;
                            ArrayList arrayList;
                            int i6;
                            int i7;
                            int i8;
                            int i9;
                            int i10;
                            int i11;
                            int i12;
                            boolean z3;
                            int i13;
                            int i14;
                            int absoluteGravity;
                            r();
                            int childCount = getChildCount();
                            int i15 = 0;
                            loop0: while (true) {
                                if (i15 >= childCount) {
                                    z2 = false;
                                    break;
                                }
                                View childAt = getChildAt(i15);
                                aj0 aj0Var = this.g;
                                int i16 = ((kh0) aj0Var.d).h;
                                for (int i17 = 0; i17 < i16; i17++) {
                                    ArrayList arrayList2 = (ArrayList) ((kh0) aj0Var.d).i(i17);
                                    if (arrayList2 != null && arrayList2.contains(childAt)) {
                                        z2 = true;
                                        break loop0;
                                    }
                                }
                                i15++;
                            }
                            if (z2 != this.r) {
                                if (z2) {
                                    if (this.m) {
                                        if (this.q == null) {
                                            this.q = new pe(this);
                                        }
                                        getViewTreeObserver().addOnPreDrawListener(this.q);
                                    }
                                    this.r = true;
                                } else {
                                    if (this.m && this.q != null) {
                                        getViewTreeObserver().removeOnPreDrawListener(this.q);
                                    }
                                    this.r = false;
                                }
                            }
                            int paddingLeft = getPaddingLeft();
                            int paddingTop = getPaddingTop();
                            int paddingRight = getPaddingRight();
                            int paddingBottom = getPaddingBottom();
                            WeakHashMap weakHashMap = lp0.a;
                            int layoutDirection = getLayoutDirection();
                            boolean z4 = layoutDirection == 1;
                            int mode = View.MeasureSpec.getMode(i);
                            int size = View.MeasureSpec.getSize(i);
                            int mode2 = View.MeasureSpec.getMode(i2);
                            int size2 = View.MeasureSpec.getSize(i2);
                            int i18 = paddingLeft + paddingRight;
                            int i19 = paddingTop + paddingBottom;
                            int suggestedMinimumWidth = getSuggestedMinimumWidth();
                            int suggestedMinimumHeight = getSuggestedMinimumHeight();
                            boolean z5 = this.s != null && getFitsSystemWindows();
                            ArrayList arrayList3 = this.f;
                            int size3 = arrayList3.size();
                            int i20 = suggestedMinimumWidth;
                            int i21 = suggestedMinimumHeight;
                            int iCombineMeasuredStates = 0;
                            int i22 = 0;
                            while (i22 < size3) {
                                View view = (View) arrayList3.get(i22);
                                int i23 = iCombineMeasuredStates;
                                if (view.getVisibility() == 8) {
                                    i5 = size3;
                                    arrayList = arrayList3;
                                    i10 = paddingLeft;
                                    i6 = paddingRight;
                                    i7 = layoutDirection;
                                    iCombineMeasuredStates = i23;
                                    z3 = false;
                                    i12 = i22;
                                } else {
                                    oe oeVar = (oe) view.getLayoutParams();
                                    int i24 = oeVar.e;
                                    if (i24 < 0 || mode == 0) {
                                        i3 = i22;
                                        i4 = i21;
                                    } else {
                                        i3 = i22;
                                        int[] iArr = this.n;
                                        if (iArr == null) {
                                            toString();
                                            i4 = i21;
                                        } else {
                                            i4 = i21;
                                            if (i24 < 0 || i24 >= iArr.length) {
                                                toString();
                                            } else {
                                                i13 = iArr[i24];
                                            }
                                            i14 = oeVar.c;
                                            if (i14 == 0) {
                                                i14 = 8388661;
                                            }
                                            absoluteGravity = Gravity.getAbsoluteGravity(i14, layoutDirection) & 7;
                                            if (!(absoluteGravity == 3 || z4) || (absoluteGravity == 5 && z4)) {
                                                iMax = Math.max(0, (size - paddingRight) - i13);
                                            } else if ((absoluteGravity != 5 && !z4) || (absoluteGravity == 3 && z4)) {
                                                iMax = Math.max(0, i13 - paddingLeft);
                                            }
                                            if (z5 || view.getFitsSystemWindows()) {
                                                iMakeMeasureSpec = i;
                                                iMakeMeasureSpec2 = i2;
                                            } else {
                                                int iC = this.s.c() + this.s.b();
                                                int iA = this.s.a() + this.s.d();
                                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iC, mode);
                                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iA, mode2);
                                            }
                                            leVar = oeVar.a;
                                            if (leVar != null) {
                                                i12 = i3;
                                                i6 = paddingRight;
                                                i8 = i4;
                                                z3 = false;
                                                i10 = paddingLeft;
                                                i11 = i23;
                                                i7 = layoutDirection;
                                                i9 = i20;
                                                i5 = size3;
                                                arrayList = arrayList3;
                                                if (!leVar.h(this, view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2)) {
                                                }
                                                int iMax2 = Math.max(i9, view.getMeasuredWidth() + i18 + ((ViewGroup.MarginLayoutParams) oeVar).leftMargin + ((ViewGroup.MarginLayoutParams) oeVar).rightMargin);
                                                int iMax3 = Math.max(i8, view.getMeasuredHeight() + i19 + ((ViewGroup.MarginLayoutParams) oeVar).topMargin + ((ViewGroup.MarginLayoutParams) oeVar).bottomMargin);
                                                i20 = iMax2;
                                                iCombineMeasuredStates = View.combineMeasuredStates(i11, view.getMeasuredState());
                                                i21 = iMax3;
                                            } else {
                                                i5 = size3;
                                                arrayList = arrayList3;
                                                i6 = paddingRight;
                                                i7 = layoutDirection;
                                                i8 = i4;
                                                i9 = i20;
                                                i10 = paddingLeft;
                                                i11 = i23;
                                                i12 = i3;
                                                z3 = false;
                                            }
                                            measureChildWithMargins(view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0);
                                            int iMax4 = Math.max(i9, view.getMeasuredWidth() + i18 + ((ViewGroup.MarginLayoutParams) oeVar).leftMargin + ((ViewGroup.MarginLayoutParams) oeVar).rightMargin);
                                            int iMax5 = Math.max(i8, view.getMeasuredHeight() + i19 + ((ViewGroup.MarginLayoutParams) oeVar).topMargin + ((ViewGroup.MarginLayoutParams) oeVar).bottomMargin);
                                            i20 = iMax4;
                                            iCombineMeasuredStates = View.combineMeasuredStates(i11, view.getMeasuredState());
                                            i21 = iMax5;
                                        }
                                        i13 = 0;
                                        i14 = oeVar.c;
                                        if (i14 == 0) {
                                            i14 = 8388661;
                                        }
                                        absoluteGravity = Gravity.getAbsoluteGravity(i14, layoutDirection) & 7;
                                        if (absoluteGravity == 3) {
                                            if (absoluteGravity != 5) {
                                            }
                                        } else if (absoluteGravity != 5) {
                                        }
                                        if (z5) {
                                            iMakeMeasureSpec = i;
                                            iMakeMeasureSpec2 = i2;
                                        } else {
                                            iMakeMeasureSpec = i;
                                            iMakeMeasureSpec2 = i2;
                                        }
                                        leVar = oeVar.a;
                                        if (leVar != null) {
                                            i12 = i3;
                                            i6 = paddingRight;
                                            i8 = i4;
                                            z3 = false;
                                            i10 = paddingLeft;
                                            i11 = i23;
                                            i7 = layoutDirection;
                                            i9 = i20;
                                            i5 = size3;
                                            arrayList = arrayList3;
                                            if (!leVar.h(this, view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2)) {
                                            }
                                            int iMax6 = Math.max(i9, view.getMeasuredWidth() + i18 + ((ViewGroup.MarginLayoutParams) oeVar).leftMargin + ((ViewGroup.MarginLayoutParams) oeVar).rightMargin);
                                            int iMax7 = Math.max(i8, view.getMeasuredHeight() + i19 + ((ViewGroup.MarginLayoutParams) oeVar).topMargin + ((ViewGroup.MarginLayoutParams) oeVar).bottomMargin);
                                            i20 = iMax6;
                                            iCombineMeasuredStates = View.combineMeasuredStates(i11, view.getMeasuredState());
                                            i21 = iMax7;
                                        } else {
                                            i5 = size3;
                                            arrayList = arrayList3;
                                            i6 = paddingRight;
                                            i7 = layoutDirection;
                                            i8 = i4;
                                            i9 = i20;
                                            i10 = paddingLeft;
                                            i11 = i23;
                                            i12 = i3;
                                            z3 = false;
                                        }
                                        measureChildWithMargins(view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0);
                                        int iMax8 = Math.max(i9, view.getMeasuredWidth() + i18 + ((ViewGroup.MarginLayoutParams) oeVar).leftMargin + ((ViewGroup.MarginLayoutParams) oeVar).rightMargin);
                                        int iMax9 = Math.max(i8, view.getMeasuredHeight() + i19 + ((ViewGroup.MarginLayoutParams) oeVar).topMargin + ((ViewGroup.MarginLayoutParams) oeVar).bottomMargin);
                                        i20 = iMax8;
                                        iCombineMeasuredStates = View.combineMeasuredStates(i11, view.getMeasuredState());
                                        i21 = iMax9;
                                    }
                                    iMax = 0;
                                    if (z5) {
                                        iMakeMeasureSpec = i;
                                        iMakeMeasureSpec2 = i2;
                                    } else {
                                        iMakeMeasureSpec = i;
                                        iMakeMeasureSpec2 = i2;
                                    }
                                    leVar = oeVar.a;
                                    if (leVar != null) {
                                        i12 = i3;
                                        i6 = paddingRight;
                                        i8 = i4;
                                        z3 = false;
                                        i10 = paddingLeft;
                                        i11 = i23;
                                        i7 = layoutDirection;
                                        i9 = i20;
                                        i5 = size3;
                                        arrayList = arrayList3;
                                        if (!leVar.h(this, view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2)) {
                                        }
                                        int iMax10 = Math.max(i9, view.getMeasuredWidth() + i18 + ((ViewGroup.MarginLayoutParams) oeVar).leftMargin + ((ViewGroup.MarginLayoutParams) oeVar).rightMargin);
                                        int iMax11 = Math.max(i8, view.getMeasuredHeight() + i19 + ((ViewGroup.MarginLayoutParams) oeVar).topMargin + ((ViewGroup.MarginLayoutParams) oeVar).bottomMargin);
                                        i20 = iMax10;
                                        iCombineMeasuredStates = View.combineMeasuredStates(i11, view.getMeasuredState());
                                        i21 = iMax11;
                                    } else {
                                        i5 = size3;
                                        arrayList = arrayList3;
                                        i6 = paddingRight;
                                        i7 = layoutDirection;
                                        i8 = i4;
                                        i9 = i20;
                                        i10 = paddingLeft;
                                        i11 = i23;
                                        i12 = i3;
                                        z3 = false;
                                    }
                                    measureChildWithMargins(view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0);
                                    int iMax12 = Math.max(i9, view.getMeasuredWidth() + i18 + ((ViewGroup.MarginLayoutParams) oeVar).leftMargin + ((ViewGroup.MarginLayoutParams) oeVar).rightMargin);
                                    int iMax13 = Math.max(i8, view.getMeasuredHeight() + i19 + ((ViewGroup.MarginLayoutParams) oeVar).topMargin + ((ViewGroup.MarginLayoutParams) oeVar).bottomMargin);
                                    i20 = iMax12;
                                    iCombineMeasuredStates = View.combineMeasuredStates(i11, view.getMeasuredState());
                                    i21 = iMax13;
                                }
                                i22 = i12 + 1;
                                paddingLeft = i10;
                                paddingRight = i6;
                                layoutDirection = i7;
                                size3 = i5;
                                arrayList3 = arrayList;
                            }
                            int i25 = iCombineMeasuredStates;
                            setMeasuredDimension(View.resolveSizeAndState(i20, i, (-16777216) & i25), View.resolveSizeAndState(i21, i2, i25 << 16));
                        }

                        @Override // android.view.ViewGroup, android.view.ViewParent
                        public final boolean onNestedFling(View view, float f, float f2, boolean z2) {
                            int childCount = getChildCount();
                            for (int i = 0; i < childCount; i++) {
                                View childAt = getChildAt(i);
                                if (childAt.getVisibility() != 8) {
                                    oe oeVar = (oe) childAt.getLayoutParams();
                                    if (oeVar.a(0)) {
                                        le leVar = oeVar.a;
                                    }
                                }
                            }
                            return false;
                        }

                        @Override // android.view.ViewGroup, android.view.ViewParent
                        public final boolean onNestedPreFling(View view, float f, float f2) {
                            le leVar;
                            int childCount = getChildCount();
                            boolean zI = false;
                            for (int i = 0; i < childCount; i++) {
                                View childAt = getChildAt(i);
                                if (childAt.getVisibility() != 8) {
                                    oe oeVar = (oe) childAt.getLayoutParams();
                                    if (oeVar.a(0) && (leVar = oeVar.a) != null) {
                                        zI |= leVar.i(view);
                                    }
                                }
                            }
                            return zI;
                        }

                        @Override // android.view.ViewGroup, android.view.ViewParent
                        public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
                            c(view, i, i2, iArr, 0);
                        }

                        @Override // android.view.ViewGroup, android.view.ViewParent
                        public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
                            e(view, i, i2, i3, i4, 0);
                        }

                        @Override // android.view.ViewGroup, android.view.ViewParent
                        public final void onNestedScrollAccepted(View view, View view2, int i) {
                            a(view, view2, i, 0);
                        }

                        @Override // android.view.View
                        public final void onRestoreInstanceState(Parcelable parcelable) {
                            Parcelable parcelable2;
                            if (!(parcelable instanceof qe)) {
                                super.onRestoreInstanceState(parcelable);
                                return;
                            }
                            qe qeVar = (qe) parcelable;
                            super.onRestoreInstanceState(qeVar.f);
                            SparseArray sparseArray = qeVar.h;
                            int childCount = getChildCount();
                            for (int i = 0; i < childCount; i++) {
                                View childAt = getChildAt(i);
                                int id = childAt.getId();
                                le leVar = m(childAt).a;
                                if (id != -1 && leVar != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                                    leVar.m(childAt, parcelable2);
                                }
                            }
                        }

                        @Override // android.view.View
                        public final Parcelable onSaveInstanceState() {
                            Parcelable parcelableN;
                            qe qeVar = new qe(super.onSaveInstanceState());
                            SparseArray sparseArray = new SparseArray();
                            int childCount = getChildCount();
                            for (int i = 0; i < childCount; i++) {
                                View childAt = getChildAt(i);
                                int id = childAt.getId();
                                le leVar = ((oe) childAt.getLayoutParams()).a;
                                if (id != -1 && leVar != null && (parcelableN = leVar.n(childAt)) != null) {
                                    sparseArray.append(id, parcelableN);
                                }
                            }
                            qeVar.h = sparseArray;
                            return qeVar;
                        }

                        @Override // android.view.ViewGroup, android.view.ViewParent
                        public final boolean onStartNestedScroll(View view, View view2, int i) {
                            return f(view, view2, i, 0);
                        }

                        @Override // android.view.ViewGroup, android.view.ViewParent
                        public final void onStopNestedScroll(View view) {
                            b(view, 0);
                        }

                        /* JADX WARN: Code duplicated, block: B:14:0x002f  */
                        /* JADX WARN: Code duplicated, block: B:15:0x0035 A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:16:0x0037  */
                        /* JADX WARN: Code duplicated, block: B:18:0x004a  */
                        /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                        /* JADX WARN: Code duplicated, block: B:7:0x0015 A[PHI: r3
  0x0015: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:10:0x0022, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
                        @Override // android.view.View
                        public final boolean onTouchEvent(MotionEvent motionEvent) {
                            boolean zQ;
                            boolean zQ2;
                            MotionEvent motionEventObtain;
                            int actionMasked = motionEvent.getActionMasked();
                            if (this.o == null) {
                                zQ = q(motionEvent, 1);
                                if (!zQ) {
                                    zQ2 = false;
                                }
                                motionEventObtain = null;
                                if (this.o == null) {
                                    zQ2 |= super.onTouchEvent(motionEvent);
                                } else if (zQ) {
                                    long jUptimeMillis = SystemClock.uptimeMillis();
                                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                                    super.onTouchEvent(motionEventObtain);
                                }
                                if (motionEventObtain != null) {
                                    motionEventObtain.recycle();
                                }
                                if (actionMasked != 1 || actionMasked == 3) {
                                    s(false);
                                }
                                return zQ2;
                            }
                            zQ = false;
                            le leVar = ((oe) this.o.getLayoutParams()).a;
                            if (leVar != null) {
                                zQ2 = leVar.q(this.o, motionEvent);
                            } else {
                                zQ2 = false;
                            }
                            motionEventObtain = null;
                            if (this.o == null) {
                                zQ2 |= super.onTouchEvent(motionEvent);
                            } else if (zQ) {
                                long jUptimeMillis2 = SystemClock.uptimeMillis();
                                motionEventObtain = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
                                super.onTouchEvent(motionEventObtain);
                            }
                            if (motionEventObtain != null) {
                                motionEventObtain.recycle();
                            }
                            if (actionMasked != 1) {
                                s(false);
                            } else {
                                s(false);
                            }
                            return zQ2;
                        }

                        public final void p(View view, int i) {
                            int i2;
                            oe oeVar = (oe) view.getLayoutParams();
                            View view2 = oeVar.k;
                            if (view2 == null && oeVar.f != -1) {
                                throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
                            }
                            e40 e40Var = C;
                            if (view2 != null) {
                                Rect rectG = g();
                                Rect rectG2 = g();
                                try {
                                    k(rectG, view2);
                                    oe oeVar2 = (oe) view.getLayoutParams();
                                    int measuredWidth = view.getMeasuredWidth();
                                    int measuredHeight = view.getMeasuredHeight();
                                    l(i, rectG, rectG2, oeVar2, measuredWidth, measuredHeight);
                                    h(oeVar2, rectG2, measuredWidth, measuredHeight);
                                    view.layout(rectG2.left, rectG2.top, rectG2.right, rectG2.bottom);
                                    return;
                                } finally {
                                    rectG.setEmpty();
                                    e40Var.b(rectG);
                                    rectG2.setEmpty();
                                    e40Var.b(rectG2);
                                }
                            }
                            int i3 = oeVar.e;
                            if (i3 < 0) {
                                oe oeVar3 = (oe) view.getLayoutParams();
                                Rect rectG3 = g();
                                rectG3.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) oeVar3).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) oeVar3).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) oeVar3).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) oeVar3).bottomMargin);
                                if (this.s != null) {
                                    WeakHashMap weakHashMap = lp0.a;
                                    if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                                        rectG3.left = this.s.b() + rectG3.left;
                                        rectG3.top = this.s.d() + rectG3.top;
                                        rectG3.right -= this.s.c();
                                        rectG3.bottom -= this.s.a();
                                    }
                                }
                                Rect rectG4 = g();
                                int i4 = oeVar3.c;
                                if ((i4 & 7) == 0) {
                                    i4 |= 8388611;
                                }
                                if ((i4 & 112) == 0) {
                                    i4 |= 48;
                                }
                                Gravity.apply(i4, view.getMeasuredWidth(), view.getMeasuredHeight(), rectG3, rectG4, i);
                                view.layout(rectG4.left, rectG4.top, rectG4.right, rectG4.bottom);
                                rectG3.setEmpty();
                                e40Var.b(rectG3);
                                rectG4.setEmpty();
                                e40Var.b(rectG4);
                                return;
                            }
                            oe oeVar4 = (oe) view.getLayoutParams();
                            int i5 = oeVar4.c;
                            if (i5 == 0) {
                                i5 = 8388661;
                            }
                            int absoluteGravity = Gravity.getAbsoluteGravity(i5, i);
                            int i6 = absoluteGravity & 7;
                            int i7 = absoluteGravity & 112;
                            int width = getWidth();
                            int height = getHeight();
                            int measuredWidth2 = view.getMeasuredWidth();
                            int measuredHeight2 = view.getMeasuredHeight();
                            if (i == 1) {
                                i3 = width - i3;
                            }
                            int[] iArr = this.n;
                            int i8 = 0;
                            if (iArr != null && i3 >= 0 && i3 < iArr.length) {
                                i2 = iArr[i3];
                            } else {
                                toString();
                                i2 = 0;
                            }
                            int i9 = i2 - measuredWidth2;
                            if (i6 == 1) {
                                i9 += measuredWidth2 / 2;
                            } else if (i6 == 5) {
                                i9 += measuredWidth2;
                            }
                            if (i7 == 16) {
                                i8 = measuredHeight2 / 2;
                            } else if (i7 == 80) {
                                i8 = measuredHeight2;
                            }
                            int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) oeVar4).leftMargin, Math.min(i9, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) oeVar4).rightMargin));
                            int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) oeVar4).topMargin, Math.min(i8, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) oeVar4).bottomMargin));
                            view.layout(iMax, iMax2, measuredWidth2 + iMax, measuredHeight2 + iMax2);
                        }

                        public final boolean q(MotionEvent motionEvent, int i) {
                            boolean z2;
                            int actionMasked = motionEvent.getActionMasked();
                            ArrayList arrayList = this.h;
                            arrayList.clear();
                            boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
                            int childCount = getChildCount();
                            for (int i2 = childCount - 1; i2 >= 0; i2--) {
                                arrayList.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i2) : i2));
                            }
                            re reVar = B;
                            if (reVar != null) {
                                Collections.sort(arrayList, reVar);
                            }
                            int size = arrayList.size();
                            MotionEvent motionEventObtain = null;
                            boolean zF = false;
                            boolean z3 = false;
                            for (int i3 = 0; i3 < size; i3++) {
                                View view = (View) arrayList.get(i3);
                                oe oeVar = (oe) view.getLayoutParams();
                                le leVar = oeVar.a;
                                if (!(zF || z3) || actionMasked == 0) {
                                    if (!zF && leVar != null) {
                                        if (i == 0) {
                                            zF = leVar.f(this, view, motionEvent);
                                        } else if (i == 1) {
                                            zF = leVar.q(view, motionEvent);
                                        }
                                        if (zF) {
                                            this.o = view;
                                        }
                                    }
                                    if (oeVar.a == null) {
                                        oeVar.m = false;
                                    }
                                    boolean z4 = oeVar.m;
                                    if (z4) {
                                        z2 = true;
                                    } else {
                                        oeVar.m = z4;
                                        z2 = z4;
                                    }
                                    z3 = z2 && !z4;
                                    if (z2 && !z3) {
                                        break;
                                    }
                                } else if (leVar != null) {
                                    if (motionEventObtain == null) {
                                        long jUptimeMillis = SystemClock.uptimeMillis();
                                        motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                                    }
                                    if (i == 0) {
                                        leVar.f(this, view, motionEventObtain);
                                    } else if (i == 1) {
                                        leVar.q(view, motionEventObtain);
                                    }
                                }
                            }
                            arrayList.clear();
                            return zF;
                        }

                        /* JADX WARN: Code duplicated, block: B:102:0x008d A[SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:31:0x0080 A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:32:0x0082  */
                        /* JADX WARN: Code duplicated, block: B:37:0x0095  */
                        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
                            jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:38:0x0099
                            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
                            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
                            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
                            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
                            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
                            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
                            */
                        public final void r() {
                            /*
                                Method dump skipped, instruction units count: 459
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.r():void");
                        }

                        @Override // android.view.ViewGroup, android.view.ViewParent
                        public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z2) {
                            le leVar = ((oe) view.getLayoutParams()).a;
                            if (leVar != null) {
                                leVar.l(this, view);
                            }
                            return super.requestChildRectangleOnScreen(view, rect, z2);
                        }

                        @Override // android.view.ViewGroup, android.view.ViewParent
                        public final void requestDisallowInterceptTouchEvent(boolean z2) {
                            super.requestDisallowInterceptTouchEvent(z2);
                            if (!z2 || this.l) {
                                return;
                            }
                            s(false);
                            this.l = true;
                        }

                        public final void s(boolean z2) {
                            int childCount = getChildCount();
                            for (int i = 0; i < childCount; i++) {
                                View childAt = getChildAt(i);
                                le leVar = ((oe) childAt.getLayoutParams()).a;
                                if (leVar != null) {
                                    long jUptimeMillis = SystemClock.uptimeMillis();
                                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                                    if (z2) {
                                        leVar.f(this, childAt, motionEventObtain);
                                    } else {
                                        leVar.q(childAt, motionEventObtain);
                                    }
                                    motionEventObtain.recycle();
                                }
                            }
                            for (int i2 = 0; i2 < childCount; i2++) {
                                ((oe) getChildAt(i2).getLayoutParams()).m = false;
                            }
                            this.o = null;
                            this.l = false;
                        }

                        @Override // android.view.View
                        public void setFitsSystemWindows(boolean z2) {
                            super.setFitsSystemWindows(z2);
                            v();
                        }

                        @Override // android.view.ViewGroup
                        public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
                            this.v = onHierarchyChangeListener;
                        }

                        public void setStatusBarBackground(Drawable drawable) {
                            Drawable drawable2 = this.u;
                            if (drawable2 != drawable) {
                                if (drawable2 != null) {
                                    drawable2.setCallback(null);
                                }
                                Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
                                this.u = drawableMutate;
                                if (drawableMutate != null) {
                                    if (drawableMutate.isStateful()) {
                                        this.u.setState(getDrawableState());
                                    }
                                    Drawable drawable3 = this.u;
                                    WeakHashMap weakHashMap = lp0.a;
                                    drawable3.setLayoutDirection(getLayoutDirection());
                                    this.u.setVisible(getVisibility() == 0, false);
                                    this.u.setCallback(this);
                                }
                                WeakHashMap weakHashMap2 = lp0.a;
                                postInvalidateOnAnimation();
                            }
                        }

                        public void setStatusBarBackgroundColor(int i) {
                            setStatusBarBackground(new ColorDrawable(i));
                        }

                        public void setStatusBarBackgroundResource(int i) {
                            setStatusBarBackground(i != 0 ? getContext().getDrawable(i) : null);
                        }

                        @Override // android.view.View
                        public void setVisibility(int i) {
                            super.setVisibility(i);
                            boolean z2 = i == 0;
                            Drawable drawable = this.u;
                            if (drawable == null || drawable.isVisible() == z2) {
                                return;
                            }
                            this.u.setVisible(z2, false);
                        }

                        public final void v() {
                            WeakHashMap weakHashMap = lp0.a;
                            if (!getFitsSystemWindows()) {
                                cp0.l(this, null);
                                return;
                            }
                            if (this.w == null) {
                                this.w = new vs(7, this);
                            }
                            cp0.l(this, this.w);
                            setSystemUiVisibility(1280);
                        }

                        @Override // android.view.View
                        public final boolean verifyDrawable(Drawable drawable) {
                            return super.verifyDrawable(drawable) || drawable == this.u;
                        }

                        @Override // android.view.ViewGroup
                        public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
                            if (layoutParams instanceof oe) {
                                return new oe((oe) layoutParams);
                            }
                            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new oe((ViewGroup.MarginLayoutParams) layoutParams) : new oe(layoutParams);
                        }
                    }
