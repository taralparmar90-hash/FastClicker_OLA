package x;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ob {
    public static final ob c = new ob();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap map, nb nbVar, bt btVar, Class cls) {
        bt btVar2 = (bt) map.get(nbVar);
        if (btVar2 == null || btVar == btVar2) {
            if (btVar2 == null) {
                map.put(nbVar, btVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + nbVar.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + btVar2 + ", new value " + btVar);
    }

    public final mb a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.a;
        if (superclass != null) {
            mb mbVarA = (mb) map2.get(superclass);
            if (mbVarA == null) {
                mbVarA = a(superclass, null);
            }
            map.putAll(mbVarA.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            mb mbVarA2 = (mb) map2.get(cls2);
            if (mbVarA2 == null) {
                mbVarA2 = a(cls2, null);
            }
            for (Map.Entry entry : mbVarA2.b.entrySet()) {
                b(map, (nb) entry.getKey(), (bt) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            c30 c30Var = (c30) method.getAnnotation(c30.class);
            if (c30Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!ht.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i = 1;
                }
                bt btVarValue = c30Var.value();
                if (parameterTypes.length > 1) {
                    if (!bt.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (btVarValue != bt.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                b(map, new nb(i, method), btVarValue, cls);
                z = true;
            }
        }
        mb mbVar = new mb(map);
        map2.put(cls, mbVar);
        this.b.put(cls, Boolean.valueOf(z));
        return mbVar;
    }
}
