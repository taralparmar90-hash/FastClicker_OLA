package x;

/* JADX INFO: loaded from: classes.dex */
public final class pi0 {
    public final e70 a;
    public final int b;
    public final String c;

    public pi0(e70 e70Var, int i, String str) {
        this.a = e70Var;
        this.b = i;
        this.c = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a == e70.g ? "HTTP/1.0" : "HTTP/1.1");
        sb.append(' ');
        sb.append(this.b);
        sb.append(' ');
        sb.append(this.c);
        String string = sb.toString();
        yn0.l(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
