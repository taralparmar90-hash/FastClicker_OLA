package x;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public final class vg0 {
    public final dh0[] a = new dh0[4];
    public final Matrix[] b = new Matrix[4];
    public final Matrix[] c = new Matrix[4];
    public final PointF d = new PointF();
    public final Path e = new Path();
    public final Path f = new Path();
    public final dh0 g = new dh0();
    public final float[] h = new float[2];
    public final float[] i = new float[2];
    public final Path j = new Path();
    public final Path k = new Path();
    public final boolean l = true;

    public vg0() {
        for (int i = 0; i < 4; i++) {
            this.a[i] = new dh0();
            this.b[i] = new Matrix();
            this.c[i] = new Matrix();
        }
    }

    public final void a(tg0 tg0Var, float f, RectF rectF, f0 f0Var, Path path) {
        int i;
        Matrix[] matrixArr;
        float[] fArr;
        Matrix[] matrixArr2;
        dh0[] dh0VarArr;
        float fCenterX;
        float f2;
        li liVar;
        Path path2;
        se seVar;
        va0 va0Var;
        float f3;
        float f4;
        vg0 vg0Var = this;
        Path path3 = path;
        path.rewind();
        Path path4 = vg0Var.e;
        path4.rewind();
        Path path5 = vg0Var.f;
        path5.rewind();
        path5.addRect(rectF, Path.Direction.CW);
        int i2 = 0;
        while (true) {
            matrixArr = vg0Var.c;
            fArr = vg0Var.h;
            matrixArr2 = vg0Var.b;
            dh0VarArr = vg0Var.a;
            if (i2 >= 4) {
                break;
            }
            if (i2 == 1) {
                seVar = tg0Var.g;
            } else if (i2 != 2) {
                seVar = i2 != 3 ? tg0Var.f : tg0Var.e;
            } else {
                seVar = tg0Var.h;
            }
            if (i2 == 1) {
                va0Var = tg0Var.c;
            } else if (i2 != 2) {
                va0Var = i2 != 3 ? tg0Var.b : tg0Var.a;
            } else {
                va0Var = tg0Var.d;
            }
            dh0 dh0Var = dh0VarArr[i2];
            va0Var.getClass();
            va0Var.J(f, seVar.a(rectF), dh0Var);
            float f5 = ((i2 + 1) % 4) * 90;
            matrixArr2[i2].reset();
            PointF pointF = vg0Var.d;
            if (i2 != 1) {
                if (i2 != 2) {
                    f3 = i2 != 3 ? rectF.right : rectF.left;
                    f4 = rectF.top;
                } else {
                    f3 = rectF.left;
                }
                pointF.set(f3, f4);
                matrixArr2[i2].setTranslate(pointF.x, pointF.y);
                matrixArr2[i2].preRotate(f5);
                dh0 dh0Var2 = dh0VarArr[i2];
                fArr[0] = dh0Var2.c;
                fArr[1] = dh0Var2.d;
                matrixArr2[i2].mapPoints(fArr);
                matrixArr[i2].reset();
                matrixArr[i2].setTranslate(fArr[0], fArr[1]);
                matrixArr[i2].preRotate(f5);
                i2 = r10;
            } else {
                f3 = rectF.right;
            }
            f4 = rectF.bottom;
            pointF.set(f3, f4);
            matrixArr2[i2].setTranslate(pointF.x, pointF.y);
            matrixArr2[i2].preRotate(f5);
            dh0 dh0Var3 = dh0VarArr[i2];
            fArr[0] = dh0Var3.c;
            fArr[1] = dh0Var3.d;
            matrixArr2[i2].mapPoints(fArr);
            matrixArr[i2].reset();
            matrixArr[i2].setTranslate(fArr[0], fArr[1]);
            matrixArr[i2].preRotate(f5);
            i2 = r10;
        }
        int i3 = 0;
        for (i = 4; i3 < i; i = 4) {
            dh0 dh0Var4 = dh0VarArr[i3];
            fArr[0] = dh0Var4.a;
            fArr[1] = dh0Var4.b;
            matrixArr2[i3].mapPoints(fArr);
            if (i3 == 0) {
                path3.moveTo(fArr[0], fArr[1]);
            } else {
                path3.lineTo(fArr[0], fArr[1]);
            }
            dh0VarArr[i3].b(matrixArr2[i3], path3);
            if (f0Var != 0) {
                dh0 dh0Var5 = dh0VarArr[i3];
                Matrix matrix = matrixArr2[i3];
                BitSet bitSet = ((ux) f0Var.f).i;
                dh0Var5.getClass();
                bitSet.set(i3, false);
                ch0[] ch0VarArr = ((ux) f0Var.f).g;
                dh0Var5.a(dh0Var5.f);
                ch0VarArr[i3] = new wg0(new ArrayList(dh0Var5.h), new Matrix(matrix));
            }
            int i4 = i3 + 1;
            int i5 = i4 % 4;
            dh0 dh0Var6 = dh0VarArr[i3];
            fArr[0] = dh0Var6.c;
            fArr[1] = dh0Var6.d;
            matrixArr2[i3].mapPoints(fArr);
            dh0 dh0Var7 = dh0VarArr[i5];
            float f6 = dh0Var7.a;
            float[] fArr2 = vg0Var.i;
            fArr2[0] = f6;
            fArr2[1] = dh0Var7.b;
            matrixArr2[i5].mapPoints(fArr2);
            float fMax = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
            dh0 dh0Var8 = dh0VarArr[i3];
            fArr[0] = dh0Var8.c;
            fArr[1] = dh0Var8.d;
            matrixArr2[i3].mapPoints(fArr);
            if (i3 == 1 || i3 == 3) {
                fCenterX = rectF.centerX();
                f2 = fArr[0];
            } else {
                fCenterX = rectF.centerY();
                f2 = fArr[1];
            }
            Math.abs(fCenterX - f2);
            dh0 dh0Var9 = vg0Var.g;
            dh0Var9.d(0.0f, 270.0f, 0.0f);
            if (i3 == 1) {
                liVar = tg0Var.k;
            } else if (i3 != 2) {
                liVar = i3 != 3 ? tg0Var.j : tg0Var.i;
            } else {
                liVar = tg0Var.l;
            }
            liVar.getClass();
            dh0Var9.c(fMax, 0.0f);
            Path path6 = vg0Var.j;
            path6.reset();
            dh0Var9.b(matrixArr[i3], path6);
            if (vg0Var.l && (vg0Var.b(path6, i3) || vg0Var.b(path6, i5))) {
                path6.op(path6, path5, Path.Op.DIFFERENCE);
                fArr[0] = dh0Var9.a;
                fArr[1] = dh0Var9.b;
                matrixArr[i3].mapPoints(fArr);
                path4.moveTo(fArr[0], fArr[1]);
                dh0Var9.b(matrixArr[i3], path4);
                path2 = path;
            } else {
                path2 = path;
                dh0Var9.b(matrixArr[i3], path2);
            }
            if (f0Var != 0) {
                Matrix matrix2 = matrixArr[i3];
                ((ux) f0Var.f).i.set(i3 + 4, false);
                ch0[] ch0VarArr2 = ((ux) f0Var.f).h;
                dh0Var9.a(dh0Var9.f);
                ch0VarArr2[i3] = new wg0(new ArrayList(dh0Var9.h), new Matrix(matrix2));
            }
            vg0Var = this;
            path3 = path2;
            i3 = i4;
        }
        Path path7 = path3;
        path.close();
        path4.close();
        if (path4.isEmpty()) {
            return;
        }
        path7.op(path4, Path.Op.UNION);
    }

    public final boolean b(Path path, int i) {
        Path path2 = this.k;
        path2.reset();
        this.a[i].b(this.b[i], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }
}
