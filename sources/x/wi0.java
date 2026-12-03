package x;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class wi0 extends ui0 {
    public static boolean S(CharSequence charSequence, char c) {
        return Y(charSequence, c, 0, false, 2) >= 0;
    }

    public static boolean T(CharSequence charSequence, String str) {
        yn0.m(charSequence, "<this>");
        return Z(charSequence, str, 0, false, 2) >= 0;
    }

    public static boolean U(String str, String str2) {
        yn0.m(str, "<this>");
        return str.endsWith(str2);
    }

    public static boolean V(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equalsIgnoreCase(str2);
    }

    public static final int W(CharSequence charSequence) {
        yn0.m(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int X(int i, CharSequence charSequence, String str, boolean z) {
        yn0.m(charSequence, "<this>");
        yn0.m(str, "string");
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i);
        }
        int length = charSequence.length();
        if (i < 0) {
            i = 0;
        }
        int length2 = charSequence.length();
        if (length > length2) {
            length = length2;
        }
        js jsVar = new js(i, length, 1);
        boolean z2 = charSequence instanceof String;
        int i2 = jsVar.h;
        int i3 = jsVar.g;
        if (z2) {
            if ((i2 > 0 && i <= i3) || (i2 < 0 && i3 <= i)) {
                while (!d0(0, i, str.length(), str, (String) charSequence, z)) {
                    if (i != i3) {
                        i += i2;
                    }
                }
                return i;
            }
        } else if ((i2 > 0 && i <= i3) || (i2 < 0 && i3 <= i)) {
            while (!e0(str, 0, charSequence, i, str.length(), z)) {
                if (i != i3) {
                    i += i2;
                }
            }
            return i;
        }
        return -1;
    }

    public static int Y(CharSequence charSequence, char c, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        yn0.m(charSequence, "<this>");
        return (z || !(charSequence instanceof String)) ? a0(i, charSequence, z, new char[]{c}) : ((String) charSequence).indexOf(c, i);
    }

    public static /* synthetic */ int Z(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return X(i, charSequence, str, z);
    }

    public static final int a0(int i, CharSequence charSequence, boolean z, char[] cArr) {
        int i2;
        yn0.m(charSequence, "<this>");
        yn0.m(cArr, "chars");
        boolean z2 = true;
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(i7.C1(cArr), i);
        }
        if (i < 0) {
            i = 0;
        }
        js jsVar = new js(i, W(charSequence), 1);
        int i3 = jsVar.g;
        int i4 = jsVar.h;
        if (i4 <= 0 ? i < i3 : i > i3) {
            z2 = false;
        }
        if (!z2) {
            i = i3;
        }
        while (z2) {
            if (i != i3) {
                i2 = i + i4;
            } else {
                if (!z2) {
                    throw new NoSuchElementException();
                }
                i2 = i;
                z2 = false;
            }
            char cCharAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (eq.p(c, cCharAt, z)) {
                    return i;
                }
            }
            i = i2;
        }
        return -1;
    }

    public static final boolean b0(String str) {
        yn0.m(str, "<this>");
        if (str.length() == 0) {
            return true;
        }
        Iterable jsVar = new js(0, str.length() - 1, 1);
        if ((jsVar instanceof Collection) && ((Collection) jsVar).isEmpty()) {
            return true;
        }
        Iterator it = jsVar.iterator();
        while (((is) it).c) {
            char cCharAt = str.charAt(((is) it).b());
            if (!Character.isWhitespace(cCharAt) && !Character.isSpaceChar(cCharAt)) {
                return false;
            }
        }
        return true;
    }

    public static int c0(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = W(charSequence);
        }
        yn0.m(charSequence, "<this>");
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c, i);
        }
        char[] cArr = {c};
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(i7.C1(cArr), i);
        }
        int iW = W(charSequence);
        if (i > iW) {
            i = iW;
        }
        while (-1 < i) {
            if (eq.p(cArr[0], charSequence.charAt(i), false)) {
                return i;
            }
            i--;
        }
        return -1;
    }

    public static final boolean d0(int i, int i2, int i3, String str, String str2, boolean z) {
        yn0.m(str, "<this>");
        yn0.m(str2, "other");
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    public static final boolean e0(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        yn0.m(charSequence, "<this>");
        yn0.m(charSequence2, "other");
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!eq.p(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String f0(String str, String str2) {
        if (!l0(str2, str)) {
            return str2;
        }
        String strSubstring = str2.substring(str.length());
        yn0.l(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public static String g0(String str, String str2, String str3) {
        yn0.m(str, "<this>");
        int iX = X(0, str, str2, false);
        if (iX < 0) {
            return str;
        }
        int length = str2.length();
        int i = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i2 = 0;
        do {
            sb.append((CharSequence) str, i2, iX);
            sb.append(str3);
            i2 = iX + length;
            if (iX >= str.length()) {
                break;
            }
            iX = X(iX + i, str, str2, false);
        } while (iX > 0);
        sb.append((CharSequence) str, i2, str.length());
        String string = sb.toString();
        yn0.l(string, "stringBuilder.append(this, i, length).toString()");
        return string;
    }

    public static final void h0(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(th0.f("Limit must be non-negative, but was ", i).toString());
        }
    }

    public static List i0(CharSequence charSequence, char[] cArr) {
        yn0.m(charSequence, "<this>");
        if (cArr.length != 1) {
            h0(0);
            ng ngVar = new ng(charSequence, 0, 0, new vi0(cArr, false, 0));
            ArrayList arrayList = new ArrayList(i7.w1(new gg0(ngVar)));
            Iterator it = ngVar.iterator();
            while (it.hasNext()) {
                arrayList.add(m0(charSequence, (js) it.next()));
            }
            return arrayList;
        }
        String strValueOf = String.valueOf(cArr[0]);
        h0(0);
        int iX = X(0, charSequence, strValueOf, false);
        if (iX == -1) {
            return oo0.w0(charSequence.toString());
        }
        ArrayList arrayList2 = new ArrayList(10);
        int length = 0;
        do {
            arrayList2.add(charSequence.subSequence(length, iX).toString());
            length = strValueOf.length() + iX;
            iX = X(length, charSequence, strValueOf, false);
        } while (iX != -1);
        arrayList2.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList2;
    }

    public static boolean j0(String str, String str2, int i, boolean z) {
        yn0.m(str, "<this>");
        return !z ? str.startsWith(str2, i) : d0(i, 0, str2.length(), str, str2, z);
    }

    public static boolean k0(String str, String str2, boolean z) {
        yn0.m(str, "<this>");
        yn0.m(str2, "prefix");
        return !z ? str.startsWith(str2) : d0(0, 0, str2.length(), str, str2, z);
    }

    public static boolean l0(CharSequence charSequence, String str) {
        return charSequence instanceof String ? k0((String) charSequence, str, false) : e0(charSequence, 0, str, 0, str.length(), false);
    }

    public static final String m0(CharSequence charSequence, js jsVar) {
        yn0.m(charSequence, "<this>");
        yn0.m(jsVar, "range");
        return charSequence.subSequence(Integer.valueOf(jsVar.f).intValue(), Integer.valueOf(jsVar.g).intValue() + 1).toString();
    }

    public static String n0(String str) {
        yn0.m(str, "<this>");
        yn0.m(str, "missingDelimiterValue");
        int iC0 = c0(str, '.', 0, 6);
        if (iC0 == -1) {
            return str;
        }
        String strSubstring = str.substring(iC0 + 1, str.length());
        yn0.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static CharSequence o0(CharSequence charSequence) {
        yn0.m(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            char cCharAt = charSequence.charAt(!z ? i : length);
            boolean z2 = Character.isWhitespace(cCharAt) || Character.isSpaceChar(cCharAt);
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }
}
