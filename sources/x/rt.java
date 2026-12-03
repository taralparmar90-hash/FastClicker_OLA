package x;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class rt {
    public int a = -1;
    public RecyclerView b;
    public x90 c;
    public boolean d;
    public boolean e;
    public View f;
    public final ha0 g;
    public final LinearInterpolator h;
    public final DecelerateInterpolator i;
    public PointF j;
    public final DisplayMetrics k;
    public boolean l;
    public float m;
    public int n;
    public int o;

    public rt(Context context) {
        ha0 ha0Var = new ha0();
        ha0Var.d = -1;
        ha0Var.f = false;
        ha0Var.a = 0;
        ha0Var.b = 0;
        ha0Var.c = Integer.MIN_VALUE;
        ha0Var.e = null;
        this.g = ha0Var;
        this.h = new LinearInterpolator();
        this.i = new DecelerateInterpolator();
        this.l = false;
        this.n = 0;
        this.o = 0;
        this.k = context.getResources().getDisplayMetrics();
    }

    public static int a(int i, int i2, int i3, int i4, int i5) {
        if (i5 == -1) {
            return i3 - i;
        }
        if (i5 != 0) {
            if (i5 == 1) {
                return i4 - i2;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i6 = i3 - i;
        if (i6 > 0) {
            return i6;
        }
        int i7 = i4 - i2;
        if (i7 < 0) {
            return i7;
        }
        return 0;
    }

    public int b(View view, int i) {
        x90 x90Var = this.c;
        if (x90Var == null || !x90Var.d()) {
            return 0;
        }
        y90 y90Var = (y90) view.getLayoutParams();
        return a((view.getLeft() - ((y90) view.getLayoutParams()).b.left) - ((ViewGroup.MarginLayoutParams) y90Var).leftMargin, view.getRight() + ((y90) view.getLayoutParams()).b.right + ((ViewGroup.MarginLayoutParams) y90Var).rightMargin, x90Var.E(), x90Var.n - x90Var.F(), i);
    }

    public int c(View view, int i) {
        x90 x90Var = this.c;
        if (x90Var == null || !x90Var.e()) {
            return 0;
        }
        y90 y90Var = (y90) view.getLayoutParams();
        return a((view.getTop() - ((y90) view.getLayoutParams()).b.top) - ((ViewGroup.MarginLayoutParams) y90Var).topMargin, view.getBottom() + ((y90) view.getLayoutParams()).b.bottom + ((ViewGroup.MarginLayoutParams) y90Var).bottomMargin, x90Var.G(), x90Var.o - x90Var.D(), i);
    }

    public float d(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int e(int i) {
        float fAbs = Math.abs(i);
        if (!this.l) {
            this.m = d(this.k);
            this.l = true;
        }
        return (int) Math.ceil(fAbs * this.m);
    }

    public PointF f(int i) {
        Object obj = this.c;
        if (obj instanceof ia0) {
            return ((ia0) obj).a(i);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f1  */
    public final void g(int i, int i2) {
        PointF pointFF;
        RecyclerView recyclerView = this.b;
        if (this.a == -1 || recyclerView == null) {
            i();
        }
        if (this.d && this.f == null && this.c != null && (pointFF = f(this.a)) != null) {
            float f = pointFF.x;
            if (f != 0.0f || pointFF.y != 0.0f) {
                recyclerView.Z((int) Math.signum(f), (int) Math.signum(pointFF.y), null);
            }
        }
        this.d = false;
        View view = this.f;
        ha0 ha0Var = this.g;
        if (view != null) {
            this.b.getClass();
            ma0 ma0VarI = RecyclerView.I(view);
            if ((ma0VarI != null ? ma0VarI.c() : -1) == this.a) {
                h(this.f, recyclerView.h0, ha0Var);
                ha0Var.a(recyclerView);
                i();
            } else {
                this.f = null;
            }
        }
        if (this.e) {
            ja0 ja0Var = recyclerView.h0;
            if (this.b.q.v() == 0) {
                i();
            } else {
                int i3 = this.n;
                int i4 = i3 - i;
                if (i3 * i4 <= 0) {
                    i4 = 0;
                }
                this.n = i4;
                int i5 = this.o;
                int i6 = i5 - i2;
                if (i5 * i6 <= 0) {
                    i6 = 0;
                }
                this.o = i6;
                if (i4 == 0 && i6 == 0) {
                    PointF pointFF2 = f(this.a);
                    if (pointFF2 != null) {
                        float f2 = pointFF2.x;
                        if (f2 == 0.0f && pointFF2.y == 0.0f) {
                            ha0Var.d = this.a;
                            i();
                        } else {
                            float f3 = pointFF2.y;
                            float fSqrt = (float) Math.sqrt((f3 * f3) + (f2 * f2));
                            float f4 = pointFF2.x / fSqrt;
                            pointFF2.x = f4;
                            float f5 = pointFF2.y / fSqrt;
                            pointFF2.y = f5;
                            this.j = pointFF2;
                            this.n = (int) (f4 * 10000.0f);
                            this.o = (int) (f5 * 10000.0f);
                            int iE = e(10000);
                            int i7 = (int) (this.n * 1.2f);
                            int i8 = (int) (this.o * 1.2f);
                            LinearInterpolator linearInterpolator = this.h;
                            ha0Var.a = i7;
                            ha0Var.b = i8;
                            ha0Var.c = (int) (iE * 1.2f);
                            ha0Var.e = linearInterpolator;
                            ha0Var.f = true;
                        }
                    } else {
                        ha0Var.d = this.a;
                        i();
                    }
                }
            }
            boolean z = ha0Var.d >= 0;
            ha0Var.a(recyclerView);
            if (z && this.e) {
                this.d = true;
                recyclerView.e0.a();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015  */
    public void h(View view, ja0 ja0Var, ha0 ha0Var) {
        int i;
        PointF pointF = this.j;
        int i2 = 0;
        if (pointF != null) {
            float f = pointF.x;
            if (f == 0.0f) {
                i = 0;
            } else {
                i = f > 0.0f ? 1 : -1;
            }
        } else {
            i = 0;
        }
        int iB = b(view, i);
        PointF pointF2 = this.j;
        if (pointF2 != null) {
            float f2 = pointF2.y;
            if (f2 != 0.0f) {
                i2 = f2 > 0.0f ? 1 : -1;
            }
        }
        int iC = c(view, i2);
        int iCeil = (int) Math.ceil(((double) e((int) Math.sqrt((iC * iC) + (iB * iB)))) / 0.3356d);
        if (iCeil > 0) {
            DecelerateInterpolator decelerateInterpolator = this.i;
            ha0Var.a = -iB;
            ha0Var.b = -iC;
            ha0Var.c = iCeil;
            ha0Var.e = decelerateInterpolator;
            ha0Var.f = true;
        }
    }

    public final void i() {
        if (this.e) {
            this.e = false;
            this.o = 0;
            this.n = 0;
            this.j = null;
            this.b.h0.a = -1;
            this.f = null;
            this.a = -1;
            this.d = false;
            x90 x90Var = this.c;
            if (x90Var.e == this) {
                x90Var.e = null;
            }
            this.c = null;
            this.b = null;
        }
    }
}
