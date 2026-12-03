package com.google.android.material.carousel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.fastclicker.R;
import com.google.android.material.carousel.CarouselLayoutManager;
import java.util.List;
import x.ea0;
import x.ia;
import x.ia0;
import x.iz;
import x.ja;
import x.ja0;
import x.ka;
import x.m3;
import x.m70;
import x.ma;
import x.r30;
import x.th0;
import x.ts;
import x.x90;
import x.y90;
import x.z4;

/* JADX INFO: loaded from: classes.dex */
public class CarouselLayoutManager extends x90 implements ia0 {
    public final ma p;
    public ka q;
    public final ia r;

    /* JADX WARN: Type inference failed for: r1v1, types: [x.ia] */
    public CarouselLayoutManager() {
        iz izVar = new iz();
        new ja();
        final int i = 0;
        this.r = new View.OnLayoutChangeListener(this) { // from class: x.ia
            public final /* synthetic */ CarouselLayoutManager b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                int i10 = i;
                CarouselLayoutManager carouselLayoutManager = this.b;
                switch (i10) {
                    case 0:
                        carouselLayoutManager.getClass();
                        if (i2 != i6 || i3 != i7 || i4 != i8 || i5 != i9) {
                            view.post(new kc(8, carouselLayoutManager));
                        }
                        break;
                    default:
                        carouselLayoutManager.getClass();
                        if (i2 != i6 || i3 != i7 || i4 != i8 || i5 != i9) {
                            view.post(new kc(8, carouselLayoutManager));
                        }
                        break;
                }
            }
        };
        this.p = izVar;
        l0();
        H0(0);
    }

    public static float C0(float f, z4 z4Var) {
        ts tsVar = (ts) z4Var.g;
        tsVar.getClass();
        ts tsVar2 = (ts) z4Var.h;
        tsVar2.getClass();
        tsVar.getClass();
        tsVar2.getClass();
        return m3.b(0.0f, 0.0f, 0.0f, 0.0f, f);
    }

    public static z4 D0(float f, List list, boolean z) {
        float f2 = Float.MAX_VALUE;
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        float f3 = -3.4028235E38f;
        float f4 = Float.MAX_VALUE;
        float f5 = Float.MAX_VALUE;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((ts) list.get(i5)).getClass();
            float fAbs = Math.abs(0.0f - f);
            if (0.0f <= f && fAbs <= f2) {
                i = i5;
                f2 = fAbs;
            }
            if (0.0f > f && fAbs <= f4) {
                i3 = i5;
                f4 = fAbs;
            }
            if (0.0f <= f5) {
                i2 = i5;
                f5 = 0.0f;
            }
            if (0.0f > f3) {
                i4 = i5;
                f3 = 0.0f;
            }
        }
        if (i == -1) {
            i = i2;
        }
        if (i3 == -1) {
            i3 = i4;
        }
        return new z4((ts) list.get(i), (ts) list.get(i3));
    }

    public final void A0(int i) {
        ka kaVar = this.q;
        int i2 = kaVar.b;
        CarouselLayoutManager carouselLayoutManager = kaVar.c;
        switch (i2) {
            case 0:
                switch (i2) {
                    case 0:
                        break;
                    default:
                        carouselLayoutManager.G();
                        break;
                }
                break;
            default:
                boolean zF0 = carouselLayoutManager.F0();
                int i3 = kaVar.b;
                if (!zF0) {
                    switch (i3) {
                        case 0:
                            carouselLayoutManager.E();
                    }
                } else {
                    switch (i3) {
                        case 0:
                            carouselLayoutManager.F();
                    }
                }
                break;
        }
        throw null;
    }

    public final int B0() {
        return E0() ? this.n : this.o;
    }

    public final boolean E0() {
        return this.q.a == 0;
    }

    public final boolean F0() {
        return E0() && C() == 1;
    }

    public final void G0() {
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    public final void H0(int i) {
        ka kaVar;
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException(th0.f("invalid orientation:", i));
        }
        c(null);
        ka kaVar2 = this.q;
        if (kaVar2 == null || i != kaVar2.a) {
            if (i == 0) {
                kaVar = new ka(0, this, 1);
            } else {
                if (i != 1) {
                    throw new IllegalArgumentException("invalid orientation");
                }
                kaVar = new ka(1, this, 0);
            }
            this.q = kaVar;
            l0();
        }
    }

    @Override // x.x90
    public final boolean L() {
        return true;
    }

    @Override // x.x90
    public final void Q(RecyclerView recyclerView) {
        ma maVar = this.p;
        Context context = recyclerView.getContext();
        float dimension = maVar.a;
        if (dimension <= 0.0f) {
            dimension = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_min);
        }
        maVar.a = dimension;
        float dimension2 = maVar.b;
        if (dimension2 <= 0.0f) {
            dimension2 = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_max);
        }
        maVar.b = dimension2;
        l0();
        recyclerView.addOnLayoutChangeListener(this.r);
    }

    @Override // x.x90
    public final void R(RecyclerView recyclerView) {
        recyclerView.removeOnLayoutChangeListener(this.r);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0025  */
    /* JADX WARN: Code duplicated, block: B:29:0x003e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0040  */
    @Override // x.x90
    public final View S(View view, int i, ea0 ea0Var, ja0 ja0Var) {
        byte b;
        if (v() == 0) {
            return null;
        }
        int i2 = this.q.a;
        if (i == 1) {
            b = -1;
        } else if (i == 2) {
            b = 1;
        } else if (i != 17) {
            if (i != 33) {
                if (i != 66) {
                    if (i == 130 && i2 == 1) {
                        b = 1;
                    } else {
                        b = -2147483648;
                    }
                } else if (i2 != 0) {
                    b = -2147483648;
                } else if (F0()) {
                    b = -1;
                } else {
                    b = 1;
                }
            } else if (i2 == 1) {
                b = -1;
            } else {
                b = -2147483648;
            }
        } else if (i2 != 0) {
            b = -2147483648;
        } else if (F0()) {
            b = 1;
        } else {
            b = -1;
        }
        if (b == -2147483648) {
            return null;
        }
        int iH = x90.H(view);
        if (b == -1) {
            if (iH == 0) {
                return null;
            }
            int iH2 = x90.H(u(0)) - 1;
            if (iH2 < 0 || iH2 >= B()) {
                return u(F0() ? v() - 1 : 0);
            }
            A0(iH2);
            ea0Var.d(iH2);
            G0();
            throw null;
        }
        if (iH == B() - 1) {
            return null;
        }
        int iH3 = x90.H(u(v() - 1)) + 1;
        if (iH3 < 0 || iH3 >= B()) {
            return u(F0() ? 0 : v() - 1);
        }
        A0(iH3);
        ea0Var.d(iH3);
        G0();
        throw null;
    }

    @Override // x.x90
    public final void T(AccessibilityEvent accessibilityEvent) {
        super.T(accessibilityEvent);
        if (v() > 0) {
            accessibilityEvent.setFromIndex(x90.H(u(0)));
            accessibilityEvent.setToIndex(x90.H(u(v() - 1)));
        }
    }

    @Override // x.x90
    public final void W(int i, int i2) {
        B();
    }

    @Override // x.x90
    public final void Z(int i, int i2) {
        B();
    }

    @Override // x.ia0
    public final PointF a(int i) {
        return null;
    }

    @Override // x.x90
    public final void b0(ea0 ea0Var, ja0 ja0Var) {
        if (ja0Var.b() <= 0 || B0() <= 0.0f) {
            g0(ea0Var);
            return;
        }
        F0();
        ea0Var.d(0);
        G0();
        throw null;
    }

    @Override // x.x90
    public final void c0(ja0 ja0Var) {
        if (v() == 0) {
            return;
        }
        x90.H(u(0));
    }

    @Override // x.x90
    public final boolean d() {
        return E0();
    }

    @Override // x.x90
    public final boolean e() {
        return !E0();
    }

    @Override // x.x90
    public final int j(ja0 ja0Var) {
        v();
        return 0;
    }

    @Override // x.x90
    public final int k(ja0 ja0Var) {
        return 0;
    }

    @Override // x.x90
    public final boolean k0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        return false;
    }

    @Override // x.x90
    public final int l(ja0 ja0Var) {
        return 0;
    }

    @Override // x.x90
    public final int m(ja0 ja0Var) {
        v();
        return 0;
    }

    @Override // x.x90
    public final int m0(int i, ea0 ea0Var, ja0 ja0Var) {
        if (!E0() || v() == 0 || i == 0) {
            return 0;
        }
        ea0Var.d(0);
        G0();
        throw null;
    }

    @Override // x.x90
    public final int n(ja0 ja0Var) {
        return 0;
    }

    @Override // x.x90
    public final void n0(int i) {
    }

    @Override // x.x90
    public final int o(ja0 ja0Var) {
        return 0;
    }

    @Override // x.x90
    public final int o0(int i, ea0 ea0Var, ja0 ja0Var) {
        if (!e() || v() == 0 || i == 0) {
            return 0;
        }
        ea0Var.d(0);
        G0();
        throw null;
    }

    @Override // x.x90
    public final y90 r() {
        return new y90(-2, -2);
    }

    @Override // x.x90
    public final void x0(RecyclerView recyclerView, int i) {
        r30 r30Var = new r30(this, recyclerView.getContext(), 1);
        r30Var.a = i;
        y0(r30Var);
    }

    @Override // x.x90
    public final void y(Rect rect, View view) {
        super.y(rect, view);
        rect.centerY();
        if (E0()) {
            rect.centerX();
        }
        throw null;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [x.ia] */
    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        new ja();
        final int i3 = 1;
        this.r = new View.OnLayoutChangeListener(this) { // from class: x.ia
            public final /* synthetic */ CarouselLayoutManager b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
                int i12 = i3;
                CarouselLayoutManager carouselLayoutManager = this.b;
                switch (i12) {
                    case 0:
                        carouselLayoutManager.getClass();
                        if (i4 != i8 || i5 != i9 || i6 != i10 || i7 != i11) {
                            view.post(new kc(8, carouselLayoutManager));
                        }
                        break;
                    default:
                        carouselLayoutManager.getClass();
                        if (i4 != i8 || i5 != i9 || i6 != i10 || i7 != i11) {
                            view.post(new kc(8, carouselLayoutManager));
                        }
                        break;
                }
            }
        };
        this.p = new iz();
        l0();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m70.d);
            typedArrayObtainStyledAttributes.getInt(0, 0);
            l0();
            H0(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
