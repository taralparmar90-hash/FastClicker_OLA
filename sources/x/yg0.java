package x;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class yg0 extends ch0 {
    public final ah0 c;
    public final float d;
    public final float e;

    public yg0(ah0 ah0Var, float f, float f2) {
        this.c = ah0Var;
        this.d = f;
        this.e = f2;
    }

    @Override // x.ch0
    public final void a(Matrix matrix, rg0 rg0Var, int i, Canvas canvas) {
        ah0 ah0Var = this.c;
        float f = ah0Var.c;
        float f2 = this.e;
        float f3 = ah0Var.b;
        float f4 = this.d;
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f - f2, f3 - f4), 0.0f);
        Matrix matrix2 = this.a;
        matrix2.set(matrix);
        matrix2.preTranslate(f4, f2);
        matrix2.preRotate(b());
        rg0Var.getClass();
        rectF.bottom += i;
        rectF.offset(0.0f, -i);
        int[] iArr = rg0.i;
        iArr[0] = rg0Var.f;
        iArr[1] = rg0Var.e;
        iArr[2] = rg0Var.d;
        Paint paint = rg0Var.c;
        float f5 = rectF.left;
        paint.setShader(new LinearGradient(f5, rectF.top, f5, rectF.bottom, iArr, rg0.j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    public final float b() {
        ah0 ah0Var = this.c;
        return (float) Math.toDegrees(Math.atan((ah0Var.c - this.e) / (ah0Var.b - this.d)));
    }
}
