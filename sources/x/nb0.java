package x;

/* JADX INFO: loaded from: classes.dex */
public final class nb0 {
    public v4 a;
    public e70 b;
    public String d;
    public up e;
    public qb0 g;
    public ob0 h;
    public ob0 i;
    public ob0 j;
    public long k;
    public long l;
    public hk m;
    public int c = -1;
    public yp f = new yp();

    public static void b(String str, ob0 ob0Var) {
        if (ob0Var != null) {
            if (ob0Var.l != null) {
                throw new IllegalArgumentException(str.concat(".body != null").toString());
            }
            if (ob0Var.m != null) {
                throw new IllegalArgumentException(str.concat(".networkResponse != null").toString());
            }
            if (ob0Var.n != null) {
                throw new IllegalArgumentException(str.concat(".cacheResponse != null").toString());
            }
            if (ob0Var.o != null) {
                throw new IllegalArgumentException(str.concat(".priorResponse != null").toString());
            }
        }
    }

    public final ob0 a() {
        int i = this.c;
        if (i < 0) {
            throw new IllegalStateException(("code < 0: " + this.c).toString());
        }
        v4 v4Var = this.a;
        if (v4Var == null) {
            throw new IllegalStateException("request == null".toString());
        }
        e70 e70Var = this.b;
        if (e70Var == null) {
            throw new IllegalStateException("protocol == null".toString());
        }
        String str = this.d;
        if (str != null) {
            return new ob0(v4Var, e70Var, str, i, this.e, this.f.b(), this.g, this.h, this.i, this.j, this.k, this.l, this.m);
        }
        throw new IllegalStateException("message == null".toString());
    }
}
