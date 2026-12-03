package x;

import android.content.Context;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class dn {
    public static final kh0 b = new kh0();
    public final /* synthetic */ jn a;

    public dn(jn jnVar) {
        this.a = jnVar;
    }

    public static Class b(ClassLoader classLoader, String str) throws ClassNotFoundException {
        kh0 kh0Var = b;
        kh0 kh0Var2 = (kh0) kh0Var.get(classLoader);
        if (kh0Var2 == null) {
            kh0Var2 = new kh0();
            kh0Var.put(classLoader, kh0Var2);
        }
        Class cls = (Class) kh0Var2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        kh0Var2.put(str, cls2);
        return cls2;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new qm(th0.i("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new qm(th0.i("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final rm a(String str) {
        Context context = this.a.t.A;
        Object obj = rm.X;
        try {
            return (rm) c(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (IllegalAccessException e) {
            throw new qm(th0.i("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new qm(th0.i("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new qm(th0.i("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new qm(th0.i("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
