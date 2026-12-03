package x;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class or {
    public String a;
    public String d;
    public final ArrayList f;
    public ArrayList g;
    public String h;
    public String b = "";
    public String c = "";
    public int e = -1;

    public or() {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        arrayList.add("");
    }

    public final pr a() {
        ArrayList arrayList;
        String strE;
        String str = this.a;
        if (str == null) {
            throw new IllegalStateException("scheme == null");
        }
        char[] cArr = pr.j;
        String strE2 = vf0.E(this.b, 0, 0, false, 7);
        String strE3 = vf0.E(this.c, 0, 0, false, 7);
        String str2 = this.d;
        if (str2 == null) {
            throw new IllegalStateException("host == null");
        }
        int iO = this.e;
        if (iO == -1) {
            String str3 = this.a;
            yn0.j(str3);
            iO = vf0.o(str3);
        }
        int i = iO;
        ArrayList<String> arrayList2 = this.f;
        ArrayList arrayList3 = new ArrayList(i7.w1(arrayList2));
        for (String str4 : arrayList2) {
            char[] cArr2 = pr.j;
            arrayList3.add(vf0.E(str4, 0, 0, false, 7));
        }
        ArrayList<String> arrayList4 = this.g;
        String strE4 = null;
        if (arrayList4 != null) {
            arrayList = new ArrayList(i7.w1(arrayList4));
            for (String str5 : arrayList4) {
                if (str5 != null) {
                    char[] cArr3 = pr.j;
                    strE = vf0.E(str5, 0, 0, true, 3);
                } else {
                    strE = null;
                }
                arrayList.add(strE);
            }
        } else {
            arrayList = null;
        }
        String str6 = this.h;
        if (str6 != null) {
            char[] cArr4 = pr.j;
            strE4 = vf0.E(str6, 0, 0, false, 7);
        }
        return new pr(str, strE2, strE3, str2, i, arrayList3, arrayList, strE4, toString());
    }

    /* JADX WARN: Code duplicated, block: B:100:0x021e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0226 A[LOOP:4: B:102:0x0226->B:223:?, LOOP_START, PHI: r5
  0x0226: PHI (r5v12 int) = (r5v5 int), (r5v13 int) binds: [B:101:0x0224, B:223:?] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:104:0x0229  */
    /* JADX WARN: Code duplicated, block: B:107:0x0234  */
    /* JADX WARN: Code duplicated, block: B:114:0x0244  */
    /* JADX WARN: Code duplicated, block: B:123:0x027b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0281  */
    /* JADX WARN: Code duplicated, block: B:127:0x0287  */
    /* JADX WARN: Code duplicated, block: B:129:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:132:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:186:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:217:0x023c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x0238 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x023a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x0231 A[EDGE_INSN: B:221:0x0231->B:106:0x0231 BREAK  A[LOOP:4: B:102:0x0226->B:223:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:4:0x0023  */
    /* JADX WARN: Code duplicated, block: B:73:0x013c  */
    /* JADX WARN: Code duplicated, block: B:76:0x014a  */
    /* JADX WARN: Code duplicated, block: B:77:0x014f  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    public final void b(pr prVar, String str) {
        int i;
        byte b;
        byte b2;
        int i2;
        int iE;
        byte bCharAt;
        String str2;
        ArrayList arrayList;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        char cCharAt;
        int i11;
        byte b3;
        boolean z;
        ArrayList arrayList2;
        ArrayList arrayListG;
        char cCharAt2;
        byte[] bArr = wn0.a;
        int iM = wn0.m(str, 0, str.length());
        int iN = wn0.n(str, iM, str.length());
        char c = ':';
        byte b4 = -1;
        if (iN - iM >= 2) {
            char cCharAt3 = str.charAt(iM);
            if ((yn0.q(cCharAt3, 97) >= 0 && yn0.q(cCharAt3, 122) <= 0) || (yn0.q(cCharAt3, 65) >= 0 && yn0.q(cCharAt3, 90) <= 0)) {
                i = iM + 1;
                while (true) {
                    if (i < iN) {
                        char cCharAt4 = str.charAt(i);
                        if (('a' > cCharAt4 || cCharAt4 >= '{') && (('A' > cCharAt4 || cCharAt4 >= '[') && !(('0' <= cCharAt4 && cCharAt4 < ':') || cCharAt4 == '+' || cCharAt4 == '-' || cCharAt4 == '.'))) {
                            if (cCharAt4 == ':') {
                                break;
                            } else {
                                break;
                            }
                        }
                        i++;
                    }
                    i = -1;
                    break;
                }
            } else {
                i = -1;
                break;
            }
        } else {
            i = -1;
            break;
        }
        String str3 = "this as java.lang.String…ing(startIndex, endIndex)";
        if (i != -1) {
            if (wi0.j0(str, "https:", iM, true)) {
                this.a = "https";
                iM += 6;
            } else {
                if (!wi0.j0(str, "http:", iM, true)) {
                    StringBuilder sb = new StringBuilder("Expected URL scheme 'http' or 'https' but was '");
                    String strSubstring = str.substring(0, i);
                    yn0.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb.append(strSubstring);
                    sb.append('\'');
                    throw new IllegalArgumentException(sb.toString());
                }
                this.a = "http";
                iM += 5;
            }
        } else {
            if (prVar == null) {
                throw new IllegalArgumentException(th0.q("Expected URL scheme 'http' or 'https' but no scheme was found for ", str.length() > 6 ? xi0.p0(str, 6).concat("...") : str));
            }
            this.a = prVar.a;
        }
        int i12 = iM;
        int i13 = 0;
        while (true) {
            b = 47;
            b2 = 92;
            if (i12 >= iN || !((cCharAt2 = str.charAt(i12)) == '\\' || cCharAt2 == '/')) {
                break;
            }
            i13++;
            i12++;
        }
        ArrayList arrayList3 = this.f;
        byte b5 = 63;
        byte b6 = 35;
        if (i13 >= 2 || prVar == null) {
            i2 = iM + i13;
            boolean z2 = false;
            boolean z3 = false;
            while (true) {
                iE = wn0.e(str, "@/\\?#", i2, iN);
                if (iE != iN) {
                    bCharAt = str.charAt(iE);
                } else {
                    bCharAt = b4;
                }
                if (bCharAt == b4 || bCharAt == b6 || bCharAt == b || bCharAt == b2 || bCharAt == b5) {
                    break;
                }
                if (bCharAt == 64) {
                    if (z2) {
                        i11 = iE;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(this.c);
                        sb2.append("%40");
                        char[] cArr = pr.j;
                        b3 = b5;
                        sb2.append(vf0.g(str, i2, i11, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 240));
                        this.c = sb2.toString();
                    } else {
                        int iD = wn0.d(str, c, i2, iE);
                        char[] cArr2 = pr.j;
                        int i14 = i2;
                        byte b7 = b5;
                        i11 = iE;
                        String strG = vf0.g(str, i14, iD, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 240);
                        if (z3) {
                            strG = this.b + "%40" + strG;
                        }
                        this.b = strG;
                        if (iD != i11) {
                            this.c = vf0.g(str, iD + 1, i11, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 240);
                            z = true;
                        } else {
                            z = z2;
                        }
                        z2 = z;
                        b3 = b7;
                        z3 = true;
                    }
                    i2 = i11 + 1;
                    b5 = b3;
                    arrayList3 = arrayList3;
                    str3 = str3;
                    b2 = 92;
                    b = 47;
                    b6 = 35;
                    c = ':';
                    b4 = -1;
                }
            }
            str2 = str3;
            arrayList = arrayList3;
            i3 = 1;
            i4 = i2;
            while (true) {
                if (i4 >= iE) {
                    i5 = iE;
                    break;
                }
                cCharAt = str.charAt(i4);
                if (cCharAt == '[') {
                    do {
                        i4++;
                        if (i4 < iE) {
                            break;
                        }
                    } while (str.charAt(i4) != ']');
                } else if (cCharAt == ':') {
                    i5 = i4;
                    break;
                }
                i4++;
            }
            i6 = i5 + 1;
            if (i6 < iE) {
                char[] cArr3 = pr.j;
                this.d = vt.N(vf0.E(str, i2, i5, false, 4));
                i9 = i5;
                try {
                    i10 = Integer.parseInt(vf0.g(str, i6, iE, "", false, false, false, false, 248));
                    if (1 <= i10 || i10 >= 65536) {
                        i10 = -1;
                    }
                } catch (NumberFormatException unused) {
                }
                this.e = i10;
                if (i10 != -1) {
                    StringBuilder sb3 = new StringBuilder("Invalid URL port: \"");
                    String strSubstring2 = str.substring(i6, iE);
                    yn0.l(strSubstring2, str2);
                    sb3.append(strSubstring2);
                    sb3.append('\"');
                    throw new IllegalArgumentException(sb3.toString().toString());
                }
                i7 = i9;
                i8 = 0;
            } else {
                char[] cArr4 = pr.j;
                i7 = i5;
                i8 = 0;
                this.d = vt.N(vf0.E(str, i2, i7, false, 4));
                String str4 = this.a;
                yn0.j(str4);
                this.e = vf0.o(str4);
            }
            if (this.d != null) {
                StringBuilder sb4 = new StringBuilder("Invalid URL host: \"");
                String strSubstring3 = str.substring(i2, i7);
                yn0.l(strSubstring3, str2);
                sb4.append(strSubstring3);
                sb4.append('\"');
                throw new IllegalArgumentException(sb4.toString().toString());
            }
            iM = iE;
        } else if (yn0.d(prVar.a, this.a)) {
            this.b = prVar.e();
            this.c = prVar.a();
            this.d = prVar.d;
            this.e = prVar.e;
            arrayList3.clear();
            arrayList3.addAll(prVar.c());
            if (iM == iN || str.charAt(iM) == '#') {
                String strD = prVar.d();
                if (strD != null) {
                    char[] cArr5 = pr.j;
                    arrayListG = vf0.G(vf0.g(strD, 0, 0, " \"'<>#", true, false, true, false, 211));
                } else {
                    arrayListG = null;
                }
                this.g = arrayListG;
            }
            arrayList = arrayList3;
            i8 = 0;
            i3 = 1;
        } else {
            i2 = iM + i13;
            boolean z4 = false;
            boolean z5 = false;
            while (true) {
                iE = wn0.e(str, "@/\\?#", i2, iN);
                if (iE != iN) {
                    bCharAt = str.charAt(iE);
                } else {
                    bCharAt = b4;
                }
                if (bCharAt == b4) {
                    break;
                } else {
                    break;
                }
            }
            str2 = str3;
            arrayList = arrayList3;
            i3 = 1;
            i4 = i2;
            while (true) {
                if (i4 >= iE) {
                    i5 = iE;
                    break;
                }
                cCharAt = str.charAt(i4);
                if (cCharAt == '[') {
                    do {
                        i4++;
                        if (i4 < iE) {
                            break;
                            break;
                        }
                    } while (str.charAt(i4) != ']');
                } else if (cCharAt == ':') {
                    i5 = i4;
                    break;
                }
                i4++;
            }
            i6 = i5 + 1;
            if (i6 < iE) {
                char[] cArr6 = pr.j;
                this.d = vt.N(vf0.E(str, i2, i5, false, 4));
                i9 = i5;
                i10 = Integer.parseInt(vf0.g(str, i6, iE, "", false, false, false, false, 248));
                if (1 <= i10) {
                    i10 = -1;
                } else {
                    i10 = -1;
                }
                this.e = i10;
                if (i10 != -1) {
                    StringBuilder sb5 = new StringBuilder("Invalid URL port: \"");
                    String strSubstring4 = str.substring(i6, iE);
                    yn0.l(strSubstring4, str2);
                    sb5.append(strSubstring4);
                    sb5.append('\"');
                    throw new IllegalArgumentException(sb5.toString().toString());
                }
                i7 = i9;
                i8 = 0;
            } else {
                char[] cArr7 = pr.j;
                i7 = i5;
                i8 = 0;
                this.d = vt.N(vf0.E(str, i2, i7, false, 4));
                String str5 = this.a;
                yn0.j(str5);
                this.e = vf0.o(str5);
            }
            if (this.d != null) {
                StringBuilder sb6 = new StringBuilder("Invalid URL host: \"");
                String strSubstring5 = str.substring(i2, i7);
                yn0.l(strSubstring5, str2);
                sb6.append(strSubstring5);
                sb6.append('\"');
                throw new IllegalArgumentException(sb6.toString().toString());
            }
            iM = iE;
        }
        int iE2 = wn0.e(str, "?#", iM, iN);
        if (iM != iE2) {
            char cCharAt5 = str.charAt(iM);
            if (cCharAt5 == '/' || cCharAt5 == '\\') {
                arrayList2 = arrayList;
                arrayList2.clear();
                arrayList2.add("");
                iM++;
            } else {
                arrayList2 = arrayList;
                arrayList2.set(arrayList.size() - i3, "");
            }
            while (iM < iE2) {
                int iE3 = wn0.e(str, "/\\", iM, iE2);
                int i15 = iE3 < iE2 ? i3 : i8;
                char[] cArr8 = pr.j;
                ArrayList arrayList4 = arrayList2;
                String strG2 = vf0.g(str, iM, iE3, " \"<>^`{}|/\\?#", true, false, false, false, 240);
                if (yn0.d(strG2, ".") || wi0.V(strG2, "%2e")) {
                    arrayList2 = arrayList4;
                } else if (yn0.d(strG2, "..") || wi0.V(strG2, "%2e.") || wi0.V(strG2, ".%2e") || wi0.V(strG2, "%2e%2e")) {
                    arrayList2 = arrayList4;
                    if (((String) arrayList2.remove(arrayList2.size() - i3)).length() != 0 || (arrayList2.isEmpty() ^ i3) == 0) {
                        arrayList2.add("");
                    } else {
                        arrayList2.set(arrayList2.size() - i3, "");
                    }
                } else {
                    arrayList2 = arrayList4;
                    if (((CharSequence) arrayList2.get(arrayList4.size() - i3)).length() == 0) {
                        arrayList2.set(arrayList2.size() - i3, strG2);
                    } else {
                        arrayList2.add(strG2);
                    }
                    if (i15 != 0) {
                        arrayList2.add("");
                    }
                }
                iM = i15 != 0 ? iE3 + 1 : iE3;
            }
        }
        if (iE2 < iN && str.charAt(iE2) == '?') {
            int iD2 = wn0.d(str, '#', iE2, iN);
            char[] cArr9 = pr.j;
            this.g = vf0.G(vf0.g(str, iE2 + 1, iD2, " \"'<>#", true, false, true, false, 208));
            iE2 = iD2;
        }
        if (iE2 >= iN || str.charAt(iE2) != '#') {
            return;
        }
        char[] cArr10 = pr.j;
        this.h = vf0.g(str, iE2 + 1, iN, "", true, false, false, true, 176);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0084  */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = this.a;
        if (str2 != null) {
            sb.append(str2);
            str = "://";
        } else {
            str = "//";
        }
        sb.append(str);
        if (this.b.length() > 0 || this.c.length() > 0) {
            sb.append(this.b);
            if (this.c.length() > 0) {
                sb.append(':');
                sb.append(this.c);
            }
            sb.append('@');
        }
        String str3 = this.d;
        if (str3 != null) {
            if (wi0.S(str3, ':')) {
                sb.append('[');
                sb.append(this.d);
                sb.append(']');
            } else {
                sb.append(this.d);
            }
        }
        int iO = this.e;
        if (iO != -1 || this.a != null) {
            if (iO == -1) {
                char[] cArr = pr.j;
                String str4 = this.a;
                yn0.j(str4);
                iO = vf0.o(str4);
            }
            String str5 = this.a;
            if (str5 != null) {
                char[] cArr2 = pr.j;
                if (iO != vf0.o(str5)) {
                    sb.append(':');
                    sb.append(iO);
                }
            } else {
                sb.append(':');
                sb.append(iO);
            }
        }
        char[] cArr3 = pr.j;
        ArrayList arrayList = this.f;
        yn0.m(arrayList, "<this>");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            sb.append('/');
            sb.append((String) arrayList.get(i));
        }
        if (this.g != null) {
            sb.append('?');
            char[] cArr4 = pr.j;
            ArrayList arrayList2 = this.g;
            yn0.j(arrayList2);
            hs hsVarG0 = yn0.g0(yn0.n0(0, arrayList2.size()), 2);
            int i2 = hsVarG0.f;
            int i3 = hsVarG0.g;
            int i4 = hsVarG0.h;
            if ((i4 > 0 && i2 <= i3) || (i4 < 0 && i3 <= i2)) {
                while (true) {
                    String str6 = (String) arrayList2.get(i2);
                    String str7 = (String) arrayList2.get(i2 + 1);
                    if (i2 > 0) {
                        sb.append('&');
                    }
                    sb.append(str6);
                    if (str7 != null) {
                        sb.append('=');
                        sb.append(str7);
                    }
                    if (i2 == i3) {
                        break;
                    }
                    i2 += i4;
                }
            }
        }
        if (this.h != null) {
            sb.append('#');
            sb.append(this.h);
        }
        String string = sb.toString();
        yn0.l(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
