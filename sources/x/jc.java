package x;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.accessibility.AccessibilityEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class jc {
    public int a;
    public final Object b;
    public final Object c;

    public jc(Shader shader, ColorStateList colorStateList, int i) {
        this.b = shader;
        this.c = colorStateList;
        this.a = i;
    }

    public static jc b(Resources resources, int i, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        float f;
        float f2;
        int i2;
        Shader radialGradient;
        Shader.TileMode tileMode;
        Shader.TileMode tileMode2;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList colorStateListB = gc.b(resources, xml, attributeSetAsAttributeSet, theme);
                return new jc(null, colorStateListB, colorStateListB.getDefaultColor());
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray typedArrayE = vt.E(resources, theme, attributeSetAsAttributeSet, j70.d);
        float f3 = !vt.x(xml, "startX") ? 0.0f : typedArrayE.getFloat(8, 0.0f);
        float f4 = !vt.x(xml, "startY") ? 0.0f : typedArrayE.getFloat(9, 0.0f);
        float f5 = !vt.x(xml, "endX") ? 0.0f : typedArrayE.getFloat(10, 0.0f);
        float f6 = !vt.x(xml, "endY") ? 0.0f : typedArrayE.getFloat(11, 0.0f);
        float f7 = !vt.x(xml, "centerX") ? 0.0f : typedArrayE.getFloat(3, 0.0f);
        float f8 = !vt.x(xml, "centerY") ? 0.0f : typedArrayE.getFloat(4, 0.0f);
        int i3 = !vt.x(xml, "type") ? 0 : typedArrayE.getInt(2, 0);
        int color = !vt.x(xml, "startColor") ? 0 : typedArrayE.getColor(0, 0);
        boolean zX = vt.x(xml, "centerColor");
        int color2 = !vt.x(xml, "centerColor") ? 0 : typedArrayE.getColor(7, 0);
        int color3 = !vt.x(xml, "endColor") ? 0 : typedArrayE.getColor(1, 0);
        int i4 = !vt.x(xml, "tileMode") ? 0 : typedArrayE.getInt(6, 0);
        float f9 = !vt.x(xml, "gradientRadius") ? 0.0f : typedArrayE.getFloat(5, 0.0f);
        typedArrayE.recycle();
        int depth = xml.getDepth() + 1;
        float f10 = f9;
        ArrayList arrayList = new ArrayList(20);
        float f11 = f6;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f = f5;
            if (next2 == 1) {
                f2 = f4;
                break;
            }
            int depth2 = xml.getDepth();
            f2 = f4;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                TypedArray typedArrayE2 = vt.E(resources, theme, attributeSetAsAttributeSet, j70.e);
                boolean zHasValue = typedArrayE2.hasValue(0);
                boolean zHasValue2 = typedArrayE2.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayE2.getColor(0, 0);
                float f12 = typedArrayE2.getFloat(1, 0.0f);
                typedArrayE2.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f12));
            }
            f5 = f;
            f4 = f2;
        }
        z4 z4Var = arrayList2.size() > 0 ? new z4(arrayList2, arrayList) : null;
        if (z4Var == null) {
            z4Var = zX ? new z4(color, color2, color3) : new z4(color, color3);
        }
        if (i3 == 1) {
            float f13 = f7;
            float f14 = f8;
            i2 = 0;
            if (f10 <= 0.0f) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            int[] iArr = (int[]) z4Var.g;
            float[] fArr = (float[]) z4Var.h;
            if (i4 != 1) {
                tileMode = i4 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode = Shader.TileMode.REPEAT;
            }
            radialGradient = new RadialGradient(f13, f14, f10, iArr, fArr, tileMode);
        } else if (i3 != 2) {
            int[] iArr2 = (int[]) z4Var.g;
            float[] fArr2 = (float[]) z4Var.h;
            if (i4 != 1) {
                tileMode2 = i4 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode2 = Shader.TileMode.REPEAT;
            }
            i2 = 0;
            radialGradient = new LinearGradient(f3, f2, f, f11, iArr2, fArr2, tileMode2);
        } else {
            i2 = 0;
            radialGradient = new SweepGradient(f7, f8, (int[]) z4Var.g, (float[]) z4Var.h);
        }
        return new jc(radialGradient, null, i2);
    }

    public final void a() {
        while (!((LinkedHashMap) this.b).isEmpty()) {
            Consumer consumer = (Consumer) this.c;
            in0 in0VarF = f();
            consumer.accept(in0VarF == null ? null : in0VarF.a);
        }
    }

    public final boolean c() {
        if (((Shader) this.b) == null) {
            Object obj = this.c;
            if (((ColorStateList) obj) != null && ((ColorStateList) obj).isStateful()) {
                return true;
            }
        }
        return false;
    }

    public final void d(int i, int i2, AccessibilityEvent accessibilityEvent) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.b;
        in0 in0Var = (in0) linkedHashMap.get(Integer.valueOf(i));
        Object obj = this.c;
        if (in0Var != null && in0Var.b > i2) {
            ((Consumer) obj).accept(accessibilityEvent);
            return;
        }
        in0 in0Var2 = new in0(i2, accessibilityEvent);
        if (in0Var != null) {
            ((Consumer) obj).accept(in0Var.a);
        }
        num = null;
        if (i2 == 0) {
            linkedHashMap.put(Integer.valueOf(i), in0Var2);
            if (linkedHashMap.size() > this.a) {
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (((in0) entry.getValue()).b == 0) {
                        num = (Integer) entry.getKey();
                        break;
                    }
                }
                if (num != null) {
                    ((Consumer) obj).accept(((in0) linkedHashMap.remove(num)).a);
                    return;
                }
                return;
            }
            return;
        }
        linkedHashMap.remove(Integer.valueOf(i));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        boolean z = false;
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            if (!z && ((in0) entry2.getValue()).b <= i2) {
                linkedHashMap2.put(Integer.valueOf(i), in0Var2);
                z = true;
            }
            linkedHashMap2.put((Integer) entry2.getKey(), (in0) entry2.getValue());
        }
        if (!z) {
            linkedHashMap2.put(Integer.valueOf(i), in0Var2);
        }
        linkedHashMap.clear();
        linkedHashMap.putAll(linkedHashMap2);
        if (linkedHashMap.size() > this.a) {
            for (Integer num : linkedHashMap.keySet()) {
            }
            if (num != null) {
                ((Consumer) obj).accept(((in0) linkedHashMap.remove(num)).a);
            }
        }
    }

    public final boolean e(int[] iArr) {
        if (c()) {
            ColorStateList colorStateList = (ColorStateList) this.c;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != this.a) {
                this.a = colorForState;
                return true;
            }
        }
        return false;
    }

    public final in0 f() {
        Object obj = this.b;
        if (((LinkedHashMap) obj).isEmpty()) {
            return null;
        }
        return (in0) ((LinkedHashMap) obj).remove(((LinkedHashMap) obj).keySet().iterator().next());
    }

    public jc(hc0 hc0Var) {
        this.b = new LinkedHashMap();
        this.a = 4;
        this.c = hc0Var;
    }
}
