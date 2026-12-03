package x;

/* JADX INFO: loaded from: classes.dex */
public abstract class do0 extends co0 {
    public x30[] a;
    public String b;
    public int c;
    public final int d;

    public do0() {
        this.a = null;
        this.c = 0;
    }

    public x30[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(x30[] x30VarArr) {
        if (!vt.e(this.a, x30VarArr)) {
            this.a = vt.n(x30VarArr);
            return;
        }
        x30[] x30VarArr2 = this.a;
        for (int i = 0; i < x30VarArr.length; i++) {
            x30VarArr2[i].a = x30VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = x30VarArr[i].b;
                if (i2 < fArr.length) {
                    x30VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public do0(do0 do0Var) {
        this.a = null;
        this.c = 0;
        this.b = do0Var.b;
        this.d = do0Var.d;
        this.a = vt.n(do0Var.a);
    }
}
