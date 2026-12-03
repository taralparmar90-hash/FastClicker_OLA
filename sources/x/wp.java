package x;

/* JADX INFO: loaded from: classes.dex */
public final class wp {
    public static final p9 d;
    public static final p9 e;
    public static final p9 f;
    public static final p9 g;
    public static final p9 h;
    public static final p9 i;
    public final p9 a;
    public final p9 b;
    public final int c;

    static {
        p9 p9Var = p9.i;
        d = li.h(":");
        e = li.h(":status");
        f = li.h(":method");
        g = li.h(":path");
        h = li.h(":scheme");
        i = li.h(":authority");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public wp(String str, String str2) {
        this(li.h(str), li.h(str2));
        yn0.m(str, "name");
        yn0.m(str2, "value");
        p9 p9Var = p9.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wp)) {
            return false;
        }
        wp wpVar = (wp) obj;
        return yn0.d(this.a, wpVar.a) && yn0.d(this.b, wpVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return this.a.j() + ": " + this.b.j();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public wp(p9 p9Var, String str) {
        this(p9Var, li.h(str));
        yn0.m(p9Var, "name");
        yn0.m(str, "value");
        p9 p9Var2 = p9.i;
    }

    public wp(p9 p9Var, p9 p9Var2) {
        yn0.m(p9Var, "name");
        yn0.m(p9Var2, "value");
        this.a = p9Var;
        this.b = p9Var2;
        this.c = p9Var2.c() + p9Var.c() + 32;
    }
}
