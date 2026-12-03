package x;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class q50 extends View {
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final Path j;
    public final float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public long r;
    public long s;
    public boolean t;

    public q50(Context context) {
        super(context);
        this.f = new Paint(1);
        Paint paint = new Paint(1);
        this.g = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        Paint paint3 = new Paint(1);
        this.i = paint3;
        Path path = new Path();
        this.j = path;
        this.l = -200.0f;
        this.m = -200.0f;
        float f = context.getResources().getDisplayMetrics().density;
        this.k = f;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(2.0f * f);
        paint2.setColor(r50.b);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        paint3.setStyle(style);
        paint3.setStrokeWidth(3.0f * f);
        path.moveTo(0.0f, 0.0f);
        path.lineTo(0.0f, 22.0f * f);
        path.lineTo(5.5f * f, 17.0f * f);
        path.lineTo(9.5f * f, 26.0f * f);
        path.lineTo(13.0f * f, 24.5f * f);
        path.lineTo(9.0f * f, 15.5f * f);
        path.lineTo(16.0f * f, f * 15.0f);
        path.close();
    }

    public final void a(float f, float f2) {
        if (!this.t) {
            float f3 = this.k;
            this.l = f - (90.0f * f3);
            this.m = (f3 * 120.0f) + f2;
        }
        this.t = true;
        this.n = this.l;
        this.o = this.m;
        this.p = f;
        this.q = f2;
        this.r = SystemClock.uptimeMillis();
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0042  */
    /* JADX WARN: Code duplicated, block: B:16:0x00d3  */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        if (this.t) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long j = this.r;
            if (j != 0) {
                float fMin = Math.min(1.0f, (jUptimeMillis - j) / 480.0f);
                float f = 1.0f - fMin;
                float f2 = 1.0f - ((f * f) * f);
                float f3 = this.n;
                this.l = ((this.p - f3) * f2) + f3;
                float f4 = this.o;
                this.m = ((this.q - f4) * f2) + f4;
                if (fMin < 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            float f5 = iArr[0];
            float f6 = iArr[1];
            float f7 = this.l;
            float f8 = this.m;
            this.l = f7 - f5;
            this.m = f8 - f6;
            float f9 = this.k;
            float f10 = 30.0f * f9;
            Paint paint = this.f;
            boolean z3 = z;
            paint.setShader(new RadialGradient(this.l, this.m, f10, new int[]{Color.argb(120, 90, 85, 255), Color.argb(0, 90, 85, 255)}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawCircle(this.l, this.m, f10, paint);
            long j2 = this.s;
            if (j2 != 0) {
                float f11 = (jUptimeMillis - j2) / 520.0f;
                if (f11 < 1.0f) {
                    Paint paint2 = this.i;
                    paint2.setColor(Color.argb((int) ((1.0f - f11) * 230.0f), 245, 196, 81));
                    canvas.drawCircle(this.l, this.m, ((f11 * 34.0f) + 10.0f) * f9, paint2);
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            canvas.save();
            canvas.translate(this.l, this.m);
            Path path = this.j;
            canvas.drawPath(path, this.g);
            canvas.drawPath(path, this.h);
            canvas.restore();
            this.l = f7;
            this.m = f8;
            if (z3 || z2) {
                postInvalidateOnAnimation();
            }
        }
    }
}
