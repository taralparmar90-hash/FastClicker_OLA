package x;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class ob0 implements Closeable {
    public final v4 f;
    public final e70 g;
    public final String h;
    public final int i;
    public final up j;
    public final zp k;
    public final qb0 l;
    public final ob0 m;
    public final ob0 n;
    public final ob0 o;
    public final long p;
    public final long q;
    public final hk r;

    public ob0(v4 v4Var, e70 e70Var, String str, int i, up upVar, zp zpVar, qb0 qb0Var, ob0 ob0Var, ob0 ob0Var2, ob0 ob0Var3, long j, long j2, hk hkVar) {
        this.f = v4Var;
        this.g = e70Var;
        this.h = str;
        this.i = i;
        this.j = upVar;
        this.k = zpVar;
        this.l = qb0Var;
        this.m = ob0Var;
        this.n = ob0Var2;
        this.o = ob0Var3;
        this.p = j;
        this.q = j2;
        this.r = hkVar;
    }

    public static String a(ob0 ob0Var, String str) {
        ob0Var.getClass();
        String strA = ob0Var.k.a(str);
        if (strA == null) {
            return null;
        }
        return strA;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        qb0 qb0Var = this.l;
        if (qb0Var == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed".toString());
        }
        qb0Var.close();
    }

    public final nb0 n() {
        nb0 nb0Var = new nb0();
        nb0Var.a = this.f;
        nb0Var.b = this.g;
        nb0Var.c = this.i;
        nb0Var.d = this.h;
        nb0Var.e = this.j;
        nb0Var.f = this.k.c();
        nb0Var.g = this.l;
        nb0Var.h = this.m;
        nb0Var.i = this.n;
        nb0Var.j = this.o;
        nb0Var.k = this.p;
        nb0Var.l = this.q;
        nb0Var.m = this.r;
        return nb0Var;
    }

    public final String toString() {
        return "Response{protocol=" + this.g + ", code=" + this.i + ", message=" + this.h + ", url=" + ((pr) this.f.b) + '}';
    }
}
