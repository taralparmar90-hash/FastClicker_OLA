package x;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.os.Trace;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Xml;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.Socket;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.logging.Logger;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class eq {
    public static boolean a;
    public static final int[] b = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};
    public static final int[] c = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};
    public static final int[] d = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};
    public static final int[] e = {R.attr.name, R.attr.pathData, R.attr.fillType};
    public static final int[] f = {R.attr.drawable};
    public static final int[] g = {R.attr.name, R.attr.animation};
    public static final String[] h = new String[0];
    public static final int[][] i = {new int[]{27, 917}, new int[]{522, 568, 723, 809}, new int[]{237, 308, 436, 284, 646, 653, 428, 379}, new int[]{274, 562, 232, 755, 599, 524, 801, 132, 295, 116, 442, 428, 295, 42, 176, 65}, new int[]{361, 575, 922, 525, 176, 586, 640, 321, 536, 742, 677, 742, 687, 284, 193, 517, 273, 494, 263, 147, 593, 800, 571, 320, 803, 133, 231, 390, 685, 330, 63, 410}, new int[]{539, 422, 6, 93, 862, 771, 453, 106, 610, 287, 107, 505, 733, 877, 381, 612, 723, 476, 462, 172, 430, 609, 858, 822, 543, 376, 511, 400, 672, 762, 283, 184, 440, 35, 519, 31, 460, 594, 225, 535, 517, 352, 605, 158, 651, 201, 488, 502, 648, 733, 717, 83, 404, 97, 280, 771, 840, 629, 4, 381, 843, 623, 264, 543}, new int[]{521, 310, 864, 547, 858, 580, 296, 379, 53, 779, 897, 444, 400, 925, 749, 415, 822, 93, 217, 208, 928, 244, 583, 620, 246, 148, 447, 631, 292, 908, 490, 704, 516, 258, 457, 907, 594, 723, 674, 292, 272, 96, 684, 432, 686, 606, 860, 569, 193, 219, 129, 186, 236, 287, 192, 775, 278, 173, 40, 379, 712, 463, 646, 776, 171, 491, 297, 763, 156, 732, 95, 270, 447, 90, 507, 48, 228, 821, 808, 898, 784, 663, 627, 378, 382, 262, 380, 602, 754, 336, 89, 614, 87, 432, 670, 616, 157, 374, 242, 726, 600, 269, 375, 898, 845, 454, 354, 130, 814, 587, 804, 34, 211, 330, 539, 297, 827, 865, 37, 517, 834, 315, 550, 86, 801, 4, 108, 539}, new int[]{524, 894, 75, 766, 882, 857, 74, 204, 82, 586, 708, 250, 905, 786, 138, 720, 858, 194, 311, 913, 275, 190, 375, 850, 438, 733, 194, 280, 201, 280, 828, 757, 710, 814, 919, 89, 68, 569, 11, 204, 796, 605, 540, 913, 801, 700, 799, 137, 439, 418, 592, 668, 353, 859, 370, 694, 325, 240, 216, 257, 284, 549, 209, 884, 315, 70, 329, 793, 490, 274, 877, 162, 749, 812, 684, 461, 334, 376, 849, 521, 307, 291, 803, 712, 19, 358, 399, 908, 103, 511, 51, 8, 517, 225, 289, 470, 637, 731, 66, 255, 917, 269, 463, 830, 730, 433, 848, 585, 136, 538, 906, 90, 2, 290, 743, 199, 655, 903, 329, 49, 802, 580, 355, 588, 188, 462, 10, 134, 628, 320, 479, 130, 739, 71, 263, 318, 374, 601, 192, 605, 142, 673, 687, 234, 722, 384, 177, 752, 607, 640, 455, 193, 689, 707, 805, 641, 48, 60, 732, 621, 895, 544, 261, 852, 655, 309, 697, 755, 756, 60, 231, 773, 434, 421, 726, 528, 503, 118, 49, 795, 32, 144, 500, 238, 836, 394, 280, 566, 319, 9, 647, 550, 73, 914, 342, 126, 32, 681, 331, 792, 620, 60, 609, 441, 180, 791, 893, 754, 605, 383, 228, 749, 760, 213, 54, 297, 134, 54, 834, 299, 922, 191, 910, 532, 609, 829, 189, 20, 167, 29, 872, 449, 83, 402, 41, 656, 505, 579, 481, 173, 404, 251, 688, 95, 497, 555, 642, 543, 307, 159, 924, 558, 648, 55, 497, 10}, new int[]{352, 77, 373, 504, 35, 599, 428, 207, 409, 574, 118, 498, 285, 380, 350, 492, 197, 265, 920, 155, 914, 299, 229, 643, 294, 871, 306, 88, 87, 193, 352, 781, 846, 75, 327, 520, 435, 543, 203, 666, 249, 346, 781, 621, 640, 268, 794, 534, 539, 781, 408, 390, 644, 102, 476, 499, 290, 632, 545, 37, 858, 916, 552, 41, 542, 289, 122, 272, 383, 800, 485, 98, 752, 472, 761, 107, 784, 860, 658, 741, 290, 204, 681, 407, 855, 85, 99, 62, 482, 180, 20, 297, 451, 593, 913, 142, 808, 684, 287, 536, 561, 76, 653, 899, 729, 567, 744, 390, 513, 192, 516, 258, 240, 518, 794, 395, 768, 848, 51, 610, 384, 168, 190, 826, 328, 596, 786, 303, 570, 381, 415, 641, 156, 237, 151, 429, 531, 207, 676, 710, 89, 168, 304, 402, 40, 708, 575, 162, 864, 229, 65, 861, 841, 512, 164, 477, 221, 92, 358, 785, 288, 357, 850, 836, 827, 736, 707, 94, 8, 494, 114, 521, 2, 499, 851, 543, 152, 729, 771, 95, 248, 361, 578, 323, 856, 797, 289, 51, 684, 466, 533, 820, 669, 45, 902, 452, 167, 342, 244, 173, 35, 463, 651, 51, 699, 591, 452, 578, 37, 124, 298, 332, 552, 43, 427, 119, 662, 777, 475, 850, 764, 364, 578, 911, 283, 711, 472, 420, 245, 288, 594, 394, 511, 327, 589, 777, 699, 688, 43, 408, 842, 383, 721, 521, 560, 644, 714, 559, 62, 145, 873, 663, 713, 159, 672, 729, 624, 59, 193, 417, 158, 209, 563, 564, 343, 693, 109, 608, 563, 365, 181, 772, 677, 310, 248, 353, 708, 410, 579, 870, 617, 841, 632, 860, 289, 536, 35, 777, 618, 586, 424, 833, 77, 597, 346, 269, 757, 632, 695, 751, 331, 247, 184, 45, 787, 680, 18, 66, 407, 369, 54, 492, 228, 613, 830, 922, 437, 519, 644, 905, 789, 420, 305, 441, 207, 300, 892, 827, 141, 537, 381, 662, 513, 56, 252, 341, 242, 797, 838, 837, 720, 224, 307, 631, 61, 87, 560, 310, 756, 665, 397, 808, 851, 309, 473, 795, 378, 31, 647, 915, 459, 806, 590, 731, 425, 216, 548, 249, 321, 881, 699, 535, 673, 782, 210, 815, 905, 303, 843, 922, 281, 73, 469, 791, 660, 162, 498, 308, 155, 422, 907, 817, 187, 62, 16, 425, 535, 336, 286, 437, 375, 273, 610, 296, 183, 923, 116, 667, 751, 353, 62, 366, 691, 379, 687, 842, 37, 357, 720, 742, 330, 5, 39, 923, 311, 424, 242, 749, 321, 54, 669, 316, 342, 299, 534, 105, 667, 488, 640, 672, 576, 540, 316, 486, 721, 610, 46, 656, 447, 171, 616, 464, 190, 531, 297, 321, 762, 752, 533, 175, 134, 14, 381, 433, 717, 45, 111, 20, 596, 284, 736, 138, 646, 411, 877, 669, 141, 919, 45, 780, 407, 164, 332, 899, 165, 726, 600, 325, 498, 655, 357, 752, 768, 223, 849, 647, 63, 310, 863, 251, 366, 304, 282, 738, 675, 410, 389, 244, 31, 121, 303, 263}};
    public static final byte[] j = {112, 114, 111, 0};
    public static final byte[] k = {112, 114, 109, 0};
    public static final int[] l = {2, 1, 3, 0};
    public static long m;
    public static Method n;

    public static MappedByteBuffer A(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public static void B(View view, EditorInfo editorInfo, InputConnection inputConnection) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    public static cm C(XmlResourceParser xmlResourceParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        xmlResourceParser.require(2, null, "font-family");
        if (xmlResourceParser.getName().equals("font-family")) {
            TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), j70.b);
            String string = typedArrayObtainAttributes.getString(0);
            String string2 = typedArrayObtainAttributes.getString(5);
            String string3 = typedArrayObtainAttributes.getString(6);
            String string4 = typedArrayObtainAttributes.getString(2);
            int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
            int integer = typedArrayObtainAttributes.getInteger(3, 1);
            int integer2 = typedArrayObtainAttributes.getInteger(4, 500);
            String string5 = typedArrayObtainAttributes.getString(7);
            typedArrayObtainAttributes.recycle();
            if (string != null && string2 != null && string3 != null) {
                while (xmlResourceParser.next() != 3) {
                    R(xmlResourceParser);
                }
                List listD = D(resourceId, resources);
                return new fm(new tl(string, string2, string3, listD), string4 != null ? new tl(string, string2, string4, listD) : null, integer, integer2, string5);
            }
            ArrayList arrayList = new ArrayList();
            while (xmlResourceParser.next() != 3) {
                if (xmlResourceParser.getEventType() == 2) {
                    if (xmlResourceParser.getName().equals("font")) {
                        TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), j70.c);
                        int i2 = typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(8) ? 8 : 1, 400);
                        boolean z = 1 == typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(6) ? 6 : 2, 0);
                        int i3 = typedArrayObtainAttributes2.hasValue(9) ? 9 : 3;
                        String string6 = typedArrayObtainAttributes2.getString(typedArrayObtainAttributes2.hasValue(7) ? 7 : 4);
                        int i4 = typedArrayObtainAttributes2.getInt(i3, 0);
                        int i5 = typedArrayObtainAttributes2.hasValue(5) ? 5 : 0;
                        int resourceId2 = typedArrayObtainAttributes2.getResourceId(i5, 0);
                        String string7 = typedArrayObtainAttributes2.getString(i5);
                        typedArrayObtainAttributes2.recycle();
                        while (xmlResourceParser.next() != 3) {
                            R(xmlResourceParser);
                        }
                        arrayList.add(new em(i2, i4, resourceId2, string7, string6, z));
                    } else {
                        R(xmlResourceParser);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                return new dm((em[]) arrayList.toArray(new em[0]));
            }
        } else {
            R(xmlResourceParser);
        }
        return null;
    }

    public static List D(int i2, Resources resources) {
        if (i2 == 0) {
            return Collections.emptyList();
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i2);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (typedArrayObtainTypedArray.getType(0) == 1) {
                for (int i3 = 0; i3 < typedArrayObtainTypedArray.length(); i3++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i3, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i2);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    public static int[] E(ByteArrayInputStream byteArrayInputStream, int i2) {
        int[] iArr = new int[i2];
        int iA = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            iA += (int) af0.A(byteArrayInputStream, 2);
            iArr[i3] = iA;
        }
        return iArr;
    }

    public static ug[] F(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, ug[] ugVarArr) throws IOException {
        byte[] bArr3 = vt.f56x;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, vt.y)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int iA = (int) af0.A(fileInputStream, 2);
            byte[] bArrY = af0.y(fileInputStream, (int) af0.A(fileInputStream, 4), (int) af0.A(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrY);
            try {
                ug[] ugVarArrH = H(byteArrayInputStream, bArr2, iA, ugVarArr);
                byteArrayInputStream.close();
                return ugVarArrH;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(vt.s, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int iA2 = (int) af0.A(fileInputStream, 1);
        byte[] bArrY2 = af0.y(fileInputStream, (int) af0.A(fileInputStream, 4), (int) af0.A(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrY2);
        try {
            ug[] ugVarArrG = G(byteArrayInputStream2, iA2, ugVarArr);
            byteArrayInputStream2.close();
            return ugVarArrG;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static ug[] G(ByteArrayInputStream byteArrayInputStream, int i2, ug[] ugVarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new ug[0];
        }
        if (i2 != ugVarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i2];
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int iA = (int) af0.A(byteArrayInputStream, 2);
            iArr[i3] = (int) af0.A(byteArrayInputStream, 2);
            strArr[i3] = new String(af0.w(byteArrayInputStream, iA), StandardCharsets.UTF_8);
        }
        for (int i4 = 0; i4 < i2; i4++) {
            ug ugVar = ugVarArr[i4];
            if (!ugVar.b.equals(strArr[i4])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i5 = iArr[i4];
            ugVar.e = i5;
            ugVar.h = E(byteArrayInputStream, i5);
        }
        return ugVarArr;
    }

    public static ug[] H(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i2, ug[] ugVarArr) throws IOException {
        if (byteArrayInputStream.available() == 0) {
            return new ug[0];
        }
        if (i2 != ugVarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i3 = 0; i3 < i2; i3++) {
            af0.A(byteArrayInputStream, 2);
            String str = new String(af0.w(byteArrayInputStream, (int) af0.A(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jA = af0.A(byteArrayInputStream, 4);
            int iA = (int) af0.A(byteArrayInputStream, 2);
            ug ugVar = null;
            if (ugVarArr.length > 0) {
                int iIndexOf = str.indexOf("!");
                if (iIndexOf < 0) {
                    iIndexOf = str.indexOf(":");
                }
                String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
                for (int i4 = 0; i4 < ugVarArr.length; i4++) {
                    if (ugVarArr[i4].b.equals(strSubstring)) {
                        ugVar = ugVarArr[i4];
                        break;
                    }
                }
            }
            if (ugVar == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            ugVar.d = jA;
            int[] iArrE = E(byteArrayInputStream, iA);
            if (Arrays.equals(bArr, vt.w)) {
                ugVar.e = iA;
                ugVar.h = iArrE;
            }
        }
        return ugVarArr;
    }

    public static ug[] I(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, vt.t)) {
            throw new IllegalStateException("Unsupported version");
        }
        int iA = (int) af0.A(fileInputStream, 1);
        byte[] bArrY = af0.y(fileInputStream, (int) af0.A(fileInputStream, 4), (int) af0.A(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrY);
        try {
            ug[] ugVarArrJ = J(byteArrayInputStream, str, iA);
            byteArrayInputStream.close();
            return ugVarArrJ;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static ug[] J(ByteArrayInputStream byteArrayInputStream, String str, int i2) throws IOException {
        TreeMap treeMap;
        if (byteArrayInputStream.available() == 0) {
            return new ug[0];
        }
        ug[] ugVarArr = new ug[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int iA = (int) af0.A(byteArrayInputStream, 2);
            int iA2 = (int) af0.A(byteArrayInputStream, 2);
            ugVarArr[i3] = new ug(str, new String(af0.w(byteArrayInputStream, iA), StandardCharsets.UTF_8), af0.A(byteArrayInputStream, 4), iA2, (int) af0.A(byteArrayInputStream, 4), (int) af0.A(byteArrayInputStream, 4), new int[iA2], new TreeMap());
        }
        for (int i4 = 0; i4 < i2; i4++) {
            ug ugVar = ugVarArr[i4];
            int iAvailable = byteArrayInputStream.available() - ugVar.f;
            int iA3 = 0;
            while (true) {
                int iAvailable2 = byteArrayInputStream.available();
                treeMap = ugVar.i;
                if (iAvailable2 <= iAvailable) {
                    break;
                }
                iA3 += (int) af0.A(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iA3), 1);
                for (int iA4 = (int) af0.A(byteArrayInputStream, 2); iA4 > 0; iA4--) {
                    af0.A(byteArrayInputStream, 2);
                    int iA5 = (int) af0.A(byteArrayInputStream, 1);
                    if (iA5 != 6 && iA5 != 7) {
                        while (iA5 > 0) {
                            af0.A(byteArrayInputStream, 1);
                            for (int iA6 = (int) af0.A(byteArrayInputStream, 1); iA6 > 0; iA6--) {
                                af0.A(byteArrayInputStream, 2);
                            }
                            iA5--;
                        }
                    }
                }
            }
            if (byteArrayInputStream.available() != iAvailable) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            ugVar.h = E(byteArrayInputStream, ugVar.e);
            int i5 = ugVar.g;
            BitSet bitSetValueOf = BitSet.valueOf(af0.w(byteArrayInputStream, (((i5 * 2) + 7) & (-8)) / 8));
            for (int i6 = 0; i6 < i5; i6++) {
                int i7 = bitSetValueOf.get(z(2, i6, i5)) ? 2 : 0;
                if (bitSetValueOf.get(z(4, i6, i5))) {
                    i7 |= 4;
                }
                if (i7 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i6));
                    if (num == null) {
                        num = 0;
                    }
                    treeMap.put(Integer.valueOf(i6), Integer.valueOf(i7 | num.intValue()));
                }
            }
        }
        return ugVarArr;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002a  */
    /* JADX WARN: Code duplicated, block: B:21:? A[RETURN, SYNTHETIC] */
    public static final int L(eg0 eg0Var, int i2) {
        int i3;
        yn0.m(eg0Var, "<this>");
        int i4 = i2 + 1;
        int length = eg0Var.j.length;
        int[] iArr = eg0Var.k;
        yn0.m(iArr, "<this>");
        int i5 = length - 1;
        int i6 = 0;
        while (i6 <= i5) {
            i3 = (i6 + i5) >>> 1;
            int i7 = iArr[i3];
            if (i7 < i4) {
                i6 = i3 + 1;
            } else {
                if (i7 <= i4) {
                    if (i3 >= 0) {
                        return i3;
                    }
                    return ~i3;
                }
                i5 = i3 - 1;
            }
        }
        i3 = (-i6) - 1;
        if (i3 >= 0) {
            return i3;
        }
        return ~i3;
    }

    public static final void M(View view, ht htVar) {
        yn0.m(view, "<this>");
        view.setTag(com.fastclicker.R.id.view_tree_lifecycle_owner, htVar);
    }

    public static final void N(View view, z20 z20Var) {
        yn0.m(view, "<this>");
        yn0.m(z20Var, "onBackPressedDispatcherOwner");
        view.setTag(com.fastclicker.R.id.view_tree_on_back_pressed_dispatcher_owner, z20Var);
    }

    public static final void O(View view, xf0 xf0Var) {
        yn0.m(view, "<this>");
        view.setTag(com.fastclicker.R.id.view_tree_saved_state_registry_owner, xf0Var);
    }

    public static void P(EditorInfo editorInfo, CharSequence charSequence, int i2, int i3) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i2);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i3);
    }

    public static final k7 Q(Socket socket) throws IOException {
        Logger logger = v00.a;
        qh0 qh0Var = new qh0(socket);
        OutputStream outputStream = socket.getOutputStream();
        yn0.l(outputStream, "getOutputStream(...)");
        return new k7(qh0Var, new k7(outputStream, qh0Var));
    }

    public static void R(XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        int i2 = 1;
        while (i2 > 0) {
            int next = xmlResourceParser.next();
            if (next == 2) {
                i2++;
            } else if (next == 3) {
                i2--;
            }
        }
    }

    public static final l7 S(Socket socket) throws IOException {
        Logger logger = v00.a;
        qh0 qh0Var = new qh0(socket);
        InputStream inputStream = socket.getInputStream();
        yn0.l(inputStream, "getInputStream(...)");
        return new l7(qh0Var, new l7(inputStream, qh0Var));
    }

    public static boolean T(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, ug[] ugVarArr) throws IOException {
        ArrayList arrayList;
        int length;
        byte[] bArr2 = vt.s;
        int i2 = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = vt.t;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] bArrN = n(ugVarArr, bArr3);
                af0.K(byteArrayOutputStream, ugVarArr.length, 1);
                af0.K(byteArrayOutputStream, bArrN.length, 4);
                byte[] bArrE = af0.e(bArrN);
                af0.K(byteArrayOutputStream, bArrE.length, 4);
                byteArrayOutputStream.write(bArrE);
                return true;
            }
            byte[] bArr4 = vt.v;
            if (Arrays.equals(bArr, bArr4)) {
                af0.K(byteArrayOutputStream, ugVarArr.length, 1);
                for (ug ugVar : ugVarArr) {
                    int size = ugVar.i.size() * 4;
                    String strS = s(ugVar.a, ugVar.b, bArr4);
                    Charset charset = StandardCharsets.UTF_8;
                    af0.L(byteArrayOutputStream, strS.getBytes(charset).length);
                    af0.L(byteArrayOutputStream, ugVar.h.length);
                    af0.K(byteArrayOutputStream, size, 4);
                    af0.K(byteArrayOutputStream, ugVar.c, 4);
                    byteArrayOutputStream.write(strS.getBytes(charset));
                    Iterator it = ugVar.i.keySet().iterator();
                    while (it.hasNext()) {
                        af0.L(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        af0.L(byteArrayOutputStream, 0);
                    }
                    for (int i3 : ugVar.h) {
                        af0.L(byteArrayOutputStream, i3);
                    }
                }
                return true;
            }
            byte[] bArr5 = vt.u;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrN2 = n(ugVarArr, bArr5);
                af0.K(byteArrayOutputStream, ugVarArr.length, 1);
                af0.K(byteArrayOutputStream, bArrN2.length, 4);
                byte[] bArrE2 = af0.e(bArrN2);
                af0.K(byteArrayOutputStream, bArrE2.length, 4);
                byteArrayOutputStream.write(bArrE2);
                return true;
            }
            byte[] bArr6 = vt.w;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            af0.L(byteArrayOutputStream, ugVarArr.length);
            for (ug ugVar2 : ugVarArr) {
                String strS2 = s(ugVar2.a, ugVar2.b, bArr6);
                Charset charset2 = StandardCharsets.UTF_8;
                af0.L(byteArrayOutputStream, strS2.getBytes(charset2).length);
                TreeMap treeMap = ugVar2.i;
                af0.L(byteArrayOutputStream, treeMap.size());
                af0.L(byteArrayOutputStream, ugVar2.h.length);
                af0.K(byteArrayOutputStream, ugVar2.c, 4);
                byteArrayOutputStream.write(strS2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    af0.L(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i4 : ugVar2.h) {
                    af0.L(byteArrayOutputStream, i4);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            af0.L(byteArrayOutputStream2, ugVarArr.length);
            int i5 = 2;
            int i6 = 2;
            for (ug ugVar3 : ugVarArr) {
                af0.K(byteArrayOutputStream2, ugVar3.c, 4);
                af0.K(byteArrayOutputStream2, ugVar3.d, 4);
                af0.K(byteArrayOutputStream2, ugVar3.g, 4);
                String strS3 = s(ugVar3.a, ugVar3.b, bArr2);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strS3.getBytes(charset3).length;
                af0.L(byteArrayOutputStream2, length2);
                i6 = i6 + 14 + length2;
                byteArrayOutputStream2.write(strS3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i6 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i6 + ", does not match actual size " + byteArray.length);
            }
            ws0 ws0Var = new ws0(1, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList2.add(ws0Var);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i7 = 0;
            for (int i8 = 0; i8 < ugVarArr.length; i8++) {
                try {
                    ug ugVar4 = ugVarArr[i8];
                    af0.L(byteArrayOutputStream3, i8);
                    af0.L(byteArrayOutputStream3, ugVar4.e);
                    i7 = i7 + 4 + (ugVar4.e * 2);
                    V(byteArrayOutputStream3, ugVar4);
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i7 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i7 + ", does not match actual size " + byteArray2.length);
            }
            ws0 ws0Var2 = new ws0(3, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList2.add(ws0Var2);
            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
            int i9 = 0;
            int i10 = 0;
            while (i9 < ugVarArr.length) {
                try {
                    ug ugVar5 = ugVarArr[i9];
                    Iterator it3 = ugVar5.i.entrySet().iterator();
                    int iIntValue = i2;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        Y(byteArrayOutputStream5, iIntValue, ugVar5);
                        byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                        byteArrayOutputStream5.close();
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            Z(byteArrayOutputStream6, ugVar5);
                            byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                            byteArrayOutputStream6.close();
                            af0.L(byteArrayOutputStream4, i9);
                            int length3 = byteArray3.length + i5 + byteArray4.length;
                            int i11 = i10 + 6;
                            ArrayList arrayList4 = arrayList3;
                            af0.K(byteArrayOutputStream4, length3, 4);
                            af0.L(byteArrayOutputStream4, iIntValue);
                            byteArrayOutputStream4.write(byteArray3);
                            byteArrayOutputStream4.write(byteArray4);
                            i10 = i11 + length3;
                            i9++;
                            arrayList3 = arrayList4;
                            i2 = 0;
                            i5 = 2;
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream6.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            byteArrayOutputStream5.close();
                            throw th5;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                            throw th5;
                        }
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayOutputStream4.close();
                        throw th7;
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                        throw th7;
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
            if (i10 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i10 + ", does not match actual size " + byteArray5.length);
            }
            ws0 ws0Var3 = new ws0(4, byteArray5, true);
            byteArrayOutputStream4.close();
            arrayList2.add(ws0Var3);
            long j2 = 4;
            long size2 = j2 + j2 + 4 + ((long) (arrayList2.size() * 16));
            af0.K(byteArrayOutputStream, arrayList2.size(), 4);
            int i12 = 0;
            while (i12 < arrayList2.size()) {
                ws0 ws0Var4 = (ws0) arrayList2.get(i12);
                af0.K(byteArrayOutputStream, th0.d(ws0Var4.a), 4);
                af0.K(byteArrayOutputStream, size2, 4);
                boolean z = ws0Var4.c;
                byte[] bArr7 = ws0Var4.b;
                if (z) {
                    long length4 = bArr7.length;
                    byte[] bArrE3 = af0.e(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(bArrE3);
                    af0.K(byteArrayOutputStream, bArrE3.length, 4);
                    af0.K(byteArrayOutputStream, length4, 4);
                    length = bArrE3.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    af0.K(byteArrayOutputStream, bArr7.length, 4);
                    af0.K(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
                i12++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i13 = 0; i13 < arrayList6.size(); i13++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i13));
            }
            return true;
        } catch (Throwable th9) {
            try {
                byteArrayOutputStream2.close();
                throw th9;
            } catch (Throwable th10) {
                th9.addSuppressed(th10);
                throw th9;
            }
        }
    }

    public static boolean U(int i2, int i3, int i4, int i5) {
        return (i4 == 1 || i4 == 2 || (i4 == 4 && i2 != 2)) || (i5 == 1 || i5 == 2 || (i5 == 4 && i3 != 2));
    }

    public static void V(ByteArrayOutputStream byteArrayOutputStream, ug ugVar) throws IOException {
        int iIntValue = 0;
        for (int i2 : ugVar.h) {
            Integer numValueOf = Integer.valueOf(i2);
            af0.L(byteArrayOutputStream, numValueOf.intValue() - iIntValue);
            iIntValue = numValueOf.intValue();
        }
    }

    public static void W(ByteArrayOutputStream byteArrayOutputStream, ug ugVar) throws IOException {
        Z(byteArrayOutputStream, ugVar);
        V(byteArrayOutputStream, ugVar);
        int i2 = ugVar.g;
        byte[] bArr = new byte[(((i2 * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : ugVar.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int iZ = z(2, iIntValue, i2);
                int i3 = iZ / 8;
                bArr[i3] = (byte) ((1 << (iZ % 8)) | bArr[i3]);
            }
            if ((iIntValue2 & 4) != 0) {
                int iZ2 = z(4, iIntValue, i2);
                int i4 = iZ2 / 8;
                bArr[i4] = (byte) ((1 << (iZ2 % 8)) | bArr[i4]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void X(ByteArrayOutputStream byteArrayOutputStream, ug ugVar, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        af0.L(byteArrayOutputStream, str.getBytes(charset).length);
        af0.L(byteArrayOutputStream, ugVar.e);
        af0.K(byteArrayOutputStream, ugVar.f, 4);
        af0.K(byteArrayOutputStream, ugVar.c, 4);
        af0.K(byteArrayOutputStream, ugVar.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void Y(ByteArrayOutputStream byteArrayOutputStream, int i2, ug ugVar) throws IOException {
        int iBitCount = Integer.bitCount(i2 & (-2));
        int i3 = ugVar.g;
        byte[] bArr = new byte[(((iBitCount * i3) + 7) & (-8)) / 8];
        for (Map.Entry entry : ugVar.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i4 = 0;
            for (int i5 = 1; i5 <= 4; i5 <<= 1) {
                if (i5 != 1 && (i5 & i2) != 0) {
                    if ((i5 & iIntValue2) == i5) {
                        int i6 = (i4 * i3) + iIntValue;
                        int i7 = i6 / 8;
                        bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
                    }
                    i4++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void Z(ByteArrayOutputStream byteArrayOutputStream, ug ugVar) throws IOException {
        int i2 = 0;
        for (Map.Entry entry : ugVar.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                af0.L(byteArrayOutputStream, iIntValue - i2);
                af0.L(byteArrayOutputStream, 0);
                i2 = iIntValue;
            }
        }
    }

    public static final void a(pj0 pj0Var, rj0 rj0Var, String str) {
        Logger loggerI = uj0.h.i();
        StringBuilder sb = new StringBuilder();
        sb.append(rj0Var.b);
        sb.append(' ');
        String str2 = String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        yn0.l(str2, "format(format, *args)");
        sb.append(str2);
        sb.append(": ");
        sb.append(pj0Var.a);
        loggerI.fine(sb.toString());
    }

    public static final void c(h7 h7Var, int i2) {
        yn0.m(h7Var, "<this>");
        h7Var.f = new int[i2];
        h7Var.g = new Object[i2];
    }

    public static void d(String str) {
        if (str.length() > 127) {
            str = str.substring(0, 127);
        }
        Trace.beginSection(str);
    }

    public static final y80 e(mh0 mh0Var) {
        yn0.m(mh0Var, "<this>");
        return new y80(mh0Var);
    }

    public static void f(String str, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void g(int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException();
        }
    }

    public static void h(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void i(int i2) {
        js jsVar = new js(2, 36, 1);
        if (2 > i2 || i2 > jsVar.g) {
            throw new IllegalArgumentException("radix " + i2 + " was not in valid range " + new js(2, 36, 1));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x007f, code lost:
    
        if (r2 == 0) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int j(android.content.Context r6, java.lang.String r7) {
        /*
            int r0 = android.os.Process.myPid()
            int r1 = android.os.Process.myUid()
            java.lang.String r2 = r6.getPackageName()
            int r0 = r6.checkPermission(r7, r0, r1)
            r3 = -1
            if (r0 != r3) goto L15
            goto L84
        L15:
            java.lang.String r7 = android.app.AppOpsManager.permissionToOp(r7)
            r0 = 0
            if (r7 != 0) goto L1f
        L1c:
            r3 = r0
            goto L84
        L1f:
            if (r2 != 0) goto L31
            android.content.pm.PackageManager r2 = r6.getPackageManager()
            java.lang.String[] r2 = r2.getPackagesForUid(r1)
            if (r2 == 0) goto L84
            int r4 = r2.length
            if (r4 > 0) goto L2f
            goto L84
        L2f:
            r2 = r2[r0]
        L31:
            int r3 = android.os.Process.myUid()
            java.lang.String r4 = r6.getPackageName()
            java.lang.Class<android.app.AppOpsManager> r5 = android.app.AppOpsManager.class
            if (r3 != r1) goto L75
            boolean r3 = java.util.Objects.equals(r4, r2)
            if (r3 == 0) goto L75
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 29
            if (r3 < r4) goto L6a
            java.lang.Object r3 = r6.getSystemService(r5)
            android.app.AppOpsManager r3 = (android.app.AppOpsManager) r3
            int r4 = android.os.Binder.getCallingUid()
            if (r3 != 0) goto L57
            r2 = 1
            goto L5b
        L57:
            int r2 = r3.checkOpNoThrow(r7, r4, r2)
        L5b:
            if (r2 == 0) goto L5e
            goto L7f
        L5e:
            java.lang.String r6 = x.s6.a(r6)
            if (r3 != 0) goto L65
            goto L82
        L65:
            int r2 = r3.checkOpNoThrow(r7, r1, r6)
            goto L7f
        L6a:
            java.lang.Object r6 = r6.getSystemService(r5)
            android.app.AppOpsManager r6 = (android.app.AppOpsManager) r6
            int r2 = r6.noteProxyOpNoThrow(r7, r2)
            goto L7f
        L75:
            java.lang.Object r6 = r6.getSystemService(r5)
            android.app.AppOpsManager r6 = (android.app.AppOpsManager) r6
            int r2 = r6.noteProxyOpNoThrow(r7, r2)
        L7f:
            if (r2 != 0) goto L82
            goto L1c
        L82:
            r6 = -2
            r3 = r6
        L84:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: x.eq.j(android.content.Context, java.lang.String):int");
    }

    public static void k(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static boolean l(File file, Resources resources, int i2) throws Throwable {
        InputStream inputStreamOpenRawResource;
        try {
            inputStreamOpenRawResource = resources.openRawResource(i2);
            try {
                boolean zM = m(file, inputStreamOpenRawResource);
                k(inputStreamOpenRawResource);
                return zM;
            } catch (Throwable th) {
                th = th;
                k(inputStreamOpenRawResource);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamOpenRawResource = null;
        }
    }

    public static boolean m(File file, InputStream inputStream) throws Throwable {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i2 = inputStream.read(bArr);
                        if (i2 == -1) {
                            k(fileOutputStream2);
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                            return true;
                        }
                        fileOutputStream2.write(bArr, 0, i2);
                    }
                } catch (IOException e2) {
                    e = e2;
                    fileOutputStream = fileOutputStream2;
                    e.getMessage();
                    k(fileOutputStream);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    k(fileOutputStream);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e3) {
            e = e3;
        }
    }

    public static byte[] n(ug[] ugVarArr, byte[] bArr) throws IOException {
        int i2 = 0;
        int length = 0;
        for (ug ugVar : ugVarArr) {
            length += ((((ugVar.g * 2) + 7) & (-8)) / 8) + (ugVar.e * 2) + s(ugVar.a, ugVar.b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + ugVar.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, vt.u)) {
            int length2 = ugVarArr.length;
            while (i2 < length2) {
                ug ugVar2 = ugVarArr[i2];
                X(byteArrayOutputStream, ugVar2, s(ugVar2.a, ugVar2.b, bArr));
                W(byteArrayOutputStream, ugVar2);
                i2++;
            }
        } else {
            for (ug ugVar3 : ugVarArr) {
                X(byteArrayOutputStream, ugVar3, s(ugVar3.a, ugVar3.b, bArr));
            }
            int length3 = ugVarArr.length;
            while (i2 < length3) {
                W(byteArrayOutputStream, ugVarArr[i2]);
                i2++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    public static boolean o(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : fileArrListFiles) {
            z = o(file2) && z;
        }
        return z;
    }

    public static final boolean p(char c2, char c3, boolean z) {
        if (c2 == c3) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c2);
        char upperCase2 = Character.toUpperCase(c3);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static lr0 q(xd xdVar, int i2, ArrayList arrayList, lr0 lr0Var) {
        hd hdVar;
        int i3;
        int i4 = i2 == 0 ? xdVar.n0 : xdVar.o0;
        if (i4 != -1 && (lr0Var == null || i4 != lr0Var.b)) {
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                lr0 lr0Var2 = (lr0) arrayList.get(i5);
                if (lr0Var2.b == i4) {
                    if (lr0Var != null) {
                        lr0Var.c(i2, lr0Var2);
                        arrayList.remove(lr0Var);
                    }
                    lr0Var = lr0Var2;
                    break;
                }
            }
        } else if (i4 != -1) {
            return lr0Var;
        }
        if (lr0Var == null) {
            if (xdVar instanceof dq) {
                dq dqVar = (dq) xdVar;
                int i6 = 0;
                while (true) {
                    if (i6 >= dqVar.r0) {
                        i3 = -1;
                        break;
                    }
                    xd xdVar2 = dqVar.q0[i6];
                    if ((i2 == 0 && (i3 = xdVar2.n0) != -1) || (i2 == 1 && (i3 = xdVar2.o0) != -1)) {
                        break;
                    }
                    i6++;
                }
                if (i3 != -1) {
                    for (int i7 = 0; i7 < arrayList.size(); i7++) {
                        lr0 lr0Var3 = (lr0) arrayList.get(i7);
                        if (lr0Var3.b == i3) {
                            lr0Var = lr0Var3;
                            break;
                        }
                    }
                }
            }
            if (lr0Var == null) {
                lr0Var = new lr0();
                lr0Var.a = new ArrayList();
                lr0Var.d = null;
                lr0Var.e = -1;
                int i8 = lr0.f;
                lr0.f = i8 + 1;
                lr0Var.b = i8;
                lr0Var.c = i2;
            }
            arrayList.add(lr0Var);
        }
        ArrayList arrayList2 = lr0Var.a;
        if (!arrayList2.contains(xdVar)) {
            arrayList2.add(xdVar);
            if (xdVar instanceof rp) {
                rp rpVar = (rp) xdVar;
                rpVar.t0.c(rpVar.u0 == 0 ? 1 : 0, lr0Var, arrayList);
            }
            int i9 = lr0Var.b;
            if (i2 == 0) {
                xdVar.n0 = i9;
                xdVar.I.c(i2, lr0Var, arrayList);
                hdVar = xdVar.K;
            } else {
                xdVar.o0 = i9;
                xdVar.J.c(i2, lr0Var, arrayList);
                xdVar.M.c(i2, lr0Var, arrayList);
                hdVar = xdVar.L;
            }
            hdVar.c(i2, lr0Var, arrayList);
            xdVar.P.c(i2, lr0Var, arrayList);
        }
        return lr0Var;
    }

    public static final String r(long j2) {
        StringBuilder sb;
        long j3;
        long j4;
        long j5;
        if (j2 > -999500000) {
            if (j2 > -999500) {
                if (j2 <= 0) {
                    sb = new StringBuilder();
                    j5 = j2 - ((long) 500);
                } else if (j2 < 999500) {
                    sb = new StringBuilder();
                    j5 = j2 + ((long) 500);
                } else if (j2 < 999500000) {
                    sb = new StringBuilder();
                    j4 = j2 + ((long) 500000);
                } else {
                    sb = new StringBuilder();
                    j3 = j2 + ((long) 500000000);
                }
                sb.append(j5 / ((long) 1000));
                sb.append(" µs");
                String str = String.format("%6s", Arrays.copyOf(new Object[]{sb.toString()}, 1));
                yn0.l(str, "format(format, *args)");
                return str;
            }
            sb = new StringBuilder();
            j4 = j2 - ((long) 500000);
            sb.append(j4 / ((long) 1000000));
            sb.append(" ms");
            String str2 = String.format("%6s", Arrays.copyOf(new Object[]{sb.toString()}, 1));
            yn0.l(str2, "format(format, *args)");
            return str2;
        }
        sb = new StringBuilder();
        j3 = j2 - ((long) 500000000);
        sb.append(j3 / ((long) 1000000000));
        sb.append(" s ");
        String str3 = String.format("%6s", Arrays.copyOf(new Object[]{sb.toString()}, 1));
        yn0.l(str3, "format(format, *args)");
        return str3;
    }

    public static String s(String str, String str2, byte[] bArr) {
        byte[] bArr2 = vt.w;
        boolean zEquals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = vt.v;
        Object obj = (zEquals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            return ":".equals(obj) ? str2.replace("!", ":") : str2;
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            return ":".equals(obj) ? str2.replace("!", ":") : str2;
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return th0.j(sb, (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
    }

    public static Drawable t(Context context, int i2) {
        return gb0.c().e(context, i2);
    }

    public static File u(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i2 = 0; i2 < 100; i2++) {
            File file = new File(cacheDir, str + i2);
            try {
                if (file.createNewFile()) {
                    return file;
                }
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public static int v(int i2) {
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 1;
        }
        if (i2 == 4) {
            return 2;
        }
        if (i2 == 8) {
            return 3;
        }
        if (i2 == 16) {
            return 4;
        }
        if (i2 == 32) {
            return 5;
        }
        if (i2 == 64) {
            return 6;
        }
        if (i2 == 128) {
            return 7;
        }
        if (i2 == 256) {
            return 8;
        }
        throw new IllegalArgumentException(th0.f("type needs to be >= FIRST and <= LAST, type=", i2));
    }

    public static final int w(h7 h7Var, Object obj, int i2) {
        yn0.m(h7Var, "<this>");
        int i3 = h7Var.h;
        if (i3 == 0) {
            return -1;
        }
        try {
            int iH = yn0.h(h7Var.h, i2, h7Var.f);
            if (iH < 0 || yn0.d(obj, h7Var.g[iH])) {
                return iH;
            }
            int i4 = iH + 1;
            while (i4 < i3 && h7Var.f[i4] == i2) {
                if (yn0.d(obj, h7Var.g[i4])) {
                    return i4;
                }
                i4++;
            }
            for (int i5 = iH - 1; i5 >= 0 && h7Var.f[i5] == i2; i5--) {
                if (yn0.d(obj, h7Var.g[i5])) {
                    return i5;
                }
            }
            return ~i4;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static final boolean x(AssertionError assertionError) {
        String message;
        Logger logger = v00.a;
        return (assertionError.getCause() == null || (message = assertionError.getMessage()) == null || !wi0.T(message, "getsockname failed")) ? false : true;
    }

    public static boolean y() {
        if (Build.VERSION.SDK_INT >= 29) {
            return nl0.a();
        }
        try {
            if (n == null) {
                m = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                n = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) n.invoke(null, Long.valueOf(m))).booleanValue();
        } catch (Exception e2) {
            if (!(e2 instanceof InvocationTargetException)) {
                return false;
            }
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static int z(int i2, int i3, int i4) {
        if (i2 == 1) {
            throw new IllegalStateException("HOT methods are not stored in the bitmap");
        }
        if (i2 == 2) {
            return i3;
        }
        if (i2 == 4) {
            return i3 + i4;
        }
        throw new IllegalStateException(th0.f("Unexpected flag: ", i2));
    }

    public abstract void K(gt gtVar);

    public abstract void b(gt gtVar);
}
