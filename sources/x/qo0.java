package x;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class qo0 {
    public final e7 a;
    public final e7 b;
    public final e7 c;

    public qo0(e7 e7Var, e7 e7Var2, e7 e7Var3) {
        this.a = e7Var;
        this.b = e7Var2;
        this.c = e7Var3;
    }

    public abstract ro0 a();

    public final Class b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        e7 e7Var = this.c;
        Class cls2 = (Class) e7Var.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        e7Var.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) throws NoSuchMethodException {
        e7 e7Var = this.a;
        Method method = (Method) e7Var.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, qo0.class.getClassLoader()).getDeclaredMethod("read", qo0.class);
        e7Var.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Method d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        e7 e7Var = this.b;
        Method method = (Method) e7Var.get(name);
        if (method != null) {
            return method;
        }
        Class clsB = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsB.getDeclaredMethod("write", cls, qo0.class);
        e7Var.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final Parcelable f(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((ro0) this).e.readParcelable(ro0.class.getClassLoader());
    }

    public final so0 g() {
        String string = ((ro0) this).e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (so0) c(string).invoke(null, a());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
        }
    }

    public abstract void h(int i);

    public final void i(so0 so0Var) {
        if (so0Var == null) {
            ((ro0) this).e.writeString(null);
            return;
        }
        try {
            ((ro0) this).e.writeString(b(so0Var.getClass()).getName());
            ro0 ro0VarA = a();
            try {
                d(so0Var.getClass()).invoke(null, so0Var, ro0VarA);
                int i = ro0VarA.i;
                if (i >= 0) {
                    int i2 = ro0VarA.d.get(i);
                    Parcel parcel = ro0VarA.e;
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(iDataPosition - i2);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (!(e4.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
                }
                throw ((RuntimeException) e4.getCause());
            }
        } catch (ClassNotFoundException e5) {
            throw new RuntimeException(so0Var.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
