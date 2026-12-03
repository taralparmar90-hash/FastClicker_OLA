package x;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class dh0 {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public dh0() {
        d(0.0f, 270.0f, 0.0f);
    }

    public final void a(float f) {
        float f2 = this.e;
        if (f2 == f) {
            return;
        }
        float f3 = ((f - f2) + 360.0f) % 360.0f;
        if (f3 > 180.0f) {
            return;
        }
        float f4 = this.c;
        float f5 = this.d;
        zg0 zg0Var = new zg0(f4, f5, f4, f5);
        zg0Var.f = this.e;
        zg0Var.g = f3;
        this.h.add(new xg0(zg0Var));
        this.e = f;
    }

    public final void b(Matrix matrix, Path path) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((bh0) arrayList.get(i)).a(matrix, path);
        }
    }

    public final void c(float f, float f2) {
        ah0 ah0Var = new ah0();
        ah0Var.b = f;
        ah0Var.c = f2;
        this.g.add(ah0Var);
        yg0 yg0Var = new yg0(ah0Var, this.c, this.d);
        float fB = yg0Var.b() + 270.0f;
        float fB2 = yg0Var.b() + 270.0f;
        a(fB);
        this.h.add(yg0Var);
        this.e = fB2;
        this.c = f;
        this.d = f2;
    }

    public final void d(float f, float f2, float f3) {
        this.a = 0.0f;
        this.b = f;
        this.c = 0.0f;
        this.d = f;
        this.e = f2;
        this.f = (f2 + f3) % 360.0f;
        this.g.clear();
        this.h.clear();
    }
}
