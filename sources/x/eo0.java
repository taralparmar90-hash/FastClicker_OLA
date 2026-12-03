package x;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class eo0 {
    public static final Matrix p = new Matrix();
    public final Path a;
    public final Path b;
    public final Matrix c;
    public Paint d;
    public Paint e;
    public PathMeasure f;
    public final bo0 g;
    public float h;
    public float i;
    public float j;
    public float k;
    public int l;
    public String m;
    public Boolean n;
    public final e7 o;

    public eo0() {
        this.c = new Matrix();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = 255;
        this.m = null;
        this.n = null;
        this.o = new e7();
        this.g = new bo0();
        this.a = new Path();
        this.b = new Path();
    }

    public final void a(bo0 bo0Var, Matrix matrix, Canvas canvas, int i, int i2) {
        int i3;
        float f;
        bo0Var.a.set(matrix);
        Matrix matrix2 = bo0Var.a;
        matrix2.preConcat(bo0Var.j);
        canvas.save();
        char c = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = bo0Var.b;
            if (i4 >= arrayList.size()) {
                canvas.restore();
                return;
            }
            co0 co0Var = (co0) arrayList.get(i4);
            if (co0Var instanceof bo0) {
                a((bo0) co0Var, matrix2, canvas, i, i2);
            } else {
                if (co0Var instanceof do0) {
                    do0 do0Var = (do0) co0Var;
                    float f2 = i / this.j;
                    float f3 = i2 / this.k;
                    float fMin = Math.min(f2, f3);
                    Matrix matrix3 = this.c;
                    matrix3.set(matrix2);
                    matrix3.postScale(f2, f3);
                    float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                    matrix2.mapVectors(fArr);
                    float fHypot = (float) Math.hypot(fArr[c], fArr[1]);
                    i3 = i4;
                    float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                    float f4 = (fArr[0] * fArr[3]) - (fArr[1] * fArr[2]);
                    float fMax = Math.max(fHypot, fHypot2);
                    float fAbs = fMax > 0.0f ? Math.abs(f4) / fMax : 0.0f;
                    if (fAbs != 0.0f) {
                        do0Var.getClass();
                        Path path = this.a;
                        path.reset();
                        x30[] x30VarArr = do0Var.a;
                        if (x30VarArr != null) {
                            x30.b(x30VarArr, path);
                        }
                        Path path2 = this.b;
                        path2.reset();
                        if (do0Var instanceof zn0) {
                            path2.setFillType(do0Var.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            path2.addPath(path, matrix3);
                            canvas.clipPath(path2);
                        } else {
                            ao0 ao0Var = (ao0) do0Var;
                            float f5 = ao0Var.j;
                            if (f5 != 0.0f || ao0Var.k != 1.0f) {
                                float f6 = ao0Var.l;
                                float f7 = (f5 + f6) % 1.0f;
                                float f8 = (ao0Var.k + f6) % 1.0f;
                                if (this.f == null) {
                                    this.f = new PathMeasure();
                                }
                                this.f.setPath(path, false);
                                float length = this.f.getLength();
                                float f9 = f7 * length;
                                float f10 = f8 * length;
                                path.reset();
                                if (f9 > f10) {
                                    this.f.getSegment(f9, length, path, true);
                                    f = 0.0f;
                                    this.f.getSegment(0.0f, f10, path, true);
                                } else {
                                    f = 0.0f;
                                    this.f.getSegment(f9, f10, path, true);
                                }
                                path.rLineTo(f, f);
                            }
                            path2.addPath(path, matrix3);
                            jc jcVar = ao0Var.g;
                            if ((((Shader) jcVar.b) == null && jcVar.a == 0) ? false : true) {
                                if (this.e == null) {
                                    Paint paint = new Paint(1);
                                    this.e = paint;
                                    paint.setStyle(Paint.Style.FILL);
                                }
                                Paint paint2 = this.e;
                                Object obj = jcVar.b;
                                if (((Shader) obj) != null) {
                                    Shader shader = (Shader) obj;
                                    shader.setLocalMatrix(matrix3);
                                    paint2.setShader(shader);
                                    paint2.setAlpha(Math.round(ao0Var.i * 255.0f));
                                } else {
                                    paint2.setShader(null);
                                    paint2.setAlpha(255);
                                    int i5 = jcVar.a;
                                    float f11 = ao0Var.i;
                                    PorterDuff.Mode mode = ho0.o;
                                    paint2.setColor((i5 & 16777215) | (((int) (Color.alpha(i5) * f11)) << 24));
                                }
                                paint2.setColorFilter(null);
                                path2.setFillType(ao0Var.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                canvas.drawPath(path2, paint2);
                            }
                            jc jcVar2 = ao0Var.e;
                            if (((Shader) jcVar2.b) != null || jcVar2.a != 0) {
                                if (this.d == null) {
                                    Paint paint3 = new Paint(1);
                                    this.d = paint3;
                                    paint3.setStyle(Paint.Style.STROKE);
                                }
                                Paint paint4 = this.d;
                                Paint.Join join = ao0Var.n;
                                if (join != null) {
                                    paint4.setStrokeJoin(join);
                                }
                                Paint.Cap cap = ao0Var.m;
                                if (cap != null) {
                                    paint4.setStrokeCap(cap);
                                }
                                paint4.setStrokeMiter(ao0Var.o);
                                Object obj2 = jcVar2.b;
                                if (((Shader) obj2) != null) {
                                    Shader shader2 = (Shader) obj2;
                                    shader2.setLocalMatrix(matrix3);
                                    paint4.setShader(shader2);
                                    paint4.setAlpha(Math.round(ao0Var.h * 255.0f));
                                } else {
                                    paint4.setShader(null);
                                    paint4.setAlpha(255);
                                    int i6 = jcVar2.a;
                                    float f12 = ao0Var.h;
                                    PorterDuff.Mode mode2 = ho0.o;
                                    paint4.setColor((i6 & 16777215) | (((int) (Color.alpha(i6) * f12)) << 24));
                                }
                                paint4.setColorFilter(null);
                                paint4.setStrokeWidth(ao0Var.f * fAbs * fMin);
                                canvas.drawPath(path2, paint4);
                            }
                        }
                    }
                }
                i4 = i3 + 1;
                c = 0;
            }
            i3 = i4;
            i4 = i3 + 1;
            c = 0;
        }
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.l;
    }

    public void setAlpha(float f) {
        setRootAlpha((int) (f * 255.0f));
    }

    public void setRootAlpha(int i) {
        this.l = i;
    }

    public eo0(eo0 eo0Var) {
        this.c = new Matrix();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = 255;
        this.m = null;
        this.n = null;
        e7 e7Var = new e7(0);
        this.o = e7Var;
        this.g = new bo0(eo0Var.g, e7Var);
        this.a = new Path(eo0Var.a);
        this.b = new Path(eo0Var.b);
        this.h = eo0Var.h;
        this.i = eo0Var.i;
        this.j = eo0Var.j;
        this.k = eo0Var.k;
        this.l = eo0Var.l;
        this.m = eo0Var.m;
        String str = eo0Var.m;
        if (str != null) {
            e7Var.put(str, this);
        }
        this.n = eo0Var.n;
    }
}
