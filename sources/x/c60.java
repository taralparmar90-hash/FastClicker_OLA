package x;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
import com.fastclicker.RideAutoAcceptService;

/* JADX INFO: loaded from: classes.dex */
public final class c60 extends View {
    public volatile float f;
    public volatile boolean g;
    public final Paint h;
    public final RectF i;

    public c60(RideAutoAcceptService rideAutoAcceptService) {
        super(rideAutoAcceptService);
        this.h = new Paint(1);
        this.i = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        float f = width / 2.0f;
        float f2 = height / 2.0f;
        float fMin = Math.min(width, height) / 2.0f;
        float fSin = (((float) Math.sin(this.f * 6.2832f)) * 0.5f) + 0.5f;
        int i = this.g ? d60.b : d60.a;
        this.h.setStyle(Paint.Style.FILL);
        this.h.setShader(new RadialGradient(f, f2, fMin, new int[]{(((int) ((fSin * 90.0f) + 120.0f)) << 24) | (16777215 & i), 0}, (float[]) null, Shader.TileMode.CLAMP));
        canvas.drawCircle(f, f2, fMin, this.h);
        this.h.setShader(null);
        this.h.setStyle(Paint.Style.STROKE);
        this.h.setStrokeCap(Paint.Cap.ROUND);
        float[] fArr = {0.82f, 0.64f, 0.46f};
        int[] iArr = {Color.parseColor("#5A55FF"), Color.parseColor("#8B5CF6"), i};
        int i2 = 0;
        while (i2 < 3) {
            this.h.setStrokeWidth(0.045f * fMin);
            this.h.setColor(iArr[i2]);
            float f3 = fArr[i2] * fMin;
            this.i.set(f - f3, f2 - f3, f + f3, f3 + f2);
            float f4 = i2 % 2 == 0 ? 1.0f : -1.0f;
            RectF rectF = this.i;
            float f5 = 360.0f;
            float f6 = i2;
            float f7 = ((0.6f * f6) + 1.0f) * f4 * this.f * 360.0f;
            if (!this.g) {
                f5 = (f6 * 30.0f) + 110.0f;
            }
            canvas.drawArc(rectF, f7, f5, false, this.h);
            i2++;
            fMin = fMin;
            f2 = f2;
            i = i;
        }
        float f8 = fMin;
        float f9 = f2;
        this.h.setStyle(Paint.Style.FILL);
        this.h.setColor(Color.parseColor("#0B0E33"));
        canvas.drawCircle(f, f9, f8 * 0.36f, this.h);
        this.h.setColor(i);
        this.h.setTextAlign(Paint.Align.CENTER);
        this.h.setTextSize(f8 * 0.42f);
        this.h.setTypeface(Typeface.DEFAULT_BOLD);
        canvas.drawText(this.g ? "✓" : "⚡", f, (f8 * 0.15f) + f9, this.h);
    }
}
