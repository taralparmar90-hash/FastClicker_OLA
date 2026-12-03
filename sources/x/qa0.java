package x;

/* JADX INFO: loaded from: classes.dex */
public abstract class qa0 {
    public static final ra0 a;

    static {
        ra0 ra0Var = null;
        try {
            ra0Var = (ra0) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (ra0Var == null) {
            ra0Var = new ra0();
        }
        a = ra0Var;
    }
}
