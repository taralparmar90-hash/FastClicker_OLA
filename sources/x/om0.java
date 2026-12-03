package x;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class om0 extends vs {
    public static final Class h;
    public static final Constructor i;
    public static final Method j;
    public static final Method k;

    static {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        i = constructor;
        h = cls;
        j = method2;
        k = method;
    }

    public static boolean G(Object obj, ByteBuffer byteBuffer, int i2, int i3, boolean z) {
        try {
            return ((Boolean) j.invoke(obj, byteBuffer, Integer.valueOf(i2), null, Integer.valueOf(i3), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Typeface H(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) h, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) k.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a A[LOOP:0: B:9:0x0015->B:37:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x005c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0069 A[SYNTHETIC] */
    @Override // x.vs
    public final Typeface u(Context context, dm dmVar, Resources resources, int i2) {
        Object objNewInstance;
        MappedByteBuffer map;
        try {
            objNewInstance = i.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        for (em emVar : dmVar.a) {
            int i3 = emVar.f;
            File fileU = eq.u(context);
            if (fileU != null) {
                try {
                    if (eq.l(fileU, resources, i3)) {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(fileU);
                            try {
                                FileChannel channel = fileInputStream.getChannel();
                                map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                fileInputStream.close();
                            } catch (Throwable th) {
                                try {
                                    fileInputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (IOException unused2) {
                            map = null;
                        }
                        fileU.delete();
                    } else {
                        fileU.delete();
                    }
                    if (map == null) {
                        return null;
                    }
                    if (!G(objNewInstance, map, emVar.e, emVar.b, emVar.c)) {
                        return null;
                    }
                } catch (Throwable th3) {
                    fileU.delete();
                    throw th3;
                }
            }
            map = null;
            if (map == null) {
                return null;
            }
            if (!G(objNewInstance, map, emVar.e, emVar.b, emVar.c)) {
                return null;
            }
        }
        return H(objNewInstance);
    }

    @Override // x.vs
    public final Typeface v(Context context, hm[] hmVarArr, int i2) {
        Object objNewInstance;
        try {
            objNewInstance = i.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        kh0 kh0Var = new kh0(0);
        for (hm hmVar : hmVarArr) {
            Uri uri = hmVar.a;
            ByteBuffer byteBufferA = (ByteBuffer) kh0Var.get(uri);
            if (byteBufferA == null) {
                byteBufferA = eq.A(context, uri);
                kh0Var.put(uri, byteBufferA);
            }
            if (byteBufferA == null) {
                return null;
            }
            if (!G(objNewInstance, byteBufferA, hmVar.b, hmVar.c, hmVar.d)) {
                return null;
            }
        }
        Typeface typefaceH = H(objNewInstance);
        if (typefaceH == null) {
            return null;
        }
        return Typeface.create(typefaceH, i2);
    }
}
