package x;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class xg0 extends ch0 {
    public final zg0 c;

    public xg0(zg0 zg0Var) {
        this.c = zg0Var;
    }

    @Override // x.ch0
    public final void a(Matrix matrix, rg0 rg0Var, int i, Canvas canvas) {
        zg0 zg0Var = this.c;
        float f = zg0Var.f;
        float f2 = zg0Var.g;
        RectF rectF = new RectF(zg0Var.b, zg0Var.c, zg0Var.d, zg0Var.e);
        rg0Var.getClass();
        boolean z = f2 < 0.0f;
        Path path = rg0Var.g;
        int[] iArr = rg0.k;
        if (z) {
            iArr[0] = 0;
            iArr[1] = rg0Var.f;
            iArr[2] = rg0Var.e;
            iArr[3] = rg0Var.d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f, f2);
            path.close();
            float f3 = -i;
            rectF.inset(f3, f3);
            iArr[0] = 0;
            iArr[1] = rg0Var.d;
            iArr[2] = rg0Var.e;
            iArr[3] = rg0Var.f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f4 = 1.0f - (i / fWidth);
        float[] fArr = rg0.l;
        fArr[1] = f4;
        fArr[2] = ((1.0f - f4) / 2.0f) + f4;
        RadialGradient radialGradient = new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP);
        Paint paint = rg0Var.b;
        paint.setShader(radialGradient);
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, rg0Var.h);
        }
        canvas.drawArc(rectF, f, f2, true, paint);
        canvas.restore();
    }
}
