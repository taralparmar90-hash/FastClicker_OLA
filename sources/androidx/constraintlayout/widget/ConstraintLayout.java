package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.fastclicker.link.core.LinkWire;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;
import x.bq;
import x.dq;
import x.f8;
import x.fh0;
import x.gq;
import x.h70;
import x.jd;
import x.kd;
import x.kr0;
import x.ld;
import x.md;
import x.mr0;
import x.nd;
import x.od;
import x.ol;
import x.pd;
import x.pg;
import x.qp;
import x.rp;
import x.sp;
import x.st;
import x.to0;
import x.va;
import x.va0;
import x.wd;
import x.xd;
import x.yd;
import x.z1;
import x.zd;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    public static fh0 u;
    public final SparseArray f;
    public final ArrayList g;
    public final yd h;
    public int i;
    public int j;
    public int k;
    public int l;
    public boolean m;
    public int n;
    public wd o;
    public pd p;
    public int q;
    public HashMap r;
    public final SparseArray s;
    public final md t;

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = new SparseArray();
        this.g = new ArrayList(4);
        this.h = new yd();
        this.i = 0;
        this.j = 0;
        this.k = Integer.MAX_VALUE;
        this.l = Integer.MAX_VALUE;
        this.m = true;
        this.n = 257;
        this.o = null;
        this.p = null;
        this.q = -1;
        this.r = new HashMap();
        this.s = new SparseArray();
        this.t = new md(this, this);
        i(attributeSet, 0);
    }

    public static ld g() {
        ld ldVar = new ld(-2, -2);
        ldVar.a = -1;
        ldVar.b = -1;
        ldVar.c = -1.0f;
        ldVar.d = true;
        ldVar.e = -1;
        ldVar.f = -1;
        ldVar.g = -1;
        ldVar.h = -1;
        ldVar.i = -1;
        ldVar.j = -1;
        ldVar.k = -1;
        ldVar.l = -1;
        ldVar.m = -1;
        ldVar.n = -1;
        ldVar.o = -1;
        ldVar.p = -1;
        ldVar.q = 0;
        ldVar.r = 0.0f;
        ldVar.s = -1;
        ldVar.t = -1;
        ldVar.u = -1;
        ldVar.v = -1;
        ldVar.w = Integer.MIN_VALUE;
        ldVar.f29x = Integer.MIN_VALUE;
        ldVar.y = Integer.MIN_VALUE;
        ldVar.z = Integer.MIN_VALUE;
        ldVar.A = Integer.MIN_VALUE;
        ldVar.B = Integer.MIN_VALUE;
        ldVar.C = Integer.MIN_VALUE;
        ldVar.D = 0;
        ldVar.E = 0.5f;
        ldVar.F = 0.5f;
        ldVar.G = null;
        ldVar.H = -1.0f;
        ldVar.I = -1.0f;
        ldVar.J = 0;
        ldVar.K = 0;
        ldVar.L = 0;
        ldVar.M = 0;
        ldVar.N = 0;
        ldVar.O = 0;
        ldVar.P = 0;
        ldVar.Q = 0;
        ldVar.R = 1.0f;
        ldVar.S = 1.0f;
        ldVar.T = -1;
        ldVar.U = -1;
        ldVar.V = -1;
        ldVar.W = false;
        ldVar.X = false;
        ldVar.Y = null;
        ldVar.Z = 0;
        ldVar.a0 = true;
        ldVar.b0 = true;
        ldVar.c0 = false;
        ldVar.d0 = false;
        ldVar.e0 = false;
        ldVar.f0 = -1;
        ldVar.g0 = -1;
        ldVar.h0 = -1;
        ldVar.i0 = -1;
        ldVar.j0 = Integer.MIN_VALUE;
        ldVar.k0 = Integer.MIN_VALUE;
        ldVar.l0 = 0.5f;
        ldVar.p0 = new xd();
        return ldVar;
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static fh0 getSharedValues() {
        if (u == null) {
            fh0 fh0Var = new fh0();
            new SparseIntArray();
            new HashMap();
            u = fh0Var;
        }
        return u;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ld;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.g;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                ((jd) arrayList.get(i)).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        int i5 = Integer.parseInt(strArrSplit[2]);
                        int i6 = (int) ((i3 / 1080.0f) * width);
                        int i7 = (int) ((i4 / 1920.0f) * height);
                        int i8 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i6;
                        float f2 = i7;
                        float f3 = i6 + ((int) ((i5 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float f4 = i7 + i8;
                        canvas.drawLine(f3, f2, f3, f4, paint);
                        canvas.drawLine(f3, f4, f, f4, paint);
                        canvas.drawLine(f, f4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, f4, paint);
                        canvas.drawLine(f, f4, f3, f2, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.m = true;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return g();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ld ldVar = new ld(context, attributeSet);
        ldVar.a = -1;
        ldVar.b = -1;
        ldVar.c = -1.0f;
        ldVar.d = true;
        ldVar.e = -1;
        ldVar.f = -1;
        ldVar.g = -1;
        ldVar.h = -1;
        ldVar.i = -1;
        ldVar.j = -1;
        ldVar.k = -1;
        ldVar.l = -1;
        ldVar.m = -1;
        ldVar.n = -1;
        ldVar.o = -1;
        ldVar.p = -1;
        ldVar.q = 0;
        ldVar.r = 0.0f;
        ldVar.s = -1;
        ldVar.t = -1;
        ldVar.u = -1;
        ldVar.v = -1;
        ldVar.w = Integer.MIN_VALUE;
        ldVar.f29x = Integer.MIN_VALUE;
        ldVar.y = Integer.MIN_VALUE;
        ldVar.z = Integer.MIN_VALUE;
        ldVar.A = Integer.MIN_VALUE;
        ldVar.B = Integer.MIN_VALUE;
        ldVar.C = Integer.MIN_VALUE;
        ldVar.D = 0;
        ldVar.E = 0.5f;
        ldVar.F = 0.5f;
        ldVar.G = null;
        ldVar.H = -1.0f;
        ldVar.I = -1.0f;
        ldVar.J = 0;
        ldVar.K = 0;
        ldVar.L = 0;
        ldVar.M = 0;
        ldVar.N = 0;
        ldVar.O = 0;
        ldVar.P = 0;
        ldVar.Q = 0;
        ldVar.R = 1.0f;
        ldVar.S = 1.0f;
        ldVar.T = -1;
        ldVar.U = -1;
        ldVar.V = -1;
        ldVar.W = false;
        ldVar.X = false;
        ldVar.Y = null;
        ldVar.Z = 0;
        ldVar.a0 = true;
        ldVar.b0 = true;
        ldVar.c0 = false;
        ldVar.d0 = false;
        ldVar.e0 = false;
        ldVar.f0 = -1;
        ldVar.g0 = -1;
        ldVar.h0 = -1;
        ldVar.i0 = -1;
        ldVar.j0 = Integer.MIN_VALUE;
        ldVar.k0 = Integer.MIN_VALUE;
        ldVar.l0 = 0.5f;
        ldVar.p0 = new xd();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h70.b);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            int i2 = kd.a.get(index);
            switch (i2) {
                case 1:
                    ldVar.V = typedArrayObtainStyledAttributes.getInt(index, ldVar.V);
                    break;
                case 2:
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, ldVar.p);
                    ldVar.p = resourceId;
                    if (resourceId == -1) {
                        ldVar.p = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case LinkWire.F_EXIT /* 3 */:
                    ldVar.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ldVar.q);
                    break;
                case LinkWire.F_ERROR /* 4 */:
                    float f = typedArrayObtainStyledAttributes.getFloat(index, ldVar.r) % 360.0f;
                    ldVar.r = f;
                    if (f < 0.0f) {
                        ldVar.r = (360.0f - f) % 360.0f;
                    }
                    break;
                case LinkWire.F_STDIN_CLOSE /* 5 */:
                    ldVar.a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, ldVar.a);
                    break;
                case LinkWire.F_DESTROY /* 6 */:
                    ldVar.b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, ldVar.b);
                    break;
                case 7:
                    ldVar.c = typedArrayObtainStyledAttributes.getFloat(index, ldVar.c);
                    break;
                case 8:
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, ldVar.e);
                    ldVar.e = resourceId2;
                    if (resourceId2 == -1) {
                        ldVar.e = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 9:
                    int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, ldVar.f);
                    ldVar.f = resourceId3;
                    if (resourceId3 == -1) {
                        ldVar.f = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case LinkWire.IN_TAP /* 10 */:
                    int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, ldVar.g);
                    ldVar.g = resourceId4;
                    if (resourceId4 == -1) {
                        ldVar.g = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case LinkWire.IN_TAP_DIRECT /* 11 */:
                    int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, ldVar.h);
                    ldVar.h = resourceId5;
                    if (resourceId5 == -1) {
                        ldVar.h = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case LinkWire.IN_SWIPE /* 12 */:
                    int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, ldVar.i);
                    ldVar.i = resourceId6;
                    if (resourceId6 == -1) {
                        ldVar.i = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case LinkWire.IN_PING /* 13 */:
                    int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, ldVar.j);
                    ldVar.j = resourceId7;
                    if (resourceId7 == -1) {
                        ldVar.j = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 14:
                    int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, ldVar.k);
                    ldVar.k = resourceId8;
                    if (resourceId8 == -1) {
                        ldVar.k = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 15:
                    int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, ldVar.l);
                    ldVar.l = resourceId9;
                    if (resourceId9 == -1) {
                        ldVar.l = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 16:
                    int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, ldVar.m);
                    ldVar.m = resourceId10;
                    if (resourceId10 == -1) {
                        ldVar.m = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 17:
                    int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, ldVar.s);
                    ldVar.s = resourceId11;
                    if (resourceId11 == -1) {
                        ldVar.s = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 18:
                    int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, ldVar.t);
                    ldVar.t = resourceId12;
                    if (resourceId12 == -1) {
                        ldVar.t = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 19:
                    int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, ldVar.u);
                    ldVar.u = resourceId13;
                    if (resourceId13 == -1) {
                        ldVar.u = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 20:
                    int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, ldVar.v);
                    ldVar.v = resourceId14;
                    if (resourceId14 == -1) {
                        ldVar.v = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 21:
                    ldVar.w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ldVar.w);
                    break;
                case 22:
                    ldVar.f29x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ldVar.f29x);
                    break;
                case 23:
                    ldVar.y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ldVar.y);
                    break;
                case 24:
                    ldVar.z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ldVar.z);
                    break;
                case 25:
                    ldVar.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ldVar.A);
                    break;
                case 26:
                    ldVar.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ldVar.B);
                    break;
                case 27:
                    ldVar.W = typedArrayObtainStyledAttributes.getBoolean(index, ldVar.W);
                    break;
                case 28:
                    ldVar.X = typedArrayObtainStyledAttributes.getBoolean(index, ldVar.X);
                    break;
                case 29:
                    ldVar.E = typedArrayObtainStyledAttributes.getFloat(index, ldVar.E);
                    break;
                case 30:
                    ldVar.F = typedArrayObtainStyledAttributes.getFloat(index, ldVar.F);
                    break;
                case 31:
                    ldVar.L = typedArrayObtainStyledAttributes.getInt(index, 0);
                    break;
                case 32:
                    ldVar.M = typedArrayObtainStyledAttributes.getInt(index, 0);
                    break;
                case 33:
                    try {
                        ldVar.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ldVar.N);
                    } catch (Exception unused) {
                        if (typedArrayObtainStyledAttributes.getInt(index, ldVar.N) == -2) {
                            ldVar.N = -2;
                        }
                    }
                    break;
                case 34:
                    try {
                        ldVar.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ldVar.P);
                    } catch (Exception unused2) {
                        if (typedArrayObtainStyledAttributes.getInt(index, ldVar.P) == -2) {
                            ldVar.P = -2;
                        }
                    }
                    break;
                case 35:
                    ldVar.R = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, ldVar.R));
                    ldVar.L = 2;
                    break;
                case 36:
                    try {
                        ldVar.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ldVar.O);
                    } catch (Exception unused3) {
                        if (typedArrayObtainStyledAttributes.getInt(index, ldVar.O) == -2) {
                            ldVar.O = -2;
                        }
                    }
                    break;
                case 37:
                    try {
                        ldVar.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ldVar.Q);
                    } catch (Exception unused4) {
                        if (typedArrayObtainStyledAttributes.getInt(index, ldVar.Q) == -2) {
                            ldVar.Q = -2;
                        }
                    }
                    break;
                case 38:
                    ldVar.S = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, ldVar.S));
                    ldVar.M = 2;
                    break;
                default:
                    switch (i2) {
                        case 44:
                            wd.h(ldVar, typedArrayObtainStyledAttributes.getString(index));
                            break;
                        case 45:
                            ldVar.H = typedArrayObtainStyledAttributes.getFloat(index, ldVar.H);
                            break;
                        case 46:
                            ldVar.I = typedArrayObtainStyledAttributes.getFloat(index, ldVar.I);
                            break;
                        case 47:
                            ldVar.J = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            ldVar.K = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            ldVar.T = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, ldVar.T);
                            break;
                        case 50:
                            ldVar.U = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, ldVar.U);
                            break;
                        case 51:
                            ldVar.Y = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 52:
                            int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, ldVar.n);
                            ldVar.n = resourceId15;
                            if (resourceId15 == -1) {
                                ldVar.n = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 53:
                            int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, ldVar.o);
                            ldVar.o = resourceId16;
                            if (resourceId16 == -1) {
                                ldVar.o = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 54:
                            ldVar.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ldVar.D);
                            break;
                        case 55:
                            ldVar.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, ldVar.C);
                            break;
                        default:
                            switch (i2) {
                                case 64:
                                    wd.g(ldVar, typedArrayObtainStyledAttributes, index, 0);
                                    break;
                                case 65:
                                    wd.g(ldVar, typedArrayObtainStyledAttributes, index, 1);
                                    break;
                                case 66:
                                    ldVar.Z = typedArrayObtainStyledAttributes.getInt(index, ldVar.Z);
                                    break;
                                case 67:
                                    ldVar.d = typedArrayObtainStyledAttributes.getBoolean(index, ldVar.d);
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        ldVar.a();
        return ldVar;
    }

    public int getMaxHeight() {
        return this.l;
    }

    public int getMaxWidth() {
        return this.k;
    }

    public int getMinHeight() {
        return this.j;
    }

    public int getMinWidth() {
        return this.i;
    }

    public int getOptimizationLevel() {
        return this.h.D0;
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        yd ydVar = this.h;
        if (ydVar.j == null) {
            int id2 = getId();
            ydVar.j = id2 != -1 ? getContext().getResources().getResourceEntryName(id2) : "parent";
        }
        if (ydVar.h0 == null) {
            ydVar.h0 = ydVar.j;
        }
        for (xd xdVar : ydVar.q0) {
            View view = (View) xdVar.f0;
            if (view != null) {
                if (xdVar.j == null && (id = view.getId()) != -1) {
                    xdVar.j = getContext().getResources().getResourceEntryName(id);
                }
                if (xdVar.h0 == null) {
                    xdVar.h0 = xdVar.j;
                }
            }
        }
        ydVar.o(sb);
        return sb.toString();
    }

    public final xd h(View view) {
        if (view == this) {
            return this.h;
        }
        if (view == null) {
            return null;
        }
        if (!(view.getLayoutParams() instanceof ld)) {
            view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
            if (!(view.getLayoutParams() instanceof ld)) {
                return null;
            }
        }
        return ((ld) view.getLayoutParams()).p0;
    }

    public final void i(AttributeSet attributeSet, int i) {
        yd ydVar = this.h;
        ydVar.f0 = this;
        md mdVar = this.t;
        ydVar.u0 = mdVar;
        ydVar.s0.f = mdVar;
        this.f.put(getId(), this);
        this.o = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h70.b, i, 0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == 16) {
                    this.i = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.i);
                } else if (index == 17) {
                    this.j = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.j);
                } else if (index == 14) {
                    this.k = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.k);
                } else if (index == 15) {
                    this.l = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.l);
                } else if (index == 113) {
                    this.n = typedArrayObtainStyledAttributes.getInt(index, this.n);
                } else if (index == 56) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            j(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.p = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        wd wdVar = new wd();
                        this.o = wdVar;
                        wdVar.e(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.o = null;
                    }
                    this.q = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        ydVar.D0 = this.n;
        st.q = ydVar.X(512);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void j(int i) {
        Context context = getContext();
        pd pdVar = new pd();
        pdVar.a = new SparseArray();
        pdVar.b = new SparseArray();
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            int eventType = xml.getEventType();
            nd ndVar = null;
            while (true) {
                byte b = 1;
                if (eventType != 1) {
                    if (eventType == 2) {
                        String name = xml.getName();
                        switch (name.hashCode()) {
                            case -1349929691:
                                if (!name.equals("ConstraintSet")) {
                                    b = -1;
                                } else {
                                    b = 4;
                                }
                                break;
                            case 80204913:
                                if (!name.equals("State")) {
                                    b = -1;
                                } else {
                                    b = 2;
                                }
                                break;
                            case 1382829617:
                                if (!name.equals("StateSet")) {
                                    b = -1;
                                }
                                break;
                            case 1657696882:
                                if (!name.equals("layoutDescription")) {
                                    b = -1;
                                } else {
                                    b = 0;
                                }
                                break;
                            case 1901439077:
                                if (!name.equals("Variant")) {
                                    b = -1;
                                } else {
                                    b = 3;
                                }
                                break;
                            default:
                                b = -1;
                                break;
                        }
                        if (b == 2) {
                            nd ndVar2 = new nd(context, xml);
                            pdVar.a.put(ndVar2.f, ndVar2);
                            ndVar = ndVar2;
                        } else if (b == 3) {
                            od odVar = new od(context, xml);
                            if (ndVar != null) {
                                ((ArrayList) ndVar.h).add(odVar);
                            }
                        } else if (b == 4) {
                            pdVar.a(context, xml);
                        }
                    }
                    eventType = xml.next();
                }
                this.p = pdVar;
                return;
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:157:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:159:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:161:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:166:0x0321  */
    /* JADX WARN: Code duplicated, block: B:175:0x033e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0099  */
    /* JADX WARN: Code duplicated, block: B:286:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:408:0x036d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:423:0x04cf A[SYNTHETIC] */
    public final void k(yd ydVar, int i, int i2, int i3) {
        int iMax;
        int iMax2;
        int i4;
        int i5;
        boolean z;
        md mdVar;
        int i6;
        int i7;
        boolean zV;
        int i8;
        yd ydVar2;
        int i9;
        md mdVar2;
        md mdVar3;
        boolean z2;
        gq gqVar;
        to0 to0Var;
        int i10;
        int i11;
        int i12;
        boolean zV2;
        int i13;
        int i14;
        int[] iArr;
        int i15;
        int i16;
        boolean z3;
        Iterator it;
        boolean z4;
        mr0 mr0Var;
        yd ydVar3 = ydVar;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        int iMax3 = Math.max(0, getPaddingTop());
        int iMax4 = Math.max(0, getPaddingBottom());
        int i17 = iMax3 + iMax4;
        int paddingWidth = getPaddingWidth();
        md mdVar4 = this.t;
        mdVar4.b = iMax3;
        mdVar4.c = iMax4;
        mdVar4.d = paddingWidth;
        mdVar4.e = i17;
        mdVar4.f = i2;
        mdVar4.g = i3;
        int iMax5 = Math.max(0, getPaddingStart());
        int iMax6 = Math.max(0, getPaddingEnd());
        int i18 = 1;
        if (iMax5 <= 0 && iMax6 <= 0) {
            iMax5 = Math.max(0, getPaddingLeft());
        } else if ((getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection()) {
            iMax5 = iMax6;
        }
        int i19 = size - paddingWidth;
        int i20 = size2 - i17;
        int i21 = mdVar4.e;
        int i22 = mdVar4.d;
        int childCount = getChildCount();
        if (mode == Integer.MIN_VALUE) {
            if (childCount == 0) {
                iMax = Math.max(0, this.i);
            } else {
                iMax = i19;
            }
            i18 = 2;
        } else if (mode == 0) {
            if (childCount == 0) {
                iMax = Math.max(0, this.i);
            } else {
                iMax = 0;
            }
            i18 = 2;
        } else if (mode != 1073741824) {
            iMax = 0;
        } else {
            iMax = Math.min(this.k - i22, i19);
            i18 = 1;
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (childCount == 0) {
                iMax2 = Math.max(0, this.j);
            } else {
                iMax2 = i20;
            }
            i4 = 2;
        } else if (mode2 != 0) {
            iMax2 = mode2 != 1073741824 ? 0 : Math.min(this.l - i21, i20);
            i4 = 1;
        } else {
            if (childCount == 0) {
                iMax2 = Math.max(0, this.j);
            } else {
                iMax2 = 0;
            }
            i4 = 2;
        }
        int iR = ydVar.r();
        pg pgVar = ydVar3.s0;
        int i23 = iMax;
        if (i23 != iR || iMax2 != ydVar.l()) {
            pgVar.c = true;
        }
        ydVar3.Y = 0;
        ydVar3.Z = 0;
        int i24 = this.k - i22;
        int[] iArr2 = ydVar3.C;
        iArr2[0] = i24;
        iArr2[1] = this.l - i21;
        ydVar3.b0 = 0;
        ydVar3.c0 = 0;
        ydVar3.N(i18);
        ydVar3.P(i23);
        ydVar3.O(i4);
        ydVar3.M(iMax2);
        int i25 = this.i - i22;
        if (i25 < 0) {
            ydVar3.b0 = 0;
        } else {
            ydVar3.b0 = i25;
        }
        int i26 = this.j - i21;
        if (i26 < 0) {
            ydVar3.c0 = 0;
        } else {
            ydVar3.c0 = i26;
        }
        ydVar3.x0 = iMax5;
        ydVar3.y0 = iMax3;
        z1 z1Var = ydVar3.r0;
        z1Var.getClass();
        md mdVar5 = ydVar3.u0;
        int size3 = ydVar3.q0.size();
        int iR2 = ydVar.r();
        int iL = ydVar.l();
        boolean zF = va0.F(i, 128);
        boolean z5 = zF || va0.F(i, 64);
        if (z5) {
            int i27 = 0;
            while (true) {
                if (i27 < size3) {
                    xd xdVar = (xd) ydVar3.q0.get(i27);
                    int[] iArr3 = xdVar.p0;
                    boolean z6 = (iArr3[0] == 3) && (iArr3[1] == 3) && xdVar.W > 0.0f;
                    if ((xdVar.y() && z6) || ((xdVar.z() && z6) || (xdVar instanceof ol) || xdVar.y() || xdVar.z())) {
                        i5 = 1073741824;
                        z5 = false;
                    } else {
                        i27++;
                    }
                } else {
                    i5 = 1073741824;
                }
            }
        } else {
            i5 = 1073741824;
        }
        boolean z7 = ((mode == i5 && mode2 == i5) || zF) & z5;
        if (z7) {
            int iMin = Math.min(iArr2[0], i19);
            int iMin2 = Math.min(iArr2[1], i20);
            if (mode == 1073741824 && ydVar.r() != iMin) {
                ydVar3.P(iMin);
                ydVar3.s0.b = true;
            }
            if (mode2 == 1073741824 && ydVar.l() != iMin2) {
                ydVar3.M(iMin2);
                ydVar3.s0.b = true;
            }
            if (mode == 1073741824 && mode2 == 1073741824) {
                boolean z8 = zF & true;
                boolean z9 = pgVar.b;
                yd ydVar4 = pgVar.a;
                if (z9 || pgVar.c) {
                    for (xd xdVar2 : ydVar4.q0) {
                        xdVar2.i();
                        xdVar2.a = false;
                        xdVar2.d.n();
                        xdVar2.e.m();
                    }
                    i13 = 0;
                    ydVar4.i();
                    ydVar4.a = false;
                    ydVar4.d.n();
                    ydVar4.e.m();
                    pgVar.c = false;
                } else {
                    i13 = 0;
                }
                pgVar.b(pgVar.d);
                ydVar4.Y = i13;
                ydVar4.Z = i13;
                int iK = ydVar4.k(i13);
                int iK2 = ydVar4.k(1);
                if (pgVar.b) {
                    pgVar.c();
                }
                int iS = ydVar4.s();
                int iT = ydVar4.t();
                z = z7;
                ydVar4.d.h.d(iS);
                ydVar4.e.h.d(iT);
                pgVar.g();
                ArrayList<mr0> arrayList = pgVar.e;
                mdVar = mdVar5;
                if (iK == 2 || iK2 == 2) {
                    if (z8) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            if (!((mr0) it2.next()).k()) {
                                z8 = false;
                                break;
                            }
                        }
                    }
                    if (z8 && iK == 2) {
                        ydVar4.N(1);
                        ydVar4.P(pgVar.d(ydVar4, 0));
                        ydVar4.d.e.d(ydVar4.r());
                    }
                    if (z8 && iK2 == 2) {
                        i14 = 1;
                        ydVar4.O(1);
                        ydVar4.M(pgVar.d(ydVar4, 1));
                        ydVar4.e.e.d(ydVar4.l());
                    }
                    iArr = ydVar4.p0;
                    i6 = iL;
                    i15 = iArr[0];
                    if (i15 != i14 || i15 == 4) {
                        int iR3 = ydVar4.r() + iS;
                        ydVar4.d.i.d(iR3);
                        ydVar4.d.e.d(iR3 - iS);
                        pgVar.g();
                        i16 = iArr[1];
                        if (i16 != 1 || i16 == 4) {
                            int iL2 = ydVar4.l() + iT;
                            ydVar4.e.i.d(iL2);
                            ydVar4.e.e.d(iL2 - iT);
                        }
                        pgVar.g();
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    for (mr0 mr0Var2 : arrayList) {
                        if (mr0Var2.b == ydVar4 || mr0Var2.g) {
                            mr0Var2.e();
                        }
                    }
                    it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            z4 = true;
                            break;
                        }
                        mr0Var = (mr0) it.next();
                        if (!z3 || mr0Var.b != ydVar4) {
                            if (mr0Var.h.j || ((!mr0Var.i.j && !(mr0Var instanceof sp)) || (!mr0Var.e.j && !(mr0Var instanceof va) && !(mr0Var instanceof sp)))) {
                                z4 = false;
                                break;
                            }
                        }
                    }
                    ydVar4.N(iK);
                    ydVar4.O(iK2);
                    zV = z4;
                    i11 = 1073741824;
                    i7 = 2;
                } else {
                    iR2 = iR2;
                }
                i14 = 1;
                iArr = ydVar4.p0;
                i6 = iL;
                i15 = iArr[0];
                if (i15 != i14) {
                    int iR4 = ydVar4.r() + iS;
                    ydVar4.d.i.d(iR4);
                    ydVar4.d.e.d(iR4 - iS);
                    pgVar.g();
                    i16 = iArr[1];
                    if (i16 != 1) {
                        int iL3 = ydVar4.l() + iT;
                        ydVar4.e.i.d(iL3);
                        ydVar4.e.e.d(iL3 - iT);
                    } else {
                        int iL4 = ydVar4.l() + iT;
                        ydVar4.e.i.d(iL4);
                        ydVar4.e.e.d(iL4 - iT);
                    }
                    pgVar.g();
                    z3 = true;
                } else {
                    int iR5 = ydVar4.r() + iS;
                    ydVar4.d.i.d(iR5);
                    ydVar4.d.e.d(iR5 - iS);
                    pgVar.g();
                    i16 = iArr[1];
                    if (i16 != 1) {
                        int iL5 = ydVar4.l() + iT;
                        ydVar4.e.i.d(iL5);
                        ydVar4.e.e.d(iL5 - iT);
                    } else {
                        int iL6 = ydVar4.l() + iT;
                        ydVar4.e.i.d(iL6);
                        ydVar4.e.e.d(iL6 - iT);
                    }
                    pgVar.g();
                    z3 = true;
                }
                while (r8.hasNext()) {
                    if (mr0Var2.b == ydVar4) {
                    }
                    mr0Var2.e();
                }
                it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        z4 = true;
                        break;
                    }
                    mr0Var = (mr0) it.next();
                    if (!z3) {
                    }
                    if (mr0Var.h.j) {
                    }
                    z4 = false;
                    break;
                }
                ydVar4.N(iK);
                ydVar4.O(iK2);
                zV = z4;
                i11 = 1073741824;
                i7 = 2;
            } else {
                z = z7;
                mdVar = mdVar5;
                iR2 = iR2;
                i6 = iL;
                boolean z10 = pgVar.b;
                yd ydVar5 = pgVar.a;
                if (z10) {
                    for (xd xdVar3 : ydVar5.q0) {
                        xdVar3.i();
                        xdVar3.a = false;
                        gq gqVar2 = xdVar3.d;
                        gqVar2.e.j = false;
                        gqVar2.g = false;
                        gqVar2.n();
                        to0 to0Var2 = xdVar3.e;
                        to0Var2.e.j = false;
                        to0Var2.g = false;
                        to0Var2.m();
                    }
                    i10 = 0;
                    ydVar5.i();
                    ydVar5.a = false;
                    gq gqVar3 = ydVar5.d;
                    gqVar3.e.j = false;
                    gqVar3.g = false;
                    gqVar3.n();
                    to0 to0Var3 = ydVar5.e;
                    to0Var3.e.j = false;
                    to0Var3.g = false;
                    to0Var3.m();
                    pgVar.c();
                } else {
                    i10 = 0;
                }
                pgVar.b(pgVar.d);
                ydVar5.Y = i10;
                ydVar5.Z = i10;
                ydVar5.d.h.d(i10);
                ydVar5.e.h.d(i10);
                i11 = 1073741824;
                if (mode == 1073741824) {
                    i12 = 1;
                    zV2 = ydVar3.V(i10, zF) & true;
                    i7 = 1;
                } else {
                    i12 = 1;
                    zV2 = true;
                    i7 = 0;
                }
                if (mode2 == 1073741824) {
                    zV = zV2 & ydVar3.V(i12, zF);
                    i7++;
                } else {
                    zV = zV2;
                }
            }
            if (zV) {
                ydVar3.Q(mode == i11, mode2 == i11);
            }
        } else {
            z = z7;
            mdVar = mdVar5;
            iR2 = iR2;
            i6 = iL;
            i7 = 0;
            zV = false;
        }
        if (zV && i7 == 2) {
            return;
        }
        int i28 = ydVar3.D0;
        if (size3 > 0) {
            int size4 = ydVar3.q0.size();
            boolean zX = ydVar3.X(64);
            md mdVar6 = ydVar3.u0;
            for (int i29 = 0; i29 < size4; i29++) {
                xd xdVar4 = (xd) ydVar3.q0.get(i29);
                if (!(xdVar4 instanceof rp) && !(xdVar4 instanceof f8) && !xdVar4.F && (!zX || (gqVar = xdVar4.d) == null || (to0Var = xdVar4.e) == null || !gqVar.e.j || !to0Var.e.j)) {
                    int iK3 = xdVar4.k(0);
                    int iK4 = xdVar4.k(1);
                    boolean z11 = iK3 == 3 && xdVar4.r != 1 && iK4 == 3 && xdVar4.s != 1;
                    if (!z11 && ydVar3.X(1) && !(xdVar4 instanceof ol)) {
                        if (iK3 == 3 && xdVar4.r == 0 && iK4 != 3 && !xdVar4.y()) {
                            z11 = true;
                        }
                        if (iK4 == 3 && xdVar4.s == 0 && iK3 != 3 && !xdVar4.y()) {
                            z11 = true;
                        }
                        if (iK3 == 3 || iK4 == 3) {
                            if (xdVar4.W > 0.0f) {
                            }
                        }
                        if (z11) {
                            z1Var.u(0, xdVar4, mdVar6);
                        }
                    }
                    if (z11) {
                        z1Var.u(0, xdVar4, mdVar6);
                    }
                }
            }
            ConstraintLayout constraintLayout = mdVar6.a;
            int childCount2 = constraintLayout.getChildCount();
            for (int i30 = 0; i30 < childCount2; i30++) {
                constraintLayout.getChildAt(i30);
            }
            ArrayList arrayList2 = constraintLayout.g;
            int size5 = arrayList2.size();
            if (size5 > 0) {
                for (int i31 = 0; i31 < size5; i31++) {
                    ((jd) arrayList2.get(i31)).getClass();
                }
            }
        }
        z1Var.B(ydVar3);
        int size6 = ((ArrayList) z1Var.g).size();
        int i32 = iR2;
        int i33 = i6;
        if (size3 > 0) {
            z1Var.A(ydVar3, 0, i32, i33);
        }
        if (size6 > 0) {
            int[] iArr4 = ydVar3.p0;
            boolean z12 = iArr4[0] == 2;
            boolean z13 = iArr4[1] == 2;
            int iMax7 = Math.max(ydVar.r(), ((yd) z1Var.i).b0);
            int iMax8 = Math.max(ydVar.l(), ((yd) z1Var.i).c0);
            int i34 = 0;
            boolean z14 = false;
            while (i34 < size6) {
                xd xdVar5 = (xd) ((ArrayList) z1Var.g).get(i34);
                if (xdVar5 instanceof ol) {
                    int iR6 = xdVar5.r();
                    int iL7 = xdVar5.l();
                    mdVar3 = mdVar;
                    boolean zU = z14 | z1Var.u(1, xdVar5, mdVar3);
                    int iR7 = xdVar5.r();
                    boolean z15 = zU;
                    int iL8 = xdVar5.l();
                    if (iR7 != iR6) {
                        xdVar5.P(iR7);
                        if (z12 && xdVar5.s() + xdVar5.U > iMax7) {
                            iMax7 = Math.max(iMax7, xdVar5.j(4).e() + xdVar5.s() + xdVar5.U);
                        }
                        z15 = true;
                    }
                    if (iL8 != iL7) {
                        xdVar5.M(iL8);
                        if (z13 && xdVar5.t() + xdVar5.V > iMax8) {
                            iMax8 = Math.max(iMax8, xdVar5.j(5).e() + xdVar5.t() + xdVar5.V);
                        }
                        z2 = true;
                    } else {
                        z2 = z15;
                    }
                    z14 = ((ol) xdVar5).y0 | z2;
                } else {
                    mdVar3 = mdVar;
                }
                i34++;
                mdVar = mdVar3;
                i28 = i28;
            }
            i8 = i28;
            md mdVar7 = mdVar;
            int i35 = 0;
            while (true) {
                if (i35 < 2) {
                    boolean z16 = z14;
                    int i36 = 0;
                    while (i36 < size6) {
                        xd xdVar6 = (xd) ((ArrayList) z1Var.g).get(i36);
                        if (((xdVar6 instanceof bq) && !(xdVar6 instanceof ol)) || (xdVar6 instanceof rp) || xdVar6.g0 == 8 || ((z && xdVar6.d.e.j && xdVar6.e.e.j) || (xdVar6 instanceof ol))) {
                            mdVar2 = mdVar7;
                            i9 = size6;
                        } else {
                            int iR8 = xdVar6.r();
                            int iL9 = xdVar6.l();
                            i9 = size6;
                            int i37 = xdVar6.a0;
                            boolean zU2 = z1Var.u(i35 == 1 ? 2 : 1, xdVar6, mdVar7) | z16;
                            int iR9 = xdVar6.r();
                            mdVar2 = mdVar7;
                            int iL10 = xdVar6.l();
                            if (iR9 != iR8) {
                                xdVar6.P(iR9);
                                if (z12 && xdVar6.s() + xdVar6.U > iMax7) {
                                    iMax7 = Math.max(iMax7, xdVar6.j(4).e() + xdVar6.s() + xdVar6.U);
                                }
                                zU2 = true;
                            }
                            if (iL10 != iL9) {
                                xdVar6.M(iL10);
                                if (z13 && xdVar6.t() + xdVar6.V > iMax8) {
                                    iMax8 = Math.max(iMax8, xdVar6.j(5).e() + xdVar6.t() + xdVar6.V);
                                }
                                zU2 = true;
                            }
                            z16 = (!xdVar6.E || i37 == xdVar6.a0) ? zU2 : true;
                        }
                        i36++;
                        size6 = i9;
                        mdVar7 = mdVar2;
                    }
                    md mdVar8 = mdVar7;
                    int i38 = size6;
                    if (!z16) {
                        ydVar2 = ydVar;
                        break;
                    }
                    i35++;
                    z1Var.A(ydVar, i35, i32, i33);
                    ydVar3 = ydVar;
                    size6 = i38;
                    mdVar7 = mdVar8;
                    z14 = false;
                }
            }
            ydVar2.D0 = i8;
            st.q = ydVar2.X(512);
        }
        i8 = i28;
        ydVar2 = ydVar3;
        ydVar2.D0 = i8;
        st.q = ydVar2.X(512);
    }

    public final void l(String str, Integer num) {
        if ((str instanceof String) && (num instanceof Integer)) {
            if (this.r == null) {
                this.r = new HashMap();
            }
            int iIndexOf = str.indexOf("/");
            if (iIndexOf != -1) {
                str = str.substring(iIndexOf + 1);
            }
            this.r.put(str, Integer.valueOf(num.intValue()));
        }
    }

    public final void m(xd xdVar, ld ldVar, SparseArray sparseArray, int i, int i2) {
        View view = (View) this.f.get(i);
        xd xdVar2 = (xd) sparseArray.get(i);
        if (xdVar2 == null || view == null || !(view.getLayoutParams() instanceof ld)) {
            return;
        }
        ldVar.c0 = true;
        if (i2 == 6) {
            ld ldVar2 = (ld) view.getLayoutParams();
            ldVar2.c0 = true;
            ldVar2.p0.E = true;
        }
        xdVar.j(6).b(xdVar2.j(i2), ldVar.D, ldVar.C, true);
        xdVar.E = true;
        xdVar.j(3).j();
        xdVar.j(5).j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            ld ldVar = (ld) childAt.getLayoutParams();
            xd xdVar = ldVar.p0;
            if (childAt.getVisibility() != 8 || ldVar.d0 || ldVar.e0 || zIsInEditMode) {
                int iS = xdVar.s();
                int iT = xdVar.t();
                childAt.layout(iS, iT, xdVar.r() + iS, xdVar.l() + iT);
            }
        }
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                ((jd) arrayList.get(i6)).getClass();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:192:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:193:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:196:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:270:0x04da  */
    /* JADX WARN: Code duplicated, block: B:95:0x0198  */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        xd xdVar;
        int i5;
        int i6;
        int i7;
        xd xdVar2;
        int i8;
        int i9;
        int i10;
        xd xdVar3;
        int i11;
        int i12;
        int i13;
        int i14;
        xd xdVar4;
        int i15;
        int i16;
        int i17;
        int i18;
        ld ldVar;
        xd xdVar5;
        int i19;
        int i20;
        xd xdVar6;
        ld ldVar2;
        int i21;
        int i22;
        xd xdVar7;
        float f;
        int i23;
        int i24;
        int i25;
        float fAbs;
        int i26;
        ArrayList arrayList;
        xd xdVar8;
        ConstraintLayout constraintLayout = this;
        boolean z2 = constraintLayout.m;
        constraintLayout.m = z2;
        int i27 = 0;
        if (!z2) {
            int childCount = getChildCount();
            for (int i28 = 0; i28 < childCount; i28++) {
                if (constraintLayout.getChildAt(i28).isLayoutRequested()) {
                    constraintLayout.m = true;
                    break;
                }
            }
        }
        boolean z3 = (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
        yd ydVar = constraintLayout.h;
        ydVar.v0 = z3;
        if (constraintLayout.m) {
            constraintLayout.m = false;
            int childCount2 = getChildCount();
            int i29 = 0;
            while (true) {
                if (i29 >= childCount2) {
                    z = false;
                    break;
                } else {
                    if (constraintLayout.getChildAt(i29).isLayoutRequested()) {
                        z = true;
                        break;
                    }
                    i29++;
                }
            }
            if (z) {
                boolean zIsInEditMode = isInEditMode();
                int childCount3 = getChildCount();
                for (int i30 = 0; i30 < childCount3; i30++) {
                    xd xdVarH = constraintLayout.h(constraintLayout.getChildAt(i30));
                    if (xdVarH != null) {
                        xdVarH.D();
                    }
                }
                Object obj = null;
                if (zIsInEditMode) {
                    for (int i31 = 0; i31 < childCount3; i31++) {
                        View childAt = constraintLayout.getChildAt(i31);
                        try {
                            String resourceName = getResources().getResourceName(childAt.getId());
                            constraintLayout.l(resourceName, Integer.valueOf(childAt.getId()));
                            int iIndexOf = resourceName.indexOf(47);
                            if (iIndexOf != -1) {
                                resourceName = resourceName.substring(iIndexOf + 1);
                            }
                            int id = childAt.getId();
                            if (id != 0) {
                                View viewFindViewById = (View) constraintLayout.f.get(id);
                                if (viewFindViewById == null && (viewFindViewById = constraintLayout.findViewById(id)) != null && viewFindViewById != constraintLayout && viewFindViewById.getParent() == constraintLayout) {
                                    constraintLayout.onViewAdded(viewFindViewById);
                                }
                                xdVar8 = viewFindViewById == constraintLayout ? ydVar : viewFindViewById == null ? null : ((ld) viewFindViewById.getLayoutParams()).p0;
                            }
                            xdVar8.h0 = resourceName;
                        } catch (Resources.NotFoundException unused) {
                        }
                    }
                }
                if (constraintLayout.q != -1) {
                    for (int i32 = 0; i32 < childCount3; i32++) {
                        constraintLayout.getChildAt(i32).getId();
                    }
                }
                wd wdVar = constraintLayout.o;
                if (wdVar != null) {
                    wdVar.a(constraintLayout);
                }
                ydVar.q0.clear();
                ArrayList arrayList2 = constraintLayout.g;
                int size = arrayList2.size();
                if (size > 0) {
                    int i33 = 0;
                    while (i33 < size) {
                        jd jdVar = (jd) arrayList2.get(i33);
                        if (jdVar.isInEditMode()) {
                            jdVar.setIds(jdVar.j);
                        }
                        dq dqVar = jdVar.i;
                        if (dqVar == null) {
                            arrayList = arrayList2;
                        } else {
                            dqVar.r0 = i27;
                            Arrays.fill(dqVar.q0, obj);
                            int i34 = i27;
                            while (i34 < jdVar.g) {
                                int i35 = jdVar.f[i34];
                                View view = (View) constraintLayout.f.get(i35);
                                if (view == null) {
                                    Integer numValueOf = Integer.valueOf(i35);
                                    HashMap map = jdVar.l;
                                    String str = (String) map.get(numValueOf);
                                    int iF = jdVar.f(constraintLayout, str);
                                    if (iF != 0) {
                                        jdVar.f[i34] = iF;
                                        map.put(Integer.valueOf(iF), str);
                                        view = (View) constraintLayout.f.get(iF);
                                    }
                                }
                                if (view != null) {
                                    dq dqVar2 = jdVar.i;
                                    xd xdVarH2 = constraintLayout.h(view);
                                    dqVar2.getClass();
                                    if (xdVarH2 != dqVar2 && xdVarH2 != null) {
                                        int i36 = dqVar2.r0 + 1;
                                        xd[] xdVarArr = dqVar2.q0;
                                        if (i36 > xdVarArr.length) {
                                            dqVar2.q0 = (xd[]) Arrays.copyOf(xdVarArr, xdVarArr.length * 2);
                                        }
                                        xd[] xdVarArr2 = dqVar2.q0;
                                        int i37 = dqVar2.r0;
                                        xdVarArr2[i37] = xdVarH2;
                                        dqVar2.r0 = i37 + 1;
                                    }
                                }
                                i34++;
                                arrayList2 = arrayList2;
                            }
                            arrayList = arrayList2;
                            jdVar.i.a();
                        }
                        i33++;
                        arrayList2 = arrayList;
                        obj = null;
                        i27 = 0;
                    }
                }
                int i38 = 2;
                for (int i39 = 0; i39 < childCount3; i39++) {
                    constraintLayout.getChildAt(i39);
                }
                SparseArray sparseArray = constraintLayout.s;
                sparseArray.clear();
                sparseArray.put(0, ydVar);
                sparseArray.put(getId(), ydVar);
                for (int i40 = 0; i40 < childCount3; i40++) {
                    View childAt2 = constraintLayout.getChildAt(i40);
                    sparseArray.put(childAt2.getId(), constraintLayout.h(childAt2));
                }
                int i41 = 0;
                while (i41 < childCount3) {
                    View childAt3 = constraintLayout.getChildAt(i41);
                    xd xdVarH3 = constraintLayout.h(childAt3);
                    if (xdVarH3 == null) {
                        i19 = i38;
                        i3 = childCount3;
                    } else {
                        ld ldVar3 = (ld) childAt3.getLayoutParams();
                        ydVar.q0.add(xdVarH3);
                        xd xdVar9 = xdVarH3.T;
                        if (xdVar9 != null) {
                            ((kr0) xdVar9).q0.remove(xdVarH3);
                            xdVarH3.D();
                        }
                        xdVarH3.T = ydVar;
                        ldVar3.a();
                        xdVarH3.g0 = childAt3.getVisibility();
                        xdVarH3.f0 = childAt3;
                        if (childAt3 instanceof jd) {
                            ((jd) childAt3).h(xdVarH3, ydVar.v0);
                        }
                        if (ldVar3.d0) {
                            rp rpVar = (rp) xdVarH3;
                            int i42 = ldVar3.m0;
                            int i43 = ldVar3.n0;
                            float f2 = ldVar3.o0;
                            if (f2 != -1.0f) {
                                if (f2 > -1.0f) {
                                    rpVar.q0 = f2;
                                    rpVar.r0 = -1;
                                    rpVar.s0 = -1;
                                }
                            } else if (i42 != -1) {
                                if (i42 > -1) {
                                    rpVar.q0 = -1.0f;
                                    rpVar.r0 = i42;
                                    rpVar.s0 = -1;
                                }
                            } else if (i43 != -1 && i43 > -1) {
                                rpVar.q0 = -1.0f;
                                rpVar.r0 = -1;
                                rpVar.s0 = i43;
                            }
                            i19 = i38;
                            i3 = childCount3;
                        } else {
                            int i44 = ldVar3.f0;
                            int i45 = ldVar3.g0;
                            int i46 = ldVar3.h0;
                            int i47 = ldVar3.i0;
                            int i48 = ldVar3.j0;
                            i3 = childCount3;
                            int i49 = ldVar3.k0;
                            float f3 = ldVar3.l0;
                            int i50 = ldVar3.p;
                            if (i50 != -1) {
                                xd xdVar10 = (xd) sparseArray.get(i50);
                                if (xdVar10 != null) {
                                    float f4 = ldVar3.r;
                                    xdVarH3.w(7, xdVar10, 7, ldVar3.q, 0);
                                    xdVarH3.D = f4;
                                }
                                ldVar = ldVar3;
                                xdVar7 = xdVarH3;
                                i19 = 2;
                            } else {
                                if (i44 != -1) {
                                    xdVar = (xd) sparseArray.get(i44);
                                    if (xdVar != null) {
                                        i5 = ((ViewGroup.MarginLayoutParams) ldVar3).leftMargin;
                                        i7 = 2;
                                        i6 = 2;
                                        xdVarH3.w(i6, xdVar, i7, i5, i48);
                                    }
                                    i4 = -1;
                                } else {
                                    i4 = -1;
                                    if (i45 != -1) {
                                        xdVar = (xd) sparseArray.get(i45);
                                        if (xdVar != null) {
                                            i5 = ((ViewGroup.MarginLayoutParams) ldVar3).leftMargin;
                                            i6 = 2;
                                            i7 = 4;
                                            xdVarH3.w(i6, xdVar, i7, i5, i48);
                                        }
                                        i4 = -1;
                                    }
                                }
                                if (i46 != i4) {
                                    xdVar2 = (xd) sparseArray.get(i46);
                                    if (xdVar2 != null) {
                                        i8 = ((ViewGroup.MarginLayoutParams) ldVar3).rightMargin;
                                        i10 = 4;
                                        i9 = 2;
                                        xdVarH3.w(i10, xdVar2, i9, i8, i49);
                                    }
                                } else if (i47 != i4 && (xdVar2 = (xd) sparseArray.get(i47)) != null) {
                                    i8 = ((ViewGroup.MarginLayoutParams) ldVar3).rightMargin;
                                    i9 = 4;
                                    i10 = 4;
                                    xdVarH3.w(i10, xdVar2, i9, i8, i49);
                                }
                                int i51 = ldVar3.i;
                                if (i51 != -1) {
                                    xdVar3 = (xd) sparseArray.get(i51);
                                    if (xdVar3 != null) {
                                        i11 = ((ViewGroup.MarginLayoutParams) ldVar3).topMargin;
                                        i12 = ldVar3.f29x;
                                        i14 = 3;
                                        i13 = 3;
                                        xdVarH3.w(i13, xdVar3, i14, i11, i12);
                                    }
                                } else {
                                    int i52 = ldVar3.j;
                                    if (i52 != -1 && (xdVar3 = (xd) sparseArray.get(i52)) != null) {
                                        i11 = ((ViewGroup.MarginLayoutParams) ldVar3).topMargin;
                                        i12 = ldVar3.f29x;
                                        i13 = 3;
                                        i14 = 5;
                                        xdVarH3.w(i13, xdVar3, i14, i11, i12);
                                    }
                                }
                                int i53 = ldVar3.k;
                                if (i53 != -1) {
                                    xdVar4 = (xd) sparseArray.get(i53);
                                    if (xdVar4 != null) {
                                        i15 = ((ViewGroup.MarginLayoutParams) ldVar3).bottomMargin;
                                        i16 = ldVar3.z;
                                        i18 = 5;
                                        i17 = 3;
                                        xdVarH3.w(i18, xdVar4, i17, i15, i16);
                                    }
                                } else {
                                    int i54 = ldVar3.l;
                                    if (i54 != -1 && (xdVar4 = (xd) sparseArray.get(i54)) != null) {
                                        i15 = ((ViewGroup.MarginLayoutParams) ldVar3).bottomMargin;
                                        i16 = ldVar3.z;
                                        i17 = 5;
                                        i18 = 5;
                                        xdVarH3.w(i18, xdVar4, i17, i15, i16);
                                    }
                                }
                                int i55 = ldVar3.m;
                                if (i55 != -1) {
                                    i22 = 6;
                                    xdVar6 = xdVarH3;
                                    ldVar2 = ldVar3;
                                    ldVar = ldVar3;
                                    i20 = i55;
                                    xdVar5 = xdVarH3;
                                    i19 = 2;
                                } else {
                                    ldVar = ldVar3;
                                    xdVar5 = xdVarH3;
                                    i19 = 2;
                                    i20 = ldVar.n;
                                    if (i20 != -1) {
                                        xdVar6 = xdVar5;
                                        ldVar2 = ldVar;
                                        i22 = 3;
                                    } else {
                                        i20 = ldVar.o;
                                        if (i20 != -1) {
                                            this = this;
                                            xdVar6 = xdVar5;
                                            ldVar2 = ldVar;
                                            sparseArray = sparseArray;
                                            i21 = 5;
                                            this.m(xdVar6, ldVar2, sparseArray, i20, i21);
                                        }
                                    }
                                    if (f3 >= 0.0f) {
                                        xdVar7 = xdVar5;
                                        xdVar7.d0 = f3;
                                    } else {
                                        xdVar7 = xdVar5;
                                    }
                                    f = ldVar.F;
                                    if (f >= 0.0f) {
                                        xdVar7.e0 = f;
                                    }
                                }
                                i21 = i22;
                                this.m(xdVar6, ldVar2, sparseArray, i20, i21);
                                if (f3 >= 0.0f) {
                                    xdVar7 = xdVar5;
                                    xdVar7.d0 = f3;
                                } else {
                                    xdVar7 = xdVar5;
                                }
                                f = ldVar.F;
                                if (f >= 0.0f) {
                                    xdVar7.e0 = f;
                                }
                            }
                            if (zIsInEditMode && ((i26 = ldVar.T) != -1 || ldVar.U != -1)) {
                                int i56 = ldVar.U;
                                xdVar7.Y = i26;
                                xdVar7.Z = i56;
                            }
                            if (ldVar.a0) {
                                xdVar7.N(1);
                                xdVar7.P(((ViewGroup.MarginLayoutParams) ldVar).width);
                                if (((ViewGroup.MarginLayoutParams) ldVar).width == -2) {
                                    xdVar7.N(i19);
                                }
                            } else if (((ViewGroup.MarginLayoutParams) ldVar).width == -1) {
                                if (ldVar.W) {
                                    xdVar7.N(3);
                                } else {
                                    xdVar7.N(4);
                                }
                                xdVar7.j(2).g = ((ViewGroup.MarginLayoutParams) ldVar).leftMargin;
                                xdVar7.j(4).g = ((ViewGroup.MarginLayoutParams) ldVar).rightMargin;
                            } else {
                                xdVar7.N(3);
                                xdVar7.P(0);
                            }
                            if (ldVar.b0) {
                                i23 = -1;
                                xdVar7.O(1);
                                xdVar7.M(((ViewGroup.MarginLayoutParams) ldVar).height);
                                if (((ViewGroup.MarginLayoutParams) ldVar).height == -2) {
                                    xdVar7.O(i19);
                                }
                            } else {
                                i23 = -1;
                                if (((ViewGroup.MarginLayoutParams) ldVar).height == -1) {
                                    if (ldVar.X) {
                                        xdVar7.O(3);
                                    } else {
                                        xdVar7.O(4);
                                    }
                                    xdVar7.j(3).g = ((ViewGroup.MarginLayoutParams) ldVar).topMargin;
                                    xdVar7.j(5).g = ((ViewGroup.MarginLayoutParams) ldVar).bottomMargin;
                                } else {
                                    xdVar7.O(3);
                                    xdVar7.M(0);
                                }
                            }
                            String str2 = ldVar.G;
                            if (str2 == null || str2.length() == 0) {
                                xdVar7.W = 0.0f;
                            } else {
                                int length = str2.length();
                                int iIndexOf2 = str2.indexOf(44);
                                if (iIndexOf2 <= 0 || iIndexOf2 >= length - 1) {
                                    i24 = i23;
                                    i25 = 0;
                                } else {
                                    String strSubstring = str2.substring(0, iIndexOf2);
                                    i24 = strSubstring.equalsIgnoreCase("W") ? 0 : strSubstring.equalsIgnoreCase("H") ? 1 : i23;
                                    i25 = iIndexOf2 + 1;
                                }
                                int iIndexOf3 = str2.indexOf(58);
                                if (iIndexOf3 < 0 || iIndexOf3 >= length - 1) {
                                    String strSubstring2 = str2.substring(i25);
                                    if (strSubstring2.length() > 0) {
                                        fAbs = Float.parseFloat(strSubstring2);
                                    } else {
                                        fAbs = 0.0f;
                                    }
                                } else {
                                    String strSubstring3 = str2.substring(i25, iIndexOf3);
                                    String strSubstring4 = str2.substring(iIndexOf3 + 1);
                                    if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                                        fAbs = 0.0f;
                                    } else {
                                        try {
                                            float f5 = Float.parseFloat(strSubstring3);
                                            float f6 = Float.parseFloat(strSubstring4);
                                            if (f5 <= 0.0f || f6 <= 0.0f) {
                                                fAbs = 0.0f;
                                            } else {
                                                fAbs = i24 == 1 ? Math.abs(f6 / f5) : Math.abs(f5 / f6);
                                            }
                                        } catch (NumberFormatException unused2) {
                                        }
                                    }
                                }
                                if (fAbs > 0.0f) {
                                    xdVar7.W = fAbs;
                                    xdVar7.X = i24;
                                }
                            }
                            float f7 = ldVar.H;
                            float[] fArr = xdVar7.k0;
                            fArr[0] = f7;
                            fArr[1] = ldVar.I;
                            xdVar7.i0 = ldVar.J;
                            xdVar7.j0 = ldVar.K;
                            int i57 = ldVar.Z;
                            if (i57 >= 0 && i57 <= 3) {
                                xdVar7.q = i57;
                            }
                            int i58 = ldVar.L;
                            int i59 = ldVar.N;
                            int i60 = ldVar.P;
                            float f8 = ldVar.R;
                            xdVar7.r = i58;
                            xdVar7.u = i59;
                            if (i60 == Integer.MAX_VALUE) {
                                i60 = 0;
                            }
                            xdVar7.v = i60;
                            xdVar7.w = f8;
                            if (f8 > 0.0f && f8 < 1.0f && i58 == 0) {
                                xdVar7.r = i19;
                            }
                            int i61 = ldVar.M;
                            int i62 = ldVar.O;
                            int i63 = ldVar.Q;
                            float f9 = ldVar.S;
                            xdVar7.s = i61;
                            xdVar7.f59x = i62;
                            if (i63 == Integer.MAX_VALUE) {
                                i63 = 0;
                            }
                            xdVar7.y = i63;
                            xdVar7.z = f9;
                            if (f9 > 0.0f && f9 < 1.0f && i61 == 0) {
                                xdVar7.s = i19;
                            }
                        }
                    }
                    i41++;
                    i38 = i19;
                    childCount3 = i3;
                    constraintLayout = this;
                }
            }
            if (z) {
                ydVar.r0.B(ydVar);
            }
        }
        ydVar.w0.getClass();
        k(ydVar, this.n, i, i2);
        int iR = ydVar.r();
        int iL = ydVar.l();
        boolean z4 = ydVar.E0;
        boolean z5 = ydVar.F0;
        md mdVar = this.t;
        int i64 = mdVar.e;
        int iResolveSizeAndState = View.resolveSizeAndState(iR + mdVar.d, i, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(iL + i64, i2, 0) & 16777215;
        int iMin = Math.min(this.k, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.l, iResolveSizeAndState2);
        if (z4) {
            iMin |= 16777216;
        }
        if (z5) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        xd xdVarH = h(view);
        if ((view instanceof qp) && !(xdVarH instanceof rp)) {
            ld ldVar = (ld) view.getLayoutParams();
            rp rpVar = new rp();
            ldVar.p0 = rpVar;
            ldVar.d0 = true;
            rpVar.T(ldVar.V);
        }
        if (view instanceof jd) {
            jd jdVar = (jd) view;
            jdVar.i();
            ((ld) view.getLayoutParams()).e0 = true;
            ArrayList arrayList = this.g;
            if (!arrayList.contains(jdVar)) {
                arrayList.add(jdVar);
            }
        }
        this.f.put(view.getId(), view);
        this.m = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f.remove(view.getId());
        xd xdVarH = h(view);
        this.h.q0.remove(xdVarH);
        xdVarH.D();
        this.g.remove(view);
        this.m = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.m = true;
        super.requestLayout();
    }

    public void setConstraintSet(wd wdVar) {
        this.o = wdVar;
    }

    @Override // android.view.View
    public void setId(int i) {
        int id = getId();
        SparseArray sparseArray = this.f;
        sparseArray.remove(id);
        super.setId(i);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i == this.l) {
            return;
        }
        this.l = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.k) {
            return;
        }
        this.k = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.j) {
            return;
        }
        this.j = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.i) {
            return;
        }
        this.i = i;
        requestLayout();
    }

    public void setOnConstraintsChanged(zd zdVar) {
        pd pdVar = this.p;
        if (pdVar != null) {
            pdVar.getClass();
        }
    }

    public void setOptimizationLevel(int i) {
        this.n = i;
        yd ydVar = this.h;
        ydVar.D0 = i;
        st.q = ydVar.X(512);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f = new SparseArray();
        this.g = new ArrayList(4);
        this.h = new yd();
        this.i = 0;
        this.j = 0;
        this.k = Integer.MAX_VALUE;
        this.l = Integer.MAX_VALUE;
        this.m = true;
        this.n = 257;
        this.o = null;
        this.p = null;
        this.q = -1;
        this.r = new HashMap();
        this.s = new SparseArray();
        this.t = new md(this, this);
        i(attributeSet, i);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        ld ldVar = new ld(layoutParams);
        ldVar.a = -1;
        ldVar.b = -1;
        ldVar.c = -1.0f;
        ldVar.d = true;
        ldVar.e = -1;
        ldVar.f = -1;
        ldVar.g = -1;
        ldVar.h = -1;
        ldVar.i = -1;
        ldVar.j = -1;
        ldVar.k = -1;
        ldVar.l = -1;
        ldVar.m = -1;
        ldVar.n = -1;
        ldVar.o = -1;
        ldVar.p = -1;
        ldVar.q = 0;
        ldVar.r = 0.0f;
        ldVar.s = -1;
        ldVar.t = -1;
        ldVar.u = -1;
        ldVar.v = -1;
        ldVar.w = Integer.MIN_VALUE;
        ldVar.f29x = Integer.MIN_VALUE;
        ldVar.y = Integer.MIN_VALUE;
        ldVar.z = Integer.MIN_VALUE;
        ldVar.A = Integer.MIN_VALUE;
        ldVar.B = Integer.MIN_VALUE;
        ldVar.C = Integer.MIN_VALUE;
        ldVar.D = 0;
        ldVar.E = 0.5f;
        ldVar.F = 0.5f;
        ldVar.G = null;
        ldVar.H = -1.0f;
        ldVar.I = -1.0f;
        ldVar.J = 0;
        ldVar.K = 0;
        ldVar.L = 0;
        ldVar.M = 0;
        ldVar.N = 0;
        ldVar.O = 0;
        ldVar.P = 0;
        ldVar.Q = 0;
        ldVar.R = 1.0f;
        ldVar.S = 1.0f;
        ldVar.T = -1;
        ldVar.U = -1;
        ldVar.V = -1;
        ldVar.W = false;
        ldVar.X = false;
        ldVar.Y = null;
        ldVar.Z = 0;
        ldVar.a0 = true;
        ldVar.b0 = true;
        ldVar.c0 = false;
        ldVar.d0 = false;
        ldVar.e0 = false;
        ldVar.f0 = -1;
        ldVar.g0 = -1;
        ldVar.h0 = -1;
        ldVar.i0 = -1;
        ldVar.j0 = Integer.MIN_VALUE;
        ldVar.k0 = Integer.MIN_VALUE;
        ldVar.l0 = 0.5f;
        ldVar.p0 = new xd();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) ldVar).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) ldVar).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) ldVar).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) ldVar).bottomMargin = marginLayoutParams.bottomMargin;
            ldVar.setMarginStart(marginLayoutParams.getMarginStart());
            ldVar.setMarginEnd(marginLayoutParams.getMarginEnd());
        }
        if (layoutParams instanceof ld) {
            ld ldVar2 = (ld) layoutParams;
            ldVar.a = ldVar2.a;
            ldVar.b = ldVar2.b;
            ldVar.c = ldVar2.c;
            ldVar.d = ldVar2.d;
            ldVar.e = ldVar2.e;
            ldVar.f = ldVar2.f;
            ldVar.g = ldVar2.g;
            ldVar.h = ldVar2.h;
            ldVar.i = ldVar2.i;
            ldVar.j = ldVar2.j;
            ldVar.k = ldVar2.k;
            ldVar.l = ldVar2.l;
            ldVar.m = ldVar2.m;
            ldVar.n = ldVar2.n;
            ldVar.o = ldVar2.o;
            ldVar.p = ldVar2.p;
            ldVar.q = ldVar2.q;
            ldVar.r = ldVar2.r;
            ldVar.s = ldVar2.s;
            ldVar.t = ldVar2.t;
            ldVar.u = ldVar2.u;
            ldVar.v = ldVar2.v;
            ldVar.w = ldVar2.w;
            ldVar.f29x = ldVar2.f29x;
            ldVar.y = ldVar2.y;
            ldVar.z = ldVar2.z;
            ldVar.A = ldVar2.A;
            ldVar.B = ldVar2.B;
            ldVar.C = ldVar2.C;
            ldVar.D = ldVar2.D;
            ldVar.E = ldVar2.E;
            ldVar.F = ldVar2.F;
            ldVar.G = ldVar2.G;
            ldVar.H = ldVar2.H;
            ldVar.I = ldVar2.I;
            ldVar.J = ldVar2.J;
            ldVar.K = ldVar2.K;
            ldVar.W = ldVar2.W;
            ldVar.X = ldVar2.X;
            ldVar.L = ldVar2.L;
            ldVar.M = ldVar2.M;
            ldVar.N = ldVar2.N;
            ldVar.P = ldVar2.P;
            ldVar.O = ldVar2.O;
            ldVar.Q = ldVar2.Q;
            ldVar.R = ldVar2.R;
            ldVar.S = ldVar2.S;
            ldVar.T = ldVar2.T;
            ldVar.U = ldVar2.U;
            ldVar.V = ldVar2.V;
            ldVar.a0 = ldVar2.a0;
            ldVar.b0 = ldVar2.b0;
            ldVar.c0 = ldVar2.c0;
            ldVar.d0 = ldVar2.d0;
            ldVar.f0 = ldVar2.f0;
            ldVar.g0 = ldVar2.g0;
            ldVar.h0 = ldVar2.h0;
            ldVar.i0 = ldVar2.i0;
            ldVar.j0 = ldVar2.j0;
            ldVar.k0 = ldVar2.k0;
            ldVar.l0 = ldVar2.l0;
            ldVar.Y = ldVar2.Y;
            ldVar.Z = ldVar2.Z;
            ldVar.p0 = ldVar2.p0;
        }
        return ldVar;
    }
}
