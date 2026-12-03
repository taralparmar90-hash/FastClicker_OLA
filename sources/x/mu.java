package x;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class mu implements View.OnTouchListener {
    public static final int w = ViewConfiguration.getTapTimeout();
    public final u7 f;
    public final AccelerateInterpolator g;
    public final View h;
    public pc i;
    public final float[] j;
    public final float[] k;
    public final int l;
    public final int m;
    public final float[] n;
    public final float[] o;
    public final float[] p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public final ListView v;

    public mu(ListView listView) {
        u7 u7Var = new u7();
        u7Var.e = Long.MIN_VALUE;
        u7Var.g = -1L;
        u7Var.f = 0L;
        this.f = u7Var;
        this.g = new AccelerateInterpolator();
        this.j = new float[]{0.0f, 0.0f};
        this.k = new float[]{Float.MAX_VALUE, Float.MAX_VALUE};
        this.n = new float[]{0.0f, 0.0f};
        this.o = new float[]{0.0f, 0.0f};
        this.p = new float[]{Float.MAX_VALUE, Float.MAX_VALUE};
        this.h = listView;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float[] fArr = this.p;
        float f2 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr[0] = f2;
        fArr[1] = f2;
        float[] fArr2 = this.o;
        float f3 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr2[0] = f3;
        fArr2[1] = f3;
        this.l = 1;
        float[] fArr3 = this.k;
        fArr3[0] = Float.MAX_VALUE;
        fArr3[1] = Float.MAX_VALUE;
        float[] fArr4 = this.j;
        fArr4[0] = 0.2f;
        fArr4[1] = 0.2f;
        float[] fArr5 = this.n;
        fArr5[0] = 0.001f;
        fArr5[1] = 0.001f;
        this.m = w;
        u7Var.a = 500;
        u7Var.b = 500;
        this.v = listView;
    }

    public static float b(float f, float f2, float f3) {
        if (f > f3) {
            return f3;
        }
        return f < f2 ? f2 : f;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:16:0x0051  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public final float a(float f, float f2, float f3, int i) {
        float fB;
        float interpolation;
        float fB2 = b(this.j[i] * f2, 0.0f, this.k[i]);
        float fC = c(f2 - f, fB2) - c(f, fB2);
        AccelerateInterpolator accelerateInterpolator = this.g;
        if (fC >= 0.0f) {
            if (fC > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(fC);
            } else {
                fB = 0.0f;
            }
            if (fB == 0.0f) {
                return 0.0f;
            }
            float f4 = this.n[i];
            float f5 = this.o[i];
            float f6 = this.p[i];
            float f7 = f4 * f3;
            return fB > 0.0f ? b(fB * f7, f5, f6) : -b((-fB) * f7, f5, f6);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fC);
        fB = b(interpolation, -1.0f, 1.0f);
        if (fB == 0.0f) {
            return 0.0f;
        }
        float f8 = this.n[i];
        float f9 = this.o[i];
        float f10 = this.p[i];
        float f11 = f8 * f3;
        if (fB > 0.0f) {
        }
    }

    public final float c(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        int i = this.l;
        if (i != 0 && i != 1) {
            if (i == 2 && f < 0.0f) {
                return f / (-f2);
            }
            return 0.0f;
        }
        if (f >= f2) {
            return 0.0f;
        }
        if (f >= 0.0f) {
            return 1.0f - (f / f2);
        }
        return (this.t && i == 1) ? 1.0f : 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    public final boolean d(View view, MotionEvent motionEvent) {
        int i;
        if (!this.u) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                e();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    e();
                }
            }
            return false;
        }
        this.s = true;
        this.q = false;
        float x2 = motionEvent.getX();
        float width = view.getWidth();
        View view2 = this.h;
        float fA = a(x2, width, view2.getWidth(), 0);
        float fA2 = a(motionEvent.getY(), view.getHeight(), view2.getHeight(), 1);
        u7 u7Var = this.f;
        u7Var.c = fA;
        u7Var.d = fA2;
        if (!this.t && f()) {
            if (this.i == null) {
                this.i = new pc(5, this);
            }
            this.t = true;
            this.r = true;
            if (this.q || (i = this.m) <= 0) {
                this.i.run();
            } else {
                pc pcVar = this.i;
                long j = i;
                WeakHashMap weakHashMap = lp0.a;
                view2.postOnAnimationDelayed(pcVar, j);
            }
            this.q = true;
        }
        return false;
    }

    public final void e() {
        int i = 0;
        if (this.r) {
            this.t = false;
            return;
        }
        u7 u7Var = this.f;
        u7Var.getClass();
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i2 = (int) (jCurrentAnimationTimeMillis - u7Var.e);
        int i3 = u7Var.b;
        if (i2 > i3) {
            i = i3;
        } else if (i2 >= 0) {
            i = i2;
        }
        u7Var.i = i;
        u7Var.h = u7Var.a(jCurrentAnimationTimeMillis);
        u7Var.g = jCurrentAnimationTimeMillis;
    }

    public final boolean f() {
        ListView listView;
        int count;
        u7 u7Var = this.f;
        float f = u7Var.d;
        int iAbs = (int) (f / Math.abs(f));
        Math.abs(u7Var.c);
        if (iAbs == 0 || (count = (listView = this.v).getCount()) == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i = firstVisiblePosition + childCount;
        if (iAbs > 0) {
            if (i >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (iAbs >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public final /* bridge */ /* synthetic */ boolean onTouch(View view, MotionEvent motionEvent) {
        d(view, motionEvent);
        return false;
    }
}
