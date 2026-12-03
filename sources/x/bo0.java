package x;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class bo0 extends co0 {
    public final Matrix a;
    public final ArrayList b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public final Matrix j;
    public final int k;
    public String l;

    public bo0() {
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = new Matrix();
        this.l = null;
    }

    @Override // x.co0
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((co0) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // x.co0
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean zB = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return zB;
            }
            zB |= ((co0) arrayList.get(i)).b(iArr);
            i++;
        }
    }

    public final void c() {
        Matrix matrix = this.j;
        matrix.reset();
        matrix.postTranslate(-this.d, -this.e);
        matrix.postScale(this.f, this.g);
        matrix.postRotate(this.c, 0.0f, 0.0f);
        matrix.postTranslate(this.h + this.d, this.i + this.e);
    }

    public String getGroupName() {
        return this.l;
    }

    public Matrix getLocalMatrix() {
        return this.j;
    }

    public float getPivotX() {
        return this.d;
    }

    public float getPivotY() {
        return this.e;
    }

    public float getRotation() {
        return this.c;
    }

    public float getScaleX() {
        return this.f;
    }

    public float getScaleY() {
        return this.g;
    }

    public float getTranslateX() {
        return this.h;
    }

    public float getTranslateY() {
        return this.i;
    }

    public void setPivotX(float f) {
        if (f != this.d) {
            this.d = f;
            c();
        }
    }

    public void setPivotY(float f) {
        if (f != this.e) {
            this.e = f;
            c();
        }
    }

    public void setRotation(float f) {
        if (f != this.c) {
            this.c = f;
            c();
        }
    }

    public void setScaleX(float f) {
        if (f != this.f) {
            this.f = f;
            c();
        }
    }

    public void setScaleY(float f) {
        if (f != this.g) {
            this.g = f;
            c();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.h) {
            this.h = f;
            c();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.i) {
            this.i = f;
            c();
        }
    }

    public bo0(bo0 bo0Var, e7 e7Var) {
        do0 zn0Var;
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        Matrix matrix = new Matrix();
        this.j = matrix;
        this.l = null;
        this.c = bo0Var.c;
        this.d = bo0Var.d;
        this.e = bo0Var.e;
        this.f = bo0Var.f;
        this.g = bo0Var.g;
        this.h = bo0Var.h;
        this.i = bo0Var.i;
        String str = bo0Var.l;
        this.l = str;
        this.k = bo0Var.k;
        if (str != null) {
            e7Var.put(str, this);
        }
        matrix.set(bo0Var.j);
        ArrayList arrayList = bo0Var.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof bo0) {
                this.b.add(new bo0((bo0) obj, e7Var));
            } else {
                if (obj instanceof ao0) {
                    ao0 ao0Var = (ao0) obj;
                    ao0 ao0Var2 = new ao0(ao0Var);
                    ao0Var2.f = 0.0f;
                    ao0Var2.h = 1.0f;
                    ao0Var2.i = 1.0f;
                    ao0Var2.j = 0.0f;
                    ao0Var2.k = 1.0f;
                    ao0Var2.l = 0.0f;
                    ao0Var2.m = Paint.Cap.BUTT;
                    ao0Var2.n = Paint.Join.MITER;
                    ao0Var2.o = 4.0f;
                    ao0Var2.e = ao0Var.e;
                    ao0Var2.f = ao0Var.f;
                    ao0Var2.h = ao0Var.h;
                    ao0Var2.g = ao0Var.g;
                    ao0Var2.c = ao0Var.c;
                    ao0Var2.i = ao0Var.i;
                    ao0Var2.j = ao0Var.j;
                    ao0Var2.k = ao0Var.k;
                    ao0Var2.l = ao0Var.l;
                    ao0Var2.m = ao0Var.m;
                    ao0Var2.n = ao0Var.n;
                    ao0Var2.o = ao0Var.o;
                    zn0Var = ao0Var2;
                } else {
                    if (!(obj instanceof zn0)) {
                        throw new IllegalStateException("Unknown object in the tree!");
                    }
                    zn0Var = new zn0((zn0) obj);
                }
                this.b.add(zn0Var);
                Object obj2 = zn0Var.b;
                if (obj2 != null) {
                    e7Var.put(obj2, zn0Var);
                }
            }
        }
    }
}
