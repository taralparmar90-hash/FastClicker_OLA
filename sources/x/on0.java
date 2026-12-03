package x;

/* JADX INFO: loaded from: classes.dex */
public final class on0 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public on0(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean a(on0 on0Var) {
        return d() && on0Var.d() && this.a <= on0Var.a && this.b <= on0Var.b && this.c >= on0Var.c && this.d >= on0Var.d;
    }

    public final boolean b(fn0 fn0Var) {
        int i = (fn0Var.b + fn0Var.d) / 2;
        int i2 = (fn0Var.c + fn0Var.e) / 2;
        return i >= this.a && i <= this.c && i2 >= this.b && i2 <= this.d;
    }

    public final int c() {
        return this.d - this.b;
    }

    public final boolean d() {
        return this.c - this.a > 0 && c() > 0;
    }
}
