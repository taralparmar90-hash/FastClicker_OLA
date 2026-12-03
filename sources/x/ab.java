package x;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class ab {
    public static final Charset a;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        yn0.l(charsetForName, "forName(\"UTF-8\")");
        a = charsetForName;
        yn0.l(Charset.forName("UTF-16"), "forName(\"UTF-16\")");
        yn0.l(Charset.forName("UTF-16BE"), "forName(\"UTF-16BE\")");
        yn0.l(Charset.forName("UTF-16LE"), "forName(\"UTF-16LE\")");
        yn0.l(Charset.forName("US-ASCII"), "forName(\"US-ASCII\")");
        yn0.l(Charset.forName("ISO-8859-1"), "forName(\"ISO-8859-1\")");
    }
}
