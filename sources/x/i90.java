package x;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i90 {
    public final d90 a;
    public final List b;
    public final int c;
    public final hk d;
    public final v4 e;
    public final int f;
    public final int g;
    public final int h;
    public int i;

    public i90(d90 d90Var, List list, int i, hk hkVar, v4 v4Var, int i2, int i3, int i4) {
        yn0.m(d90Var, "call");
        yn0.m(list, "interceptors");
        yn0.m(v4Var, "request");
        this.a = d90Var;
        this.b = list;
        this.c = i;
        this.d = hkVar;
        this.e = v4Var;
        this.f = i2;
        this.g = i3;
        this.h = i4;
    }

    public static i90 a(i90 i90Var, int i, hk hkVar, v4 v4Var, int i2) {
        if ((i2 & 1) != 0) {
            i = i90Var.c;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            hkVar = i90Var.d;
        }
        hk hkVar2 = hkVar;
        if ((i2 & 4) != 0) {
            v4Var = i90Var.e;
        }
        v4 v4Var2 = v4Var;
        int i4 = (i2 & 8) != 0 ? i90Var.f : 0;
        int i5 = (i2 & 16) != 0 ? i90Var.g : 0;
        int i6 = (i2 & 32) != 0 ? i90Var.h : 0;
        i90Var.getClass();
        yn0.m(v4Var2, "request");
        return new i90(i90Var.a, i90Var.b, i3, hkVar2, v4Var2, i4, i5, i6);
    }

    public final ob0 b(v4 v4Var) {
        yn0.m(v4Var, "request");
        List list = this.b;
        int size = list.size();
        int i = this.c;
        if (i >= size) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.i++;
        hk hkVar = this.d;
        if (hkVar != null) {
            if (!hkVar.c.b((pr) v4Var.b)) {
                throw new IllegalStateException(("network interceptor " + list.get(i - 1) + " must retain the same host and port").toString());
            }
            if (this.i != 1) {
                throw new IllegalStateException(("network interceptor " + list.get(i - 1) + " must call proceed() exactly once").toString());
            }
        }
        int i2 = i + 1;
        i90 i90VarA = a(this, i2, null, v4Var, 58);
        ks ksVar = (ks) list.get(i);
        ob0 ob0VarA = ksVar.a(i90VarA);
        if (ob0VarA == null) {
            throw new NullPointerException("interceptor " + ksVar + " returned null");
        }
        if (hkVar != null && i2 < list.size() && i90VarA.i != 1) {
            throw new IllegalStateException(("network interceptor " + ksVar + " must call proceed() exactly once").toString());
        }
        if (ob0VarA.l != null) {
            return ob0VarA;
        }
        throw new IllegalStateException(("interceptor " + ksVar + " returned a response with no body").toString());
    }
}
