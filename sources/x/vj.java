package x;

import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public final class vj {
    public final String a;
    public mj0 b;
    public final StringBuilder c;
    public int d;
    public int e;
    public lj0 f;
    public int g;

    public vj(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i = 0; i < length; i++) {
            char c = (char) (bytes[i] & 255);
            if (c == '?' && str.charAt(i) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb.append(c);
        }
        this.a = sb.toString();
        this.b = mj0.f;
        this.c = new StringBuilder(str.length());
        this.e = -1;
    }

    public final char a() {
        return this.a.charAt(this.d);
    }

    public final boolean b() {
        return this.d < this.a.length() - this.g;
    }

    public final void c(int i) {
        lj0 lj0Var = this.f;
        if (lj0Var == null || i > lj0Var.b) {
            this.f = lj0.e(i, this.b);
        }
    }

    public final void d(char c) {
        this.c.append(c);
    }
}
