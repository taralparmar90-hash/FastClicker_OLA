package x;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class lu implements gh0 {
    public static final Method F;
    public static final Method G;
    public final Handler A;
    public Rect C;
    public boolean D;
    public final f5 E;
    public final Context f;
    public ListAdapter g;
    public bi h;
    public int k;
    public int l;
    public boolean n;
    public boolean o;
    public boolean p;
    public iu s;
    public View t;
    public AdapterView.OnItemClickListener u;
    public AdapterView.OnItemSelectedListener v;
    public final int i = -2;
    public int j = -2;
    public final int m = 1002;
    public int q = 0;
    public final int r = Integer.MAX_VALUE;
    public final eu w = new eu(this, 2);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ku f30x = new ku(this);
    public final ju y = new ju(this);
    public final eu z = new eu(this, 1);
    public final Rect B = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                F = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
            }
            try {
                G = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
            }
        }
    }

    public lu(Context context, AttributeSet attributeSet, int i, int i2) {
        int resourceId;
        this.f = context;
        this.A = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n70.o, i, i2);
        this.k = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.l = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.n = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        f5 f5Var = new f5(context, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, n70.s, i, i2);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            f5Var.setOverlapAnchor(typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        f5Var.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : eq.t(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.E = f5Var;
        f5Var.setInputMethodMode(1);
    }

    @Override // x.gh0
    public final boolean a() {
        return this.E.isShowing();
    }

    public final void b(int i) {
        this.k = i;
    }

    public final int c() {
        return this.k;
    }

    @Override // x.gh0
    public final void dismiss() {
        f5 f5Var = this.E;
        f5Var.dismiss();
        f5Var.setContentView(null);
        this.h = null;
        this.A.removeCallbacks(this.w);
    }

    public final int f() {
        if (this.n) {
            return this.l;
        }
        return 0;
    }

    @Override // x.gh0
    public final void g() {
        int i;
        int iMakeMeasureSpec;
        int paddingBottom;
        bi biVar;
        bi biVar2 = this.h;
        f5 f5Var = this.E;
        Context context = this.f;
        if (biVar2 == null) {
            bi biVarQ = q(context, !this.D);
            this.h = biVarQ;
            biVarQ.setAdapter(this.g);
            this.h.setOnItemClickListener(this.u);
            this.h.setFocusable(true);
            this.h.setFocusableInTouchMode(true);
            this.h.setOnItemSelectedListener(new fu(this));
            this.h.setOnScrollListener(this.y);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.v;
            if (onItemSelectedListener != null) {
                this.h.setOnItemSelectedListener(onItemSelectedListener);
            }
            f5Var.setContentView(this.h);
        }
        Drawable background = f5Var.getBackground();
        Rect rect = this.B;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.n) {
                this.l = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int iA = gu.a(f5Var, this.t, this.l, f5Var.getInputMethodMode() == 2);
        int i3 = this.i;
        if (i3 == -1) {
            paddingBottom = iA + i;
        } else {
            int i4 = this.j;
            if (i4 != -2) {
                iMakeMeasureSpec = i4 != -1 ? View.MeasureSpec.makeMeasureSpec(i4, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int iA2 = this.h.a(iMakeMeasureSpec, iA);
            paddingBottom = iA2 + (iA2 > 0 ? this.h.getPaddingBottom() + this.h.getPaddingTop() + i : 0);
        }
        boolean z = this.E.getInputMethodMode() == 2;
        f5Var.setWindowLayoutType(this.m);
        if (f5Var.isShowing()) {
            if (this.t.isAttachedToWindow()) {
                int width = this.j;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.t.getWidth();
                }
                if (i3 == -1) {
                    i3 = z ? paddingBottom : -1;
                    int i5 = this.j;
                    if (z) {
                        f5Var.setWidth(i5 == -1 ? -1 : 0);
                        f5Var.setHeight(0);
                    } else {
                        f5Var.setWidth(i5 == -1 ? -1 : 0);
                        f5Var.setHeight(-1);
                    }
                } else if (i3 == -2) {
                    i3 = paddingBottom;
                }
                f5Var.setOutsideTouchable(true);
                View view = this.t;
                int i6 = this.k;
                int i7 = this.l;
                if (width < 0) {
                    width = -1;
                }
                f5Var.update(view, i6, i7, width, i3 < 0 ? -1 : i3);
                return;
            }
            return;
        }
        int width2 = this.j;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.t.getWidth();
        }
        if (i3 == -1) {
            i3 = -1;
        } else if (i3 == -2) {
            i3 = paddingBottom;
        }
        f5Var.setWidth(width2);
        f5Var.setHeight(i3);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = F;
            if (method != null) {
                try {
                    method.invoke(f5Var, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        } else {
            hu.b(f5Var, true);
        }
        f5Var.setOutsideTouchable(true);
        f5Var.setTouchInterceptor(this.f30x);
        if (this.p) {
            f5Var.setOverlapAnchor(this.o);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = G;
            if (method2 != null) {
                try {
                    method2.invoke(f5Var, this.C);
                } catch (Exception unused2) {
                }
            }
        } else {
            hu.a(f5Var, this.C);
        }
        f5Var.showAsDropDown(this.t, this.k, this.l, this.q);
        this.h.setSelection(-1);
        if ((!this.D || this.h.isInTouchMode()) && (biVar = this.h) != null) {
            biVar.setListSelectionHidden(true);
            biVar.requestLayout();
        }
        if (this.D) {
            return;
        }
        this.A.post(this.z);
    }

    public final Drawable h() {
        return this.E.getBackground();
    }

    public final void k(Drawable drawable) {
        this.E.setBackgroundDrawable(drawable);
    }

    @Override // x.gh0
    public final bi l() {
        return this.h;
    }

    public final void m(int i) {
        this.l = i;
        this.n = true;
    }

    public void n(ListAdapter listAdapter) {
        iu iuVar = this.s;
        if (iuVar == null) {
            this.s = new iu(this);
        } else {
            ListAdapter listAdapter2 = this.g;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(iuVar);
            }
        }
        this.g = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.s);
        }
        bi biVar = this.h;
        if (biVar != null) {
            biVar.setAdapter(this.g);
        }
    }

    public bi q(Context context, boolean z) {
        return new bi(context, z);
    }

    public final void r(int i) {
        Drawable background = this.E.getBackground();
        if (background == null) {
            this.j = i;
            return;
        }
        Rect rect = this.B;
        background.getPadding(rect);
        this.j = rect.left + rect.right + i;
    }
}
