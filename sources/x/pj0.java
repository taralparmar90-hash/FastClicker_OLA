package x;

/* JADX INFO: loaded from: classes.dex */
public abstract class pj0 {
    public final String a;
    public final boolean b;
    public rj0 c;
    public long d;

    public pj0(String str, boolean z) {
        yn0.m(str, "name");
        this.a = str;
        this.b = z;
        this.d = -1L;
    }

    public abstract long a();

    public final String toString() {
        return this.a;
    }
}
