package x;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class bc {
    public CharSequence A;
    public CharSequence B;
    public boolean C;
    public Bitmap E;
    public float F;
    public float G;
    public float H;
    public float I;
    public float J;
    public int K;
    public int[] L;
    public boolean M;
    public final TextPaint N;
    public final TextPaint O;
    public TimeInterpolator P;
    public TimeInterpolator Q;
    public float R;
    public float S;
    public float T;
    public ColorStateList U;
    public float V;
    public float W;
    public float X;
    public StaticLayout Y;
    public float Z;
    public final View a;
    public float a0;
    public float b;
    public float b0;
    public final Rect c;
    public CharSequence c0;
    public final Rect d;
    public final RectF e;
    public ColorStateList j;
    public ColorStateList k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public Typeface r;
    public Typeface s;
    public Typeface t;
    public Typeface u;
    public Typeface v;
    public Typeface w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Typeface f18x;
    public ba y;
    public int f = 16;
    public int g = 16;
    public float h = 15.0f;
    public float i = 15.0f;
    public final TextUtils.TruncateAt z = TextUtils.TruncateAt.END;
    public final boolean D = true;
    public final int d0 = 1;
    public final float e0 = 1.0f;
    public final int f0 = 1;

    public bc(View view) {
        this.a = view;
        TextPaint textPaint = new TextPaint(129);
        this.N = textPaint;
        this.O = new TextPaint(textPaint);
        this.d = new Rect();
        this.c = new Rect();
        this.e = new RectF();
        g(view.getContext().getResources().getConfiguration());
    }

    public static int a(float f, int i, int i2) {
        float f2 = 1.0f - f;
        return Color.argb(Math.round((Color.alpha(i2) * f) + (Color.alpha(i) * f2)), Math.round((Color.red(i2) * f) + (Color.red(i) * f2)), Math.round((Color.green(i2) * f) + (Color.green(i) * f2)), Math.round((Color.blue(i2) * f) + (Color.blue(i) * f2)));
    }

    public static float f(float f, float f2, float f3, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        return m3.a(f, f2, f3);
    }

    public final boolean b(CharSequence charSequence) {
        WeakHashMap weakHashMap = lp0.a;
        boolean z = this.a.getLayoutDirection() == 1;
        if (this.D) {
            return (z ? bk0.d : bk0.c).b(charSequence.length(), charSequence);
        }
        return z;
    }

    public final void c(float f, boolean z) {
        float f2;
        float f3;
        Typeface typeface;
        boolean z2;
        Layout.Alignment alignment;
        if (this.A == null) {
            return;
        }
        float fWidth = this.d.width();
        float fWidth2 = this.c.width();
        if (Math.abs(f - 1.0f) < 1.0E-5f) {
            f2 = this.i;
            f3 = this.V;
            this.F = 1.0f;
            typeface = this.r;
        } else {
            float f4 = this.h;
            float f5 = this.W;
            Typeface typeface2 = this.u;
            if (Math.abs(f - 0.0f) < 1.0E-5f) {
                this.F = 1.0f;
            } else {
                this.F = f(this.h, this.i, f, this.Q) / this.h;
            }
            float f6 = this.i / this.h;
            fWidth = (z || fWidth2 * f6 <= fWidth) ? fWidth2 : Math.min(fWidth / f6, fWidth2);
            f2 = f4;
            f3 = f5;
            typeface = typeface2;
        }
        TextPaint textPaint = this.N;
        if (fWidth > 0.0f) {
            boolean z3 = this.G != f2;
            boolean z4 = this.X != f3;
            boolean z5 = this.f18x != typeface;
            StaticLayout staticLayout = this.Y;
            boolean z6 = z3 || z4 || (staticLayout != null && (fWidth > ((float) staticLayout.getWidth()) ? 1 : (fWidth == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z5 || this.M;
            this.G = f2;
            this.X = f3;
            this.f18x = typeface;
            this.M = false;
            textPaint.setLinearText(this.F != 1.0f);
            z2 = z6;
        } else {
            z2 = false;
        }
        if (this.B == null || z2) {
            textPaint.setTextSize(this.G);
            textPaint.setTypeface(this.f18x);
            textPaint.setLetterSpacing(this.X);
            boolean zB = b(this.A);
            this.C = zB;
            int i = this.d0;
            if (i <= 1 || zB) {
                i = 1;
            }
            if (i == 1) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                int absoluteGravity = Gravity.getAbsoluteGravity(this.f, zB ? 1 : 0) & 7;
                if (absoluteGravity != 1) {
                    alignment = (absoluteGravity == 5 ? !this.C : this.C) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
                } else {
                    alignment = Layout.Alignment.ALIGN_CENTER;
                }
            }
            oi0 oi0Var = new oi0(this.A, textPaint, (int) fWidth);
            oi0Var.l = this.z;
            oi0Var.k = zB;
            oi0Var.e = alignment;
            oi0Var.j = false;
            oi0Var.f = i;
            float f7 = this.e0;
            oi0Var.g = 0.0f;
            oi0Var.h = f7;
            oi0Var.i = this.f0;
            StaticLayout staticLayoutA = oi0Var.a();
            staticLayoutA.getClass();
            this.Y = staticLayoutA;
            this.B = staticLayoutA.getText();
        }
    }

    public final float d() {
        TextPaint textPaint = this.O;
        textPaint.setTextSize(this.i);
        textPaint.setTypeface(this.r);
        textPaint.setLetterSpacing(this.V);
        return -textPaint.ascent();
    }

    public final int e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.L;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    public final void g(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.t;
            if (typeface != null) {
                this.s = oo0.A0(configuration, typeface);
            }
            Typeface typeface2 = this.w;
            if (typeface2 != null) {
                this.v = oo0.A0(configuration, typeface2);
            }
            Typeface typeface3 = this.s;
            if (typeface3 == null) {
                typeface3 = this.t;
            }
            this.r = typeface3;
            Typeface typeface4 = this.v;
            if (typeface4 == null) {
                typeface4 = this.w;
            }
            this.u = typeface4;
            h(true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00db  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:59:0x0101  */
    /* JADX WARN: Code duplicated, block: B:61:0x0106  */
    /* JADX WARN: Code duplicated, block: B:64:0x0112  */
    /* JADX WARN: Code duplicated, block: B:67:0x0192  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b1  */
    public final void h(boolean z) {
        float fCenterX;
        float f;
        float f2;
        StaticLayout staticLayout;
        float height;
        StaticLayout staticLayout2;
        CharSequence charSequence;
        float fMeasureText;
        StaticLayout staticLayout3;
        int i;
        Rect rect;
        float fDescent;
        int i2;
        float fCenterX2;
        float f3;
        Bitmap bitmap;
        float f4;
        rk rkVar;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        int iE;
        float f5;
        float f6;
        StaticLayout staticLayout4;
        View view = this.a;
        if ((view.getHeight() <= 0 || view.getWidth() <= 0) && !z) {
            return;
        }
        c(1.0f, z);
        CharSequence charSequence2 = this.B;
        TextPaint textPaint = this.N;
        if (charSequence2 != null && (staticLayout4 = this.Y) != null) {
            this.c0 = TextUtils.ellipsize(charSequence2, textPaint, staticLayout4.getWidth(), this.z);
        }
        CharSequence charSequence3 = this.c0;
        if (charSequence3 != null) {
            this.Z = textPaint.measureText(charSequence3, 0, charSequence3.length());
        } else {
            this.Z = 0.0f;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.g, this.C ? 1 : 0);
        int i3 = absoluteGravity & 112;
        Rect rect2 = this.d;
        if (i3 != 48) {
            this.m = i3 != 80 ? rect2.centerY() - ((textPaint.descent() - textPaint.ascent()) / 2.0f) : textPaint.ascent() + rect2.bottom;
        } else {
            this.m = rect2.top;
        }
        int i4 = absoluteGravity & 8388615;
        if (i4 != 1) {
            if (i4 != 5) {
                f2 = rect2.left;
            } else {
                fCenterX = rect2.right;
                f = this.Z;
            }
            this.o = f2;
            c(0.0f, z);
            staticLayout = this.Y;
            if (staticLayout != null) {
                height = staticLayout.getHeight();
            } else {
                height = 0.0f;
            }
            staticLayout2 = this.Y;
            if (staticLayout2 != null || this.d0 <= 1) {
                charSequence = this.B;
                if (charSequence != null) {
                    fMeasureText = textPaint.measureText(charSequence, 0, charSequence.length());
                } else {
                    fMeasureText = 0.0f;
                }
            } else {
                fMeasureText = staticLayout2.getWidth();
            }
            staticLayout3 = this.Y;
            if (staticLayout3 != null) {
                staticLayout3.getLineCount();
            }
            int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f, this.C ? 1 : 0);
            i = absoluteGravity2 & 112;
            rect = this.c;
            if (i != 48) {
                if (i != 80) {
                    this.l = rect.centerY() - (height / 2.0f);
                } else {
                    fDescent = textPaint.descent() + (rect.bottom - height);
                }
                i2 = absoluteGravity2 & 8388615;
                if (i2 != 1) {
                    if (i2 != 5) {
                        f3 = rect.left;
                    } else {
                        fCenterX2 = rect.right;
                    }
                    this.n = f3;
                    bitmap = this.E;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.E = null;
                    }
                    l(this.b);
                    f4 = this.b;
                    float f7 = f(rect.left, rect2.left, f4, this.P);
                    RectF rectF = this.e;
                    rectF.left = f7;
                    rectF.top = f(this.l, this.m, f4, this.P);
                    rectF.right = f(rect.right, rect2.right, f4, this.P);
                    rectF.bottom = f(rect.bottom, rect2.bottom, f4, this.P);
                    this.p = f(this.n, this.o, f4, this.P);
                    this.q = f(this.l, this.m, f4, this.P);
                    l(f4);
                    rkVar = m3.b;
                    this.a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f4, rkVar);
                    WeakHashMap weakHashMap = lp0.a;
                    view.postInvalidateOnAnimation();
                    this.b0 = f(1.0f, 0.0f, f4, rkVar);
                    view.postInvalidateOnAnimation();
                    colorStateList = this.k;
                    colorStateList2 = this.j;
                    if (colorStateList != colorStateList2) {
                        iE = a(f4, e(colorStateList2), e(this.k));
                    } else {
                        iE = e(colorStateList);
                    }
                    textPaint.setColor(iE);
                    f5 = this.V;
                    f6 = this.W;
                    if (f5 != f6) {
                        f5 = f(f6, f5, f4, rkVar);
                    }
                    textPaint.setLetterSpacing(f5);
                    this.H = f(0.0f, this.R, f4, null);
                    this.I = f(0.0f, this.S, f4, null);
                    this.J = f(0.0f, this.T, f4, null);
                    int iA = a(f4, e(null), e(this.U));
                    this.K = iA;
                    textPaint.setShadowLayer(this.H, this.I, this.J, iA);
                    view.postInvalidateOnAnimation();
                }
                fCenterX2 = rect.centerX();
                fMeasureText /= 2.0f;
                f3 = fCenterX2 - fMeasureText;
                this.n = f3;
                bitmap = this.E;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.E = null;
                }
                l(this.b);
                f4 = this.b;
                float f8 = f(rect.left, rect2.left, f4, this.P);
                RectF rectF2 = this.e;
                rectF2.left = f8;
                rectF2.top = f(this.l, this.m, f4, this.P);
                rectF2.right = f(rect.right, rect2.right, f4, this.P);
                rectF2.bottom = f(rect.bottom, rect2.bottom, f4, this.P);
                this.p = f(this.n, this.o, f4, this.P);
                this.q = f(this.l, this.m, f4, this.P);
                l(f4);
                rkVar = m3.b;
                this.a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f4, rkVar);
                WeakHashMap weakHashMap2 = lp0.a;
                view.postInvalidateOnAnimation();
                this.b0 = f(1.0f, 0.0f, f4, rkVar);
                view.postInvalidateOnAnimation();
                colorStateList = this.k;
                colorStateList2 = this.j;
                if (colorStateList != colorStateList2) {
                    iE = a(f4, e(colorStateList2), e(this.k));
                } else {
                    iE = e(colorStateList);
                }
                textPaint.setColor(iE);
                f5 = this.V;
                f6 = this.W;
                if (f5 != f6) {
                    f5 = f(f6, f5, f4, rkVar);
                }
                textPaint.setLetterSpacing(f5);
                this.H = f(0.0f, this.R, f4, null);
                this.I = f(0.0f, this.S, f4, null);
                this.J = f(0.0f, this.T, f4, null);
                int iA2 = a(f4, e(null), e(this.U));
                this.K = iA2;
                textPaint.setShadowLayer(this.H, this.I, this.J, iA2);
                view.postInvalidateOnAnimation();
            }
            fDescent = rect.top;
            this.l = fDescent;
            i2 = absoluteGravity2 & 8388615;
            if (i2 != 1) {
                if (i2 != 5) {
                    f3 = rect.left;
                } else {
                    fCenterX2 = rect.right;
                }
                this.n = f3;
                bitmap = this.E;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.E = null;
                }
                l(this.b);
                f4 = this.b;
                float f9 = f(rect.left, rect2.left, f4, this.P);
                RectF rectF3 = this.e;
                rectF3.left = f9;
                rectF3.top = f(this.l, this.m, f4, this.P);
                rectF3.right = f(rect.right, rect2.right, f4, this.P);
                rectF3.bottom = f(rect.bottom, rect2.bottom, f4, this.P);
                this.p = f(this.n, this.o, f4, this.P);
                this.q = f(this.l, this.m, f4, this.P);
                l(f4);
                rkVar = m3.b;
                this.a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f4, rkVar);
                WeakHashMap weakHashMap3 = lp0.a;
                view.postInvalidateOnAnimation();
                this.b0 = f(1.0f, 0.0f, f4, rkVar);
                view.postInvalidateOnAnimation();
                colorStateList = this.k;
                colorStateList2 = this.j;
                if (colorStateList != colorStateList2) {
                    iE = a(f4, e(colorStateList2), e(this.k));
                } else {
                    iE = e(colorStateList);
                }
                textPaint.setColor(iE);
                f5 = this.V;
                f6 = this.W;
                if (f5 != f6) {
                    f5 = f(f6, f5, f4, rkVar);
                }
                textPaint.setLetterSpacing(f5);
                this.H = f(0.0f, this.R, f4, null);
                this.I = f(0.0f, this.S, f4, null);
                this.J = f(0.0f, this.T, f4, null);
                int iA3 = a(f4, e(null), e(this.U));
                this.K = iA3;
                textPaint.setShadowLayer(this.H, this.I, this.J, iA3);
                view.postInvalidateOnAnimation();
            }
            fCenterX2 = rect.centerX();
            fMeasureText /= 2.0f;
            f3 = fCenterX2 - fMeasureText;
            this.n = f3;
            bitmap = this.E;
            if (bitmap != null) {
                bitmap.recycle();
                this.E = null;
            }
            l(this.b);
            f4 = this.b;
            float f10 = f(rect.left, rect2.left, f4, this.P);
            RectF rectF4 = this.e;
            rectF4.left = f10;
            rectF4.top = f(this.l, this.m, f4, this.P);
            rectF4.right = f(rect.right, rect2.right, f4, this.P);
            rectF4.bottom = f(rect.bottom, rect2.bottom, f4, this.P);
            this.p = f(this.n, this.o, f4, this.P);
            this.q = f(this.l, this.m, f4, this.P);
            l(f4);
            rkVar = m3.b;
            this.a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f4, rkVar);
            WeakHashMap weakHashMap4 = lp0.a;
            view.postInvalidateOnAnimation();
            this.b0 = f(1.0f, 0.0f, f4, rkVar);
            view.postInvalidateOnAnimation();
            colorStateList = this.k;
            colorStateList2 = this.j;
            if (colorStateList != colorStateList2) {
                iE = a(f4, e(colorStateList2), e(this.k));
            } else {
                iE = e(colorStateList);
            }
            textPaint.setColor(iE);
            f5 = this.V;
            f6 = this.W;
            if (f5 != f6) {
                f5 = f(f6, f5, f4, rkVar);
            }
            textPaint.setLetterSpacing(f5);
            this.H = f(0.0f, this.R, f4, null);
            this.I = f(0.0f, this.S, f4, null);
            this.J = f(0.0f, this.T, f4, null);
            int iA4 = a(f4, e(null), e(this.U));
            this.K = iA4;
            textPaint.setShadowLayer(this.H, this.I, this.J, iA4);
            view.postInvalidateOnAnimation();
        }
        fCenterX = rect2.centerX();
        f = this.Z / 2.0f;
        f2 = fCenterX - f;
        this.o = f2;
        c(0.0f, z);
        staticLayout = this.Y;
        if (staticLayout != null) {
            height = staticLayout.getHeight();
        } else {
            height = 0.0f;
        }
        staticLayout2 = this.Y;
        if (staticLayout2 != null) {
            charSequence = this.B;
            if (charSequence != null) {
                fMeasureText = textPaint.measureText(charSequence, 0, charSequence.length());
            } else {
                fMeasureText = 0.0f;
            }
        } else {
            charSequence = this.B;
            if (charSequence != null) {
                fMeasureText = textPaint.measureText(charSequence, 0, charSequence.length());
            } else {
                fMeasureText = 0.0f;
            }
        }
        staticLayout3 = this.Y;
        if (staticLayout3 != null) {
            staticLayout3.getLineCount();
        }
        int absoluteGravity3 = Gravity.getAbsoluteGravity(this.f, this.C ? 1 : 0);
        i = absoluteGravity3 & 112;
        rect = this.c;
        if (i != 48) {
            if (i != 80) {
                this.l = rect.centerY() - (height / 2.0f);
            } else {
                fDescent = textPaint.descent() + (rect.bottom - height);
            }
            i2 = absoluteGravity3 & 8388615;
            if (i2 != 1) {
                if (i2 != 5) {
                    f3 = rect.left;
                } else {
                    fCenterX2 = rect.right;
                }
                this.n = f3;
                bitmap = this.E;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.E = null;
                }
                l(this.b);
                f4 = this.b;
                float f11 = f(rect.left, rect2.left, f4, this.P);
                RectF rectF5 = this.e;
                rectF5.left = f11;
                rectF5.top = f(this.l, this.m, f4, this.P);
                rectF5.right = f(rect.right, rect2.right, f4, this.P);
                rectF5.bottom = f(rect.bottom, rect2.bottom, f4, this.P);
                this.p = f(this.n, this.o, f4, this.P);
                this.q = f(this.l, this.m, f4, this.P);
                l(f4);
                rkVar = m3.b;
                this.a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f4, rkVar);
                WeakHashMap weakHashMap5 = lp0.a;
                view.postInvalidateOnAnimation();
                this.b0 = f(1.0f, 0.0f, f4, rkVar);
                view.postInvalidateOnAnimation();
                colorStateList = this.k;
                colorStateList2 = this.j;
                if (colorStateList != colorStateList2) {
                    iE = a(f4, e(colorStateList2), e(this.k));
                } else {
                    iE = e(colorStateList);
                }
                textPaint.setColor(iE);
                f5 = this.V;
                f6 = this.W;
                if (f5 != f6) {
                    f5 = f(f6, f5, f4, rkVar);
                }
                textPaint.setLetterSpacing(f5);
                this.H = f(0.0f, this.R, f4, null);
                this.I = f(0.0f, this.S, f4, null);
                this.J = f(0.0f, this.T, f4, null);
                int iA5 = a(f4, e(null), e(this.U));
                this.K = iA5;
                textPaint.setShadowLayer(this.H, this.I, this.J, iA5);
                view.postInvalidateOnAnimation();
            }
            fCenterX2 = rect.centerX();
            fMeasureText /= 2.0f;
            f3 = fCenterX2 - fMeasureText;
            this.n = f3;
            bitmap = this.E;
            if (bitmap != null) {
                bitmap.recycle();
                this.E = null;
            }
            l(this.b);
            f4 = this.b;
            float f12 = f(rect.left, rect2.left, f4, this.P);
            RectF rectF6 = this.e;
            rectF6.left = f12;
            rectF6.top = f(this.l, this.m, f4, this.P);
            rectF6.right = f(rect.right, rect2.right, f4, this.P);
            rectF6.bottom = f(rect.bottom, rect2.bottom, f4, this.P);
            this.p = f(this.n, this.o, f4, this.P);
            this.q = f(this.l, this.m, f4, this.P);
            l(f4);
            rkVar = m3.b;
            this.a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f4, rkVar);
            WeakHashMap weakHashMap6 = lp0.a;
            view.postInvalidateOnAnimation();
            this.b0 = f(1.0f, 0.0f, f4, rkVar);
            view.postInvalidateOnAnimation();
            colorStateList = this.k;
            colorStateList2 = this.j;
            if (colorStateList != colorStateList2) {
                iE = a(f4, e(colorStateList2), e(this.k));
            } else {
                iE = e(colorStateList);
            }
            textPaint.setColor(iE);
            f5 = this.V;
            f6 = this.W;
            if (f5 != f6) {
                f5 = f(f6, f5, f4, rkVar);
            }
            textPaint.setLetterSpacing(f5);
            this.H = f(0.0f, this.R, f4, null);
            this.I = f(0.0f, this.S, f4, null);
            this.J = f(0.0f, this.T, f4, null);
            int iA6 = a(f4, e(null), e(this.U));
            this.K = iA6;
            textPaint.setShadowLayer(this.H, this.I, this.J, iA6);
            view.postInvalidateOnAnimation();
        }
        fDescent = rect.top;
        this.l = fDescent;
        i2 = absoluteGravity3 & 8388615;
        if (i2 != 1) {
            if (i2 != 5) {
                f3 = rect.left;
            } else {
                fCenterX2 = rect.right;
            }
            this.n = f3;
            bitmap = this.E;
            if (bitmap != null) {
                bitmap.recycle();
                this.E = null;
            }
            l(this.b);
            f4 = this.b;
            float f13 = f(rect.left, rect2.left, f4, this.P);
            RectF rectF7 = this.e;
            rectF7.left = f13;
            rectF7.top = f(this.l, this.m, f4, this.P);
            rectF7.right = f(rect.right, rect2.right, f4, this.P);
            rectF7.bottom = f(rect.bottom, rect2.bottom, f4, this.P);
            this.p = f(this.n, this.o, f4, this.P);
            this.q = f(this.l, this.m, f4, this.P);
            l(f4);
            rkVar = m3.b;
            this.a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f4, rkVar);
            WeakHashMap weakHashMap7 = lp0.a;
            view.postInvalidateOnAnimation();
            this.b0 = f(1.0f, 0.0f, f4, rkVar);
            view.postInvalidateOnAnimation();
            colorStateList = this.k;
            colorStateList2 = this.j;
            if (colorStateList != colorStateList2) {
                iE = a(f4, e(colorStateList2), e(this.k));
            } else {
                iE = e(colorStateList);
            }
            textPaint.setColor(iE);
            f5 = this.V;
            f6 = this.W;
            if (f5 != f6) {
                f5 = f(f6, f5, f4, rkVar);
            }
            textPaint.setLetterSpacing(f5);
            this.H = f(0.0f, this.R, f4, null);
            this.I = f(0.0f, this.S, f4, null);
            this.J = f(0.0f, this.T, f4, null);
            int iA7 = a(f4, e(null), e(this.U));
            this.K = iA7;
            textPaint.setShadowLayer(this.H, this.I, this.J, iA7);
            view.postInvalidateOnAnimation();
        }
        fCenterX2 = rect.centerX();
        fMeasureText /= 2.0f;
        f3 = fCenterX2 - fMeasureText;
        this.n = f3;
        bitmap = this.E;
        if (bitmap != null) {
            bitmap.recycle();
            this.E = null;
        }
        l(this.b);
        f4 = this.b;
        float f14 = f(rect.left, rect2.left, f4, this.P);
        RectF rectF8 = this.e;
        rectF8.left = f14;
        rectF8.top = f(this.l, this.m, f4, this.P);
        rectF8.right = f(rect.right, rect2.right, f4, this.P);
        rectF8.bottom = f(rect.bottom, rect2.bottom, f4, this.P);
        this.p = f(this.n, this.o, f4, this.P);
        this.q = f(this.l, this.m, f4, this.P);
        l(f4);
        rkVar = m3.b;
        this.a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f4, rkVar);
        WeakHashMap weakHashMap8 = lp0.a;
        view.postInvalidateOnAnimation();
        this.b0 = f(1.0f, 0.0f, f4, rkVar);
        view.postInvalidateOnAnimation();
        colorStateList = this.k;
        colorStateList2 = this.j;
        if (colorStateList != colorStateList2) {
            iE = a(f4, e(colorStateList2), e(this.k));
        } else {
            iE = e(colorStateList);
        }
        textPaint.setColor(iE);
        f5 = this.V;
        f6 = this.W;
        if (f5 != f6) {
            f5 = f(f6, f5, f4, rkVar);
        }
        textPaint.setLetterSpacing(f5);
        this.H = f(0.0f, this.R, f4, null);
        this.I = f(0.0f, this.S, f4, null);
        this.J = f(0.0f, this.T, f4, null);
        int iA8 = a(f4, e(null), e(this.U));
        this.K = iA8;
        textPaint.setShadowLayer(this.H, this.I, this.J, iA8);
        view.postInvalidateOnAnimation();
    }

    public final void i(ColorStateList colorStateList) {
        if (this.k == colorStateList && this.j == colorStateList) {
            return;
        }
        this.k = colorStateList;
        this.j = colorStateList;
        h(false);
    }

    public final boolean j(Typeface typeface) {
        ba baVar = this.y;
        if (baVar != null) {
            baVar.f17x = true;
        }
        if (this.t == typeface) {
            return false;
        }
        this.t = typeface;
        Typeface typefaceA0 = oo0.A0(this.a.getContext().getResources().getConfiguration(), typeface);
        this.s = typefaceA0;
        if (typefaceA0 == null) {
            typefaceA0 = this.t;
        }
        this.r = typefaceA0;
        return true;
    }

    public final void k(float f) {
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        if (f != this.b) {
            this.b = f;
            Rect rect = this.c;
            float f2 = rect.left;
            Rect rect2 = this.d;
            float f3 = f(f2, rect2.left, f, this.P);
            RectF rectF = this.e;
            rectF.left = f3;
            rectF.top = f(this.l, this.m, f, this.P);
            rectF.right = f(rect.right, rect2.right, f, this.P);
            rectF.bottom = f(rect.bottom, rect2.bottom, f, this.P);
            this.p = f(this.n, this.o, f, this.P);
            this.q = f(this.l, this.m, f, this.P);
            l(f);
            rk rkVar = m3.b;
            this.a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f, rkVar);
            WeakHashMap weakHashMap = lp0.a;
            View view = this.a;
            view.postInvalidateOnAnimation();
            this.b0 = f(1.0f, 0.0f, f, rkVar);
            view.postInvalidateOnAnimation();
            ColorStateList colorStateList = this.k;
            ColorStateList colorStateList2 = this.j;
            TextPaint textPaint = this.N;
            textPaint.setColor(colorStateList != colorStateList2 ? a(f, e(colorStateList2), e(this.k)) : e(colorStateList));
            float f4 = this.V;
            float f5 = this.W;
            if (f4 != f5) {
                f4 = f(f5, f4, f, rkVar);
            }
            textPaint.setLetterSpacing(f4);
            this.H = f(0.0f, this.R, f, null);
            this.I = f(0.0f, this.S, f, null);
            this.J = f(0.0f, this.T, f, null);
            int iA = a(f, e(null), e(this.U));
            this.K = iA;
            textPaint.setShadowLayer(this.H, this.I, this.J, iA);
            view.postInvalidateOnAnimation();
        }
    }

    public final void l(float f) {
        c(f, false);
        WeakHashMap weakHashMap = lp0.a;
        this.a.postInvalidateOnAnimation();
    }

    public final void m(Typeface typeface) {
        boolean z;
        boolean zJ = j(typeface);
        if (this.w != typeface) {
            this.w = typeface;
            Typeface typefaceA0 = oo0.A0(this.a.getContext().getResources().getConfiguration(), typeface);
            this.v = typefaceA0;
            if (typefaceA0 == null) {
                typefaceA0 = this.w;
            }
            this.u = typefaceA0;
            z = true;
        } else {
            z = false;
        }
        if (zJ || z) {
            h(false);
        }
    }
}
