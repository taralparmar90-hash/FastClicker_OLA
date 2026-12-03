package x;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import com.fastclicker.R;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class c8 {
    public final b8 a;
    public final b8 b = new b8();
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final int i;
    public final int j;
    public final int k;

    public c8(Context context, b8 b8Var) {
        AttributeSet attributeSet;
        int styleAttribute;
        int next;
        int i = b8Var.f;
        if (i != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(i);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!TextUtils.equals(xml.getName(), "badge")) {
                    throw new XmlPullParserException("Must have a <" + ((Object) "badge") + "> start tag");
                }
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                styleAttribute = attributeSetAsAttributeSet.getStyleAttribute();
                attributeSet = attributeSetAsAttributeSet;
            } catch (IOException | XmlPullParserException e) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i));
                notFoundException.initCause(e);
                throw notFoundException;
            }
        } else {
            attributeSet = null;
            styleAttribute = 0;
        }
        int i2 = styleAttribute == 0 ? R.style.Widget_MaterialComponents_Badge : styleAttribute;
        int[] iArr = m70.a;
        va0.t(context, attributeSet, R.attr.badgeStyle, i2);
        va0.v(context, attributeSet, iArr, R.attr.badgeStyle, i2, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.badgeStyle, i2);
        Resources resources = context.getResources();
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, -1);
        this.i = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_horizontal_edge_offset);
        this.j = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_text_horizontal_edge_offset);
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(14, -1);
        this.e = typedArrayObtainStyledAttributes.getDimension(12, resources.getDimension(R.dimen.m3_badge_size));
        this.g = typedArrayObtainStyledAttributes.getDimension(17, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f = typedArrayObtainStyledAttributes.getDimension(3, resources.getDimension(R.dimen.m3_badge_size));
        this.h = typedArrayObtainStyledAttributes.getDimension(13, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.k = typedArrayObtainStyledAttributes.getInt(24, 1);
        b8 b8Var2 = this.b;
        int i3 = b8Var.n;
        b8Var2.n = i3 == -2 ? 255 : i3;
        int i4 = b8Var.p;
        if (i4 != -2) {
            b8Var2.p = i4;
        } else if (typedArrayObtainStyledAttributes.hasValue(23)) {
            this.b.p = typedArrayObtainStyledAttributes.getInt(23, 0);
        } else {
            this.b.p = -1;
        }
        String str = b8Var.o;
        if (str != null) {
            this.b.o = str;
        } else if (typedArrayObtainStyledAttributes.hasValue(7)) {
            this.b.o = typedArrayObtainStyledAttributes.getString(7);
        }
        b8 b8Var3 = this.b;
        b8Var3.t = b8Var.t;
        CharSequence charSequence = b8Var.u;
        b8Var3.u = charSequence == null ? context.getString(R.string.mtrl_badge_numberless_content_description) : charSequence;
        b8 b8Var4 = this.b;
        int i5 = b8Var.v;
        b8Var4.v = i5 == 0 ? R.plurals.mtrl_badge_content_description : i5;
        int i6 = b8Var.w;
        b8Var4.w = i6 == 0 ? R.string.mtrl_exceed_max_badge_number_content_description : i6;
        Boolean bool = b8Var.y;
        b8Var4.y = Boolean.valueOf(bool == null || bool.booleanValue());
        b8 b8Var5 = this.b;
        int i7 = b8Var.q;
        b8Var5.q = i7 == -2 ? typedArrayObtainStyledAttributes.getInt(21, -2) : i7;
        b8 b8Var6 = this.b;
        int i8 = b8Var.r;
        b8Var6.r = i8 == -2 ? typedArrayObtainStyledAttributes.getInt(22, -2) : i8;
        b8 b8Var7 = this.b;
        Integer num = b8Var.j;
        b8Var7.j = Integer.valueOf(num == null ? typedArrayObtainStyledAttributes.getResourceId(5, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num.intValue());
        b8 b8Var8 = this.b;
        Integer num2 = b8Var.k;
        b8Var8.k = Integer.valueOf(num2 == null ? typedArrayObtainStyledAttributes.getResourceId(6, 0) : num2.intValue());
        b8 b8Var9 = this.b;
        Integer num3 = b8Var.l;
        b8Var9.l = Integer.valueOf(num3 == null ? typedArrayObtainStyledAttributes.getResourceId(15, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num3.intValue());
        b8 b8Var10 = this.b;
        Integer num4 = b8Var.m;
        b8Var10.m = Integer.valueOf(num4 == null ? typedArrayObtainStyledAttributes.getResourceId(16, 0) : num4.intValue());
        b8 b8Var11 = this.b;
        Integer num5 = b8Var.g;
        b8Var11.g = Integer.valueOf(num5 == null ? yn0.y(context, typedArrayObtainStyledAttributes, 1).getDefaultColor() : num5.intValue());
        b8 b8Var12 = this.b;
        Integer num6 = b8Var.i;
        b8Var12.i = Integer.valueOf(num6 == null ? typedArrayObtainStyledAttributes.getResourceId(8, R.style.TextAppearance_MaterialComponents_Badge) : num6.intValue());
        Integer num7 = b8Var.h;
        if (num7 != null) {
            this.b.h = num7;
        } else if (typedArrayObtainStyledAttributes.hasValue(9)) {
            this.b.h = Integer.valueOf(yn0.y(context, typedArrayObtainStyledAttributes, 9).getDefaultColor());
        } else {
            int iIntValue = this.b.i.intValue();
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iIntValue, m70.D);
            typedArrayObtainStyledAttributes2.getDimension(0, 0.0f);
            ColorStateList colorStateListY = yn0.y(context, typedArrayObtainStyledAttributes2, 3);
            yn0.y(context, typedArrayObtainStyledAttributes2, 4);
            yn0.y(context, typedArrayObtainStyledAttributes2, 5);
            typedArrayObtainStyledAttributes2.getInt(2, 0);
            typedArrayObtainStyledAttributes2.getInt(1, 1);
            int i9 = typedArrayObtainStyledAttributes2.hasValue(12) ? 12 : 10;
            typedArrayObtainStyledAttributes2.getResourceId(i9, 0);
            typedArrayObtainStyledAttributes2.getString(i9);
            typedArrayObtainStyledAttributes2.getBoolean(14, false);
            yn0.y(context, typedArrayObtainStyledAttributes2, 6);
            typedArrayObtainStyledAttributes2.getFloat(7, 0.0f);
            typedArrayObtainStyledAttributes2.getFloat(8, 0.0f);
            typedArrayObtainStyledAttributes2.getFloat(9, 0.0f);
            typedArrayObtainStyledAttributes2.recycle();
            TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(iIntValue, m70.s);
            typedArrayObtainStyledAttributes3.hasValue(0);
            typedArrayObtainStyledAttributes3.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes3.recycle();
            this.b.h = Integer.valueOf(colorStateListY.getDefaultColor());
        }
        b8 b8Var13 = this.b;
        Integer num8 = b8Var.f16x;
        b8Var13.f16x = Integer.valueOf(num8 == null ? typedArrayObtainStyledAttributes.getInt(2, 8388661) : num8.intValue());
        b8 b8Var14 = this.b;
        Integer num9 = b8Var.z;
        b8Var14.z = Integer.valueOf(num9 == null ? typedArrayObtainStyledAttributes.getDimensionPixelSize(11, resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding)) : num9.intValue());
        b8 b8Var15 = this.b;
        Integer num10 = b8Var.A;
        b8Var15.A = Integer.valueOf(num10 == null ? typedArrayObtainStyledAttributes.getDimensionPixelSize(10, resources.getDimensionPixelSize(R.dimen.m3_badge_with_text_vertical_padding)) : num10.intValue());
        b8 b8Var16 = this.b;
        Integer num11 = b8Var.B;
        b8Var16.B = Integer.valueOf(num11 == null ? typedArrayObtainStyledAttributes.getDimensionPixelOffset(18, 0) : num11.intValue());
        b8 b8Var17 = this.b;
        Integer num12 = b8Var.C;
        b8Var17.C = Integer.valueOf(num12 == null ? typedArrayObtainStyledAttributes.getDimensionPixelOffset(25, 0) : num12.intValue());
        b8 b8Var18 = this.b;
        Integer num13 = b8Var.D;
        b8Var18.D = Integer.valueOf(num13 == null ? typedArrayObtainStyledAttributes.getDimensionPixelOffset(19, b8Var18.B.intValue()) : num13.intValue());
        b8 b8Var19 = this.b;
        Integer num14 = b8Var.E;
        b8Var19.E = Integer.valueOf(num14 == null ? typedArrayObtainStyledAttributes.getDimensionPixelOffset(26, b8Var19.C.intValue()) : num14.intValue());
        b8 b8Var20 = this.b;
        Integer num15 = b8Var.H;
        b8Var20.H = Integer.valueOf(num15 == null ? typedArrayObtainStyledAttributes.getDimensionPixelOffset(20, 0) : num15.intValue());
        b8 b8Var21 = this.b;
        Integer num16 = b8Var.F;
        b8Var21.F = Integer.valueOf(num16 == null ? 0 : num16.intValue());
        b8 b8Var22 = this.b;
        Integer num17 = b8Var.G;
        b8Var22.G = Integer.valueOf(num17 == null ? 0 : num17.intValue());
        b8 b8Var23 = this.b;
        Boolean bool2 = b8Var.I;
        b8Var23.I = Boolean.valueOf(bool2 == null ? typedArrayObtainStyledAttributes.getBoolean(0, false) : bool2.booleanValue());
        typedArrayObtainStyledAttributes.recycle();
        Locale locale = b8Var.s;
        if (locale == null) {
            this.b.s = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            this.b.s = locale;
        }
        this.a = b8Var;
    }
}
