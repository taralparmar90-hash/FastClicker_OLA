package x;

/* JADX INFO: loaded from: classes.dex */
public final class v6 extends oo0 {
    public static volatile v6 w;
    public final jg v = new jg();

    public static v6 w1() {
        if (w != null) {
            return w;
        }
        synchronized (v6.class) {
            try {
                if (w == null) {
                    w = new v6();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return w;
    }
}
