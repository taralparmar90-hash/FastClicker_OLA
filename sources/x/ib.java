package x;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.google.android.material.chip.Chip;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ib extends ux implements Drawable.Callback, ck0 {
    public static final int[] L0 = {R.attr.state_enabled};
    public static final ShapeDrawable M0 = new ShapeDrawable(new OvalShape());
    public PorterDuffColorFilter A0;
    public ColorStateList B0;
    public ColorStateList C;
    public PorterDuff.Mode C0;
    public ColorStateList D;
    public int[] D0;
    public float E;
    public boolean E0;
    public float F;
    public ColorStateList F0;
    public ColorStateList G;
    public WeakReference G0;
    public float H;
    public TextUtils.TruncateAt H0;
    public ColorStateList I;
    public boolean I0;
    public CharSequence J;
    public int J0;
    public boolean K;
    public boolean K0;
    public Drawable L;
    public ColorStateList M;
    public float N;
    public boolean O;
    public boolean P;
    public Drawable Q;
    public RippleDrawable R;
    public ColorStateList S;
    public float T;
    public SpannableStringBuilder U;
    public boolean V;
    public boolean W;
    public Drawable X;
    public ColorStateList Y;
    public gz Z;
    public gz a0;
    public float b0;
    public float c0;
    public float d0;
    public float e0;
    public float f0;
    public float g0;
    public float h0;
    public float i0;
    public final Context j0;
    public final Paint k0;
    public final Paint.FontMetrics l0;
    public final RectF m0;
    public final PointF n0;
    public final Path o0;
    public final dk0 p0;
    public int q0;
    public int r0;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public boolean w0;
    public int x0;
    public int y0;
    public ColorFilter z0;

    public ib(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.fastclicker.R.attr.chipStyle, com.fastclicker.R.style.Widget_MaterialComponents_Chip_Action);
        this.F = -1.0f;
        this.k0 = new Paint(1);
        this.l0 = new Paint.FontMetrics();
        this.m0 = new RectF();
        this.n0 = new PointF();
        this.o0 = new Path();
        this.y0 = 255;
        this.C0 = PorterDuff.Mode.SRC_IN;
        this.G0 = new WeakReference(null);
        j(context);
        this.j0 = context;
        dk0 dk0Var = new dk0(this);
        this.p0 = dk0Var;
        this.J = "";
        dk0Var.a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = L0;
        setState(iArr);
        if (!Arrays.equals(this.D0, iArr)) {
            this.D0 = iArr;
            if (U()) {
                x(getState(), iArr);
            }
        }
        this.I0 = true;
        M0.setTint(-1);
    }

    public static void V(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public static boolean u(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean v(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public final void A(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.Y != colorStateList) {
            this.Y = colorStateList;
            if (this.W && (drawable = this.X) != null && this.V) {
                drawable.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void B(boolean z) {
        if (this.W != z) {
            boolean zS = S();
            this.W = z;
            boolean zS2 = S();
            if (zS != zS2) {
                if (zS2) {
                    p(this.X);
                } else {
                    V(this.X);
                }
                invalidateSelf();
                w();
            }
        }
    }

    public final void C(float f) {
        if (this.F != f) {
            this.F = f;
            sg0 sg0VarE = this.f.a.e();
            sg0VarE.e = new f(f);
            sg0VarE.f = new f(f);
            sg0VarE.g = new f(f);
            sg0VarE.h = new f(f);
            setShapeAppearanceModel(sg0VarE.a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final void D(Drawable drawable) {
        ?? r0;
        Object obj = this.L;
        if (obj != null) {
            boolean z = obj instanceof us0;
            r0 = obj;
            if (z) {
                ((vs0) ((us0) obj)).getClass();
                r0 = 0;
            }
        } else {
            r0 = 0;
        }
        if (r0 != drawable) {
            float fR = r();
            this.L = drawable != null ? drawable.mutate() : null;
            float fR2 = r();
            V(r0);
            if (T()) {
                p(this.L);
            }
            invalidateSelf();
            if (fR != fR2) {
                w();
            }
        }
    }

    public final void E(float f) {
        if (this.N != f) {
            float fR = r();
            this.N = f;
            float fR2 = r();
            invalidateSelf();
            if (fR != fR2) {
                w();
            }
        }
    }

    public final void F(ColorStateList colorStateList) {
        this.O = true;
        if (this.M != colorStateList) {
            this.M = colorStateList;
            if (T()) {
                this.L.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void G(boolean z) {
        if (this.K != z) {
            boolean zT = T();
            this.K = z;
            boolean zT2 = T();
            if (zT != zT2) {
                if (zT2) {
                    p(this.L);
                } else {
                    V(this.L);
                }
                invalidateSelf();
                w();
            }
        }
    }

    public final void H(ColorStateList colorStateList) {
        if (this.G != colorStateList) {
            this.G = colorStateList;
            if (this.K0) {
                tx txVar = this.f;
                if (txVar.d != colorStateList) {
                    txVar.d = colorStateList;
                    onStateChange(getState());
                }
            }
            onStateChange(getState());
        }
    }

    public final void I(float f) {
        if (this.H != f) {
            this.H = f;
            this.k0.setStrokeWidth(f);
            if (this.K0) {
                this.f.k = f;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final void J(Drawable drawable) {
        ?? r0;
        Object obj = this.Q;
        if (obj != null) {
            boolean z = obj instanceof us0;
            r0 = obj;
            if (z) {
                ((vs0) ((us0) obj)).getClass();
                r0 = 0;
            }
        } else {
            r0 = 0;
        }
        if (r0 != drawable) {
            float fS = s();
            this.Q = drawable != null ? drawable.mutate() : null;
            this.R = new RippleDrawable(yn0.Y(this.I), this.Q, M0);
            float fS2 = s();
            V(r0);
            if (U()) {
                p(this.Q);
            }
            invalidateSelf();
            if (fS != fS2) {
                w();
            }
        }
    }

    public final void K(float f) {
        if (this.h0 != f) {
            this.h0 = f;
            invalidateSelf();
            if (U()) {
                w();
            }
        }
    }

    public final void L(float f) {
        if (this.T != f) {
            this.T = f;
            invalidateSelf();
            if (U()) {
                w();
            }
        }
    }

    public final void M(float f) {
        if (this.g0 != f) {
            this.g0 = f;
            invalidateSelf();
            if (U()) {
                w();
            }
        }
    }

    public final void N(ColorStateList colorStateList) {
        if (this.S != colorStateList) {
            this.S = colorStateList;
            if (U()) {
                this.Q.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void O(boolean z) {
        if (this.P != z) {
            boolean zU = U();
            this.P = z;
            boolean zU2 = U();
            if (zU != zU2) {
                if (zU2) {
                    p(this.Q);
                } else {
                    V(this.Q);
                }
                invalidateSelf();
                w();
            }
        }
    }

    public final void P(float f) {
        if (this.d0 != f) {
            float fR = r();
            this.d0 = f;
            float fR2 = r();
            invalidateSelf();
            if (fR != fR2) {
                w();
            }
        }
    }

    public final void Q(float f) {
        if (this.c0 != f) {
            float fR = r();
            this.c0 = f;
            float fR2 = r();
            invalidateSelf();
            if (fR != fR2) {
                w();
            }
        }
    }

    public final void R(ColorStateList colorStateList) {
        if (this.I != colorStateList) {
            this.I = colorStateList;
            this.F0 = this.E0 ? yn0.Y(colorStateList) : null;
            onStateChange(getState());
        }
    }

    public final boolean S() {
        return this.W && this.X != null && this.w0;
    }

    public final boolean T() {
        return this.K && this.L != null;
    }

    public final boolean U() {
        return this.P && this.Q != null;
    }

    @Override // x.ck0
    public final void a() {
        w();
        invalidateSelf();
    }

    @Override // x.ux, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        RectF rectF;
        int i2;
        int i3;
        int i4;
        RectF rectF2;
        int iSave;
        float f;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i = this.y0) == 0) {
            return;
        }
        int iSaveLayerAlpha = i < 255 ? canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i) : 0;
        boolean z = this.K0;
        Paint paint = this.k0;
        RectF rectF3 = this.m0;
        if (!z) {
            paint.setColor(this.q0);
            paint.setStyle(Paint.Style.FILL);
            rectF3.set(bounds);
            canvas.drawRoundRect(rectF3, t(), t(), paint);
        }
        if (!this.K0) {
            paint.setColor(this.r0);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.z0;
            if (colorFilter == null) {
                colorFilter = this.A0;
            }
            paint.setColorFilter(colorFilter);
            rectF3.set(bounds);
            canvas.drawRoundRect(rectF3, t(), t(), paint);
        }
        if (this.K0) {
            super.draw(canvas);
        }
        if (this.H > 0.0f && !this.K0) {
            paint.setColor(this.t0);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.K0) {
                ColorFilter colorFilter2 = this.z0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.A0;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f2 = bounds.left;
            float f3 = this.H / 2.0f;
            rectF3.set(f2 + f3, bounds.top + f3, bounds.right - f3, bounds.bottom - f3);
            float f4 = this.F - (this.H / 2.0f);
            canvas.drawRoundRect(rectF3, f4, f4, paint);
        }
        paint.setColor(this.u0);
        paint.setStyle(Paint.Style.FILL);
        rectF3.set(bounds);
        if (this.K0) {
            RectF rectF4 = new RectF(bounds);
            Path path = this.o0;
            vg0 vg0Var = this.w;
            tx txVar = this.f;
            vg0Var.a(txVar.a, txVar.j, rectF4, this.v, path);
            f(canvas, paint, path, this.f.a, h());
        } else {
            canvas.drawRoundRect(rectF3, t(), t(), paint);
        }
        if (T()) {
            q(bounds, rectF3);
            float f5 = rectF3.left;
            float f6 = rectF3.top;
            canvas.translate(f5, f6);
            this.L.setBounds(0, 0, (int) rectF3.width(), (int) rectF3.height());
            this.L.draw(canvas);
            canvas.translate(-f5, -f6);
        }
        if (S()) {
            q(bounds, rectF3);
            float f7 = rectF3.left;
            float f8 = rectF3.top;
            canvas.translate(f7, f8);
            this.X.setBounds(0, 0, (int) rectF3.width(), (int) rectF3.height());
            this.X.draw(canvas);
            canvas.translate(-f7, -f8);
        }
        if (!this.I0 || this.J == null) {
            rectF = rectF3;
            i2 = iSaveLayerAlpha;
            i3 = 0;
            i4 = 255;
        } else {
            PointF pointF = this.n0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.J;
            dk0 dk0Var = this.p0;
            if (charSequence != null) {
                float fR = r() + this.b0 + this.e0;
                if (getLayoutDirection() == 0) {
                    pointF.x = bounds.left + fR;
                } else {
                    pointF.x = bounds.right - fR;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                TextPaint textPaint = dk0Var.a;
                Paint.FontMetrics fontMetrics = this.l0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF3.setEmpty();
            if (this.J != null) {
                float fR2 = r() + this.b0 + this.e0;
                float fS = s() + this.i0 + this.f0;
                if (getLayoutDirection() == 0) {
                    rectF3.left = bounds.left + fR2;
                    f = bounds.right - fS;
                } else {
                    rectF3.left = bounds.left + fS;
                    f = bounds.right - fR2;
                }
                rectF3.right = f;
                rectF3.top = bounds.top;
                rectF3.bottom = bounds.bottom;
            }
            xj0 xj0Var = dk0Var.g;
            TextPaint textPaint2 = dk0Var.a;
            if (xj0Var != null) {
                textPaint2.drawableState = getState();
                dk0Var.g.e(this.j0, textPaint2, dk0Var.b);
            }
            textPaint2.setTextAlign(align);
            String string = this.J.toString();
            if (dk0Var.e) {
                dk0Var.a(string);
            }
            boolean z2 = Math.round(dk0Var.c) > Math.round(rectF3.width());
            if (z2) {
                iSave = canvas.save();
                canvas.clipRect(rectF3);
            } else {
                iSave = 0;
            }
            CharSequence charSequenceEllipsize = this.J;
            if (z2 && this.H0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint2, rectF3.width(), this.H0);
            }
            CharSequence charSequence2 = charSequenceEllipsize;
            int length = charSequence2.length();
            float f9 = pointF.x;
            float f10 = pointF.y;
            rectF = rectF3;
            i2 = iSaveLayerAlpha;
            i3 = 0;
            i4 = 255;
            canvas.drawText(charSequence2, 0, length, f9, f10, textPaint2);
            if (z2) {
                canvas.restoreToCount(iSave);
            }
        }
        if (U()) {
            rectF.setEmpty();
            if (U()) {
                float f11 = this.i0 + this.h0;
                if (getLayoutDirection() == 0) {
                    float f12 = bounds.right - f11;
                    rectF2 = rectF;
                    rectF2.right = f12;
                    rectF2.left = f12 - this.T;
                } else {
                    rectF2 = rectF;
                    float f13 = bounds.left + f11;
                    rectF2.left = f13;
                    rectF2.right = f13 + this.T;
                }
                float fExactCenterY = bounds.exactCenterY();
                float f14 = this.T;
                float f15 = fExactCenterY - (f14 / 2.0f);
                rectF2.top = f15;
                rectF2.bottom = f15 + f14;
            } else {
                rectF2 = rectF;
            }
            float f16 = rectF2.left;
            float f17 = rectF2.top;
            canvas.translate(f16, f17);
            this.Q.setBounds(i3, i3, (int) rectF2.width(), (int) rectF2.height());
            this.R.setBounds(this.Q.getBounds());
            this.R.jumpToCurrentState();
            this.R.draw(canvas);
            canvas.translate(-f16, -f17);
        }
        if (this.y0 < i4) {
            canvas.restoreToCount(i2);
        }
    }

    @Override // x.ux, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.y0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.z0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.E;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        float fR = r() + this.b0 + this.e0;
        String string = this.J.toString();
        dk0 dk0Var = this.p0;
        if (dk0Var.e) {
            dk0Var.a(string);
        }
        return Math.min(Math.round(s() + dk0Var.c + fR + this.f0 + this.i0), this.J0);
    }

    @Override // x.ux, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // x.ux, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        if (this.K0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.E, this.F);
        } else {
            outline.setRoundRect(bounds, this.F);
        }
        outline.setAlpha(this.y0 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // x.ux, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        xj0 xj0Var;
        ColorStateList colorStateList;
        return u(this.C) || u(this.D) || u(this.G) || (this.E0 && u(this.F0)) || (!((xj0Var = this.p0.g) == null || (colorStateList = xj0Var.j) == null || !colorStateList.isStateful()) || ((this.W && this.X != null && this.V) || v(this.L) || v(this.X) || u(this.B0)));
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (T()) {
            zOnLayoutDirectionChanged |= this.L.setLayoutDirection(i);
        }
        if (S()) {
            zOnLayoutDirectionChanged |= this.X.setLayoutDirection(i);
        }
        if (U()) {
            zOnLayoutDirectionChanged |= this.Q.setLayoutDirection(i);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        boolean zOnLevelChange = super.onLevelChange(i);
        if (T()) {
            zOnLevelChange |= this.L.setLevel(i);
        }
        if (S()) {
            zOnLevelChange |= this.X.setLevel(i);
        }
        if (U()) {
            zOnLevelChange |= this.Q.setLevel(i);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // x.ux, android.graphics.drawable.Drawable, x.ck0
    public final boolean onStateChange(int[] iArr) {
        if (this.K0) {
            super.onStateChange(iArr);
        }
        return x(iArr, this.D0);
    }

    public final void p(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        drawable.setLayoutDirection(getLayoutDirection());
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.Q) {
            if (drawable.isStateful()) {
                drawable.setState(this.D0);
            }
            drawable.setTintList(this.S);
            return;
        }
        Drawable drawable2 = this.L;
        if (drawable == drawable2 && this.O) {
            drawable2.setTintList(this.M);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    public final void q(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (T() || S()) {
            float f = this.b0 + this.c0;
            Drawable drawable = this.w0 ? this.X : this.L;
            float intrinsicWidth = this.N;
            if (intrinsicWidth <= 0.0f && drawable != null) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
            if (getLayoutDirection() == 0) {
                float f2 = rect.left + f;
                rectF.left = f2;
                rectF.right = f2 + intrinsicWidth;
            } else {
                float f3 = rect.right - f;
                rectF.right = f3;
                rectF.left = f3 - intrinsicWidth;
            }
            Drawable drawable2 = this.w0 ? this.X : this.L;
            float fCeil = this.N;
            if (fCeil <= 0.0f && drawable2 != null) {
                fCeil = (float) Math.ceil(TypedValue.applyDimension(1, 24, this.j0.getResources().getDisplayMetrics()));
                if (drawable2.getIntrinsicHeight() <= fCeil) {
                    fCeil = drawable2.getIntrinsicHeight();
                }
            }
            float fExactCenterY = rect.exactCenterY() - (fCeil / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fCeil;
        }
    }

    public final float r() {
        if (!T() && !S()) {
            return 0.0f;
        }
        float f = this.c0;
        Drawable drawable = this.w0 ? this.X : this.L;
        float intrinsicWidth = this.N;
        if (intrinsicWidth <= 0.0f && drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        return intrinsicWidth + f + this.d0;
    }

    public final float s() {
        if (U()) {
            return this.g0 + this.T + this.h0;
        }
        return 0.0f;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // x.ux, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.y0 != i) {
            this.y0 = i;
            invalidateSelf();
        }
    }

    @Override // x.ux, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.z0 != colorFilter) {
            this.z0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // x.ux, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.B0 != colorStateList) {
            this.B0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // x.ux, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.C0 != mode) {
            this.C0 = mode;
            ColorStateList colorStateList = this.B0;
            this.A0 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (T()) {
            visible |= this.L.setVisible(z, z2);
        }
        if (S()) {
            visible |= this.X.setVisible(z, z2);
        }
        if (U()) {
            visible |= this.Q.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public final float t() {
        return this.K0 ? this.f.a.e.a(h()) : this.F;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final void w() {
        hb hbVar = (hb) this.G0.get();
        if (hbVar != null) {
            Chip chip = (Chip) hbVar;
            chip.b(chip.u);
            chip.requestLayout();
            chip.invalidateOutline();
        }
    }

    public final boolean x(int[] iArr, int[] iArr2) {
        boolean z;
        boolean z2;
        ColorStateList colorStateList;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.C;
        int iD = d(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.q0) : 0);
        boolean state = true;
        if (this.q0 != iD) {
            this.q0 = iD;
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.D;
        int iD2 = d(colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.r0) : 0);
        if (this.r0 != iD2) {
            this.r0 = iD2;
            zOnStateChange = true;
        }
        int iB = hc.b(iD2, iD);
        if ((this.s0 != iB) | (this.f.c == null)) {
            this.s0 = iB;
            l(ColorStateList.valueOf(iB));
            zOnStateChange = true;
        }
        ColorStateList colorStateList4 = this.G;
        int colorForState = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.t0) : 0;
        if (this.t0 != colorForState) {
            this.t0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.F0 == null || !yn0.f0(iArr)) ? 0 : this.F0.getColorForState(iArr, this.u0);
        if (this.u0 != colorForState2) {
            this.u0 = colorForState2;
            if (this.E0) {
                zOnStateChange = true;
            }
        }
        xj0 xj0Var = this.p0.g;
        int colorForState3 = (xj0Var == null || (colorStateList = xj0Var.j) == null) ? 0 : colorStateList.getColorForState(iArr, this.v0);
        if (this.v0 != colorForState3) {
            this.v0 = colorForState3;
            zOnStateChange = true;
        }
        int[] state2 = getState();
        if (state2 != null) {
            int length = state2.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    if (state2[i] != 16842912) {
                        i++;
                    } else if (this.V) {
                        z = true;
                        break;
                    }
                }
                z = false;
                break;
            }
        } else {
            z = false;
            break;
        }
        if (this.w0 == z || this.X == null) {
            z2 = false;
        } else {
            float fR = r();
            this.w0 = z;
            if (fR != r()) {
                zOnStateChange = true;
                z2 = true;
            } else {
                z2 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList5 = this.B0;
        int colorForState4 = colorStateList5 != null ? colorStateList5.getColorForState(iArr, this.x0) : 0;
        if (this.x0 != colorForState4) {
            this.x0 = colorForState4;
            ColorStateList colorStateList6 = this.B0;
            PorterDuff.Mode mode = this.C0;
            this.A0 = (colorStateList6 == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList6.getColorForState(getState(), 0), mode);
        } else {
            state = zOnStateChange;
        }
        if (v(this.L)) {
            state |= this.L.setState(iArr);
        }
        if (v(this.X)) {
            state |= this.X.setState(iArr);
        }
        if (v(this.Q)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.Q.setState(iArr3);
        }
        if (v(this.R)) {
            state |= this.R.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z2) {
            w();
        }
        return state;
    }

    public final void y(boolean z) {
        if (this.V != z) {
            this.V = z;
            float fR = r();
            if (!z && this.w0) {
                this.w0 = false;
            }
            float fR2 = r();
            invalidateSelf();
            if (fR != fR2) {
                w();
            }
        }
    }

    public final void z(Drawable drawable) {
        if (this.X != drawable) {
            float fR = r();
            this.X = drawable;
            float fR2 = r();
            V(this.X);
            p(this.X);
            invalidateSelf();
            if (fR != fR2) {
                w();
            }
        }
    }
}
