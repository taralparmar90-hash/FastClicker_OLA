package x;

/* JADX INFO: loaded from: classes.dex */
public abstract class x80 extends Exception {
    public static final boolean f;
    public static final StackTraceElement[] g;

    static {
        f = System.getProperty("surefire.test.class.path") != null;
        g = new StackTraceElement[0];
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return null;
    }
}
