package x;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.fastclicker.link.core.LinkWire;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class wd {
    public static final int[] d = {0, 4, 8};
    public static final SparseIntArray e;
    public static final SparseIntArray f;
    public final HashMap a = new HashMap();
    public final boolean b = true;
    public final HashMap c = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        e = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f = sparseIntArray2;
        sparseIntArray.append(82, 25);
        sparseIntArray.append(83, 26);
        sparseIntArray.append(85, 29);
        sparseIntArray.append(86, 30);
        sparseIntArray.append(92, 36);
        sparseIntArray.append(91, 35);
        sparseIntArray.append(63, 4);
        sparseIntArray.append(62, 3);
        sparseIntArray.append(58, 1);
        sparseIntArray.append(60, 91);
        sparseIntArray.append(59, 92);
        sparseIntArray.append(101, 6);
        sparseIntArray.append(102, 7);
        sparseIntArray.append(70, 17);
        sparseIntArray.append(71, 18);
        sparseIntArray.append(72, 19);
        sparseIntArray.append(54, 99);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(87, 32);
        sparseIntArray.append(88, 33);
        sparseIntArray.append(69, 10);
        sparseIntArray.append(68, 9);
        sparseIntArray.append(106, 13);
        sparseIntArray.append(109, 16);
        sparseIntArray.append(107, 14);
        sparseIntArray.append(104, 11);
        sparseIntArray.append(108, 15);
        sparseIntArray.append(105, 12);
        sparseIntArray.append(95, 40);
        sparseIntArray.append(80, 39);
        sparseIntArray.append(79, 41);
        sparseIntArray.append(94, 42);
        sparseIntArray.append(78, 20);
        sparseIntArray.append(93, 37);
        sparseIntArray.append(67, 5);
        sparseIntArray.append(81, 87);
        sparseIntArray.append(90, 87);
        sparseIntArray.append(84, 87);
        sparseIntArray.append(61, 87);
        sparseIntArray.append(57, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(96, 95);
        sparseIntArray.append(73, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(97, 54);
        sparseIntArray.append(74, 55);
        sparseIntArray.append(98, 56);
        sparseIntArray.append(75, 57);
        sparseIntArray.append(99, 58);
        sparseIntArray.append(76, 59);
        sparseIntArray.append(64, 61);
        sparseIntArray.append(66, 62);
        sparseIntArray.append(65, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(121, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(122, 67);
        sparseIntArray.append(113, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(112, 68);
        sparseIntArray.append(100, 69);
        sparseIntArray.append(77, 70);
        sparseIntArray.append(111, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(114, 76);
        sparseIntArray.append(89, 77);
        sparseIntArray.append(123, 78);
        sparseIntArray.append(56, 80);
        sparseIntArray.append(55, 81);
        sparseIntArray.append(116, 82);
        sparseIntArray.append(120, 83);
        sparseIntArray.append(119, 84);
        sparseIntArray.append(118, 85);
        sparseIntArray.append(117, 86);
        sparseIntArray2.append(85, 6);
        sparseIntArray2.append(85, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(89, 13);
        sparseIntArray2.append(92, 16);
        sparseIntArray2.append(90, 14);
        sparseIntArray2.append(87, 11);
        sparseIntArray2.append(91, 15);
        sparseIntArray2.append(88, 12);
        sparseIntArray2.append(78, 40);
        sparseIntArray2.append(71, 39);
        sparseIntArray2.append(70, 41);
        sparseIntArray2.append(77, 42);
        sparseIntArray2.append(69, 20);
        sparseIntArray2.append(76, 37);
        sparseIntArray2.append(60, 5);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(75, 87);
        sparseIntArray2.append(73, 87);
        sparseIntArray2.append(57, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(79, 95);
        sparseIntArray2.append(64, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(80, 54);
        sparseIntArray2.append(65, 55);
        sparseIntArray2.append(81, 56);
        sparseIntArray2.append(66, 57);
        sparseIntArray2.append(82, 58);
        sparseIntArray2.append(67, 59);
        sparseIntArray2.append(59, 62);
        sparseIntArray2.append(58, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(105, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(106, 67);
        sparseIntArray2.append(96, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(97, 98);
        sparseIntArray2.append(95, 68);
        sparseIntArray2.append(83, 69);
        sparseIntArray2.append(68, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(98, 76);
        sparseIntArray2.append(74, 77);
        sparseIntArray2.append(107, 78);
        sparseIntArray2.append(55, 80);
        sparseIntArray2.append(54, 81);
        sparseIntArray2.append(100, 82);
        sparseIntArray2.append(104, 83);
        sparseIntArray2.append(103, 84);
        sparseIntArray2.append(102, 85);
        sparseIntArray2.append(101, 86);
        sparseIntArray2.append(94, 97);
    }

    public static int[] c(e8 e8Var, String str) {
        int iIntValue;
        HashMap map;
        String[] strArrSplit = str.split(",");
        Context context = e8Var.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i = 0;
        int i2 = 0;
        while (i < strArrSplit.length) {
            String strTrim = strArrSplit[i].trim();
            Object obj = null;
            try {
                iIntValue = g70.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && e8Var.isInEditMode() && (e8Var.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) e8Var.getParent();
                constraintLayout.getClass();
                if ((strTrim instanceof String) && (map = constraintLayout.r) != null && map.containsKey(strTrim)) {
                    obj = constraintLayout.r.get(strTrim);
                }
                if (obj != null && (obj instanceof Integer)) {
                    iIntValue = ((Integer) obj).intValue();
                }
            }
            iArr[i2] = iIntValue;
            i++;
            i2++;
        }
        return i2 != strArrSplit.length ? Arrays.copyOf(iArr, i2) : iArr;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static rd d(Context context, AttributeSet attributeSet, boolean z) {
        int i;
        int dimensionPixelOffset;
        int i2;
        float dimension;
        int i3;
        int i4;
        String string;
        float f2;
        int i5;
        int i6;
        boolean z2;
        int i7;
        int dimensionPixelSize;
        int i8;
        int i9;
        rd rdVar = new rd();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z ? h70.c : h70.a);
        int[] iArr = d;
        SparseIntArray sparseIntArray = e;
        String[] strArr = o6.e;
        ud udVar = rdVar.b;
        vd vdVar = rdVar.e;
        td tdVar = rdVar.c;
        sd sdVar = rdVar.d;
        int i10 = 3;
        if (z) {
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            qd qdVar = new qd();
            qdVar.a = new int[10];
            qdVar.b = new int[10];
            qdVar.c = 0;
            qdVar.d = new int[10];
            qdVar.e = new float[10];
            qdVar.f = 0;
            qdVar.g = new int[5];
            qdVar.h = new String[5];
            qdVar.i = 0;
            qdVar.j = new int[4];
            qdVar.k = new boolean[4];
            qdVar.l = 0;
            tdVar.getClass();
            sdVar.getClass();
            udVar.getClass();
            vdVar.getClass();
            int i11 = 0;
            while (i11 < indexCount) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                switch (f.get(index)) {
                    case 2:
                        qdVar.b(2, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, sdVar.I));
                        break;
                    case LinkWire.F_EXIT /* 3 */:
                    case LinkWire.F_ERROR /* 4 */:
                    case 9:
                    case LinkWire.IN_TAP /* 10 */:
                    case 25:
                    case 26:
                    case 29:
                    case 30:
                    case 32:
                    case 33:
                    case 35:
                    case 36:
                    case 61:
                    case 87:
                    case 88:
                    case 89:
                    case 90:
                    case 91:
                    case 92:
                    default:
                        Integer.toHexString(index);
                        sparseIntArray.get(index);
                        break;
                    case LinkWire.F_STDIN_CLOSE /* 5 */:
                        qdVar.d(typedArrayObtainStyledAttributes.getString(index), 5);
                        break;
                    case LinkWire.F_DESTROY /* 6 */:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, sdVar.C);
                        i2 = 6;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 7:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, sdVar.D);
                        i2 = 7;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 8:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, sdVar.J);
                        i2 = 8;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case LinkWire.IN_TAP_DIRECT /* 11 */:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, sdVar.P);
                        i2 = 11;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case LinkWire.IN_SWIPE /* 12 */:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, sdVar.Q);
                        i2 = 12;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case LinkWire.IN_PING /* 13 */:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, sdVar.M);
                        i2 = 13;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 14:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, sdVar.O);
                        i2 = 14;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 15:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, sdVar.R);
                        i2 = 15;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 16:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, sdVar.N);
                        i2 = 16;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 17:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, sdVar.d);
                        i2 = 17;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 18:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, sdVar.e);
                        i2 = 18;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 19:
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, sdVar.f);
                        i3 = 19;
                        qdVar.a(i3, dimension);
                        break;
                    case 20:
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, sdVar.w);
                        i3 = 20;
                        qdVar.a(i3, dimension);
                        break;
                    case 21:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getLayoutDimension(index, sdVar.c);
                        i2 = 21;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 22:
                        dimensionPixelOffset = iArr[typedArrayObtainStyledAttributes.getInt(index, udVar.a)];
                        i2 = 22;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 23:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getLayoutDimension(index, sdVar.b);
                        i2 = 23;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 24:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, sdVar.F);
                        i2 = 24;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 27:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getInt(index, sdVar.E);
                        i2 = 27;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 28:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, sdVar.G);
                        i2 = 28;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 31:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, sdVar.K);
                        i2 = 31;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 34:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, sdVar.H);
                        i2 = 34;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 37:
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, sdVar.f43x);
                        i3 = 37;
                        qdVar.a(i3, dimension);
                        break;
                    case 38:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getResourceId(index, rdVar.a);
                        rdVar.a = dimensionPixelOffset;
                        i2 = 38;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 39:
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, sdVar.U);
                        i3 = 39;
                        qdVar.a(i3, dimension);
                        break;
                    case 40:
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, sdVar.T);
                        i3 = 40;
                        qdVar.a(i3, dimension);
                        break;
                    case 41:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getInt(index, sdVar.V);
                        i2 = 41;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 42:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getInt(index, sdVar.W);
                        i2 = 42;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 43:
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, udVar.c);
                        i3 = 43;
                        qdVar.a(i3, dimension);
                        break;
                    case 44:
                        qdVar.c(44, true);
                        qdVar.a(44, typedArrayObtainStyledAttributes.getDimension(index, vdVar.m));
                        break;
                    case 45:
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, vdVar.b);
                        i3 = 45;
                        qdVar.a(i3, dimension);
                        break;
                    case 46:
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, vdVar.c);
                        i3 = 46;
                        qdVar.a(i3, dimension);
                        break;
                    case 47:
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, vdVar.d);
                        i3 = 47;
                        qdVar.a(i3, dimension);
                        break;
                    case 48:
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, vdVar.e);
                        i3 = 48;
                        qdVar.a(i3, dimension);
                        break;
                    case 49:
                        dimension = typedArrayObtainStyledAttributes.getDimension(index, vdVar.f);
                        i3 = 49;
                        qdVar.a(i3, dimension);
                        break;
                    case 50:
                        dimension = typedArrayObtainStyledAttributes.getDimension(index, vdVar.g);
                        i3 = 50;
                        qdVar.a(i3, dimension);
                        break;
                    case 51:
                        dimension = typedArrayObtainStyledAttributes.getDimension(index, vdVar.i);
                        i3 = 51;
                        qdVar.a(i3, dimension);
                        break;
                    case 52:
                        dimension = typedArrayObtainStyledAttributes.getDimension(index, vdVar.j);
                        i3 = 52;
                        qdVar.a(i3, dimension);
                        break;
                    case 53:
                        dimension = typedArrayObtainStyledAttributes.getDimension(index, vdVar.k);
                        i3 = 53;
                        qdVar.a(i3, dimension);
                        break;
                    case 54:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getInt(index, sdVar.X);
                        i2 = 54;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 55:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getInt(index, sdVar.Y);
                        i2 = 55;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 56:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, sdVar.Z);
                        i2 = 56;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 57:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, sdVar.a0);
                        i2 = 57;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 58:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, sdVar.b0);
                        i2 = 58;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 59:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, sdVar.c0);
                        i2 = 59;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 60:
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, vdVar.a);
                        i3 = 60;
                        qdVar.a(i3, dimension);
                        break;
                    case 62:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, sdVar.A);
                        i2 = 62;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 63:
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, sdVar.B);
                        i3 = 63;
                        qdVar.a(i3, dimension);
                        break;
                    case 64:
                        dimensionPixelOffset = f(typedArrayObtainStyledAttributes, index, tdVar.a);
                        i2 = 64;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 65:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            string = typedArrayObtainStyledAttributes.getString(index);
                            i4 = 65;
                        } else {
                            i4 = 65;
                            string = strArr[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        qdVar.d(string, i4);
                        break;
                    case 66:
                        qdVar.b(66, typedArrayObtainStyledAttributes.getInt(index, 0));
                        break;
                    case 67:
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, tdVar.e);
                        i3 = 67;
                        qdVar.a(i3, dimension);
                        break;
                    case 68:
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, udVar.d);
                        i3 = 68;
                        qdVar.a(i3, dimension);
                        break;
                    case 69:
                        f2 = 1.0f;
                        i5 = 69;
                        qdVar.a(i5, typedArrayObtainStyledAttributes.getFloat(index, f2));
                        break;
                    case 70:
                        i5 = 70;
                        f2 = 1.0f;
                        qdVar.a(i5, typedArrayObtainStyledAttributes.getFloat(index, f2));
                        break;
                    case 71:
                        break;
                    case 72:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getInt(index, sdVar.f0);
                        i2 = 72;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 73:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, sdVar.g0);
                        i2 = 73;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 74:
                        i6 = 74;
                        qdVar.d(typedArrayObtainStyledAttributes.getString(index), i6);
                        break;
                    case 75:
                        z2 = typedArrayObtainStyledAttributes.getBoolean(index, sdVar.n0);
                        i7 = 75;
                        qdVar.c(i7, z2);
                        break;
                    case 76:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getInt(index, tdVar.c);
                        i2 = 76;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 77:
                        i6 = 77;
                        qdVar.d(typedArrayObtainStyledAttributes.getString(index), i6);
                        break;
                    case 78:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getInt(index, udVar.b);
                        i2 = 78;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 79:
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, tdVar.d);
                        i3 = 79;
                        qdVar.a(i3, dimension);
                        break;
                    case 80:
                        z2 = typedArrayObtainStyledAttributes.getBoolean(index, sdVar.l0);
                        i7 = 80;
                        qdVar.c(i7, z2);
                        break;
                    case 81:
                        z2 = typedArrayObtainStyledAttributes.getBoolean(index, sdVar.m0);
                        i7 = 81;
                        qdVar.c(i7, z2);
                        break;
                    case 82:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getInteger(index, tdVar.b);
                        i2 = 82;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 83:
                        dimensionPixelOffset = f(typedArrayObtainStyledAttributes, index, vdVar.h);
                        i2 = 83;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 84:
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getInteger(index, tdVar.g);
                        i2 = 84;
                        qdVar.b(i2, dimensionPixelOffset);
                        break;
                    case 85:
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, tdVar.f);
                        i3 = 85;
                        qdVar.a(i3, dimension);
                        break;
                    case 86:
                        int i12 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i12 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            tdVar.i = resourceId;
                            qdVar.b(89, resourceId);
                            if (tdVar.i != -1) {
                                dimensionPixelOffset = -2;
                                i2 = 88;
                                qdVar.b(i2, dimensionPixelOffset);
                            }
                        } else if (i12 == 3) {
                            String string2 = typedArrayObtainStyledAttributes.getString(index);
                            tdVar.h = string2;
                            qdVar.d(string2, 90);
                            if (tdVar.h.indexOf("/") > 0) {
                                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                tdVar.i = resourceId2;
                                qdVar.b(89, resourceId2);
                                qdVar.b(88, -2);
                            } else {
                                dimensionPixelSize = -1;
                                i8 = 88;
                                qdVar.b(i8, dimensionPixelSize);
                            }
                        } else {
                            qdVar.b(88, typedArrayObtainStyledAttributes.getInteger(index, tdVar.i));
                        }
                        break;
                    case 93:
                        dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, sdVar.L);
                        i8 = 93;
                        qdVar.b(i8, dimensionPixelSize);
                        break;
                    case 94:
                        dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, sdVar.S);
                        i8 = 94;
                        qdVar.b(i8, dimensionPixelSize);
                        break;
                    case 95:
                        i9 = 0;
                        g(qdVar, typedArrayObtainStyledAttributes, index, i9);
                        break;
                    case 96:
                        i9 = 1;
                        g(qdVar, typedArrayObtainStyledAttributes, index, i9);
                        break;
                    case 97:
                        dimensionPixelSize = typedArrayObtainStyledAttributes.getInt(index, sdVar.o0);
                        i8 = 97;
                        qdVar.b(i8, dimensionPixelSize);
                        break;
                    case 98:
                        int i13 = fz.v;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == i10) {
                            typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            rdVar.a = typedArrayObtainStyledAttributes.getResourceId(index, rdVar.a);
                        }
                        break;
                    case 99:
                        qdVar.c(99, typedArrayObtainStyledAttributes.getBoolean(index, sdVar.g));
                        break;
                }
                i11++;
                i10 = 3;
            }
        } else {
            int indexCount2 = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i14 = 0; i14 < indexCount2; i14++) {
                int index2 = typedArrayObtainStyledAttributes.getIndex(i14);
                if (index2 != 1 && 23 != index2 && 24 != index2) {
                    tdVar.getClass();
                    sdVar.getClass();
                    udVar.getClass();
                    vdVar.getClass();
                }
                switch (sparseIntArray.get(index2)) {
                    case 1:
                        sdVar.p = f(typedArrayObtainStyledAttributes, index2, sdVar.p);
                        break;
                    case 2:
                        sdVar.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, sdVar.I);
                        break;
                    case LinkWire.F_EXIT /* 3 */:
                        sdVar.o = f(typedArrayObtainStyledAttributes, index2, sdVar.o);
                        break;
                    case LinkWire.F_ERROR /* 4 */:
                        sdVar.n = f(typedArrayObtainStyledAttributes, index2, sdVar.n);
                        break;
                    case LinkWire.F_STDIN_CLOSE /* 5 */:
                        sdVar.y = typedArrayObtainStyledAttributes.getString(index2);
                        break;
                    case LinkWire.F_DESTROY /* 6 */:
                        sdVar.C = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, sdVar.C);
                        break;
                    case 7:
                        sdVar.D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, sdVar.D);
                        break;
                    case 8:
                        sdVar.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, sdVar.J);
                        break;
                    case 9:
                        sdVar.v = f(typedArrayObtainStyledAttributes, index2, sdVar.v);
                        break;
                    case LinkWire.IN_TAP /* 10 */:
                        sdVar.u = f(typedArrayObtainStyledAttributes, index2, sdVar.u);
                        break;
                    case LinkWire.IN_TAP_DIRECT /* 11 */:
                        sdVar.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, sdVar.P);
                        break;
                    case LinkWire.IN_SWIPE /* 12 */:
                        sdVar.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, sdVar.Q);
                        break;
                    case LinkWire.IN_PING /* 13 */:
                        sdVar.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, sdVar.M);
                        break;
                    case 14:
                        sdVar.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, sdVar.O);
                        break;
                    case 15:
                        sdVar.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, sdVar.R);
                        break;
                    case 16:
                        sdVar.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, sdVar.N);
                        break;
                    case 17:
                        sdVar.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, sdVar.d);
                        break;
                    case 18:
                        sdVar.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, sdVar.e);
                        break;
                    case 19:
                        sdVar.f = typedArrayObtainStyledAttributes.getFloat(index2, sdVar.f);
                        break;
                    case 20:
                        sdVar.w = typedArrayObtainStyledAttributes.getFloat(index2, sdVar.w);
                        break;
                    case 21:
                        sdVar.c = typedArrayObtainStyledAttributes.getLayoutDimension(index2, sdVar.c);
                        break;
                    case 22:
                        udVar.a = iArr[typedArrayObtainStyledAttributes.getInt(index2, udVar.a)];
                        break;
                    case 23:
                        sdVar.b = typedArrayObtainStyledAttributes.getLayoutDimension(index2, sdVar.b);
                        break;
                    case 24:
                        sdVar.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, sdVar.F);
                        break;
                    case 25:
                        sdVar.h = f(typedArrayObtainStyledAttributes, index2, sdVar.h);
                        break;
                    case 26:
                        sdVar.i = f(typedArrayObtainStyledAttributes, index2, sdVar.i);
                        break;
                    case 27:
                        sdVar.E = typedArrayObtainStyledAttributes.getInt(index2, sdVar.E);
                        break;
                    case 28:
                        sdVar.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, sdVar.G);
                        break;
                    case 29:
                        sdVar.j = f(typedArrayObtainStyledAttributes, index2, sdVar.j);
                        break;
                    case 30:
                        sdVar.k = f(typedArrayObtainStyledAttributes, index2, sdVar.k);
                        break;
                    case 31:
                        sdVar.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, sdVar.K);
                        break;
                    case 32:
                        sdVar.s = f(typedArrayObtainStyledAttributes, index2, sdVar.s);
                        break;
                    case 33:
                        sdVar.t = f(typedArrayObtainStyledAttributes, index2, sdVar.t);
                        break;
                    case 34:
                        sdVar.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, sdVar.H);
                        break;
                    case 35:
                        sdVar.m = f(typedArrayObtainStyledAttributes, index2, sdVar.m);
                        break;
                    case 36:
                        sdVar.l = f(typedArrayObtainStyledAttributes, index2, sdVar.l);
                        break;
                    case 37:
                        sdVar.f43x = typedArrayObtainStyledAttributes.getFloat(index2, sdVar.f43x);
                        break;
                    case 38:
                        rdVar.a = typedArrayObtainStyledAttributes.getResourceId(index2, rdVar.a);
                        break;
                    case 39:
                        sdVar.U = typedArrayObtainStyledAttributes.getFloat(index2, sdVar.U);
                        break;
                    case 40:
                        sdVar.T = typedArrayObtainStyledAttributes.getFloat(index2, sdVar.T);
                        break;
                    case 41:
                        sdVar.V = typedArrayObtainStyledAttributes.getInt(index2, sdVar.V);
                        break;
                    case 42:
                        sdVar.W = typedArrayObtainStyledAttributes.getInt(index2, sdVar.W);
                        break;
                    case 43:
                        udVar.c = typedArrayObtainStyledAttributes.getFloat(index2, udVar.c);
                        break;
                    case 44:
                        vdVar.l = true;
                        vdVar.m = typedArrayObtainStyledAttributes.getDimension(index2, vdVar.m);
                        break;
                    case 45:
                        vdVar.b = typedArrayObtainStyledAttributes.getFloat(index2, vdVar.b);
                        break;
                    case 46:
                        vdVar.c = typedArrayObtainStyledAttributes.getFloat(index2, vdVar.c);
                        break;
                    case 47:
                        vdVar.d = typedArrayObtainStyledAttributes.getFloat(index2, vdVar.d);
                        break;
                    case 48:
                        vdVar.e = typedArrayObtainStyledAttributes.getFloat(index2, vdVar.e);
                        break;
                    case 49:
                        vdVar.f = typedArrayObtainStyledAttributes.getDimension(index2, vdVar.f);
                        break;
                    case 50:
                        vdVar.g = typedArrayObtainStyledAttributes.getDimension(index2, vdVar.g);
                        break;
                    case 51:
                        vdVar.i = typedArrayObtainStyledAttributes.getDimension(index2, vdVar.i);
                        break;
                    case 52:
                        vdVar.j = typedArrayObtainStyledAttributes.getDimension(index2, vdVar.j);
                        break;
                    case 53:
                        vdVar.k = typedArrayObtainStyledAttributes.getDimension(index2, vdVar.k);
                        break;
                    case 54:
                        sdVar.X = typedArrayObtainStyledAttributes.getInt(index2, sdVar.X);
                        break;
                    case 55:
                        sdVar.Y = typedArrayObtainStyledAttributes.getInt(index2, sdVar.Y);
                        break;
                    case 56:
                        sdVar.Z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, sdVar.Z);
                        break;
                    case 57:
                        sdVar.a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, sdVar.a0);
                        break;
                    case 58:
                        sdVar.b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, sdVar.b0);
                        break;
                    case 59:
                        sdVar.c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, sdVar.c0);
                        break;
                    case 60:
                        vdVar.a = typedArrayObtainStyledAttributes.getFloat(index2, vdVar.a);
                        break;
                    case 61:
                        sdVar.z = f(typedArrayObtainStyledAttributes, index2, sdVar.z);
                        break;
                    case 62:
                        sdVar.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, sdVar.A);
                        break;
                    case 63:
                        sdVar.B = typedArrayObtainStyledAttributes.getFloat(index2, sdVar.B);
                        break;
                    case 64:
                        tdVar.a = f(typedArrayObtainStyledAttributes, index2, tdVar.a);
                        break;
                    case 65:
                        if (typedArrayObtainStyledAttributes.peekValue(index2).type == 3) {
                            typedArrayObtainStyledAttributes.getString(index2);
                        } else {
                            String str = strArr[typedArrayObtainStyledAttributes.getInteger(index2, 0)];
                        }
                        tdVar.getClass();
                        break;
                    case 66:
                        typedArrayObtainStyledAttributes.getInt(index2, 0);
                        tdVar.getClass();
                        break;
                    case 67:
                        tdVar.e = typedArrayObtainStyledAttributes.getFloat(index2, tdVar.e);
                        break;
                    case 68:
                        udVar.d = typedArrayObtainStyledAttributes.getFloat(index2, udVar.d);
                        break;
                    case 69:
                        sdVar.d0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case 70:
                        sdVar.e0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case 71:
                        break;
                    case 72:
                        sdVar.f0 = typedArrayObtainStyledAttributes.getInt(index2, sdVar.f0);
                        break;
                    case 73:
                        sdVar.g0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, sdVar.g0);
                        break;
                    case 74:
                        sdVar.j0 = typedArrayObtainStyledAttributes.getString(index2);
                        break;
                    case 75:
                        sdVar.n0 = typedArrayObtainStyledAttributes.getBoolean(index2, sdVar.n0);
                        break;
                    case 76:
                        tdVar.c = typedArrayObtainStyledAttributes.getInt(index2, tdVar.c);
                        break;
                    case 77:
                        sdVar.k0 = typedArrayObtainStyledAttributes.getString(index2);
                        break;
                    case 78:
                        udVar.b = typedArrayObtainStyledAttributes.getInt(index2, udVar.b);
                        break;
                    case 79:
                        tdVar.d = typedArrayObtainStyledAttributes.getFloat(index2, tdVar.d);
                        break;
                    case 80:
                        sdVar.l0 = typedArrayObtainStyledAttributes.getBoolean(index2, sdVar.l0);
                        break;
                    case 81:
                        sdVar.m0 = typedArrayObtainStyledAttributes.getBoolean(index2, sdVar.m0);
                        break;
                    case 82:
                        tdVar.b = typedArrayObtainStyledAttributes.getInteger(index2, tdVar.b);
                        break;
                    case 83:
                        vdVar.h = f(typedArrayObtainStyledAttributes, index2, vdVar.h);
                        break;
                    case 84:
                        tdVar.g = typedArrayObtainStyledAttributes.getInteger(index2, tdVar.g);
                        break;
                    case 85:
                        tdVar.f = typedArrayObtainStyledAttributes.getFloat(index2, tdVar.f);
                        break;
                    case 86:
                        int i15 = typedArrayObtainStyledAttributes.peekValue(index2).type;
                        if (i15 != 1) {
                            i = -1;
                            if (i15 == 3) {
                                String string3 = typedArrayObtainStyledAttributes.getString(index2);
                                tdVar.h = string3;
                                if (string3.indexOf("/") > 0) {
                                }
                            } else {
                                typedArrayObtainStyledAttributes.getInteger(index2, tdVar.i);
                            }
                        } else {
                            i = -1;
                        }
                        tdVar.i = typedArrayObtainStyledAttributes.getResourceId(index2, i);
                        break;
                    case 87:
                    case 88:
                    case 89:
                    case 90:
                    default:
                        Integer.toHexString(index2);
                        sparseIntArray.get(index2);
                        break;
                    case 91:
                        sdVar.q = f(typedArrayObtainStyledAttributes, index2, sdVar.q);
                        break;
                    case 92:
                        sdVar.r = f(typedArrayObtainStyledAttributes, index2, sdVar.r);
                        break;
                    case 93:
                        sdVar.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, sdVar.L);
                        break;
                    case 94:
                        sdVar.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, sdVar.S);
                        break;
                    case 95:
                        g(sdVar, typedArrayObtainStyledAttributes, index2, 0);
                        break;
                    case 96:
                        g(sdVar, typedArrayObtainStyledAttributes, index2, 1);
                        break;
                    case 97:
                        sdVar.o0 = typedArrayObtainStyledAttributes.getInt(index2, sdVar.o0);
                        break;
                }
            }
            if (sdVar.j0 != null) {
                sdVar.i0 = null;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return rdVar;
    }

    public static int f(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0035  */
    /* JADX WARN: Code duplicated, block: B:22:0x0039  */
    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0043  */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    public static void g(Object obj, TypedArray typedArray, int i, int i2) {
        int i3;
        int i4;
        int dimensionPixelSize;
        qd qdVar;
        int i5;
        sd sdVar;
        ld ldVar;
        if (obj == null) {
            return;
        }
        int i6 = typedArray.peekValue(i).type;
        boolean z = true;
        int i7 = 0;
        if (i6 != 3) {
            if (i6 != 5) {
                dimensionPixelSize = typedArray.getInt(i, 0);
                if (dimensionPixelSize == -4) {
                    i7 = -2;
                } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                    z = false;
                }
                if (obj instanceof ld) {
                    ldVar = (ld) obj;
                    if (i2 == 0) {
                        ((ViewGroup.MarginLayoutParams) ldVar).width = i7;
                        ldVar.W = z;
                        return;
                    } else {
                        ((ViewGroup.MarginLayoutParams) ldVar).height = i7;
                        ldVar.X = z;
                        return;
                    }
                }
                if (obj instanceof sd) {
                    sdVar = (sd) obj;
                    if (i2 == 0) {
                        sdVar.b = i7;
                        sdVar.l0 = z;
                        return;
                    } else {
                        sdVar.c = i7;
                        sdVar.m0 = z;
                        return;
                    }
                }
                if (obj instanceof qd) {
                    qdVar = (qd) obj;
                    if (i2 == 0) {
                        qdVar.b(23, i7);
                        i5 = 80;
                    } else {
                        qdVar.b(21, i7);
                        i5 = 81;
                    }
                    qdVar.c(i5, z);
                    return;
                }
                return;
            }
            dimensionPixelSize = typedArray.getDimensionPixelSize(i, 0);
            z = false;
            i7 = dimensionPixelSize;
            if (obj instanceof ld) {
                ldVar = (ld) obj;
                if (i2 == 0) {
                    ((ViewGroup.MarginLayoutParams) ldVar).width = i7;
                    ldVar.W = z;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) ldVar).height = i7;
                    ldVar.X = z;
                    return;
                }
            }
            if (obj instanceof sd) {
                sdVar = (sd) obj;
                if (i2 == 0) {
                    sdVar.b = i7;
                    sdVar.l0 = z;
                    return;
                } else {
                    sdVar.c = i7;
                    sdVar.m0 = z;
                    return;
                }
            }
            if (obj instanceof qd) {
                qdVar = (qd) obj;
                if (i2 == 0) {
                    qdVar.b(23, i7);
                    i5 = 80;
                } else {
                    qdVar.b(21, i7);
                    i5 = 81;
                }
                qdVar.c(i5, z);
                return;
            }
            return;
        }
        String string = typedArray.getString(i);
        if (string == null) {
            return;
        }
        int iIndexOf = string.indexOf(61);
        int length = string.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = string.substring(0, iIndexOf);
        String strSubstring2 = string.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof ld) {
                    ld ldVar2 = (ld) obj;
                    if (i2 == 0) {
                        ((ViewGroup.MarginLayoutParams) ldVar2).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) ldVar2).height = 0;
                    }
                    h(ldVar2, strTrim2);
                    return;
                }
                if (obj instanceof sd) {
                    ((sd) obj).y = strTrim2;
                    return;
                } else {
                    if (obj instanceof qd) {
                        ((qd) obj).d(strTrim2, 5);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f2 = Float.parseFloat(strTrim2);
                    if (obj instanceof ld) {
                        ld ldVar3 = (ld) obj;
                        if (i2 == 0) {
                            ((ViewGroup.MarginLayoutParams) ldVar3).width = 0;
                            ldVar3.H = f2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) ldVar3).height = 0;
                            ldVar3.I = f2;
                            return;
                        }
                    }
                    if (obj instanceof sd) {
                        sd sdVar2 = (sd) obj;
                        if (i2 == 0) {
                            sdVar2.b = 0;
                            sdVar2.U = f2;
                            return;
                        } else {
                            sdVar2.c = 0;
                            sdVar2.T = f2;
                            return;
                        }
                    }
                    if (obj instanceof qd) {
                        qd qdVar2 = (qd) obj;
                        if (i2 == 0) {
                            qdVar2.b(23, 0);
                            i4 = 39;
                        } else {
                            qdVar2.b(21, 0);
                            i4 = 40;
                        }
                        qdVar2.a(i4, f2);
                        return;
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof ld) {
                        ld ldVar4 = (ld) obj;
                        if (i2 == 0) {
                            ((ViewGroup.MarginLayoutParams) ldVar4).width = 0;
                            ldVar4.R = fMax;
                            ldVar4.L = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) ldVar4).height = 0;
                            ldVar4.S = fMax;
                            ldVar4.M = 2;
                            return;
                        }
                    }
                    if (obj instanceof sd) {
                        sd sdVar3 = (sd) obj;
                        if (i2 == 0) {
                            sdVar3.b = 0;
                            sdVar3.d0 = fMax;
                            sdVar3.X = 2;
                            return;
                        } else {
                            sdVar3.c = 0;
                            sdVar3.e0 = fMax;
                            sdVar3.Y = 2;
                            return;
                        }
                    }
                    if (obj instanceof qd) {
                        qd qdVar3 = (qd) obj;
                        if (i2 == 0) {
                            qdVar3.b(23, 0);
                            i3 = 54;
                        } else {
                            qdVar3.b(21, 0);
                            i3 = 55;
                        }
                        qdVar3.b(i3, 2);
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    public static void h(ld ldVar, String str) {
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            byte b = -1;
            int i = 0;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase("W")) {
                    b = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    b = 1;
                }
                i = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i);
                    if (strSubstring2.length() > 0) {
                        Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f2 = Float.parseFloat(strSubstring3);
                        float f3 = Float.parseFloat(strSubstring4);
                        if (f2 > 0.0f && f3 > 0.0f) {
                            if (b == 1) {
                                Math.abs(f3 / f2);
                            } else {
                                Math.abs(f2 / f3);
                            }
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        ldVar.G = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void a(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        HashMap map = this.c;
        HashSet<Integer> hashSet = new HashSet(map.keySet());
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (!map.containsKey(Integer.valueOf(id))) {
                try {
                    childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                }
            } else {
                if (this.b && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1 && map.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    rd rdVar = (rd) map.get(Integer.valueOf(id));
                    if (rdVar != null) {
                        if (childAt instanceof e8) {
                            sd sdVar = rdVar.d;
                            sdVar.h0 = 1;
                            e8 e8Var = (e8) childAt;
                            e8Var.setId(id);
                            e8Var.setType(sdVar.f0);
                            e8Var.setMargin(sdVar.g0);
                            e8Var.setAllowsGoneWidget(sdVar.n0);
                            int[] iArr = sdVar.i0;
                            if (iArr != null) {
                                e8Var.setReferencedIds(iArr);
                            } else {
                                String str = sdVar.j0;
                                if (str != null) {
                                    int[] iArrC = c(e8Var, str);
                                    sdVar.i0 = iArrC;
                                    e8Var.setReferencedIds(iArrC);
                                }
                            }
                        }
                        ld ldVar = (ld) childAt.getLayoutParams();
                        ldVar.a();
                        rdVar.a(ldVar);
                        HashMap map2 = rdVar.f;
                        Class<?> cls = childAt.getClass();
                        for (String strQ : map2.keySet()) {
                            id idVar = (id) map2.get(strQ);
                            if (!idVar.a) {
                                strQ = th0.q("set", strQ);
                            }
                            try {
                                switch (th0.u(idVar.b)) {
                                    case 0:
                                        Class<?>[] clsArr = new Class[1];
                                        try {
                                            clsArr[0] = Integer.TYPE;
                                            cls.getMethod(strQ, clsArr).invoke(childAt, Integer.valueOf(idVar.c));
                                        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
                                        }
                                        break;
                                    case 1:
                                        cls.getMethod(strQ, Float.TYPE).invoke(childAt, Float.valueOf(idVar.d));
                                        break;
                                    case 2:
                                        cls.getMethod(strQ, Integer.TYPE).invoke(childAt, Integer.valueOf(idVar.g));
                                        break;
                                    case LinkWire.F_EXIT /* 3 */:
                                        Method method = cls.getMethod(strQ, Drawable.class);
                                        ColorDrawable colorDrawable = new ColorDrawable();
                                        colorDrawable.setColor(idVar.g);
                                        method.invoke(childAt, colorDrawable);
                                        break;
                                    case LinkWire.F_ERROR /* 4 */:
                                        cls.getMethod(strQ, CharSequence.class).invoke(childAt, idVar.e);
                                        break;
                                    case LinkWire.F_STDIN_CLOSE /* 5 */:
                                        cls.getMethod(strQ, Boolean.TYPE).invoke(childAt, Boolean.valueOf(idVar.f));
                                        break;
                                    case LinkWire.F_DESTROY /* 6 */:
                                        cls.getMethod(strQ, Float.TYPE).invoke(childAt, Float.valueOf(idVar.d));
                                        break;
                                    case 7:
                                        cls.getMethod(strQ, Integer.TYPE).invoke(childAt, Integer.valueOf(idVar.c));
                                        break;
                                    default:
                                        break;
                                }
                            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused3) {
                            }
                        }
                        childAt.setLayoutParams(ldVar);
                        ud udVar = rdVar.b;
                        if (udVar.b == 0) {
                            childAt.setVisibility(udVar.a);
                        }
                        childAt.setAlpha(udVar.c);
                        vd vdVar = rdVar.e;
                        childAt.setRotation(vdVar.a);
                        childAt.setRotationX(vdVar.b);
                        childAt.setRotationY(vdVar.c);
                        childAt.setScaleX(vdVar.d);
                        childAt.setScaleY(vdVar.e);
                        if (vdVar.h != -1) {
                            View viewFindViewById = ((View) childAt.getParent()).findViewById(vdVar.h);
                            if (viewFindViewById != null) {
                                float bottom = (viewFindViewById.getBottom() + viewFindViewById.getTop()) / 2.0f;
                                float right = (viewFindViewById.getRight() + viewFindViewById.getLeft()) / 2.0f;
                                if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                    float left = right - childAt.getLeft();
                                    float top = bottom - childAt.getTop();
                                    childAt.setPivotX(left);
                                    childAt.setPivotY(top);
                                }
                            }
                        } else {
                            if (!Float.isNaN(vdVar.f)) {
                                childAt.setPivotX(vdVar.f);
                            }
                            if (!Float.isNaN(vdVar.g)) {
                                childAt.setPivotY(vdVar.g);
                            }
                        }
                        childAt.setTranslationX(vdVar.i);
                        childAt.setTranslationY(vdVar.j);
                        childAt.setTranslationZ(vdVar.k);
                        if (vdVar.l) {
                            childAt.setElevation(vdVar.m);
                        }
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            rd rdVar2 = (rd) map.get(num);
            if (rdVar2 != null) {
                sd sdVar2 = rdVar2.d;
                if (sdVar2.h0 == 1) {
                    Context context = constraintLayout.getContext();
                    e8 e8Var2 = new e8(context);
                    e8Var2.f = new int[32];
                    e8Var2.l = new HashMap();
                    e8Var2.h = context;
                    e8Var2.g(null);
                    e8Var2.setVisibility(8);
                    e8Var2.setId(num.intValue());
                    int[] iArr2 = sdVar2.i0;
                    if (iArr2 != null) {
                        e8Var2.setReferencedIds(iArr2);
                    } else {
                        String str2 = sdVar2.j0;
                        if (str2 != null) {
                            int[] iArrC2 = c(e8Var2, str2);
                            sdVar2.i0 = iArrC2;
                            e8Var2.setReferencedIds(iArrC2);
                        }
                    }
                    e8Var2.setType(sdVar2.f0);
                    e8Var2.setMargin(sdVar2.g0);
                    ld ldVarG = ConstraintLayout.g();
                    e8Var2.i();
                    rdVar2.a(ldVarG);
                    constraintLayout.addView(e8Var2, ldVarG);
                }
                if (sdVar2.a) {
                    View qpVar = new qp(constraintLayout.getContext());
                    qpVar.setId(num.intValue());
                    ld ldVarG2 = ConstraintLayout.g();
                    rdVar2.a(ldVarG2);
                    constraintLayout.addView(qpVar, ldVarG2);
                }
            }
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt2 = constraintLayout.getChildAt(i2);
            if (childAt2 instanceof jd) {
                ((jd) childAt2).e(constraintLayout);
            }
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        int i;
        int i2;
        wd wdVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map = wdVar.c;
        map.clear();
        int i3 = 0;
        while (i3 < childCount) {
            View childAt = constraintLayout.getChildAt(i3);
            ld ldVar = (ld) childAt.getLayoutParams();
            int id = childAt.getId();
            if (wdVar.b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id))) {
                map.put(Integer.valueOf(id), new rd());
            }
            rd rdVar = (rd) map.get(Integer.valueOf(id));
            if (rdVar == null) {
                i = childCount;
            } else {
                HashMap map2 = wdVar.a;
                HashMap map3 = new HashMap();
                Class<?> cls = childAt.getClass();
                for (String str : map2.keySet()) {
                    id idVar = (id) map2.get(str);
                    try {
                        if (str.equals("BackgroundColor")) {
                            map3.put(str, new id(idVar, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                            i2 = childCount;
                        } else {
                            i2 = childCount;
                            try {
                                map3.put(str, new id(idVar, cls.getMethod("getMap" + str, new Class[0]).invoke(childAt, new Object[0])));
                            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                            }
                        }
                    } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
                    }
                    childCount = i2;
                }
                i = childCount;
                rdVar.f = map3;
                rdVar.a = id;
                int i4 = ldVar.e;
                sd sdVar = rdVar.d;
                sdVar.h = i4;
                sdVar.i = ldVar.f;
                sdVar.j = ldVar.g;
                sdVar.k = ldVar.h;
                sdVar.l = ldVar.i;
                sdVar.m = ldVar.j;
                sdVar.n = ldVar.k;
                sdVar.o = ldVar.l;
                sdVar.p = ldVar.m;
                sdVar.q = ldVar.n;
                sdVar.r = ldVar.o;
                sdVar.s = ldVar.s;
                sdVar.t = ldVar.t;
                sdVar.u = ldVar.u;
                sdVar.v = ldVar.v;
                sdVar.w = ldVar.E;
                sdVar.f43x = ldVar.F;
                sdVar.y = ldVar.G;
                sdVar.z = ldVar.p;
                sdVar.A = ldVar.q;
                sdVar.B = ldVar.r;
                sdVar.C = ldVar.T;
                sdVar.D = ldVar.U;
                sdVar.E = ldVar.V;
                sdVar.f = ldVar.c;
                sdVar.d = ldVar.a;
                sdVar.e = ldVar.b;
                sdVar.b = ((ViewGroup.MarginLayoutParams) ldVar).width;
                sdVar.c = ((ViewGroup.MarginLayoutParams) ldVar).height;
                sdVar.F = ((ViewGroup.MarginLayoutParams) ldVar).leftMargin;
                sdVar.G = ((ViewGroup.MarginLayoutParams) ldVar).rightMargin;
                sdVar.H = ((ViewGroup.MarginLayoutParams) ldVar).topMargin;
                sdVar.I = ((ViewGroup.MarginLayoutParams) ldVar).bottomMargin;
                sdVar.L = ldVar.D;
                sdVar.T = ldVar.I;
                sdVar.U = ldVar.H;
                sdVar.W = ldVar.K;
                sdVar.V = ldVar.J;
                sdVar.l0 = ldVar.W;
                sdVar.m0 = ldVar.X;
                sdVar.X = ldVar.L;
                sdVar.Y = ldVar.M;
                sdVar.Z = ldVar.P;
                sdVar.a0 = ldVar.Q;
                sdVar.b0 = ldVar.N;
                sdVar.c0 = ldVar.O;
                sdVar.d0 = ldVar.R;
                sdVar.e0 = ldVar.S;
                sdVar.k0 = ldVar.Y;
                sdVar.N = ldVar.f29x;
                sdVar.P = ldVar.z;
                sdVar.M = ldVar.w;
                sdVar.O = ldVar.y;
                sdVar.R = ldVar.A;
                sdVar.Q = ldVar.B;
                sdVar.S = ldVar.C;
                sdVar.o0 = ldVar.Z;
                sdVar.J = ldVar.getMarginEnd();
                sdVar.K = ldVar.getMarginStart();
                int visibility = childAt.getVisibility();
                ud udVar = rdVar.b;
                udVar.a = visibility;
                udVar.c = childAt.getAlpha();
                float rotation = childAt.getRotation();
                vd vdVar = rdVar.e;
                vdVar.a = rotation;
                vdVar.b = childAt.getRotationX();
                vdVar.c = childAt.getRotationY();
                vdVar.d = childAt.getScaleX();
                vdVar.e = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    vdVar.f = pivotX;
                    vdVar.g = pivotY;
                }
                vdVar.i = childAt.getTranslationX();
                vdVar.j = childAt.getTranslationY();
                vdVar.k = childAt.getTranslationZ();
                if (vdVar.l) {
                    vdVar.m = childAt.getElevation();
                }
                if (childAt instanceof e8) {
                    e8 e8Var = (e8) childAt;
                    sdVar.n0 = e8Var.getAllowsGoneWidget();
                    sdVar.i0 = e8Var.getReferencedIds();
                    sdVar.f0 = e8Var.getType();
                    sdVar.g0 = e8Var.getMargin();
                }
            }
            i3++;
            wdVar = this;
            childCount = i;
        }
    }

    public final void e(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    rd rdVarD = d(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        rdVarD.d.a = true;
                    }
                    this.c.put(Integer.valueOf(rdVarD.a), rdVarD);
                }
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }
}
