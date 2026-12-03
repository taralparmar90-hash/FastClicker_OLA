package x;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class lb0 {
    public static final ThreadLocal a = new ThreadLocal();
    public static final WeakHashMap b = new WeakHashMap(0);
    public static final Object c = new Object();

    public static Typeface a(Context context, int i) {
        if (context.isRestricted()) {
            return null;
        }
        return b(context, i, new TypedValue(), 0, null, false, false);
    }

    public static Typeface b(Context context, int i, TypedValue typedValue, int i2, va0 va0Var, boolean z, boolean z2) {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i) + "\" (" + Integer.toHexString(i) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceA = null;
        if (string.startsWith("res/")) {
            int i3 = typedValue.assetCookie;
            zu zuVar = mm0.b;
            Typeface typeface = (Typeface) zuVar.a(mm0.b(resources, i, string, i3, i2));
            if (typeface != null) {
                if (va0Var != null) {
                    va0Var.r(typeface);
                }
                typefaceA = typeface;
            } else if (!z2) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        cm cmVarC = eq.C(resources.getXml(i), resources);
                        if (cmVarC != null) {
                            typefaceA = mm0.a(context, cmVarC, resources, i, string, typedValue.assetCookie, i2, va0Var, z);
                        } else if (va0Var != null) {
                            va0Var.q(-3);
                        }
                    } else {
                        int i4 = typedValue.assetCookie;
                        Typeface typefaceY = mm0.a.y(context, resources, i, string, i2);
                        if (typefaceY != null) {
                            zuVar.b(mm0.b(resources, i, string, i4, i2), typefaceY);
                        }
                        if (va0Var != null) {
                            if (typefaceY != null) {
                                va0Var.r(typefaceY);
                            } else {
                                va0Var.q(-3);
                            }
                        }
                        typefaceA = typefaceY;
                    }
                } catch (IOException | XmlPullParserException unused) {
                    if (va0Var != null) {
                        va0Var.q(-3);
                    }
                }
            }
        } else if (va0Var != null) {
            va0Var.q(-3);
        }
        if (typefaceA != null || va0Var != null || z2) {
            return typefaceA;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
    }
}
