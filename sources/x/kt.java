package x;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class kt {
    public static final HashMap a = new HashMap();
    public static final HashMap b = new HashMap();

    public static void a(Constructor constructor, Object obj) {
        try {
            Object objNewInstance = constructor.newInstance(obj);
            yn0.l(objNewInstance, "{\n            constructo…tance(`object`)\n        }");
            th0.r(objNewInstance);
            throw null;
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0103 A[PHI: r1
  0x0103: PHI (r1v6 java.util.List) = (r1v4 java.util.List), (r1v4 java.util.List), (r1v13 java.util.List) binds: [B:49:0x00e1, B:51:0x00e7, B:55:0x00f5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x010f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0113  */
    /* JADX WARN: Code duplicated, block: B:83:0x0138 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static int b(Class cls) {
        Constructor declaredConstructor;
        Class superclass;
        Class<?>[] interfaces;
        int length;
        Class<?> cls2;
        HashMap map = a;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int i = 1;
        if (cls.getCanonicalName() != null) {
            List arrayList = null;
            try {
                Package r4 = cls.getPackage();
                String canonicalName = cls.getCanonicalName();
                String name = r4 != null ? r4.getName() : "";
                yn0.l(name, "fullPackage");
                if (name.length() != 0) {
                    yn0.l(canonicalName, "name");
                    canonicalName = canonicalName.substring(name.length() + 1);
                    yn0.l(canonicalName, "this as java.lang.String).substring(startIndex)");
                }
                yn0.l(canonicalName, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
                String strConcat = wi0.g0(canonicalName, ".", "_").concat("_LifecycleAdapter");
                if (name.length() != 0) {
                    strConcat = name + '.' + strConcat;
                }
                declaredConstructor = Class.forName(strConcat).getDeclaredConstructor(cls);
                if (!declaredConstructor.isAccessible()) {
                    declaredConstructor.setAccessible(true);
                }
            } catch (ClassNotFoundException unused) {
                declaredConstructor = null;
            } catch (NoSuchMethodException e) {
                throw new RuntimeException(e);
            }
            HashMap map2 = b;
            if (declaredConstructor != null) {
                arrayList = oo0.w0(declaredConstructor);
            } else {
                ob obVar = ob.c;
                HashMap map3 = obVar.b;
                Boolean bool = (Boolean) map3.get(cls);
                if (bool == null) {
                    try {
                        Method[] declaredMethods = cls.getDeclaredMethods();
                        for (Method method : declaredMethods) {
                            if (((c30) method.getAnnotation(c30.class)) != null) {
                                obVar.a(cls, declaredMethods);
                            }
                        }
                        map3.put(cls, Boolean.FALSE);
                        superclass = cls.getSuperclass();
                        if (superclass == null) {
                            interfaces = cls.getInterfaces();
                            yn0.l(interfaces, "klass.interfaces");
                            length = interfaces.length;
                            for (int i2 = 0; i2 < length; i2++) {
                                cls2 = interfaces[i2];
                                if (cls2 == null) {
                                }
                            }
                            if (arrayList != null) {
                            }
                        } else {
                            interfaces = cls.getInterfaces();
                            yn0.l(interfaces, "klass.interfaces");
                            length = interfaces.length;
                            while (i2 < length) {
                                cls2 = interfaces[i2];
                                if (cls2 == null) {
                                }
                            }
                            if (arrayList != null) {
                            }
                        }
                    } catch (NoClassDefFoundError e2) {
                        throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e2);
                    }
                } else if (!bool.booleanValue()) {
                    superclass = cls.getSuperclass();
                    if (superclass == null && gt.class.isAssignableFrom(superclass)) {
                        yn0.l(superclass, "superclass");
                        if (b(superclass) != 1) {
                            Object obj = map2.get(superclass);
                            yn0.j(obj);
                            arrayList = new ArrayList((Collection) obj);
                            interfaces = cls.getInterfaces();
                            yn0.l(interfaces, "klass.interfaces");
                            length = interfaces.length;
                            while (i2 < length) {
                                cls2 = interfaces[i2];
                                if (cls2 == null) {
                                }
                            }
                            if (arrayList != null) {
                            }
                        }
                    } else {
                        interfaces = cls.getInterfaces();
                        yn0.l(interfaces, "klass.interfaces");
                        length = interfaces.length;
                        while (i2 < length) {
                            cls2 = interfaces[i2];
                            if (cls2 == null && gt.class.isAssignableFrom(cls2)) {
                                yn0.l(cls2, "intrface");
                                if (b(cls2) != 1) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    Object obj2 = map2.get(cls2);
                                    yn0.j(obj2);
                                    arrayList.addAll((Collection) obj2);
                                }
                            }
                        }
                        if (arrayList != null) {
                        }
                    }
                }
            }
            map2.put(cls, arrayList);
            i = 2;
        }
        map.put(cls, Integer.valueOf(i));
        return i;
    }
}
