package x;

/* JADX INFO: loaded from: classes.dex */
public abstract class fs0 {
    public final ns0 a;
    public fs[] b;

    public fs0() {
        this(new ns0());
    }

    public final void a() {
        fs[] fsVarArr = this.b;
        if (fsVarArr != null) {
            fs fsVarF = fsVarArr[eq.v(1)];
            fs fsVarF2 = this.b[eq.v(2)];
            ns0 ns0Var = this.a;
            if (fsVarF2 == null) {
                fsVarF2 = ns0Var.a.f(2);
            }
            if (fsVarF == null) {
                fsVarF = ns0Var.a.f(1);
            }
            g(fs.a(fsVarF, fsVarF2));
            fs fsVar = this.b[eq.v(16)];
            if (fsVar != null) {
                f(fsVar);
            }
            fs fsVar2 = this.b[eq.v(32)];
            if (fsVar2 != null) {
                d(fsVar2);
            }
            fs fsVar3 = this.b[eq.v(64)];
            if (fsVar3 != null) {
                h(fsVar3);
            }
        }
    }

    public abstract ns0 b();

    public void c(int i, fs fsVar) {
        if (this.b == null) {
            this.b = new fs[9];
        }
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[eq.v(i2)] = fsVar;
            }
        }
    }

    public void d(fs fsVar) {
    }

    public abstract void e(fs fsVar);

    public void f(fs fsVar) {
    }

    public abstract void g(fs fsVar);

    public void h(fs fsVar) {
    }

    public fs0(ns0 ns0Var) {
        this.a = ns0Var;
    }
}
