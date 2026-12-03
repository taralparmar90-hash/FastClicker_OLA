package x;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.View;
import com.fastclicker.link.PowerLinkActivity;

/* JADX INFO: loaded from: classes.dex */
public final class d50 extends View {
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final RectF j;
    public int k;
    public String l;
    public boolean m;

    public d50(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.g = paint2;
        Paint paint3 = new Paint(1);
        this.h = paint3;
        Paint paint4 = new Paint(1);
        this.i = paint4;
        this.j = new RectF();
        this.k = -1;
        this.l = "";
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(Color.parseColor("#33FFFFFF"));
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint3.setColor(Color.parseColor("#150F55"));
        paint4.setTextAlign(Paint.Align.CENTER);
        paint4.setTypeface(Typeface.create("sans-serif-medium", 1));
        paint4.setLetterSpacing(0.1f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        float f = 0.075f * width;
        Paint paint = this.f;
        paint.setStrokeWidth(f);
        Paint paint2 = this.g;
        paint2.setStrokeWidth(f);
        paint2.setColor(this.k);
        float f2 = (f / 2.0f) + 2.0f;
        RectF rectF = this.j;
        rectF.set(f2, f2, width - f2, height - f2);
        float f3 = width / 2.0f;
        float f4 = height / 2.0f;
        canvas.drawCircle(f3, f4, f3 - f, this.h);
        canvas.drawOval(rectF, paint);
        if (this.m) {
            canvas.drawArc(rectF, ((System.currentTimeMillis() % 1100) / 1100.0f) * 360.0f, 96.0f, false, paint2);
            postInvalidateOnAnimation();
        } else {
            canvas.drawOval(rectF, paint2);
        }
        Paint paint3 = this.i;
        paint3.setColor(this.k == PowerLinkActivity.f10x ? Color.parseColor("#7DFFB2") : -1);
        paint3.setTextSize(width * (this.l.length() > 6 ? 0.092f : 0.12f));
        canvas.drawText(this.l, f3, (paint3.getTextSize() * 0.35f) + f4, paint3);
    }
}
