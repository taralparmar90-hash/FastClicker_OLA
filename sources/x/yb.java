package x;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class yb extends h30 {
    public final /* synthetic */ int g;

    public /* synthetic */ yb(int i) {
        this.g = i;
    }

    public static void h(boolean[] zArr, int i, int i2) {
        for (int i3 = 0; i3 < 9; i3++) {
            boolean z = true;
            int i4 = i + i3;
            if (((1 << (8 - i3)) & i2) == 0) {
                z = false;
            }
            zArr[i4] = z;
        }
    }

    public static int i(String str, int i) {
        int iIndexOf = 0;
        int i2 = 1;
        for (int length = str.length() - 1; length >= 0; length--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(length)) * i2;
            i2++;
            if (i2 > i) {
                i2 = 1;
            }
        }
        return iIndexOf % 47;
    }

    public static int j(int i, CharSequence charSequence) {
        int length = charSequence.length();
        int i2 = 1;
        if (i >= length) {
            return 1;
        }
        char cCharAt = charSequence.charAt(i);
        if (cCharAt == 241) {
            return 4;
        }
        if (cCharAt >= '0' && cCharAt <= '9') {
            int i3 = i + 1;
            i2 = 2;
            if (i3 >= length) {
                return 2;
            }
            char cCharAt2 = charSequence.charAt(i3);
            if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                return 3;
            }
        }
        return i2;
    }

    public static boolean[] k(int i, ArrayList arrayList) {
        int i2 = i % 103;
        if (i2 < 0) {
            throw new IllegalArgumentException("Unable to compute a valid input checksum");
        }
        int[][] iArr = xb.p;
        arrayList.add(iArr[i2]);
        arrayList.add(iArr[106]);
        Iterator it = arrayList.iterator();
        int iA = 0;
        int i3 = 0;
        while (it.hasNext()) {
            for (int i4 : (int[]) it.next()) {
                i3 += i4;
            }
        }
        boolean[] zArr = new boolean[i3];
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            iA += h30.a(zArr, iA, (int[]) it2.next(), true);
        }
        return zArr;
    }

    public static void l(int[] iArr, int i) {
        for (int i2 = 0; i2 < 9; i2++) {
            int i3 = 1;
            if (((1 << (8 - i2)) & i) != 0) {
                i3 = 2;
            }
            iArr[i2] = i3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x021b  */
    /* JADX WARN: Code duplicated, block: B:131:0x028c A[LOOP:4: B:130:0x028a->B:131:0x028c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0066  */
    @Override // x.h30
    public final boolean[] d(String str) {
        int[] iArr;
        boolean[] zArr;
        int[] iArr2;
        int iA;
        int i;
        String str2;
        int i2;
        int i3;
        int i4;
        String str3;
        String string = str;
        char c = '$';
        char c2 = 26;
        switch (this.g) {
            case 0:
                return e(str);
            case 1:
                int length = str.length();
                if (length > 80) {
                    throw new IllegalArgumentException(th0.f("Requested contents should be less than 80 digits long, but got ", length));
                }
                int i5 = 0;
                while (i5 < length) {
                    if ("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(string.charAt(i5)) < 0) {
                        int length2 = str.length();
                        StringBuilder sb = new StringBuilder();
                        int i6 = 0;
                        while (i6 < length2) {
                            char cCharAt = string.charAt(i6);
                            if (cCharAt != 0) {
                                if (cCharAt == ' ') {
                                    sb.append(cCharAt);
                                } else if (cCharAt == '@') {
                                    str2 = "%V";
                                } else if (cCharAt == '`') {
                                    str2 = "%W";
                                } else if (cCharAt == '-' || cCharAt == '.') {
                                    sb.append(cCharAt);
                                } else {
                                    if (cCharAt <= 26) {
                                        sb.append(c);
                                        i3 = cCharAt + '@';
                                    } else if (cCharAt < ' ') {
                                        sb.append('%');
                                        i3 = cCharAt + '&';
                                    } else if (cCharAt <= ',' || cCharAt == '/' || cCharAt == ':') {
                                        sb.append('/');
                                        sb.append((char) (cCharAt + ' '));
                                    } else if (cCharAt <= '9') {
                                        sb.append(cCharAt);
                                    } else {
                                        if (cCharAt <= '?') {
                                            sb.append('%');
                                            i2 = cCharAt + 11;
                                        } else {
                                            i2 = cCharAt;
                                            if (cCharAt > 'Z') {
                                                if (cCharAt <= '_') {
                                                    sb.append('%');
                                                    i2 = cCharAt - 16;
                                                } else if (cCharAt <= 'z') {
                                                    sb.append('+');
                                                    i2 = cCharAt - ' ';
                                                } else {
                                                    if (cCharAt > 127) {
                                                        throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + string.charAt(i6) + "'");
                                                    }
                                                    sb.append('%');
                                                    sb.append((char) (cCharAt - '+'));
                                                }
                                            }
                                        }
                                        sb.append((char) i2);
                                    }
                                    sb.append((char) i3);
                                }
                                i6++;
                                c = '$';
                            } else {
                                str2 = "%U";
                            }
                            sb.append(str2);
                            i6++;
                            c = '$';
                        }
                        string = sb.toString();
                        length = string.length();
                        if (length > 80) {
                            throw new IllegalArgumentException(th0.g("Requested contents should be less than 80 digits long, but got ", length, " (extended full ASCII mode)"));
                        }
                        iArr = new int[9];
                        zArr = new boolean[(length * 13) + 25];
                        l(iArr, 148);
                        int iA2 = h30.a(zArr, 0, iArr, true);
                        iArr2 = new int[]{1};
                        iA = h30.a(zArr, iA2, iArr2, false) + iA2;
                        for (i = 0; i < length; i++) {
                            l(iArr, xb.q["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(string.charAt(i))]);
                            int iA3 = h30.a(zArr, iA, iArr, true) + iA;
                            iA = h30.a(zArr, iA3, iArr2, false) + iA3;
                        }
                        l(iArr, 148);
                        h30.a(zArr, iA, iArr, true);
                        return zArr;
                    }
                    i5++;
                    c = '$';
                }
                iArr = new int[9];
                zArr = new boolean[(length * 13) + 25];
                l(iArr, 148);
                int iA4 = h30.a(zArr, 0, iArr, true);
                iArr2 = new int[]{1};
                iA = h30.a(zArr, iA4, iArr2, false) + iA4;
                while (i < length) {
                    l(iArr, xb.q["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(string.charAt(i))]);
                    int iA5 = h30.a(zArr, iA, iArr, true) + iA;
                    iA = h30.a(zArr, iA5, iArr2, false) + iA5;
                }
                l(iArr, 148);
                h30.a(zArr, iA, iArr, true);
                return zArr;
            default:
                int length3 = str.length();
                StringBuilder sb2 = new StringBuilder(length3 * 2);
                int i7 = 0;
                while (i7 < length3) {
                    char cCharAt2 = string.charAt(i7);
                    if (cCharAt2 == 0) {
                        sb2.append("bU");
                    } else {
                        if (cCharAt2 <= c2) {
                            sb2.append('a');
                            i4 = cCharAt2 + '@';
                        } else if (cCharAt2 <= 31) {
                            sb2.append('b');
                            i4 = cCharAt2 + '&';
                        } else if (cCharAt2 == ' ' || cCharAt2 == '$' || cCharAt2 == '%' || cCharAt2 == '+') {
                            sb2.append(cCharAt2);
                        } else if (cCharAt2 <= ',') {
                            sb2.append('c');
                            i4 = cCharAt2 + ' ';
                        } else if (cCharAt2 > '9') {
                            if (cCharAt2 == ':') {
                                str3 = "cZ";
                            } else if (cCharAt2 <= '?') {
                                sb2.append('b');
                                i4 = cCharAt2 + 11;
                            } else if (cCharAt2 == '@') {
                                str3 = "bV";
                            } else if (cCharAt2 <= 'Z') {
                                sb2.append(cCharAt2);
                            } else if (cCharAt2 <= '_') {
                                sb2.append('b');
                                i4 = cCharAt2 - 16;
                            } else if (cCharAt2 == '`') {
                                str3 = "bW";
                            } else if (cCharAt2 <= 'z') {
                                sb2.append('d');
                                i4 = cCharAt2 - ' ';
                            } else {
                                if (cCharAt2 > 127) {
                                    throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + cCharAt2 + "'");
                                }
                                sb2.append('b');
                                i4 = cCharAt2 - '+';
                            }
                            sb2.append(str3);
                        } else {
                            sb2.append(cCharAt2);
                        }
                        sb2.append((char) i4);
                    }
                    i7++;
                    c2 = 26;
                }
                String string2 = sb2.toString();
                int length4 = string2.length();
                if (length4 > 80) {
                    throw new IllegalArgumentException(th0.f("Requested contents should be less than 80 digits long after converting to extended encoding, but got ", length4));
                }
                boolean[] zArr2 = new boolean[((string2.length() + 4) * 9) + 1];
                h(zArr2, 0, zb.q);
                int i8 = 9;
                for (int i9 = 0; i9 < length4; i9++) {
                    h(zArr2, i8, zb.p["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(string2.charAt(i9))]);
                    i8 += 9;
                }
                int i10 = i(string2, 20);
                int[] iArr3 = zb.p;
                h(zArr2, i8, iArr3[i10]);
                h(zArr2, i8 + 9, iArr3[i(string2 + "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".charAt(i10), 15)]);
                h(zArr2, i8 + 18, zb.q);
                zArr2[i8 + 27] = true;
                return zArr2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    /* JADX WARN: Code duplicated, block: B:53:0x0098  */
    @Override // x.h30
    public final boolean[] e(String str) {
        int i;
        int iJ;
        char cCharAt;
        switch (this.g) {
            case 0:
                int length = str.length();
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    char cCharAt2 = str.charAt(i3);
                    switch (cCharAt2) {
                        case 241:
                        case 242:
                        case 243:
                        case 244:
                            break;
                        default:
                            if (cCharAt2 > 127) {
                                throw new IllegalArgumentException(th0.f("Bad character in input: ASCII value=", cCharAt2));
                            }
                            break;
                            break;
                    }
                }
                int length2 = str.length();
                ArrayList arrayList = new ArrayList();
                int i4 = 0;
                int i5 = 0;
                int i6 = 1;
                while (i2 < length2) {
                    int iJ2 = j(i2, str);
                    int iCharAt = 101;
                    if (iJ2 == 2) {
                        if (i5 == 101) {
                            i = 101;
                        } else {
                            i = 100;
                        }
                    } else if (iJ2 == 1) {
                        if (i2 >= str.length() || ((cCharAt = str.charAt(i2)) >= ' ' && (i5 != 101 || (cCharAt >= '`' && (cCharAt < 241 || cCharAt > 244))))) {
                            i = 100;
                        } else {
                            i = 101;
                        }
                    } else if (i5 == 101 && iJ2 == 4) {
                        i = 101;
                    } else {
                        i = 99;
                        if (i5 != 99) {
                            if (i5 == 100) {
                                if (iJ2 != 4 && (iJ = j(i2 + 2, str)) != 1 && iJ != 2) {
                                    if (iJ != 4) {
                                        int i7 = i2 + 4;
                                        while (true) {
                                            int iJ3 = j(i7, str);
                                            if (iJ3 == 3) {
                                                i7 += 2;
                                            } else if (iJ3 != 2) {
                                                i = 99;
                                            }
                                        }
                                    } else if (j(i2 + 3, str) == 3) {
                                        i = 99;
                                    }
                                }
                                i = 100;
                            } else {
                                if (iJ2 == 4) {
                                    iJ2 = j(i2 + 1, str);
                                }
                                if (iJ2 == 3) {
                                    i = 99;
                                } else {
                                    i = 100;
                                }
                            }
                        }
                    }
                    if (i == i5) {
                        switch (str.charAt(i2)) {
                            case 241:
                                iCharAt = 102;
                                break;
                            case 242:
                                iCharAt = 97;
                                break;
                            case 243:
                                iCharAt = 96;
                                break;
                            case 244:
                                if (i5 != 101) {
                                    iCharAt = 100;
                                }
                                break;
                            default:
                                if (i5 == 100) {
                                    iCharAt = str.charAt(i2) - ' ';
                                } else if (i5 != 101) {
                                    int i8 = i2 + 1;
                                    if (i8 == length2) {
                                        throw new IllegalArgumentException("Bad number of characters for digit only encoding.");
                                    }
                                    iCharAt = Integer.parseInt(str.substring(i2, i2 + 2));
                                    i2 = i8;
                                } else {
                                    char cCharAt3 = str.charAt(i2);
                                    iCharAt = cCharAt3 - ' ';
                                    if (iCharAt < 0) {
                                        iCharAt = cCharAt3 + '@';
                                    }
                                }
                                break;
                        }
                        i2++;
                    } else {
                        if (i5 == 0) {
                            iCharAt = i != 100 ? i != 101 ? 105 : 103 : 104;
                        } else {
                            iCharAt = i;
                        }
                        i5 = i;
                    }
                    arrayList.add(xb.p[iCharAt]);
                    i4 += iCharAt * i6;
                    if (i2 != 0) {
                        i6++;
                    }
                }
                return k(i4, arrayList);
            default:
                return d(str);
        }
    }

    @Override // x.h30
    public final Set g() {
        switch (this.g) {
            case 0:
                return Collections.singleton(d8.j);
            case 1:
                return Collections.singleton(d8.h);
            default:
                return Collections.singleton(d8.i);
        }
    }
}
