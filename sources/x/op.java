package x;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes.dex */
public final class op extends Drawable {
    public static final int[] j = {-50325, -20448, -5811, -12723068, -13842177, -9806593, -3127553, -50325};
    public final Paint a;
    public final Paint b;
    public final Matrix c;
    public final RectF d;
    public final float e;
    public final float f;
    public SweepGradient g;
    public ValueAnimator h;
    public float i;

    public op(float f, int i) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        this.c = new Matrix();
        this.d = new RectF();
        float f2 = 5;
        float f3 = f2 / 2.0f;
        this.e = (i - f3) * f;
        this.f = f3 * f;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(1.5f * f);
        paint2.setStyle(style);
        paint2.setStrokeWidth(f2 * f);
        paint2.setAlpha(46);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.h = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        this.h = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(4200L);
        this.h.setInterpolator(new LinearInterpolator());
        this.h.setRepeatCount(-1);
        this.h.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: x.np
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                op opVar = this.a;
                opVar.getClass();
                opVar.i = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                opVar.invalidateSelf();
            }
        });
        this.h.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.g == null) {
            return;
        }
        Rect bounds = getBounds();
        Matrix matrix = this.c;
        matrix.setRotate(this.i, bounds.exactCenterX(), bounds.exactCenterY());
        this.g.setLocalMatrix(matrix);
        RectF rectF = this.d;
        rectF.set(bounds);
        float f = this.f;
        rectF.inset(f, f);
        Paint paint = this.b;
        float f2 = this.e;
        canvas.drawRoundRect(rectF, f2, f2, paint);
        canvas.drawRoundRect(rectF, f2, f2, this.a);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        SweepGradient sweepGradient = new SweepGradient(rect.exactCenterX(), rect.exactCenterY(), j, (float[]) null);
        this.g = sweepGradient;
        this.a.setShader(sweepGradient);
        this.b.setShader(this.g);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
