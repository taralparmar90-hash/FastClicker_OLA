package x;

import android.graphics.Path;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import com.fastclicker.link.core.LinkWire;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes.dex */
public class vf0 implements y00, xs0, tj {
    public final /* synthetic */ int f;

    public vf0() {
        this.f = 1;
    }

    public static boolean A(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && wn0.q(str.charAt(i + 1)) != -1 && wn0.q(str.charAt(i3)) != -1;
    }

    public static zp B(String... strArr) {
        if (strArr.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values".toString());
        }
        String[] strArr2 = (String[]) strArr.clone();
        int length = strArr2.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            String str = strArr2[i2];
            if (str == null) {
                throw new IllegalArgumentException("Headers cannot be null".toString());
            }
            strArr2[i2] = wi0.o0(str).toString();
        }
        int iS = oo0.S(0, strArr2.length - 1, 2);
        if (iS >= 0) {
            while (true) {
                String str2 = strArr2[i];
                String str3 = strArr2[i + 1];
                i(str2);
                k(str3, str2);
                if (i == iS) {
                    break;
                }
                i += 2;
            }
        }
        return new zp(strArr2);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x011a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0134 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x012b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x015f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x0181 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x01c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x01d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x013c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x0192 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x01a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x01cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x018a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0179 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0168 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x006a A[EDGE_INSN: B:132:0x006a->B:22:0x006a BREAK  A[LOOP:2: B:16:0x004c->B:20:0x005d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0047  */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x005d A[LOOP:2: B:16:0x004c->B:20:0x005d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0091  */
    /* JADX WARN: Code duplicated, block: B:62:0x0149  */
    /* JADX WARN: Code duplicated, block: B:65:0x0157  */
    /* JADX WARN: Code duplicated, block: B:77:0x019a  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a8  */
    public static q9 C(zp zpVar) {
        int i;
        int i2;
        int length;
        int length2;
        String string;
        String string2;
        zp zpVar2 = zpVar;
        yn0.m(zpVar2, "headers");
        int size = zpVar.size();
        int i3 = 0;
        boolean z = true;
        String str = null;
        boolean z2 = false;
        boolean z3 = false;
        int iW = -1;
        int iW2 = -1;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int iW3 = -1;
        int iW4 = -1;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        while (i3 < size) {
            String strB = zpVar2.b(i3);
            String strD = zpVar2.d(i3);
            if (wi0.V(strB, "Cache-Control")) {
                if (str == null) {
                    str = strD;
                }
                i2 = 0;
                while (i2 < strD.length()) {
                    length = strD.length();
                    length2 = i2;
                    while (true) {
                        if (length2 < length) {
                            size = size;
                            length2 = strD.length();
                            break;
                        }
                        size = size;
                        if (wi0.S("=,;", strD.charAt(length2))) {
                            break;
                        }
                        length2++;
                        size = size;
                    }
                    String strSubstring = strD.substring(i2, length2);
                    yn0.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    string = wi0.o0(strSubstring).toString();
                    if (length2 != strD.length() || strD.charAt(length2) == ',' || strD.charAt(length2) == ';') {
                        i2 = length2 + 1;
                        string2 = null;
                    } else {
                        int length3 = length2 + 1;
                        byte[] bArr = wn0.a;
                        int length4 = strD.length();
                        while (true) {
                            if (length3 >= length4) {
                                length3 = strD.length();
                                break;
                            }
                            char cCharAt = strD.charAt(length3);
                            int i4 = length4;
                            if (cCharAt != ' ' && cCharAt != '\t') {
                                break;
                            }
                            length3++;
                            length4 = i4;
                        }
                        if (length3 >= strD.length() || strD.charAt(length3) != '\"') {
                            int length5 = strD.length();
                            int length6 = length3;
                            while (true) {
                                if (length6 >= length5) {
                                    length6 = strD.length();
                                    break;
                                }
                                int i5 = length5;
                                if (wi0.S(",;", strD.charAt(length6))) {
                                    break;
                                }
                                length6++;
                                length5 = i5;
                            }
                            String strSubstring2 = strD.substring(length3, length6);
                            yn0.l(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                            string2 = wi0.o0(strSubstring2).toString();
                            i2 = length6;
                        } else {
                            int i6 = length3 + 1;
                            int iY = wi0.Y(strD, '\"', i6, false, 4);
                            string2 = strD.substring(i6, iY);
                            yn0.l(string2, "this as java.lang.String…ing(startIndex, endIndex)");
                            i2 = iY + 1;
                        }
                    }
                    if (wi0.V("no-cache", string)) {
                        z2 = true;
                    } else if (wi0.V("no-store", string)) {
                        z3 = true;
                    } else if (wi0.V("max-age", string)) {
                        iW = wn0.w(string2, -1);
                    } else if (wi0.V("s-maxage", string)) {
                        iW2 = wn0.w(string2, -1);
                    } else if (wi0.V("private", string)) {
                        z4 = true;
                    } else if (wi0.V("public", string)) {
                        z5 = true;
                    } else if (wi0.V("must-revalidate", string)) {
                        z6 = true;
                    } else if (wi0.V("max-stale", string)) {
                        iW3 = wn0.w(string2, Integer.MAX_VALUE);
                    } else if (wi0.V("min-fresh", string)) {
                        iW4 = wn0.w(string2, -1);
                    } else if (wi0.V("only-if-cached", string)) {
                        z7 = true;
                    } else if (wi0.V("no-transform", string)) {
                        z8 = true;
                    } else if (wi0.V("immutable", string)) {
                        z9 = true;
                    }
                }
                i = size;
                i3++;
                zpVar2 = zpVar;
                size = i;
            } else {
                if (!wi0.V(strB, "Pragma")) {
                    i = size;
                }
                i3++;
                zpVar2 = zpVar;
                size = i;
            }
            z = false;
            i2 = 0;
            while (i2 < strD.length()) {
                length = strD.length();
                length2 = i2;
                while (true) {
                    if (length2 < length) {
                        size = size;
                        length2 = strD.length();
                        break;
                    }
                    size = size;
                    if (wi0.S("=,;", strD.charAt(length2))) {
                        break;
                        break;
                    }
                    length2++;
                    size = size;
                }
                String strSubstring3 = strD.substring(i2, length2);
                yn0.l(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                string = wi0.o0(strSubstring3).toString();
                if (length2 != strD.length()) {
                    i2 = length2 + 1;
                    string2 = null;
                } else {
                    i2 = length2 + 1;
                    string2 = null;
                }
                if (wi0.V("no-cache", string)) {
                    z2 = true;
                } else if (wi0.V("no-store", string)) {
                    z3 = true;
                } else if (wi0.V("max-age", string)) {
                    iW = wn0.w(string2, -1);
                } else if (wi0.V("s-maxage", string)) {
                    iW2 = wn0.w(string2, -1);
                } else if (wi0.V("private", string)) {
                    z4 = true;
                } else if (wi0.V("public", string)) {
                    z5 = true;
                } else if (wi0.V("must-revalidate", string)) {
                    z6 = true;
                } else if (wi0.V("max-stale", string)) {
                    iW3 = wn0.w(string2, Integer.MAX_VALUE);
                } else if (wi0.V("min-fresh", string)) {
                    iW4 = wn0.w(string2, -1);
                } else if (wi0.V("only-if-cached", string)) {
                    z7 = true;
                } else if (wi0.V("no-transform", string)) {
                    z8 = true;
                } else if (wi0.V("immutable", string)) {
                    z9 = true;
                }
            }
            i = size;
            i3++;
            zpVar2 = zpVar;
            size = i;
        }
        return new q9(z2, z3, iW, iW2, z4, z5, z6, iW3, iW4, z7, z8, z9, !z ? null : str);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00a6  */
    public static long D(String str, int i) {
        int iM = m(str, 0, i, false);
        Matcher matcher = je.m.matcher(str);
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int iZ = -1;
        int i5 = -1;
        int i6 = -1;
        while (iM < i) {
            int iM2 = m(str, iM + 1, i, true);
            matcher.region(iM, iM2);
            if (i3 == -1 && matcher.usePattern(je.m).matches()) {
                String strGroup = matcher.group(1);
                yn0.l(strGroup, "matcher.group(1)");
                i3 = Integer.parseInt(strGroup);
                String strGroup2 = matcher.group(2);
                yn0.l(strGroup2, "matcher.group(2)");
                i5 = Integer.parseInt(strGroup2);
                String strGroup3 = matcher.group(3);
                yn0.l(strGroup3, "matcher.group(3)");
                i6 = Integer.parseInt(strGroup3);
            } else if (i4 == -1 && matcher.usePattern(je.l).matches()) {
                String strGroup4 = matcher.group(1);
                yn0.l(strGroup4, "matcher.group(1)");
                i4 = Integer.parseInt(strGroup4);
            } else if (iZ == -1) {
                Pattern pattern = je.k;
                if (matcher.usePattern(pattern).matches()) {
                    String strGroup5 = matcher.group(1);
                    yn0.l(strGroup5, "matcher.group(1)");
                    Locale locale = Locale.US;
                    yn0.l(locale, "US");
                    String lowerCase = strGroup5.toLowerCase(locale);
                    yn0.l(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    String strPattern = pattern.pattern();
                    yn0.l(strPattern, "MONTH_PATTERN.pattern()");
                    iZ = wi0.Z(strPattern, lowerCase, 0, false, 6) / 4;
                } else if (i2 != -1 && matcher.usePattern(je.j).matches()) {
                    String strGroup6 = matcher.group(1);
                    yn0.l(strGroup6, "matcher.group(1)");
                    i2 = Integer.parseInt(strGroup6);
                }
            } else if (i2 != -1) {
            }
            iM = m(str, iM2 + 1, i, false);
        }
        if (70 <= i2 && i2 < 100) {
            i2 += 1900;
        }
        if (i2 >= 0 && i2 < 70) {
            i2 += 2000;
        }
        if (i2 < 1601) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (iZ == -1) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (1 > i4 || i4 >= 32) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i3 < 0 || i3 >= 24) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i5 < 0 || i5 >= 60) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i6 < 0 || i6 >= 60) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(wn0.d);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i2);
        gregorianCalendar.set(2, iZ - 1);
        gregorianCalendar.set(5, i4);
        gregorianCalendar.set(11, i3);
        gregorianCalendar.set(12, i5);
        gregorianCalendar.set(13, i6);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    public static String E(String str, int i, int i2, boolean z, int i3) {
        int i4;
        char[] cArr = pr.j;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        yn0.m(str, "<this>");
        int iCharCount = i;
        while (iCharCount < i2) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                k9 k9Var = new k9();
                k9Var.S(str, i, iCharCount);
                while (iCharCount < i2) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i4 = iCharCount + 2) < i2) {
                        int iQ = wn0.q(str.charAt(iCharCount + 1));
                        int iQ2 = wn0.q(str.charAt(i4));
                        if (iQ == -1 || iQ2 == -1) {
                            k9Var.T(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            k9Var.N((iQ << 4) + iQ2);
                            iCharCount = Character.charCount(iCodePointAt) + i4;
                        }
                    } else if (iCodePointAt == 43 && z) {
                        k9Var.N(32);
                        iCharCount++;
                    } else {
                        k9Var.T(iCodePointAt);
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return k9Var.G();
            }
            iCharCount++;
        }
        String strSubstring = str.substring(i, i2);
        yn0.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static byte[][] F(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    public static ArrayList G(String str) {
        String strSubstring;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iY = wi0.Y(str, '&', i, false, 4);
            if (iY == -1) {
                iY = str.length();
            }
            int iY2 = wi0.Y(str, '=', i, false, 4);
            if (iY2 == -1 || iY2 > iY) {
                String strSubstring2 = str.substring(i, iY);
                yn0.l(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(strSubstring2);
                strSubstring = null;
            } else {
                String strSubstring3 = str.substring(i, iY2);
                yn0.l(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(strSubstring3);
                strSubstring = str.substring(iY2 + 1, iY);
                yn0.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            arrayList.add(strSubstring);
            i = iY + 1;
        }
        return arrayList;
    }

    public static void H(vj vjVar, StringBuilder sb) {
        int iCharAt = sb.charAt(2) + (sb.charAt(1) * '(') + (sb.charAt(0) * 1600) + 1;
        vjVar.c.append(new String(new char[]{(char) (iCharAt / 256), (char) (iCharAt % 256)}));
        sb.delete(0, 3);
    }

    public static final jb d(vf0 vf0Var, String str) {
        jb jbVar = new jb(str);
        jb.d.put(str, jbVar);
        return jbVar;
    }

    public static t8 e(byte[][] bArr, int i) {
        int i2 = i * 2;
        int length = bArr[0].length + i2;
        int length2 = bArr.length + i2;
        t8 t8Var = new t8(length, length2);
        int[] iArr = t8Var.i;
        int length3 = iArr.length;
        for (int i3 = 0; i3 < length3; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (length2 - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    t8Var.b(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return t8Var;
    }

    public static String g(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, int i3) {
        char[] cArr = pr.j;
        int i4 = (i3 & 1) != 0 ? 0 : i;
        int length = (i3 & 2) != 0 ? str.length() : i2;
        boolean z5 = (i3 & 8) != 0 ? false : z;
        boolean z6 = (i3 & 16) != 0 ? false : z2;
        boolean z7 = (i3 & 32) != 0 ? false : z3;
        boolean z8 = (i3 & 64) == 0 ? z4 : false;
        yn0.m(str, "<this>");
        int iCharCount = i4;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i5 = 32;
            int i6 = 128;
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z8) || wi0.S(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z5 || (z6 && !A(str, iCharCount, length)))) || (iCodePointAt == 43 && z7)))) {
                k9 k9Var = new k9();
                k9Var.S(str, i4, iCharCount);
                k9 k9Var2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z5 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == 43 && z7) {
                            k9Var.R(z5 ? "+" : "%2B");
                        } else if (iCodePointAt2 < i5 || iCodePointAt2 == 127 || ((iCodePointAt2 >= i6 && !z8) || wi0.S(str2, (char) iCodePointAt2) || (iCodePointAt2 == 37 && (!z5 || (z6 && !A(str, iCharCount, length)))))) {
                            if (k9Var2 == null) {
                                k9Var2 = new k9();
                            }
                            k9Var2.T(iCodePointAt2);
                            while (!k9Var2.w()) {
                                byte bA = k9Var2.A();
                                k9Var.N(37);
                                char[] cArr2 = pr.j;
                                k9Var.N(cArr2[((bA & 255) >> 4) & 15]);
                                k9Var.N(cArr2[bA & 15]);
                            }
                        } else {
                            k9Var.T(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i5 = 32;
                    i6 = 128;
                }
                return k9Var.G();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        String strSubstring = str.substring(i4, length);
        yn0.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static void h(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
        }
    }

    public static void i(String str) {
        if (str.length() <= 0) {
            throw new IllegalArgumentException("name is empty".toString());
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ('!' > cCharAt || cCharAt >= 127) {
                throw new IllegalArgumentException(wn0.h("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str).toString());
            }
        }
    }

    public static void j(int i, int i2) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
        }
    }

    public static void k(String str, String str2) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                StringBuilder sb = new StringBuilder();
                sb.append(wn0.h("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i), str2));
                sb.append(wn0.p(str2) ? "" : ": ".concat(str));
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    public static wf0 l(xf0 xf0Var) {
        yn0.m(xf0Var, "owner");
        return new wf0(xf0Var);
    }

    public static int m(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static int o(String str) {
        yn0.m(str, "scheme");
        if (yn0.d(str, "http")) {
            return 80;
        }
        return yn0.d(str, "https") ? 443 : -1;
    }

    private static t8 q(String str, d8 d8Var, int i, int i2) {
        xs0 vf0Var;
        int i3 = 1;
        int i4 = 2;
        int i5 = 0;
        switch (d8Var.ordinal()) {
            case 0:
                vf0Var = new vf0(5);
                break;
            case 1:
                vf0Var = new wb();
                break;
            case 2:
                vf0Var = new yb(i3);
                break;
            case LinkWire.F_EXIT /* 3 */:
                vf0Var = new yb(i4);
                break;
            case LinkWire.F_ERROR /* 4 */:
                vf0Var = new yb(i5);
                break;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                vf0Var = new vf0(6);
                break;
            case LinkWire.F_DESTROY /* 6 */:
                vf0Var = new hi(1);
                break;
            case 7:
                vf0Var = new hi(0);
                break;
            case 8:
                vf0Var = new rr();
                break;
            case 9:
            case LinkWire.IN_SWIPE /* 12 */:
            case LinkWire.IN_PING /* 13 */:
            default:
                throw new IllegalArgumentException("No encoder available for format " + d8Var);
            case LinkWire.IN_TAP /* 10 */:
                vf0Var = new vf0(11);
                break;
            case LinkWire.IN_TAP_DIRECT /* 11 */:
                vf0Var = new vf0(12);
                break;
            case 14:
                vf0Var = new f0(10);
                break;
            case 15:
                vf0Var = new hi(2);
                break;
        }
        return vf0Var.c(str, d8Var, i, i2);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    private static t8 r(String str, d8 d8Var, int i, int i2) {
        byte[] bArr;
        char c;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        s8 s8VarQ;
        int i8;
        char c2;
        char c3;
        int i9;
        if (d8Var != d8.f) {
            throw new IllegalArgumentException("Can only encode AZTEC, but got " + d8Var);
        }
        fq fqVar = new fq(str.getBytes(StandardCharsets.ISO_8859_1), null);
        List<mi0> listSingletonList = Collections.singletonList(mi0.f);
        int i10 = 0;
        while (true) {
            bArr = fqVar.a;
            c = '\n';
            i3 = 3;
            int i11 = 4;
            int i12 = 5;
            i4 = 2;
            i5 = 1;
            if (i10 >= bArr.length) {
                break;
            }
            int i13 = i10 + 1;
            byte b = i13 < bArr.length ? bArr[i13] : (byte) 0;
            byte b2 = bArr[i10];
            if (b2 != 13) {
                if (b2 != 44) {
                    if (b2 != 46) {
                        if (b2 != 58 || b != 32) {
                            i12 = 0;
                        }
                    } else if (b == 32) {
                        i12 = 3;
                    } else {
                        i12 = 0;
                    }
                } else if (b == 32) {
                    i12 = 4;
                } else {
                    i12 = 0;
                }
            } else if (b == 10) {
                i12 = 2;
            } else {
                i12 = 0;
            }
            if (i12 > 0) {
                LinkedList linkedList = new LinkedList();
                for (mi0 mi0Var : listSingletonList) {
                    mi0 mi0VarB = mi0Var.b(i10);
                    linkedList.add(mi0VarB.d(4, i12));
                    if (mi0Var.a != 4) {
                        linkedList.add(mi0VarB.e(4, i12));
                    }
                    if (i12 == 3 || i12 == 4) {
                        linkedList.add(mi0VarB.d(2, 16 - i12).d(2, 1));
                    }
                    if (mi0Var.c > 0) {
                        linkedList.add(mi0Var.a(i10).a(i13));
                    }
                }
                listSingletonList = fq.a(linkedList);
                i10 = i13;
            } else {
                LinkedList linkedList2 = new LinkedList();
                for (mi0 mi0Var2 : listSingletonList) {
                    char c4 = (char) (bArr[i10] & 255);
                    int i14 = mi0Var2.a;
                    int[][] iArr = fq.d;
                    boolean z = iArr[i14][c4] > 0;
                    int i15 = 0;
                    mi0 mi0VarB2 = null;
                    while (true) {
                        i9 = mi0Var2.a;
                        if (i15 > i11) {
                            break;
                        }
                        int i16 = iArr[i15][c4];
                        if (i16 > 0) {
                            if (mi0VarB2 == null) {
                                mi0VarB2 = mi0Var2.b(i10);
                            }
                            if (!z || i15 == i9 || i15 == 2) {
                                linkedList2.add(mi0VarB2.d(i15, i16));
                            }
                            if (!z && fq.e[i9][i15] >= 0) {
                                linkedList2.add(mi0VarB2.e(i15, i16));
                            }
                        }
                        i15++;
                        i11 = 4;
                    }
                    if (mi0Var2.c > 0 || iArr[i9][c4] == 0) {
                        linkedList2.add(mi0Var2.a(i10));
                    }
                    i11 = 4;
                }
                listSingletonList = fq.a(linkedList2);
            }
            i10++;
        }
        mi0 mi0Var3 = (mi0) Collections.min(listSingletonList, new p60(i4, fqVar));
        mi0Var3.getClass();
        ArrayList arrayList = new ArrayList();
        for (zk0 zk0Var = mi0Var3.b(bArr.length).b; zk0Var != null; zk0Var = zk0Var.a) {
            arrayList.add(zk0Var);
        }
        s8 s8Var = new s8();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((zk0) arrayList.get(size)).a(s8Var, bArr);
        }
        int i17 = s8Var.g;
        char c5 = 11;
        int i18 = ((i17 * 33) / 100) + 11;
        int i19 = i17 + i18;
        int[] iArr2 = vt.m;
        s8 s8VarM = null;
        int i20 = 0;
        int i21 = 0;
        for (i6 = 32; i20 <= i6; i6 = 32) {
            int i22 = i20 <= i3 ? i5 : 0;
            int i23 = i22 != 0 ? i20 + 1 : i20;
            int i24 = ((i23 * 16) + (i22 != 0 ? 88 : 112)) * i23;
            if (i19 > i24) {
                c3 = c;
                c2 = c5;
            } else {
                if (s8VarM == null || i21 != iArr2[i23]) {
                    i21 = iArr2[i23];
                    s8VarM = vt.M(i21, s8Var);
                }
                int i25 = i24 - (i24 % i21);
                if ((i22 == 0 || s8VarM.g <= i21 * 64) && s8VarM.g + i18 <= i25) {
                    s8 s8VarQ2 = vt.q(s8VarM, i24, i21);
                    int i26 = s8VarM.g / i21;
                    s8 s8Var2 = new s8();
                    if (i22 != 0) {
                        s8Var2.b(i23 - 1, i4);
                        s8Var2.b(i26 - i5, 6);
                        s8VarQ = vt.q(s8Var2, 28, 4);
                        i7 = 11;
                    } else {
                        s8Var2.b(i23 - 1, 5);
                        i7 = 11;
                        s8Var2.b(i26 - i5, 11);
                        s8VarQ = vt.q(s8Var2, 40, 4);
                    }
                    int i27 = (i23 * 4) + (i22 != 0 ? i7 : 14);
                    int[] iArr3 = new int[i27];
                    if (i22 != 0) {
                        for (int i28 = 0; i28 < i27; i28++) {
                            iArr3[i28] = i28;
                        }
                        i8 = i27;
                    } else {
                        int i29 = i27 / 2;
                        i8 = (((i29 - 1) / 15) * i4) + i27 + 1;
                        int i30 = i8 / 2;
                        for (int i31 = 0; i31 < i29; i31++) {
                            int i32 = (i31 / 15) + i31;
                            iArr3[(i29 - i31) - i5] = (i30 - i32) - i5;
                            iArr3[i29 + i31] = i32 + i30 + i5;
                        }
                    }
                    t8 t8Var = new t8(i8, i8);
                    int i33 = 0;
                    int i34 = 0;
                    while (i33 < i23) {
                        int i35 = ((i23 - i33) * 4) + (i22 != 0 ? 9 : 12);
                        int i36 = 0;
                        while (i36 < i35) {
                            int i37 = i36 * 2;
                            int i38 = 0;
                            while (i38 < i4) {
                                if (s8VarQ2.d(i34 + i37 + i38)) {
                                    int i39 = i33 * 2;
                                    t8Var.b(iArr3[i39 + i38], iArr3[i39 + i36]);
                                }
                                if (s8VarQ2.d((i35 * 2) + i34 + i37 + i38)) {
                                    int i40 = i33 * 2;
                                    t8Var.b(iArr3[i40 + i36], iArr3[((i27 - 1) - i40) - i38]);
                                }
                                if (s8VarQ2.d((i35 * 4) + i34 + i37 + i38)) {
                                    int i41 = (i27 - 1) - (i33 * 2);
                                    t8Var.b(iArr3[i41 - i38], iArr3[i41 - i36]);
                                }
                                if (s8VarQ2.d((i35 * 6) + i34 + i37 + i38)) {
                                    int i42 = i33 * 2;
                                    t8Var.b(iArr3[((i27 - 1) - i42) - i36], iArr3[i42 + i38]);
                                }
                                i38++;
                                i4 = 2;
                            }
                            i36++;
                            i4 = 2;
                        }
                        i34 += i35 * 8;
                        i33++;
                        i4 = 2;
                    }
                    int i43 = i8 / 2;
                    int i44 = 0;
                    if (i22 != 0) {
                        while (i44 < 7) {
                            int i45 = (i43 - 3) + i44;
                            if (s8VarQ.d(i44)) {
                                t8Var.b(i45, i43 - 5);
                            }
                            if (s8VarQ.d(i44 + 7)) {
                                t8Var.b(i43 + 5, i45);
                            }
                            if (s8VarQ.d(20 - i44)) {
                                t8Var.b(i45, i43 + 5);
                            }
                            if (s8VarQ.d(27 - i44)) {
                                t8Var.b(i43 - 5, i45);
                            }
                            i44++;
                        }
                    } else {
                        while (i44 < 10) {
                            int i46 = (i44 / 5) + (i43 - 5) + i44;
                            if (s8VarQ.d(i44)) {
                                t8Var.b(i46, i43 - 7);
                            }
                            if (s8VarQ.d(i44 + 10)) {
                                t8Var.b(i43 + 7, i46);
                            }
                            if (s8VarQ.d(29 - i44)) {
                                t8Var.b(i46, i43 + 7);
                            }
                            if (s8VarQ.d(39 - i44)) {
                                t8Var.b(i43 - 7, i46);
                            }
                            i44++;
                        }
                    }
                    if (i22 != 0) {
                        vt.o(t8Var, i43, 5);
                    } else {
                        vt.o(t8Var, i43, 7);
                        int i47 = 0;
                        int i48 = 0;
                        while (i47 < (i27 / 2) - 1) {
                            for (int i49 = i43 & 1; i49 < i8; i49 += 2) {
                                int i50 = i43 - i48;
                                t8Var.b(i50, i49);
                                int i51 = i43 + i48;
                                t8Var.b(i51, i49);
                                t8Var.b(i49, i50);
                                t8Var.b(i49, i51);
                            }
                            i47 += 15;
                            i48 += 16;
                        }
                    }
                    int i52 = t8Var.f;
                    int iMax = Math.max(i, i52);
                    int i53 = t8Var.g;
                    int iMax2 = Math.max(i2, i53);
                    int iMin = Math.min(iMax / i52, iMax2 / i53);
                    int i54 = (iMax - (i52 * iMin)) / 2;
                    int i55 = (iMax2 - (i53 * iMin)) / 2;
                    t8 t8Var2 = new t8(iMax, iMax2);
                    int i56 = 0;
                    while (i56 < i53) {
                        int i57 = i54;
                        int i58 = 0;
                        while (i58 < i52) {
                            if (t8Var.a(i58, i56)) {
                                t8Var2.c(i57, i55, iMin, iMin);
                            }
                            i58++;
                            i57 += iMin;
                        }
                        i56++;
                        i55 += iMin;
                    }
                    return t8Var2;
                }
                c2 = 11;
                c3 = '\n';
            }
            i20++;
            c5 = c2;
            c = c3;
            i5 = i5;
            i4 = i4;
            i3 = 3;
        }
        throw new IllegalArgumentException("Data too large for an Aztec code");
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0316  */
    /* JADX WARN: Code duplicated, block: B:118:0x0364  */
    /* JADX WARN: Code duplicated, block: B:120:0x0368  */
    /* JADX WARN: Code duplicated, block: B:123:0x037d  */
    /* JADX WARN: Code duplicated, block: B:125:0x0381  */
    /* JADX WARN: Code duplicated, block: B:126:0x0383  */
    /* JADX WARN: Code duplicated, block: B:132:0x0397  */
    /* JADX WARN: Code duplicated, block: B:134:0x039b  */
    /* JADX WARN: Code duplicated, block: B:135:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:138:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:139:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:142:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:144:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:145:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:147:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:151:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:154:0x03f8 A[LOOP:8: B:152:0x03ea->B:154:0x03f8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:156:0x0406  */
    /* JADX WARN: Code duplicated, block: B:163:0x043a  */
    /* JADX WARN: Code duplicated, block: B:166:0x0447 A[LOOP:9: B:165:0x0445->B:166:0x0447, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:169:0x0451  */
    /* JADX WARN: Code duplicated, block: B:171:0x0455  */
    /* JADX WARN: Code duplicated, block: B:173:0x045c  */
    /* JADX WARN: Code duplicated, block: B:178:0x0473  */
    /* JADX WARN: Code duplicated, block: B:188:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x008b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x03de A[EDGE_INSN: B:208:0x03de->B:149:0x03de BREAK  A[LOOP:7: B:130:0x0393->B:148:0x03d3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x045f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0092  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:40:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:46:0x0108  */
    /* JADX WARN: Code duplicated, block: B:47:0x0110  */
    /* JADX WARN: Code duplicated, block: B:49:0x011e A[LOOP:12: B:48:0x011c->B:49:0x011e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x0131  */
    /* JADX WARN: Code duplicated, block: B:54:0x013b A[LOOP:14: B:53:0x0139->B:54:0x013b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x0157 A[LOOP:15: B:56:0x0151->B:58:0x0157, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:84:0x02bb  */
    private static t8 s(String str, d8 d8Var, int i, int i2) {
        int i3;
        StringBuilder sb;
        int length;
        int i4;
        String string;
        lj0 lj0VarE;
        int length2;
        int i5;
        StringBuilder sb2;
        int i6;
        int iC;
        int[] iArr;
        int[] iArr2;
        int i7;
        int i8;
        StringBuilder sb3;
        int i9;
        String strA;
        int i10;
        int i11;
        nd ndVar;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int iB;
        int iD;
        int iB2;
        int iD2;
        byte[][] bArr;
        int i29;
        int i30;
        int iMin;
        int i31;
        int i32;
        t8 t8Var;
        int[] iArr3;
        int length3;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        int i43;
        int i44;
        int i45;
        byte[] bArr2;
        int i46;
        int i47;
        int i48;
        int i49;
        int i50;
        int length4;
        int i51;
        int i52;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (d8Var != d8.k) {
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got " + d8Var);
        }
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Requested dimensions can't be negative: " + i + 'x' + i2);
        }
        mj0 mj0Var = mj0.f;
        int i53 = 0;
        tj[] tjVarArr = {new vf0(7), new vf0(9), new ek0(i53), new ek0(1), new vf0(10), new vf0(8)};
        vj vjVar = new vj(str);
        vjVar.b = mj0Var;
        if (!str.startsWith("[)>\u001e05\u001d") || !str.endsWith("\u001e\u0004")) {
            if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
                vjVar.d((char) 237);
            }
            i3 = 0;
            while (vjVar.b()) {
                tjVarArr[i3].b(vjVar);
                i52 = vjVar.e;
                if (i52 >= 0) {
                    vjVar.e = -1;
                    i3 = i52;
                }
            }
            sb = vjVar.c;
            length = sb.length();
            vjVar.c(sb.length());
            i4 = vjVar.f.b;
            if (length < i4 && i3 != 0 && i3 != 5 && i3 != 4) {
                vjVar.d((char) 254);
            }
            if (sb.length() < i4) {
                sb.append((char) 129);
            }
            while (sb.length() < i4) {
                length4 = ((sb.length() + 1) * 149) % 253;
                i51 = length4 + 130;
                if (i51 > 254) {
                    i51 = length4 - 124;
                }
                sb.append((char) i51);
            }
            string = sb.toString();
            lj0VarE = lj0.e(string.length(), mj0Var);
            int[] iArr4 = ck.a;
            length2 = string.length();
            i5 = lj0VarE.b;
            if (length2 == i5) {
                throw new IllegalArgumentException("The number of codewords does not match the selected symbol");
            }
            i6 = lj0VarE.c;
            sb2 = new StringBuilder(i5 + i6);
            sb2.append(string);
            iC = lj0VarE.c();
            if (iC == 1) {
                sb2.append(ck.a(i6, string));
            } else {
                sb2.setLength(sb2.capacity());
                iArr = new int[iC];
                iArr2 = new int[iC];
                i7 = 0;
                while (i7 < iC) {
                    int i54 = i7 + 1;
                    iArr[i7] = lj0VarE.a(i54);
                    iArr2[i7] = lj0VarE.h;
                    i7 = i54;
                }
                for (i8 = 0; i8 < iC; i8++) {
                    sb3 = new StringBuilder(iArr[i8]);
                    for (i9 = i8; i9 < i5; i9 += iC) {
                        sb3.append(string.charAt(i9));
                    }
                    strA = ck.a(iArr2[i8], sb3.toString());
                    i10 = 0;
                    i11 = i8;
                    while (i11 < iArr2[i8] * iC) {
                        sb2.setCharAt(i5 + i11, strA.charAt(i10));
                        i11 += iC;
                        i10++;
                    }
                }
            }
            String string2 = sb2.toString();
            int iB3 = lj0VarE.b();
            i12 = lj0VarE.d;
            int i55 = iB3 * i12;
            int iD3 = lj0VarE.d();
            i13 = lj0VarE.e;
            int i56 = iD3 * i13;
            ndVar = new nd();
            ndVar.h = string2;
            ndVar.g = i55;
            ndVar.f = i56;
            byte[] bArr3 = new byte[i55 * i56];
            ndVar.i = bArr3;
            Arrays.fill(bArr3, (byte) -1);
            i14 = 0;
            i15 = 0;
            i16 = 4;
            while (true) {
                i17 = ndVar.f;
                if (i16 == i17 && i14 == 0) {
                    ndVar.g(i17 - 1, i53, i15, 1);
                    ndVar.g(ndVar.f - 1, 1, i15, 2);
                    ndVar.g(ndVar.f - 1, 2, i15, 3);
                    ndVar.g(i53, ndVar.g - 2, i15, 4);
                    ndVar.g(i53, ndVar.g - 1, i15, 5);
                    ndVar.g(1, ndVar.g - 1, i15, 6);
                    ndVar.g(2, ndVar.g - 1, i15, 7);
                    ndVar.g(3, ndVar.g - 1, i15, 8);
                    i15++;
                }
                i18 = ndVar.f;
                if (i16 == i18 - 2 && i14 == 0 && ndVar.g % 4 != 0) {
                    ndVar.g(i18 - 3, i53, i15, 1);
                    ndVar.g(ndVar.f - 2, i53, i15, 2);
                    ndVar.g(ndVar.f - 1, i53, i15, 3);
                    ndVar.g(i53, ndVar.g - 4, i15, 4);
                    ndVar.g(i53, ndVar.g - 3, i15, 5);
                    ndVar.g(i53, ndVar.g - 2, i15, 6);
                    ndVar.g(i53, ndVar.g - 1, i15, 7);
                    ndVar.g(1, ndVar.g - 1, i15, 8);
                    i15++;
                }
                i19 = ndVar.f;
                if (i16 == i19 - 2 && i14 == 0 && ndVar.g % 8 == 4) {
                    ndVar.g(i19 - 3, i53, i15, 1);
                    ndVar.g(ndVar.f - 2, i53, i15, 2);
                    ndVar.g(ndVar.f - 1, i53, i15, 3);
                    ndVar.g(i53, ndVar.g - 2, i15, 4);
                    ndVar.g(i53, ndVar.g - 1, i15, 5);
                    ndVar.g(1, ndVar.g - 1, i15, 6);
                    ndVar.g(2, ndVar.g - 1, i15, 7);
                    ndVar.g(3, ndVar.g - 1, i15, 8);
                    i15++;
                }
                i20 = ndVar.f;
                if (i16 != i20 + 4 && i14 == 2 && ndVar.g % 8 == 0) {
                    ndVar.g(i20 - 1, i53, i15, 1);
                    ndVar.g(ndVar.f - 1, ndVar.g - 1, i15, 2);
                    ndVar.g(i53, ndVar.g - 3, i15, 3);
                    ndVar.g(i53, ndVar.g - 2, i15, 4);
                    ndVar.g(i53, ndVar.g - 1, i15, 5);
                    ndVar.g(1, ndVar.g - 3, i15, 6);
                    ndVar.g(1, ndVar.g - 2, i15, 7);
                    ndVar.g(1, ndVar.g - 1, i15, 8);
                    i15++;
                }
                while (true) {
                    if (i16 < ndVar.f && i14 >= 0 && ndVar.h(i14, i16)) {
                        ndVar.k(i16, i14, i15);
                        i15++;
                    }
                    i21 = i16 - 2;
                    i22 = i14 + 2;
                    if (i21 < 0 || i22 >= ndVar.g) {
                        break;
                    }
                    i16 = i21;
                    i14 = i22;
                }
                i23 = i16 - 1;
                i24 = i14 + 5;
                while (true) {
                    if (i23 >= 0 && i24 < ndVar.g && ndVar.h(i24, i23)) {
                        ndVar.k(i23, i24, i15);
                        i15++;
                    }
                    i25 = i23 + 2;
                    i26 = i24 - 2;
                    i27 = ndVar.f;
                    if (i25 >= i27 || i26 < 0) {
                        break;
                    }
                    i23 = i25;
                    i24 = i26;
                }
                i16 = i23 + 5;
                i14 = i24 - 1;
                if (i16 < i27 && i14 >= (i28 = ndVar.g)) {
                    break;
                }
                i53 = i53;
                ndVar = ndVar;
            }
            if (ndVar.h(i28 - 1, i27 - 1)) {
                int i57 = ndVar.g;
                int i58 = ndVar.f;
                Object obj = ndVar.i;
                byte b = (byte) 1;
                ((byte[]) obj)[((i58 - 1) * i57) + (i57 - 1)] = b;
                ((byte[]) obj)[((i58 - 2) * i57) + (i57 - 2)] = b;
            }
            iB = lj0VarE.b() * i12;
            iD = lj0VarE.d() * i13;
            iB2 = (lj0VarE.b() * 2) + (lj0VarE.b() * i12);
            iD2 = (lj0VarE.d() * 2) + (lj0VarE.d() * i13);
            bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, iD2, iB2);
            i29 = i53;
            i30 = i29;
            while (i29 < iD) {
                i37 = i29 % i13;
                if (i37 == 0) {
                    i48 = i53;
                    i49 = i48;
                    while (i48 < (lj0VarE.b() * 2) + (lj0VarE.b() * i12)) {
                        if (i48 % 2 == 0) {
                            i50 = 1;
                        } else {
                            i50 = 0;
                        }
                        bArr[i30][i49] = (byte) i50;
                        i49++;
                        i48++;
                    }
                    i30++;
                }
                i38 = 0;
                i39 = 0;
                while (true) {
                    i40 = iB;
                    if (i38 < iB) {
                        break;
                    }
                    i44 = i38 % i12;
                    if (i44 == 0) {
                        bArr[i30][i39] = (byte) 1;
                        i39++;
                    }
                    if (((byte[]) ndVar.i)[(ndVar.g * i29) + i38] == 1) {
                        i45 = 1;
                    } else {
                        i45 = 0;
                    }
                    bArr2 = bArr[i30];
                    bArr2[i39] = (byte) i45;
                    i46 = i39 + 1;
                    nd ndVar2 = ndVar;
                    if (i44 == i12 - 1) {
                        if (i29 % 2 == 0) {
                            i47 = 1;
                        } else {
                            i47 = 0;
                        }
                        bArr2[i46] = (byte) i47;
                        i39 += 2;
                    } else {
                        i39 = i46;
                    }
                    i38++;
                    iB = i40;
                    ndVar = ndVar2;
                    iD = iD;
                }
                nd ndVar3 = ndVar;
                int i59 = iD;
                i41 = i30 + 1;
                if (i37 == i13 - 1) {
                    i43 = 0;
                    for (i42 = 0; i42 < (lj0VarE.b() * 2) + (lj0VarE.b() * i12); i42++) {
                        bArr[i41][i43] = (byte) 1;
                        i43++;
                    }
                    i30 += 2;
                } else {
                    i30 = i41;
                }
                i29++;
                iB = i40;
                ndVar = ndVar3;
                iD = i59;
                i53 = 0;
            }
            int iMax = Math.max(i, iB2);
            int iMax2 = Math.max(i2, iD2);
            iMin = Math.min(iMax / iB2, iMax2 / iD2);
            i31 = (iMax - (iB2 * iMin)) / 2;
            i32 = (iMax2 - (iD2 * iMin)) / 2;
            if (i2 >= iD2 || i < iB2) {
                t8Var = new t8(iB2, iD2);
                i31 = 0;
                i32 = 0;
            } else {
                t8Var = new t8(i, i2);
            }
            iArr3 = t8Var.i;
            length3 = iArr3.length;
            for (i33 = 0; i33 < length3; i33++) {
                iArr3[i33] = 0;
            }
            i34 = 0;
            while (i34 < iD2) {
                i35 = i31;
                i36 = 0;
                while (i36 < iB2) {
                    if (bArr[i34][i36] == 1) {
                        t8Var.c(i35, i32, iMin, iMin);
                    }
                    i36++;
                    i35 += iMin;
                }
                i34++;
                i32 += iMin;
            }
            return t8Var;
        }
        vjVar.d((char) 236);
        vjVar.g = 2;
        vjVar.d += 7;
        i3 = 0;
        while (vjVar.b()) {
            tjVarArr[i3].b(vjVar);
            i52 = vjVar.e;
            if (i52 >= 0) {
                vjVar.e = -1;
                i3 = i52;
            }
        }
        sb = vjVar.c;
        length = sb.length();
        vjVar.c(sb.length());
        i4 = vjVar.f.b;
        if (length < i4) {
            vjVar.d((char) 254);
        }
        if (sb.length() < i4) {
            sb.append((char) 129);
        }
        while (sb.length() < i4) {
            length4 = ((sb.length() + 1) * 149) % 253;
            i51 = length4 + 130;
            if (i51 > 254) {
                i51 = length4 - 124;
            }
            sb.append((char) i51);
        }
        string = sb.toString();
        lj0VarE = lj0.e(string.length(), mj0Var);
        int[] iArr5 = ck.a;
        length2 = string.length();
        i5 = lj0VarE.b;
        if (length2 == i5) {
            throw new IllegalArgumentException("The number of codewords does not match the selected symbol");
        }
        i6 = lj0VarE.c;
        sb2 = new StringBuilder(i5 + i6);
        sb2.append(string);
        iC = lj0VarE.c();
        if (iC == 1) {
            sb2.append(ck.a(i6, string));
        } else {
            sb2.setLength(sb2.capacity());
            iArr = new int[iC];
            iArr2 = new int[iC];
            i7 = 0;
            while (i7 < iC) {
                int i510 = i7 + 1;
                iArr[i7] = lj0VarE.a(i510);
                iArr2[i7] = lj0VarE.h;
                i7 = i510;
            }
            while (i8 < iC) {
                sb3 = new StringBuilder(iArr[i8]);
                while (i9 < i5) {
                    sb3.append(string.charAt(i9));
                }
                strA = ck.a(iArr2[i8], sb3.toString());
                i10 = 0;
                i11 = i8;
                while (i11 < iArr2[i8] * iC) {
                    sb2.setCharAt(i5 + i11, strA.charAt(i10));
                    i11 += iC;
                    i10++;
                }
            }
        }
        String string3 = sb2.toString();
        int iB4 = lj0VarE.b();
        i12 = lj0VarE.d;
        int i511 = iB4 * i12;
        int iD4 = lj0VarE.d();
        i13 = lj0VarE.e;
        int i512 = iD4 * i13;
        ndVar = new nd();
        ndVar.h = string3;
        ndVar.g = i511;
        ndVar.f = i512;
        byte[] bArr4 = new byte[i511 * i512];
        ndVar.i = bArr4;
        Arrays.fill(bArr4, (byte) -1);
        i14 = 0;
        i15 = 0;
        i16 = 4;
        while (true) {
            i17 = ndVar.f;
            if (i16 == i17) {
                ndVar.g(i17 - 1, i53, i15, 1);
                ndVar.g(ndVar.f - 1, 1, i15, 2);
                ndVar.g(ndVar.f - 1, 2, i15, 3);
                ndVar.g(i53, ndVar.g - 2, i15, 4);
                ndVar.g(i53, ndVar.g - 1, i15, 5);
                ndVar.g(1, ndVar.g - 1, i15, 6);
                ndVar.g(2, ndVar.g - 1, i15, 7);
                ndVar.g(3, ndVar.g - 1, i15, 8);
                i15++;
            }
            i18 = ndVar.f;
            if (i16 == i18 - 2) {
                ndVar.g(i18 - 3, i53, i15, 1);
                ndVar.g(ndVar.f - 2, i53, i15, 2);
                ndVar.g(ndVar.f - 1, i53, i15, 3);
                ndVar.g(i53, ndVar.g - 4, i15, 4);
                ndVar.g(i53, ndVar.g - 3, i15, 5);
                ndVar.g(i53, ndVar.g - 2, i15, 6);
                ndVar.g(i53, ndVar.g - 1, i15, 7);
                ndVar.g(1, ndVar.g - 1, i15, 8);
                i15++;
            }
            i19 = ndVar.f;
            if (i16 == i19 - 2) {
                ndVar.g(i19 - 3, i53, i15, 1);
                ndVar.g(ndVar.f - 2, i53, i15, 2);
                ndVar.g(ndVar.f - 1, i53, i15, 3);
                ndVar.g(i53, ndVar.g - 2, i15, 4);
                ndVar.g(i53, ndVar.g - 1, i15, 5);
                ndVar.g(1, ndVar.g - 1, i15, 6);
                ndVar.g(2, ndVar.g - 1, i15, 7);
                ndVar.g(3, ndVar.g - 1, i15, 8);
                i15++;
            }
            i20 = ndVar.f;
            if (i16 != i20 + 4) {
            }
            while (true) {
                if (i16 < ndVar.f) {
                    ndVar.k(i16, i14, i15);
                    i15++;
                }
                i21 = i16 - 2;
                i22 = i14 + 2;
                if (i21 < 0) {
                    break;
                }
                break;
                break;
                i16 = i21;
                i14 = i22;
            }
            i23 = i16 - 1;
            i24 = i14 + 5;
            while (true) {
                if (i23 >= 0) {
                    ndVar.k(i23, i24, i15);
                    i15++;
                }
                i25 = i23 + 2;
                i26 = i24 - 2;
                i27 = ndVar.f;
                if (i25 >= i27) {
                    break;
                }
                break;
                break;
                i23 = i25;
                i24 = i26;
            }
            i16 = i23 + 5;
            i14 = i24 - 1;
            if (i16 < i27) {
            }
            i53 = i53;
            ndVar = ndVar;
        }
        if (ndVar.h(i28 - 1, i27 - 1)) {
            int i513 = ndVar.g;
            int i514 = ndVar.f;
            Object obj2 = ndVar.i;
            byte b2 = (byte) 1;
            ((byte[]) obj2)[((i514 - 1) * i513) + (i513 - 1)] = b2;
            ((byte[]) obj2)[((i514 - 2) * i513) + (i513 - 2)] = b2;
        }
        iB = lj0VarE.b() * i12;
        iD = lj0VarE.d() * i13;
        iB2 = (lj0VarE.b() * 2) + (lj0VarE.b() * i12);
        iD2 = (lj0VarE.d() * 2) + (lj0VarE.d() * i13);
        bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, iD2, iB2);
        i29 = i53;
        i30 = i29;
        while (i29 < iD) {
            i37 = i29 % i13;
            if (i37 == 0) {
                i48 = i53;
                i49 = i48;
                while (i48 < (lj0VarE.b() * 2) + (lj0VarE.b() * i12)) {
                    if (i48 % 2 == 0) {
                        i50 = 1;
                    } else {
                        i50 = 0;
                    }
                    bArr[i30][i49] = (byte) i50;
                    i49++;
                    i48++;
                }
                i30++;
            }
            i38 = 0;
            i39 = 0;
            while (true) {
                i40 = iB;
                if (i38 < iB) {
                    break;
                    break;
                }
                i44 = i38 % i12;
                if (i44 == 0) {
                    bArr[i30][i39] = (byte) 1;
                    i39++;
                }
                if (((byte[]) ndVar.i)[(ndVar.g * i29) + i38] == 1) {
                    i45 = 1;
                } else {
                    i45 = 0;
                }
                bArr2 = bArr[i30];
                bArr2[i39] = (byte) i45;
                i46 = i39 + 1;
                nd ndVar4 = ndVar;
                if (i44 == i12 - 1) {
                    if (i29 % 2 == 0) {
                        i47 = 1;
                    } else {
                        i47 = 0;
                    }
                    bArr2[i46] = (byte) i47;
                    i39 += 2;
                } else {
                    i39 = i46;
                }
                i38++;
                iB = i40;
                ndVar = ndVar4;
                iD = iD;
            }
            nd ndVar5 = ndVar;
            int i515 = iD;
            i41 = i30 + 1;
            if (i37 == i13 - 1) {
                i43 = 0;
                while (i42 < (lj0VarE.b() * 2) + (lj0VarE.b() * i12)) {
                    bArr[i41][i43] = (byte) 1;
                    i43++;
                }
                i30 += 2;
            } else {
                i30 = i41;
            }
            i29++;
            iB = i40;
            ndVar = ndVar5;
            iD = i515;
            i53 = 0;
        }
        int iMax3 = Math.max(i, iB2);
        int iMax4 = Math.max(i2, iD2);
        iMin = Math.min(iMax3 / iB2, iMax4 / iD2);
        i31 = (iMax3 - (iB2 * iMin)) / 2;
        i32 = (iMax4 - (iD2 * iMin)) / 2;
        if (i2 >= iD2) {
            t8Var = new t8(iB2, iD2);
            i31 = 0;
            i32 = 0;
        } else {
            t8Var = new t8(iB2, iD2);
            i31 = 0;
            i32 = 0;
        }
        iArr3 = t8Var.i;
        length3 = iArr3.length;
        while (i33 < length3) {
            iArr3[i33] = 0;
        }
        i34 = 0;
        while (i34 < iD2) {
            i35 = i31;
            i36 = 0;
            while (i36 < iB2) {
                if (bArr[i34][i36] == 1) {
                    t8Var.c(i35, i32, iMin, iMin);
                }
                i36++;
                i35 += iMin;
            }
            i34++;
            i32 += iMin;
        }
        return t8Var;
    }

    public static String u(StringBuilder sb) {
        int length = sb.length();
        if (length == 0) {
            throw new IllegalStateException("StringBuilder must not be empty");
        }
        int iCharAt = (sb.charAt(0) << 18) + ((length >= 2 ? sb.charAt(1) : (char) 0) << '\f') + ((length >= 3 ? sb.charAt(2) : (char) 0) << 6) + (length >= 4 ? sb.charAt(3) : (char) 0);
        char c = (char) ((iCharAt >> 16) & 255);
        char c2 = (char) ((iCharAt >> 8) & 255);
        char c3 = (char) (iCharAt & 255);
        StringBuilder sb2 = new StringBuilder(3);
        sb2.append(c);
        if (length >= 2) {
            sb2.append(c2);
        }
        if (length >= 3) {
            sb2.append(c3);
        }
        return sb2.toString();
    }

    public static up w(SSLSession sSLSession) throws IOException {
        List listK;
        List listK2 = qj.f;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null".toString());
        }
        if (yn0.d(cipherSuite, "TLS_NULL_WITH_NULL_NULL") || yn0.d(cipherSuite, "SSL_NULL_WITH_NULL_NULL")) {
            throw new IOException("cipherSuite == ".concat(cipherSuite));
        }
        jb jbVarV = jb.b.v(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null".toString());
        }
        if (yn0.d("NONE", protocol)) {
            throw new IOException("tlsVersion == NONE");
        }
        yk0 yk0VarG = d70.g(protocol);
        try {
            Certificate[] peerCertificates = sSLSession.getPeerCertificates();
            listK = peerCertificates != null ? wn0.k(Arrays.copyOf(peerCertificates, peerCertificates.length)) : listK2;
        } catch (SSLPeerUnverifiedException unused) {
        }
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        if (localCertificates != null) {
            listK2 = wn0.k(Arrays.copyOf(localCertificates, localCertificates.length));
        }
        return new up(yk0VarG, jbVarV, listK2, new of0(1, listK));
    }

    public static Path y(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(f, f2);
        path.lineTo(f3, f4);
        return path;
    }

    @Override // x.y00
    public final void a(Object obj) {
        ((AccessibilityNodeInfo) obj).recycle();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:105:0x0200  */
    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0073 A[Catch: all -> 0x00a1, TRY_ENTER, TryCatch #0 {all -> 0x00a1, blocks: (B:25:0x0067, B:29:0x0073, B:31:0x008f, B:40:0x00ad, B:46:0x00be, B:48:0x00d1, B:51:0x00e8, B:50:0x00e0, B:53:0x00ed, B:54:0x00f4), top: B:143:0x0067 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x008f A[Catch: all -> 0x00a1, TRY_LEAVE, TryCatch #0 {all -> 0x00a1, blocks: (B:25:0x0067, B:29:0x0073, B:31:0x008f, B:40:0x00ad, B:46:0x00be, B:48:0x00d1, B:51:0x00e8, B:50:0x00e0, B:53:0x00ed, B:54:0x00f4), top: B:143:0x0067 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:44:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:46:0x00be A[Catch: all -> 0x00a1, TryCatch #0 {all -> 0x00a1, blocks: (B:25:0x0067, B:29:0x0073, B:31:0x008f, B:40:0x00ad, B:46:0x00be, B:48:0x00d1, B:51:0x00e8, B:50:0x00e0, B:53:0x00ed, B:54:0x00f4), top: B:143:0x0067 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d1 A[Catch: all -> 0x00a1, TryCatch #0 {all -> 0x00a1, blocks: (B:25:0x0067, B:29:0x0073, B:31:0x008f, B:40:0x00ad, B:46:0x00be, B:48:0x00d1, B:51:0x00e8, B:50:0x00e0, B:53:0x00ed, B:54:0x00f4), top: B:143:0x0067 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e0 A[Catch: all -> 0x00a1, TryCatch #0 {all -> 0x00a1, blocks: (B:25:0x0067, B:29:0x0073, B:31:0x008f, B:40:0x00ad, B:46:0x00be, B:48:0x00d1, B:51:0x00e8, B:50:0x00e0, B:53:0x00ed, B:54:0x00f4), top: B:143:0x0067 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e8 A[Catch: all -> 0x00a1, TryCatch #0 {all -> 0x00a1, blocks: (B:25:0x0067, B:29:0x0073, B:31:0x008f, B:40:0x00ad, B:46:0x00be, B:48:0x00d1, B:51:0x00e8, B:50:0x00e0, B:53:0x00ed, B:54:0x00f4), top: B:143:0x0067 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ed A[Catch: all -> 0x00a1, TryCatch #0 {all -> 0x00a1, blocks: (B:25:0x0067, B:29:0x0073, B:31:0x008f, B:40:0x00ad, B:46:0x00be, B:48:0x00d1, B:51:0x00e8, B:50:0x00e0, B:53:0x00ed, B:54:0x00f4), top: B:143:0x0067 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:94:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:96:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:99:0x01e2  */
    public void b(vj vjVar) {
        int i;
        int i2;
        int length;
        int length2;
        boolean z;
        int length3;
        int length4;
        int length5;
        int i3;
        String strU;
        int length6;
        int length7;
        StringBuilder sb = vjVar.c;
        String str = vjVar.a;
        boolean z2 = true;
        switch (this.f) {
            case 7:
                int i4 = vjVar.d;
                int length8 = str.length();
                int i5 = i4;
                while (i5 < length8 && oo0.f0(str.charAt(i5))) {
                    i5++;
                }
                if (i5 - i4 >= 2) {
                    char cCharAt = str.charAt(vjVar.d);
                    char cCharAt2 = str.charAt(vjVar.d + 1);
                    if (!oo0.f0(cCharAt) || !oo0.f0(cCharAt2)) {
                        throw new IllegalArgumentException("not digits: " + cCharAt + cCharAt2);
                    }
                    vjVar.d((char) ((cCharAt2 - '0') + ((cCharAt - '0') * 10) + 130));
                    i2 = vjVar.d + 2;
                } else {
                    char cA = vjVar.a();
                    int iX0 = oo0.x0(vjVar.d, x(), str);
                    if (iX0 != x()) {
                        if (iX0 == 1) {
                            vjVar.d((char) 230);
                            vjVar.e = 1;
                            return;
                        }
                        if (iX0 == 2) {
                            vjVar.d((char) 239);
                            vjVar.e = 2;
                            return;
                        }
                        if (iX0 == 3) {
                            vjVar.d((char) 238);
                            vjVar.e = 3;
                            return;
                        } else if (iX0 == 4) {
                            vjVar.d((char) 240);
                            vjVar.e = 4;
                            return;
                        } else {
                            if (iX0 != 5) {
                                throw new IllegalStateException(th0.f("Illegal mode: ", iX0));
                            }
                            vjVar.d((char) 231);
                            vjVar.e = 5;
                            return;
                        }
                    }
                    if (oo0.l0(cA)) {
                        vjVar.d((char) 235);
                        i = cA - 127;
                    } else {
                        i = cA + 1;
                    }
                    vjVar.d((char) i);
                    i2 = vjVar.d + 1;
                }
                vjVar.d = i2;
                return;
            case 8:
                StringBuilder sb2 = new StringBuilder();
                sb2.append((char) 0);
                while (vjVar.b()) {
                    sb2.append(vjVar.a());
                    int i6 = vjVar.d + 1;
                    vjVar.d = i6;
                    if (oo0.x0(i6, x(), str) != x()) {
                        vjVar.e = 0;
                        length = sb2.length() - 1;
                        length2 = sb.length() + length + 1;
                        vjVar.c(length2);
                        if (vjVar.f.b - length2 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (vjVar.b() || z) {
                            if (length <= 249) {
                                sb2.setCharAt(0, (char) length);
                            } else {
                                if (length > 1555) {
                                    throw new IllegalStateException(th0.f("Message length not in valid ranges: ", length));
                                }
                                sb2.setCharAt(0, (char) ((length / 250) + 249));
                                sb2.insert(1, (char) (length % 250));
                            }
                        }
                        length3 = sb2.length();
                        for (int i7 = 0; i7 < length3; i7++) {
                            length4 = (((sb.length() + 1) * 149) % 255) + 1 + sb2.charAt(i7);
                            if (length4 > 255) {
                                length4 -= 256;
                            }
                            vjVar.d((char) length4);
                        }
                        return;
                    }
                }
                length = sb2.length() - 1;
                length2 = sb.length() + length + 1;
                vjVar.c(length2);
                if (vjVar.f.b - length2 > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (vjVar.b()) {
                    if (length <= 249) {
                        sb2.setCharAt(0, (char) length);
                    } else {
                        if (length > 1555) {
                            throw new IllegalStateException(th0.f("Message length not in valid ranges: ", length));
                        }
                        sb2.setCharAt(0, (char) ((length / 250) + 249));
                        sb2.insert(1, (char) (length % 250));
                    }
                } else if (length <= 249) {
                    sb2.setCharAt(0, (char) length);
                } else {
                    if (length > 1555) {
                        throw new IllegalStateException(th0.f("Message length not in valid ranges: ", length));
                    }
                    sb2.setCharAt(0, (char) ((length / 250) + 249));
                    sb2.insert(1, (char) (length % 250));
                }
                length3 = sb2.length();
                while (i7 < length3) {
                    length4 = (((sb.length() + 1) * 149) % 255) + 1 + sb2.charAt(i7);
                    if (length4 > 255) {
                        length4 -= 256;
                    }
                    vjVar.d((char) length4);
                }
                return;
            case 9:
                StringBuilder sb3 = new StringBuilder();
                while (vjVar.b()) {
                    char cA2 = vjVar.a();
                    vjVar.d++;
                    int iT = t(cA2, sb3);
                    int length9 = sb.length() + ((sb3.length() / 3) * 2);
                    vjVar.c(length9);
                    int i8 = vjVar.f.b - length9;
                    if (!vjVar.b()) {
                        StringBuilder sb4 = new StringBuilder();
                        if (sb3.length() % 3 == 2 && i8 != 2) {
                            int length10 = sb3.length();
                            sb3.delete(length10 - iT, length10);
                            vjVar.d--;
                            iT = t(vjVar.a(), sb4);
                            vjVar.f = null;
                        }
                        while (sb3.length() % 3 == 1) {
                            if (iT > 3) {
                                int length11 = sb3.length();
                                sb3.delete(length11 - iT, length11);
                                vjVar.d--;
                                iT = t(vjVar.a(), sb4);
                                vjVar.f = null;
                            } else if (i8 != 1) {
                                int length12 = sb3.length();
                                sb3.delete(length12 - iT, length12);
                                vjVar.d--;
                                iT = t(vjVar.a(), sb4);
                                vjVar.f = null;
                            }
                        }
                    } else if (sb3.length() % 3 == 0 && oo0.x0(vjVar.d, x(), str) != x()) {
                        vjVar.e = 0;
                    }
                    z(vjVar, sb3);
                    return;
                }
                z(vjVar, sb3);
                return;
            default:
                StringBuilder sb5 = new StringBuilder();
                try {
                    while (vjVar.b()) {
                        char cA3 = vjVar.a();
                        if (cA3 < ' ' || cA3 > '?') {
                            if (cA3 < '@' || cA3 > '^') {
                                oo0.Y(cA3);
                                throw null;
                            }
                            cA3 = (char) (cA3 - '@');
                        }
                        sb5.append(cA3);
                        vjVar.d++;
                        if (sb5.length() >= 4) {
                            sb.append(u(sb5));
                            sb5.delete(0, 4);
                            if (oo0.x0(vjVar.d, x(), str) != x()) {
                                vjVar.e = 0;
                                sb5.append((char) 31);
                                length5 = sb5.length();
                                if (length5 == 0) {
                                    vjVar.e = 0;
                                    return;
                                }
                                if (length5 == 1) {
                                    vjVar.c(sb.length());
                                    length6 = vjVar.f.b - sb.length();
                                    length7 = (str.length() - vjVar.g) - vjVar.d;
                                    if (length7 > length6) {
                                        vjVar.c(sb.length() + 1);
                                        length6 = vjVar.f.b - sb.length();
                                    }
                                    if (length7 <= length6 || length6 > 2) {
                                        if (length5 > 4) {
                                            throw new IllegalStateException("Count must not exceed 4");
                                        }
                                        i3 = length5 - 1;
                                        strU = u(sb5);
                                        if ((!vjVar.b()) || i3 > 2) {
                                            z2 = false;
                                        }
                                        if (i3 <= 2) {
                                            vjVar.c(sb.length() + i3);
                                            if (vjVar.f.b - sb.length() >= 3) {
                                                vjVar.c(sb.length() + strU.length());
                                            } else if (z2) {
                                                vjVar.f = null;
                                                vjVar.d -= i3;
                                            }
                                            sb.append(strU);
                                        } else if (z2) {
                                            vjVar.f = null;
                                            vjVar.d -= i3;
                                        } else {
                                            sb.append(strU);
                                        }
                                    }
                                } else {
                                    if (length5 > 4) {
                                        throw new IllegalStateException("Count must not exceed 4");
                                    }
                                    i3 = length5 - 1;
                                    strU = u(sb5);
                                    if (!vjVar.b()) {
                                        z2 = false;
                                    } else {
                                        z2 = false;
                                    }
                                    if (i3 <= 2) {
                                        vjVar.c(sb.length() + i3);
                                        if (vjVar.f.b - sb.length() >= 3) {
                                            vjVar.c(sb.length() + strU.length());
                                        } else if (z2) {
                                            vjVar.f = null;
                                            vjVar.d -= i3;
                                        }
                                        sb.append(strU);
                                    } else if (z2) {
                                        vjVar.f = null;
                                        vjVar.d -= i3;
                                    } else {
                                        sb.append(strU);
                                    }
                                }
                                vjVar.e = 0;
                                return;
                            }
                        }
                    }
                    length5 = sb5.length();
                    if (length5 == 0) {
                        vjVar.e = 0;
                        return;
                    }
                    if (length5 == 1) {
                        vjVar.c(sb.length());
                        length6 = vjVar.f.b - sb.length();
                        length7 = (str.length() - vjVar.g) - vjVar.d;
                        if (length7 > length6) {
                            vjVar.c(sb.length() + 1);
                            length6 = vjVar.f.b - sb.length();
                        }
                        if (length7 <= length6) {
                            if (length5 > 4) {
                                throw new IllegalStateException("Count must not exceed 4");
                            }
                            i3 = length5 - 1;
                            strU = u(sb5);
                            if (!vjVar.b()) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (i3 <= 2) {
                                vjVar.c(sb.length() + i3);
                                if (vjVar.f.b - sb.length() >= 3) {
                                    vjVar.c(sb.length() + strU.length());
                                } else if (z2) {
                                    vjVar.f = null;
                                    vjVar.d -= i3;
                                }
                                sb.append(strU);
                            } else if (z2) {
                                vjVar.f = null;
                                vjVar.d -= i3;
                            } else {
                                sb.append(strU);
                            }
                        } else {
                            if (length5 > 4) {
                                throw new IllegalStateException("Count must not exceed 4");
                            }
                            i3 = length5 - 1;
                            strU = u(sb5);
                            if (!vjVar.b()) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (i3 <= 2) {
                                vjVar.c(sb.length() + i3);
                                if (vjVar.f.b - sb.length() >= 3) {
                                    vjVar.c(sb.length() + strU.length());
                                } else if (z2) {
                                    vjVar.f = null;
                                    vjVar.d -= i3;
                                }
                                sb.append(strU);
                            } else if (z2) {
                                vjVar.f = null;
                                vjVar.d -= i3;
                            } else {
                                sb.append(strU);
                            }
                        }
                    } else {
                        if (length5 > 4) {
                            throw new IllegalStateException("Count must not exceed 4");
                        }
                        i3 = length5 - 1;
                        strU = u(sb5);
                        if (!vjVar.b()) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (i3 <= 2) {
                            vjVar.c(sb.length() + i3);
                            if (vjVar.f.b - sb.length() >= 3) {
                                vjVar.c(sb.length() + strU.length());
                            } else if (z2) {
                                vjVar.f = null;
                                vjVar.d -= i3;
                            }
                            sb.append(strU);
                        } else if (z2) {
                            vjVar.f = null;
                            vjVar.d -= i3;
                        } else {
                            sb.append(strU);
                        }
                    }
                    vjVar.e = 0;
                    return;
                } catch (Throwable th) {
                    vjVar.e = 0;
                    throw th;
                }
                sb5.append((char) 31);
        }
    }

    /* JADX WARN: Code duplicated, block: B:198:0x0380  */
    /* JADX WARN: Code duplicated, block: B:201:0x0388 A[LOOP:24: B:197:0x037e->B:201:0x0388, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:424:0x079f  */
    /* JADX WARN: Code duplicated, block: B:427:0x07ac  */
    /* JADX WARN: Code duplicated, block: B:429:0x07af  */
    /* JADX WARN: Code duplicated, block: B:431:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:433:0x07c4  */
    /* JADX WARN: Code duplicated, block: B:434:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:437:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:439:0x07df A[LOOP:40: B:438:0x07dd->B:439:0x07df, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:442:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:445:0x0805 A[LOOP:42: B:443:0x0800->B:445:0x0805, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:449:0x0835  */
    /* JADX WARN: Code duplicated, block: B:451:0x0839  */
    /* JADX WARN: Code duplicated, block: B:455:0x0858  */
    /* JADX WARN: Code duplicated, block: B:457:0x086e  */
    /* JADX WARN: Code duplicated, block: B:459:0x087b  */
    /* JADX WARN: Code duplicated, block: B:461:0x087f  */
    /* JADX WARN: Code duplicated, block: B:462:0x088d  */
    /* JADX WARN: Code duplicated, block: B:465:0x08ad A[LOOP:45: B:464:0x08ab->B:465:0x08ad, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:469:0x08e5  */
    /* JADX WARN: Code duplicated, block: B:471:0x08e8  */
    /* JADX WARN: Code duplicated, block: B:474:0x08f0  */
    /* JADX WARN: Code duplicated, block: B:475:0x08f2  */
    /* JADX WARN: Code duplicated, block: B:477:0x08f5  */
    /* JADX WARN: Code duplicated, block: B:478:0x08fb  */
    /* JADX WARN: Code duplicated, block: B:481:0x090b  */
    /* JADX WARN: Code duplicated, block: B:483:0x0913  */
    /* JADX WARN: Code duplicated, block: B:485:0x091c  */
    /* JADX WARN: Code duplicated, block: B:487:0x0921  */
    /* JADX WARN: Code duplicated, block: B:489:0x093e  */
    /* JADX WARN: Code duplicated, block: B:561:0x038d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:562:0x0394 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:621:0x083e A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:487:0x0921, please report this as an issue */
    @Override // x.xs0
    public final t8 c(String str, d8 d8Var, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        StringBuilder sb;
        int i7;
        String string;
        char[] cArr;
        int length;
        int i8;
        int i9;
        StringBuilder sb2;
        hp hpVar;
        String strH;
        int i10;
        int i11;
        byte[][] bArrD;
        boolean z;
        boolean z2;
        boolean z3;
        int iMin;
        byte[][] bArrD2;
        int i12;
        int i13;
        int i14;
        int[][] iArr;
        int i15;
        char c;
        int iCharAt;
        int i16;
        int[][] iArr2;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        cz czVar;
        po0 po0Var;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        char c2 = '9';
        char c3 = '0';
        int i29 = 4;
        int i30 = 1;
        switch (this.f) {
            case LinkWire.F_ERROR /* 4 */:
                return q(str, d8Var, i, i2);
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                return r(str, d8Var, i, i2);
            case LinkWire.F_DESTROY /* 6 */:
                return s(str, d8Var, i, i2);
            case LinkWire.IN_TAP_DIRECT /* 11 */:
                if (d8Var != d8.o) {
                    throw new IllegalArgumentException("Can only encode PDF_417, but got " + d8Var);
                }
                byte[] bArr = p30.a;
                if (str.isEmpty()) {
                    throw new ys0("Empty message not allowed");
                }
                for (int i31 = 0; i31 < str.length(); i31++) {
                    if (str.charAt(i31) > 255) {
                        throw new ys0("Non-encodable character detected: " + str.charAt(i31) + " (Unicode: " + ((int) str.charAt(i31)) + "). Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET.");
                    }
                }
                StringBuilder sb3 = new StringBuilder(str.length());
                o30 o30Var = new o30();
                o30Var.f = str;
                Charset charset = p30.e;
                int length2 = o30Var.length();
                int iU = th0.u(1);
                if (iU == 1) {
                    p30.c(0, length2, 0, o30Var, sb3);
                } else if (iU == 2) {
                    byte[] bytes = o30Var.toString().getBytes(charset);
                    p30.a(bytes, bytes.length, 1, sb3);
                } else if (iU != 3) {
                    int i32 = 0;
                    int i33 = 0;
                    int i34 = 0;
                    while (i32 < length2 && i32 < length2) {
                        int length3 = o30Var.length();
                        if (i32 < length3) {
                            int i35 = i32;
                            int i36 = 0;
                            while (i35 < length3) {
                                char cCharAt = o30Var.charAt(i35);
                                if (cCharAt < c3 || cCharAt > '9') {
                                    i19 = i36;
                                } else {
                                    i36++;
                                    i35++;
                                    c3 = '0';
                                }
                            }
                            i19 = i36;
                        } else {
                            i19 = 0;
                        }
                        char c4 = '\r';
                        if (i19 >= 13) {
                            sb3.append((char) 902);
                            p30.b(o30Var, i32, i19, sb3);
                            i32 += i19;
                            i33 = 2;
                            i22 = 0;
                        } else {
                            int length4 = o30Var.length();
                            int i37 = i32;
                            while (true) {
                                if (i37 < length4) {
                                    int i38 = 0;
                                    while (true) {
                                        if (i38 >= c4 || i37 >= length4) {
                                            length4 = length4;
                                        } else {
                                            char cCharAt2 = o30Var.charAt(i37);
                                            length4 = length4;
                                            if (cCharAt2 < '0' || cCharAt2 > '9') {
                                                c4 = '\r';
                                            } else {
                                                i38++;
                                                i37++;
                                                length4 = length4;
                                                c4 = '\r';
                                            }
                                        }
                                        if (i38 >= c4) {
                                            i20 = (i37 - i32) - i38;
                                        } else if (i38 <= 0) {
                                            char cCharAt3 = o30Var.charAt(i37);
                                            if (cCharAt3 != '\t' && cCharAt3 != '\n' && cCharAt3 != c4 && (cCharAt3 < ' ' || cCharAt3 > '~')) {
                                            }
                                            i37++;
                                            c4 = '\r';
                                        }
                                    }
                                }
                                i20 = i37 - i32;
                            }
                            if (i20 >= 5 || i19 == length2) {
                                int i39 = i34;
                                if (i33 != 0) {
                                    sb3.append((char) 900);
                                    i21 = 0;
                                    i33 = 0;
                                } else {
                                    i21 = i39;
                                }
                                int iC = p30.c(i32, i20, i21, o30Var, sb3);
                                i32 += i20;
                                i22 = iC;
                            } else {
                                CharsetEncoder charsetEncoderNewEncoder = charset == null ? null : charset.newEncoder();
                                int length5 = o30Var.length();
                                int i40 = i32;
                                while (true) {
                                    if (i40 < length5) {
                                        i22 = i34;
                                        int i41 = 13;
                                        int i42 = 0;
                                        int i43 = i40;
                                        while (true) {
                                            if (i42 < i41) {
                                                char cCharAt4 = o30Var.charAt(i43);
                                                if (cCharAt4 >= '0') {
                                                    if (cCharAt4 <= '9' && (i23 = i40 + (i42 = i42 + 1)) < length5) {
                                                        i43 = i23;
                                                        i41 = 13;
                                                    }
                                                }
                                            }
                                        }
                                        if (i42 < 13) {
                                            if (charsetEncoderNewEncoder != null && !charsetEncoderNewEncoder.canEncode(o30Var.charAt(i40))) {
                                                char cCharAt5 = o30Var.charAt(i40);
                                                throw new ys0("Non-encodable character detected: " + cCharAt5 + " (Unicode: " + ((int) cCharAt5) + ')');
                                            }
                                            i40++;
                                            i34 = i22;
                                        }
                                    } else {
                                        i22 = i34;
                                    }
                                }
                                int i44 = i40 - i32;
                                if (i44 == 0) {
                                    i44 = 1;
                                }
                                byte[] bytes2 = o30Var.subSequence(i32, i32 + i44).toString().getBytes(charset);
                                if ((!(bytes2 == null && i44 == 1) && (bytes2 == null || bytes2.length != 1)) || i33 != 0) {
                                    p30.a(bytes2, bytes2.length, i33, sb3);
                                    i33 = 1;
                                    i22 = 0;
                                } else {
                                    p30.a(bytes2, 1, 0, sb3);
                                }
                                i32 += i44;
                            }
                        }
                        i34 = i22;
                        c3 = '0';
                    }
                } else {
                    sb3.append((char) 902);
                    p30.b(o30Var, 0, length2, sb3);
                }
                String string2 = sb3.toString();
                int length6 = string2.length();
                float f = 0.0f;
                int[] iArr3 = null;
                for (int i45 = 2; i45 <= 30; i45++) {
                    int i46 = length6 + 9;
                    int i47 = i46 / i45;
                    int i48 = i47 + 1;
                    if (i45 * i48 < i46 + i45) {
                        i47 = i48;
                    }
                    if (i47 < 2) {
                        if (iArr3 == null) {
                            i17 = (length6 + 9) / 2;
                            i18 = i17 + 1;
                            if (2 * i18 < length6 + 11) {
                                i17 = i18;
                            }
                            if (i17 < 2) {
                                iArr3 = new int[]{2, 2};
                            }
                        }
                        if (iArr3 != null) {
                            throw new ys0("Unable to fit message in columns");
                        }
                        i3 = iArr3[0];
                        i4 = iArr3[1];
                        i5 = (i3 * i4) - 8;
                        if (i5 > length6 + 1) {
                            i6 = (i5 - length6) - 1;
                        } else {
                            i6 = 0;
                        }
                        if (length6 + 9 <= 929) {
                            throw new ys0("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
                        }
                        int i49 = length6 + i6 + 1;
                        sb = new StringBuilder(i49);
                        sb.append((char) i49);
                        sb.append(string2);
                        for (i7 = 0; i7 < i6; i7++) {
                            sb.append((char) 900);
                        }
                        string = sb.toString();
                        cArr = new char[8];
                        length = string.length();
                        for (i8 = 0; i8 < length; i8++) {
                            iCharAt = (string.charAt(i8) + cArr[7]) % 929;
                            i16 = 7;
                            while (true) {
                                iArr2 = eq.i;
                                if (i16 >= 1) {
                                    cArr[i16] = (char) ((cArr[i16 - 1] + (929 - ((iArr2[2][i16] * iCharAt) % 929))) % 929);
                                    i16--;
                                }
                            }
                            cArr[0] = (char) ((929 - ((iCharAt * iArr2[2][0]) % 929)) % 929);
                        }
                        sb2 = new StringBuilder(8);
                        for (i9 = 7; i9 >= 0; i9--) {
                            c = cArr[i9];
                            if (c != 0) {
                                cArr[i9] = (char) (929 - c);
                            }
                            sb2.append(cArr[i9]);
                        }
                        String string3 = sb2.toString();
                        hpVar = new hp(i4, i3, 2);
                        strH = th0.h(string, string3);
                        i10 = 0;
                        for (i11 = 0; i11 < i4; i11++) {
                            i12 = i11 % 3;
                            hpVar.a++;
                            o6.s(130728, 17, hpVar.c());
                            if (i12 == 0) {
                                int i50 = (i11 / 3) * 30;
                                i13 = ((i4 - 1) / 3) + i50;
                                i14 = (i3 - 1) + i50;
                            } else {
                                if (i12 == 1) {
                                    int i51 = (i11 / 3) * 30;
                                    int i52 = i4 - 1;
                                    int i53 = 6 + i51 + (i52 % 3);
                                    i14 = (i52 / 3) + i51;
                                    i13 = i53;
                                } else {
                                    int i54 = (i11 / 3) * 30;
                                    int i55 = 6 + i54 + ((i4 - 1) % 3);
                                    i13 = (i3 - 1) + i54;
                                    i14 = i55;
                                }
                                iArr = o6.f;
                                o6.s(iArr[i12][i13], 17, hpVar.c());
                                for (i15 = 0; i15 < i3; i15++) {
                                    o6.s(iArr[i12][strH.charAt(i10)], 17, hpVar.c());
                                    i10++;
                                }
                                o6.s(iArr[i12][i14], 17, hpVar.c());
                                o6.s(260649, 18, hpVar.c());
                            }
                            iArr = o6.f;
                            o6.s(iArr[i12][i13], 17, hpVar.c());
                            while (i15 < i3) {
                                o6.s(iArr[i12][strH.charAt(i10)], 17, hpVar.c());
                                i10++;
                            }
                            o6.s(iArr[i12][i14], 17, hpVar.c());
                            o6.s(260649, 18, hpVar.c());
                        }
                        bArrD = hpVar.d(1, 4);
                        if (i2 > i) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (bArrD[0].length < bArrD.length) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z != z2) {
                            bArrD = F(bArrD);
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        iMin = Math.min(i / bArrD[0].length, i2 / bArrD.length);
                        if (iMin > 1) {
                            return e(bArrD, 30);
                        }
                        bArrD2 = hpVar.d(iMin, iMin * 4);
                        if (z3) {
                            bArrD2 = F(bArrD2);
                        }
                        return e(bArrD2, 30);
                    }
                    if (i47 <= 30) {
                        float f2 = (((i45 * 17) + 69) * 0.357f) / (i47 * 2.0f);
                        if (iArr3 == null || Math.abs(f2 - 3.0f) <= Math.abs(f - 3.0f)) {
                            iArr3 = new int[]{i45, i47};
                            f = f2;
                        }
                    }
                }
                if (iArr3 == null) {
                    i17 = (length6 + 9) / 2;
                    i18 = i17 + 1;
                    if (2 * i18 < length6 + 11) {
                        i17 = i18;
                    }
                    if (i17 < 2) {
                        iArr3 = new int[]{2, 2};
                    }
                }
                if (iArr3 != null) {
                    throw new ys0("Unable to fit message in columns");
                }
                i3 = iArr3[0];
                i4 = iArr3[1];
                i5 = (i3 * i4) - 8;
                if (i5 > length6 + 1) {
                    i6 = (i5 - length6) - 1;
                } else {
                    i6 = 0;
                }
                if (length6 + 9 <= 929) {
                    throw new ys0("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
                }
                int i410 = length6 + i6 + 1;
                sb = new StringBuilder(i410);
                sb.append((char) i410);
                sb.append(string2);
                while (i7 < i6) {
                    sb.append((char) 900);
                }
                string = sb.toString();
                cArr = new char[8];
                length = string.length();
                while (i8 < length) {
                    iCharAt = (string.charAt(i8) + cArr[7]) % 929;
                    i16 = 7;
                    while (true) {
                        iArr2 = eq.i;
                        if (i16 >= 1) {
                            cArr[i16] = (char) ((cArr[i16 - 1] + (929 - ((iArr2[2][i16] * iCharAt) % 929))) % 929);
                            i16--;
                        }
                    }
                    cArr[0] = (char) ((929 - ((iCharAt * iArr2[2][0]) % 929)) % 929);
                }
                sb2 = new StringBuilder(8);
                while (i9 >= 0) {
                    c = cArr[i9];
                    if (c != 0) {
                        cArr[i9] = (char) (929 - c);
                    }
                    sb2.append(cArr[i9]);
                }
                String string4 = sb2.toString();
                hpVar = new hp(i4, i3, 2);
                strH = th0.h(string, string4);
                i10 = 0;
                while (i11 < i4) {
                    i12 = i11 % 3;
                    hpVar.a++;
                    o6.s(130728, 17, hpVar.c());
                    if (i12 == 0) {
                        int i56 = (i11 / 3) * 30;
                        i13 = ((i4 - 1) / 3) + i56;
                        i14 = (i3 - 1) + i56;
                    } else {
                        if (i12 == 1) {
                            int i57 = (i11 / 3) * 30;
                            int i58 = i4 - 1;
                            int i59 = 6 + i57 + (i58 % 3);
                            i14 = (i58 / 3) + i57;
                            i13 = i59;
                        } else {
                            int i510 = (i11 / 3) * 30;
                            int i511 = 6 + i510 + ((i4 - 1) % 3);
                            i13 = (i3 - 1) + i510;
                            i14 = i511;
                        }
                        iArr = o6.f;
                        o6.s(iArr[i12][i13], 17, hpVar.c());
                        while (i15 < i3) {
                            o6.s(iArr[i12][strH.charAt(i10)], 17, hpVar.c());
                            i10++;
                        }
                        o6.s(iArr[i12][i14], 17, hpVar.c());
                        o6.s(260649, 18, hpVar.c());
                    }
                    iArr = o6.f;
                    o6.s(iArr[i12][i13], 17, hpVar.c());
                    while (i15 < i3) {
                        o6.s(iArr[i12][strH.charAt(i10)], 17, hpVar.c());
                        i10++;
                    }
                    o6.s(iArr[i12][i14], 17, hpVar.c());
                    o6.s(260649, 18, hpVar.c());
                }
                bArrD = hpVar.d(1, 4);
                if (i2 > i) {
                    z = true;
                } else {
                    z = false;
                }
                if (bArrD[0].length < bArrD.length) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z != z2) {
                    bArrD = F(bArrD);
                    z3 = true;
                } else {
                    z3 = false;
                }
                iMin = Math.min(i / bArrD[0].length, i2 / bArrD.length);
                if (iMin > 1) {
                    return e(bArrD, 30);
                }
                bArrD2 = hpVar.d(iMin, iMin * 4);
                if (z3) {
                    bArrD2 = F(bArrD2);
                }
                return e(bArrD2, 30);
            default:
                if (str.isEmpty()) {
                    throw new IllegalArgumentException("Found empty contents");
                }
                if (d8Var != d8.p) {
                    throw new IllegalArgumentException("Can only encode QR_CODE, but got " + d8Var);
                }
                if (i < 0 || i2 < 0) {
                    throw new IllegalArgumentException("Requested dimensions are too small: " + i + 'x' + i2);
                }
                dk dkVar = dk.L;
                Charset charset2 = uj.b;
                cz czVar2 = cz.BYTE;
                Charset charset3 = ri0.b;
                if (charset3 != null && charset3.equals(charset2) && uj.b(str)) {
                    czVar = cz.KANJI;
                } else {
                    int i60 = 0;
                    boolean z4 = false;
                    boolean z5 = false;
                    while (true) {
                        if (i60 < str.length()) {
                            char cCharAt6 = str.charAt(i60);
                            if (cCharAt6 >= '0' && cCharAt6 <= c2) {
                                z5 = true;
                            } else if (cCharAt6 < '`' && uj.a[cCharAt6] != -1) {
                                z4 = true;
                            }
                            i60++;
                            c2 = '9';
                        } else if (z4) {
                            czVar = cz.ALPHANUMERIC;
                        } else if (z5) {
                            czVar = cz.NUMERIC;
                        }
                        czVar = czVar2;
                    }
                }
                s8 s8Var = new s8();
                s8Var.b(czVar.g, 4);
                s8 s8Var2 = new s8();
                uj.a(str, czVar, s8Var2, charset2);
                int iA = czVar.a(po0.b(1)) + s8Var.g + s8Var2.g;
                int i61 = 1;
                while (i61 <= 40) {
                    po0 po0VarB = po0.b(i61);
                    if (uj.c(iA, po0VarB, dkVar)) {
                        int iA2 = czVar.a(po0VarB) + s8Var.g + s8Var2.g;
                        int i62 = i30;
                        while (i62 <= 40) {
                            po0 po0VarB2 = po0.b(i62);
                            if (uj.c(iA2, po0VarB2, dkVar)) {
                                s8 s8Var3 = new s8();
                                int i63 = s8Var.g;
                                s8Var3.c(i63);
                                for (int i64 = 0; i64 < i63; i64++) {
                                    s8Var3.a(s8Var.d(i64));
                                }
                                int iE = czVar == czVar2 ? s8Var2.e() : str.length();
                                int iA3 = czVar.a(po0VarB2);
                                int i65 = i30 << iA3;
                                if (iE >= i65) {
                                    throw new ys0(iE + " is bigger than " + (i65 - 1));
                                }
                                s8Var3.b(iE, iA3);
                                int i66 = s8Var2.g;
                                s8Var3.c(s8Var3.g + i66);
                                for (int i67 = 0; i67 < i66; i67++) {
                                    s8Var3.a(s8Var2.d(i67));
                                }
                                w2 w2Var = po0VarB2.b[dkVar.ordinal()];
                                int i68 = w2Var.g;
                                Object obj = w2Var.h;
                                int i69 = 0;
                                for (g00 g00Var : (g00[]) obj) {
                                    i69 += g00Var.a;
                                }
                                int i70 = i69 * i68;
                                int i71 = po0VarB2.c;
                                int i72 = i71 - i70;
                                int i73 = i72 * 8;
                                if (s8Var3.g > i73) {
                                    throw new ys0("data bits cannot fit in the QR Code" + s8Var3.g + " > " + i73);
                                }
                                for (int i74 = 0; i74 < i29 && s8Var3.g < i73; i74++) {
                                    s8Var3.a(false);
                                }
                                int i75 = s8Var3.g & 7;
                                if (i75 > 0) {
                                    while (i75 < 8) {
                                        s8Var3.a(false);
                                        i75++;
                                    }
                                }
                                int iE2 = i72 - s8Var3.e();
                                for (int i76 = 0; i76 < iE2; i76++) {
                                    s8Var3.b((i76 & 1) == 0 ? 236 : 17, 8);
                                }
                                if (s8Var3.g != i73) {
                                    throw new ys0("Bits size does not equal capacity");
                                }
                                int i77 = 0;
                                for (g00 g00Var2 : (g00[]) obj) {
                                    i77 += g00Var2.a;
                                }
                                if (s8Var3.e() != i72) {
                                    throw new ys0("Number of bits and data bytes does not match");
                                }
                                ArrayList arrayList = new ArrayList(i77);
                                int i78 = 0;
                                int i79 = 0;
                                int iMax = 0;
                                int iMax2 = 0;
                                while (i78 < i77) {
                                    int[] iArr4 = new int[i30];
                                    int[] iArr5 = new int[i30];
                                    if (i78 >= i77) {
                                        throw new ys0("Block ID too large");
                                    }
                                    int i80 = i71 % i77;
                                    int i81 = i77 - i80;
                                    int i82 = i71 / i77;
                                    int i83 = i72 / i77;
                                    int i84 = i83 + 1;
                                    int i85 = i82 - i83;
                                    int i86 = (i82 + 1) - i84;
                                    if (i85 != i86) {
                                        throw new ys0("EC bytes mismatch");
                                    }
                                    dk dkVar2 = dkVar;
                                    if (i77 != i81 + i80) {
                                        throw new ys0("RS blocks mismatch");
                                    }
                                    if (i71 != ((i84 + i86) * i80) + ((i83 + i85) * i81)) {
                                        throw new ys0("Total bytes mismatch");
                                    }
                                    if (i78 < i81) {
                                        iArr4[0] = i83;
                                        iArr5[0] = i85;
                                    } else {
                                        iArr4[0] = i84;
                                        iArr5[0] = i86;
                                    }
                                    int i87 = iArr4[0];
                                    byte[] bArr2 = new byte[i87];
                                    int i88 = i79 * 8;
                                    int i89 = 0;
                                    while (i89 < i87) {
                                        int i90 = i71;
                                        int i91 = i77;
                                        po0 po0Var2 = po0VarB2;
                                        int i92 = 0;
                                        int i93 = 0;
                                        for (int i94 = 8; i92 < i94; i94 = 8) {
                                            if (s8Var3.d(i88)) {
                                                i93 = (1 << (7 - i92)) | i93;
                                            }
                                            i88++;
                                            i92++;
                                        }
                                        bArr2[i89] = (byte) i93;
                                        i89++;
                                        i77 = i91;
                                        po0VarB2 = po0Var2;
                                        i71 = i90;
                                    }
                                    int i95 = i71;
                                    int i96 = i77;
                                    po0 po0Var3 = po0VarB2;
                                    int i97 = iArr5[0];
                                    int[] iArr6 = new int[i87 + i97];
                                    for (int i98 = 0; i98 < i87; i98++) {
                                        iArr6[i98] = bArr2[i98] & 255;
                                    }
                                    new z4(lp.k).u(iArr6, i97);
                                    byte[] bArr3 = new byte[i97];
                                    for (int i99 = 0; i99 < i97; i99++) {
                                        bArr3[i99] = (byte) iArr6[i87 + i99];
                                    }
                                    arrayList.add(new u8(bArr2, bArr3));
                                    iMax = Math.max(iMax, i87);
                                    iMax2 = Math.max(iMax2, i97);
                                    i79 += iArr4[0];
                                    i78++;
                                    i77 = i96;
                                    po0VarB2 = po0Var3;
                                    i71 = i95;
                                    dkVar = dkVar2;
                                    i30 = 1;
                                }
                                dk dkVar3 = dkVar;
                                int i100 = i71;
                                po0 po0Var4 = po0VarB2;
                                if (i72 != i79) {
                                    throw new ys0("Data bytes does not match offset");
                                }
                                s8 s8Var4 = new s8();
                                for (int i101 = 0; i101 < iMax; i101++) {
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        byte[] bArr4 = ((u8) it.next()).a;
                                        if (i101 < bArr4.length) {
                                            s8Var4.b(bArr4[i101], 8);
                                        }
                                    }
                                }
                                for (int i102 = 0; i102 < iMax2; i102++) {
                                    Iterator it2 = arrayList.iterator();
                                    while (it2.hasNext()) {
                                        byte[] bArr5 = ((u8) it2.next()).b;
                                        if (i102 < bArr5.length) {
                                            s8Var4.b(bArr5[i102], 8);
                                        }
                                    }
                                }
                                if (i100 != s8Var4.e()) {
                                    throw new ys0("Interleaving error: " + i100 + " and " + s8Var4.e() + " differ.");
                                }
                                po0 po0Var5 = po0Var4;
                                int i103 = (po0Var5.a * 4) + 17;
                                boolean z6 = true;
                                zi ziVar = new zi(i103, i103, 1);
                                int i104 = Integer.MAX_VALUE;
                                int i105 = 0;
                                int i106 = -1;
                                for (int i107 = 8; i105 < i107; i107 = 8) {
                                    dk dkVar4 = dkVar3;
                                    oo0.j(s8Var4, dkVar4, po0Var5, i105, ziVar);
                                    int iF = oo0.f(ziVar, false) + oo0.f(ziVar, z6);
                                    byte[][] bArr6 = (byte[][]) ziVar.d;
                                    int i108 = ziVar.b;
                                    int i109 = ziVar.c;
                                    int i110 = 0;
                                    int i111 = 0;
                                    while (i110 < i109 - 1) {
                                        byte[] bArr7 = bArr6[i110];
                                        int i112 = i109;
                                        int i113 = 0;
                                        while (i113 < i108 - 1) {
                                            byte b = bArr7[i113];
                                            int i114 = i113 + 1;
                                            int i115 = i108;
                                            if (b == bArr7[i114]) {
                                                byte[] bArr8 = bArr6[i110 + 1];
                                                if (b == bArr8[i113] && b == bArr8[i114]) {
                                                    i111++;
                                                }
                                            }
                                            i113 = i114;
                                            i108 = i115;
                                        }
                                        i110++;
                                        i109 = i112;
                                    }
                                    int i116 = (i111 * 3) + iF;
                                    int i117 = ziVar.b;
                                    int i118 = ziVar.c;
                                    int i119 = 0;
                                    for (int i120 = 0; i120 < i118; i120++) {
                                        int i121 = 0;
                                        while (i121 < i117) {
                                            byte[] bArr9 = bArr6[i120];
                                            int i122 = i121 + 6;
                                            if (i122 < i117) {
                                                i24 = i117;
                                                po0Var = po0Var5;
                                                byte b2 = 1;
                                                if (bArr9[i121] == 1 && bArr9[i121 + 1] == 0 && bArr9[i121 + 2] == 1 && bArr9[i121 + 3] == 1 && bArr9[i121 + 4] == 1 && bArr9[i121 + 5] == 0 && bArr9[i122] == 1) {
                                                    int i123 = i121 - 4;
                                                    if (i123 < 0 || bArr9.length < i121) {
                                                        i26 = i121 + 7;
                                                        i27 = i121 + 11;
                                                        if (i26 >= 0 && bArr9.length >= i27) {
                                                            while (true) {
                                                                if (i26 < i27) {
                                                                    i28 = i27;
                                                                    if (bArr9[i26] == 1) {
                                                                        i26++;
                                                                        i27 = i28;
                                                                    }
                                                                } else {
                                                                    i119++;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        while (true) {
                                                            if (i123 < i121) {
                                                                if (bArr9[i123] == b2) {
                                                                    i26 = i121 + 7;
                                                                    i27 = i121 + 11;
                                                                    if (i26 >= 0) {
                                                                        while (true) {
                                                                            if (i26 < i27) {
                                                                                i28 = i27;
                                                                                if (bArr9[i26] == 1) {
                                                                                    i26++;
                                                                                    i27 = i28;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    i123++;
                                                                    b2 = 1;
                                                                }
                                                            }
                                                            i119++;
                                                        }
                                                    }
                                                }
                                            } else {
                                                po0Var = po0Var5;
                                                i24 = i117;
                                            }
                                            int i124 = i120 + 6;
                                            if (i124 < i118 && bArr6[i120][i121] == 1 && bArr6[i120 + 1][i121] == 0 && bArr6[i120 + 2][i121] == 1 && bArr6[i120 + 3][i121] == 1 && bArr6[i120 + 4][i121] == 1 && bArr6[i120 + 5][i121] == 0 && bArr6[i124][i121] == 1) {
                                                int i125 = i120 - 4;
                                                if (i125 >= 0 && bArr6.length >= i120) {
                                                    while (true) {
                                                        if (i125 < i120) {
                                                            if (bArr6[i125][i121] == 1) {
                                                                i25 = i120 + 7;
                                                                int i126 = i120 + 11;
                                                                if (i25 < 0) {
                                                                }
                                                            } else {
                                                                i125++;
                                                            }
                                                        }
                                                        i119++;
                                                    }
                                                }
                                                i25 = i120 + 7;
                                                int i127 = i120 + 11;
                                                if (i25 < 0 && bArr6.length >= i127) {
                                                    while (true) {
                                                        if (i25 >= i127) {
                                                            i119++;
                                                        }
                                                        if (bArr6[i25][i121] == 1) {
                                                        }
                                                        i25++;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                break;
                                            }
                                            i121++;
                                            i117 = i24;
                                            po0Var5 = po0Var;
                                        }
                                    }
                                    po0 po0Var6 = po0Var5;
                                    int i128 = (i119 * 40) + i116;
                                    int i129 = ziVar.b;
                                    int i130 = ziVar.c;
                                    int i131 = 0;
                                    for (int i132 = 0; i132 < i130; i132++) {
                                        byte[] bArr10 = bArr6[i132];
                                        for (int i133 = 0; i133 < i129; i133++) {
                                            if (bArr10[i133] == 1) {
                                                i131++;
                                            }
                                        }
                                    }
                                    int i134 = ziVar.c * ziVar.b;
                                    int iAbs = (((Math.abs((i131 * 2) - i134) * 10) / i134) * 10) + i128;
                                    if (iAbs < i104) {
                                        i104 = iAbs;
                                        i106 = i105;
                                    }
                                    i105++;
                                    dkVar3 = dkVar4;
                                    po0Var5 = po0Var6;
                                    z6 = true;
                                }
                                oo0.j(s8Var4, dkVar3, po0Var5, i106, ziVar);
                                int i135 = ziVar.b;
                                int i136 = ziVar.c;
                                int i137 = i135 + 8;
                                int i138 = i136 + 8;
                                int iMax3 = Math.max(i, i137);
                                int iMax4 = Math.max(i2, i138);
                                int iMin2 = Math.min(iMax3 / i137, iMax4 / i138);
                                int i139 = (iMax3 - (i135 * iMin2)) / 2;
                                int i140 = (iMax4 - (i136 * iMin2)) / 2;
                                t8 t8Var = new t8(iMax3, iMax4);
                                int i141 = 0;
                                while (i141 < i136) {
                                    int i142 = i139;
                                    int i143 = 0;
                                    while (i143 < i135) {
                                        if (ziVar.a(i143, i141) == 1) {
                                            t8Var.c(i142, i140, iMin2, iMin2);
                                        }
                                        i143++;
                                        i142 += iMin2;
                                    }
                                    i141++;
                                    i140 += iMin2;
                                }
                                return t8Var;
                            }
                            i62++;
                            i30 = 1;
                            i29 = 4;
                        }
                        throw new ys0("Data too big");
                    }
                    i61++;
                    i30 = 1;
                    i29 = 4;
                }
                throw new ys0("Data too big");
        }
    }

    public float f(float f, float f2) {
        return 1.0f;
    }

    @Override // x.y00
    public final AccessibilityNodeInfo n(int i, Object obj) {
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
        ThreadLocal threadLocal = m20.a;
        return Build.VERSION.SDK_INT >= 33 ? accessibilityNodeInfo.getChild(i, 8) : accessibilityNodeInfo.getChild(i);
    }

    @Override // x.y00
    public final int p(Object obj) {
        return ((AccessibilityNodeInfo) obj).getChildCount();
    }

    public int t(char c, StringBuilder sb) {
        int i;
        int i2;
        char c2;
        if (c == ' ') {
            c2 = 3;
        } else {
            if (c >= '0' && c <= '9') {
                i2 = c - ',';
            } else {
                if (c < 'A' || c > 'Z') {
                    if (c < ' ') {
                        sb.append((char) 0);
                    } else {
                        if (c <= '/') {
                            sb.append((char) 1);
                            i = c - '!';
                        } else if (c <= '@') {
                            sb.append((char) 1);
                            i = c - '+';
                        } else if (c <= '_') {
                            sb.append((char) 1);
                            i = c - 'E';
                        } else {
                            if (c > 127) {
                                sb.append("\u0001\u001e");
                                return t((char) (c - 128), sb) + 2;
                            }
                            sb.append((char) 2);
                            i = c - '`';
                        }
                        c = (char) i;
                    }
                    sb.append(c);
                    return 2;
                }
                i2 = c - '3';
            }
            c2 = (char) i2;
        }
        sb.append(c2);
        return 1;
    }

    public final synchronized jb v(String str) {
        jb jbVar;
        String strConcat;
        try {
            yn0.m(str, "javaName");
            LinkedHashMap linkedHashMap = jb.d;
            jbVar = (jb) linkedHashMap.get(str);
            if (jbVar == null) {
                if (wi0.k0(str, "TLS_", false)) {
                    String strSubstring = str.substring(4);
                    yn0.l(strSubstring, "this as java.lang.String).substring(startIndex)");
                    strConcat = "SSL_".concat(strSubstring);
                } else if (wi0.k0(str, "SSL_", false)) {
                    String strSubstring2 = str.substring(4);
                    yn0.l(strSubstring2, "this as java.lang.String).substring(startIndex)");
                    strConcat = "TLS_".concat(strSubstring2);
                } else {
                    strConcat = str;
                }
                jbVar = (jb) linkedHashMap.get(strConcat);
                if (jbVar == null) {
                    jbVar = new jb(str);
                }
                linkedHashMap.put(str, jbVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return jbVar;
    }

    public int x() {
        switch (this.f) {
            case 7:
                return 0;
            case 8:
                return 5;
            case 9:
                return 1;
            default:
                return 4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0034  */
    public void z(vj vjVar, StringBuilder sb) {
        int length = (sb.length() / 3) * 2;
        int length2 = sb.length() % 3;
        int length3 = vjVar.c.length() + length;
        vjVar.c(length3);
        int i = vjVar.f.b - length3;
        if (length2 == 2) {
            sb.append((char) 0);
            while (sb.length() >= 3) {
                H(vjVar, sb);
            }
            if (vjVar.b()) {
                vjVar.d((char) 254);
            }
        } else if (i == 1 && length2 == 1) {
            while (sb.length() >= 3) {
                H(vjVar, sb);
            }
            if (vjVar.b()) {
                vjVar.d((char) 254);
            }
            vjVar.d--;
        } else {
            if (length2 != 0) {
                throw new IllegalStateException("Unexpected case. Please report!");
            }
            while (sb.length() >= 3) {
                H(vjVar, sb);
            }
            if (i > 0 || vjVar.b()) {
                vjVar.d((char) 254);
            }
        }
        vjVar.e = 0;
    }

    public /* synthetic */ vf0(int i) {
        this.f = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vf0(int i, int i2) {
        this(0);
        this.f = i;
        switch (i) {
            case LinkWire.IN_PING /* 13 */:
                this(13);
                break;
            case 14:
                this(14);
                break;
            case 15:
                this(15);
                break;
            case 16:
                this(16);
                break;
            case 17:
                this(17);
                break;
            case 18:
                this(18);
                break;
            case 19:
                this(19);
                break;
            case 20:
                this(20);
                break;
            case 21:
                this(21);
                break;
            case 22:
                this(22);
                break;
            case 23:
                this(23);
                break;
            case 24:
                this(24);
                break;
            case 25:
                this(25);
                break;
            case 26:
                this(26);
                break;
            case 27:
                this(27);
                break;
            case 28:
                this(28);
                break;
            case 29:
                this(29);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vf0(Object obj) {
        this(3);
        this.f = 3;
    }
}
