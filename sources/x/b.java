package x;

import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final byte[] a;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(ab.a);
        yn0.l(bytes, "this as java.lang.String).getBytes(charset)");
        a = bytes;
    }

    public static final String a(k9 k9Var, long j) throws EOFException {
        yn0.m(k9Var, "<this>");
        if (j > 0) {
            long j2 = j - 1;
            if (k9Var.n(j2) == 13) {
                String strF = k9Var.F(j2, ab.a);
                k9Var.k(2L);
                return strF;
            }
        }
        String strF2 = k9Var.F(j, ab.a);
        k9Var.k(1L);
        return strF2;
    }
}
