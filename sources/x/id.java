package x;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import android.util.Xml;
import com.fastclicker.link.core.LinkWire;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class id {
    public boolean a = false;
    public int b;
    public int c;
    public float d;
    public String e;
    public boolean f;
    public int g;

    public id(id idVar, Object obj) {
        idVar.getClass();
        this.b = idVar.b;
        b(obj);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0064 A[PHI: r12
  0x0064: PHI (r12v4 int) = (r12v0 int), (r12v1 int) binds: [B:18:0x0062, B:22:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    public static void a(Context context, XmlResourceParser xmlResourceParser, HashMap map) {
        int resourceId;
        float dimension;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), h70.d);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        int i = 0;
        boolean z = false;
        Object string2 = null;
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            int i3 = 1;
            if (index == 0) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == 10) {
                string = typedArrayObtainStyledAttributes.getString(index);
                z = true;
            } else if (index == 1) {
                string2 = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                i = 6;
            } else {
                int i4 = 3;
                if (index == 3) {
                    string2 = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                    i = i4;
                } else {
                    i4 = 4;
                    if (index == 2) {
                        string2 = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                    } else {
                        if (index == 7) {
                            dimension = TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics());
                        } else if (index == 4) {
                            dimension = typedArrayObtainStyledAttributes.getDimension(index, 0.0f);
                        } else {
                            i4 = 5;
                            if (index == 5) {
                                string2 = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                                i = 2;
                            } else {
                                if (index == 6) {
                                    resourceId = typedArrayObtainStyledAttributes.getInteger(index, -1);
                                } else if (index == 9) {
                                    string2 = typedArrayObtainStyledAttributes.getString(index);
                                } else {
                                    i3 = 8;
                                    if (index == 8) {
                                        resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                        if (resourceId == -1) {
                                            resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                                        }
                                    }
                                }
                                string2 = Integer.valueOf(resourceId);
                                i = i3;
                            }
                        }
                        string2 = Float.valueOf(dimension);
                        i = 7;
                    }
                    i = i4;
                }
            }
        }
        if (string != null && string2 != null) {
            id idVar = new id();
            idVar.b = i;
            idVar.a = z;
            idVar.b(string2);
            map.put(string, idVar);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void b(Object obj) {
        switch (th0.u(this.b)) {
            case 0:
            case 7:
                this.c = ((Integer) obj).intValue();
                break;
            case 1:
            case LinkWire.F_DESTROY /* 6 */:
                this.d = ((Float) obj).floatValue();
                break;
            case 2:
            case LinkWire.F_EXIT /* 3 */:
                this.g = ((Integer) obj).intValue();
                break;
            case LinkWire.F_ERROR /* 4 */:
                this.e = (String) obj;
                break;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                this.f = ((Boolean) obj).booleanValue();
                break;
        }
    }
}
