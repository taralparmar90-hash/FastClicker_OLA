package x;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class pm0 extends nm0 {
    public final Class m;
    public final Constructor n;
    public final Method o;
    public final Method p;
    public final Method q;
    public final Method r;
    public final Method s;

    public pm0() {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method methodN;
        Method methodO;
        Method method2;
        Method methodP;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            methodN = N(cls);
            methodO = O(cls);
            method2 = cls.getMethod("freeze", new Class[0]);
            method = cls.getMethod("abortCreation", new Class[0]);
            methodP = P(cls);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            method = null;
            constructor = null;
            methodN = null;
            methodO = null;
            method2 = null;
            methodP = null;
        }
        this.m = cls;
        this.n = constructor;
        this.o = methodN;
        this.p = methodO;
        this.q = method2;
        this.r = method;
        this.s = methodP;
    }

    public static Method N(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    public static Method O(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    public final void I(Object obj) {
        try {
            this.r.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public final boolean J(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.o.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface K(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.m, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.s.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean L(Object obj) {
        try {
            return ((Boolean) this.q.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final Object M() {
        try {
            return this.n.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public Method P(Class cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance((Class<?>) cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // x.nm0, x.vs
    public final Typeface u(Context context, dm dmVar, Resources resources, int i) {
        if (this.o == null) {
            return super.u(context, dmVar, resources, i);
        }
        Object objM = M();
        if (objM == null) {
            return null;
        }
        for (em emVar : dmVar.a) {
            if (!J(context, objM, emVar.a, emVar.e, emVar.b, emVar.c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(emVar.d))) {
                I(objM);
                return null;
            }
        }
        if (L(objM)) {
            return K(objM);
        }
        return null;
    }

    @Override // x.nm0, x.vs
    public final Typeface v(Context context, hm[] hmVarArr, int i) {
        Typeface typefaceK;
        if (hmVarArr.length < 1) {
            return null;
        }
        if (this.o == null) {
            hm hmVarA = A(i, hmVarArr);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(hmVarA.a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(hmVarA.c).setItalic(hmVarA.d).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } catch (Throwable th) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException unused) {
                return null;
            }
        }
        HashMap map = new HashMap();
        for (hm hmVar : hmVarArr) {
            if (hmVar.e == 0) {
                Uri uri = hmVar.a;
                if (!map.containsKey(uri)) {
                    map.put(uri, eq.A(context, uri));
                }
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        Object objM = M();
        if (objM == null) {
            return null;
        }
        int length = hmVarArr.length;
        int i2 = 0;
        boolean z = false;
        while (i2 < length) {
            hm hmVar2 = hmVarArr[i2];
            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(hmVar2.a);
            if (byteBuffer != null) {
                try {
                    if (!((Boolean) this.p.invoke(objM, byteBuffer, Integer.valueOf(hmVar2.b), null, Integer.valueOf(hmVar2.c), Integer.valueOf(hmVar2.d ? 1 : 0))).booleanValue()) {
                        I(objM);
                        return null;
                    }
                    z = true;
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            }
            i2++;
            z = z;
        }
        if (!z) {
            I(objM);
            return null;
        }
        if (L(objM) && (typefaceK = K(objM)) != null) {
            return Typeface.create(typefaceK, i);
        }
        return null;
    }

    @Override // x.vs
    public final Typeface y(Context context, Resources resources, int i, String str, int i2) {
        if (this.o == null) {
            return super.y(context, resources, i, str, i2);
        }
        Object objM = M();
        if (objM == null) {
            return null;
        }
        if (!J(context, objM, str, 0, -1, -1, null)) {
            I(objM);
            return null;
        }
        if (L(objM)) {
            return K(objM);
        }
        return null;
    }
}
