package x;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class b40 {
    public static final Method a;

    static {
        Method method;
        Method[] methods = Throwable.class.getMethods();
        yn0.l(methods, "throwableMethods");
        int length = methods.length;
        int i = 0;
        while (true) {
            method = null;
            if (i >= length) {
                break;
            }
            Method method2 = methods[i];
            if (yn0.d(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                yn0.l(parameterTypes, "it.parameterTypes");
                if (yn0.d(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i++;
        }
        a = method;
        int length2 = methods.length;
        for (int i2 = 0; i2 < length2 && !yn0.d(methods[i2].getName(), "getSuppressed"); i2++) {
        }
    }
}
