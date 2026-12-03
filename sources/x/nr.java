package x;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* JADX INFO: loaded from: classes.dex */
public abstract class nr {
    static {
        p9 p9Var = p9.i;
        li.h("\"\\");
        li.h("\t ,=");
    }

    public static final boolean a(ob0 ob0Var) {
        if (yn0.d((String) ob0Var.f.c, "HEAD")) {
            return false;
        }
        int i = ob0Var.i;
        return (((i >= 100 && i < 200) || i == 204 || i == 304) && wn0.j(ob0Var) == -1 && !wi0.V("chunked", ob0.a(ob0Var, "Transfer-Encoding"))) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v2 */
    public static final void b(ke keVar, pr prVar, zp zpVar) {
        int i;
        List list;
        long j;
        int i2;
        String str;
        je jeVar;
        yn0.m(keVar, "<this>");
        yn0.m(prVar, "url");
        yn0.m(zpVar, "headers");
        if (keVar == ke.b) {
            return;
        }
        Pattern pattern = je.j;
        int size = zpVar.size();
        int i3 = 0;
        int i4 = 0;
        ArrayList arrayList = null;
        while (true) {
            i = 2;
            if (i4 >= size) {
                break;
            }
            if (wi0.V("Set-Cookie", zpVar.b(i4))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(zpVar.d(i4));
            }
            i4++;
        }
        List listUnmodifiableList = qj.f;
        if (arrayList != null) {
            List listUnmodifiableList2 = Collections.unmodifiableList(arrayList);
            yn0.l(listUnmodifiableList2, "{\n      Collections.unmodifiableList(result)\n    }");
            list = listUnmodifiableList2;
        } else {
            list = listUnmodifiableList;
        }
        int size2 = list.size();
        int i5 = 0;
        ArrayList arrayList2 = null;
        while (i5 < size2) {
            String str2 = (String) list.get(i5);
            yn0.m(str2, "setCookie");
            long jCurrentTimeMillis = System.currentTimeMillis();
            char c = ';';
            int iF = wn0.f(str2, ';', i3, i3, 6);
            char c2 = '=';
            int iF2 = wn0.f(str2, '=', i3, iF, i);
            if (iF2 != iF) {
                String strX = wn0.x(str2, i3, iF2);
                if (strX.length() == 0 || wn0.l(strX) != -1) {
                    i2 = i3;
                    jeVar = null;
                    break;
                }
                String strX2 = wn0.x(str2, iF2 + 1, iF);
                if (wn0.l(strX2) == -1) {
                    int i6 = iF + 1;
                    int length = str2.length();
                    int i7 = i3;
                    boolean z = i7 == true ? 1 : 0;
                    boolean z2 = z ? 1 : 0;
                    long j2 = -1;
                    long jD = 253402300799999L;
                    String str3 = null;
                    boolean z3 = true;
                    String str4 = null;
                    boolean z4 = i7;
                    while (true) {
                        if (i6 >= length) {
                            if (j2 == Long.MIN_VALUE) {
                                j = Long.MIN_VALUE;
                            } else if (j2 != -1) {
                                long j3 = jCurrentTimeMillis + (j2 <= 9223372036854775L ? j2 * ((long) 1000) : Long.MAX_VALUE);
                                j = (j3 < jCurrentTimeMillis || j3 > 253402300799999L) ? 253402300799999L : j3;
                            } else {
                                j = jD;
                            }
                            String str5 = prVar.d;
                            if (str3 == null) {
                                str3 = str5;
                            } else if (!yn0.d(str5, str3)) {
                                if (wi0.U(str5, str3) && str5.charAt((str5.length() - str3.length()) - 1) == '.') {
                                    sa0 sa0Var = wn0.e;
                                    sa0Var.getClass();
                                    if (!sa0Var.f.matcher(str5).matches()) {
                                    }
                                }
                                i2 = 0;
                            }
                            if (str5.length() != str3.length() && PublicSuffixDatabase.g.a(str3) == null) {
                                jeVar = null;
                                i2 = 0;
                                break;
                            }
                            String strSubstring = "/";
                            String str6 = str4;
                            i2 = 0;
                            if (str6 == null || !wi0.k0(str6, "/", false)) {
                                String strB = prVar.b();
                                int iC0 = wi0.c0(strB, '/', 0, 6);
                                if (iC0 != 0) {
                                    strSubstring = strB.substring(0, iC0);
                                    yn0.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                                }
                                str = strSubstring;
                            } else {
                                str = str6;
                            }
                            jeVar = new je(strX, strX2, j, str3, str, z4, z, z2, z3);
                            break;
                        }
                        int iD = wn0.d(str2, c, i6, length);
                        int iD2 = wn0.d(str2, c2, i6, iD);
                        String strX3 = wn0.x(str2, i6, iD2);
                        String strX4 = iD2 < iD ? wn0.x(str2, iD2 + 1, iD) : "";
                        if (wi0.V(strX3, "expires")) {
                            try {
                                jD = vf0.D(strX4, strX4.length());
                                z2 = true;
                            } catch (NumberFormatException | IllegalArgumentException unused) {
                            }
                        } else if (wi0.V(strX3, "max-age")) {
                            try {
                                long j4 = Long.parseLong(strX4);
                                j2 = j4 > 0 ? j4 : Long.MIN_VALUE;
                            } catch (NumberFormatException e) {
                                Pattern patternCompile = Pattern.compile("-?\\d+");
                                yn0.l(patternCompile, "compile(pattern)");
                                if (!patternCompile.matcher(strX4).matches()) {
                                    throw e;
                                }
                                j2 = wi0.k0(strX4, "-", false) ? Long.MIN_VALUE : Long.MAX_VALUE;
                            }
                            z2 = true;
                        } else if (wi0.V(strX3, "domain")) {
                            if (!(!strX4.endsWith("."))) {
                                throw new IllegalArgumentException("Failed requirement.".toString());
                            }
                            String strN = vt.N(wi0.f0(".", strX4));
                            if (strN == null) {
                                throw new IllegalArgumentException();
                            }
                            str3 = strN;
                            z3 = false;
                        } else if (wi0.V(strX3, "path")) {
                            str4 = strX4;
                        } else if (wi0.V(strX3, "secure")) {
                            z4 = 1;
                        } else if (wi0.V(strX3, "httponly")) {
                            z = true;
                        }
                        i6 = iD + 1;
                        c = ';';
                        c2 = '=';
                        z4 = z4;
                    }
                } else {
                    i2 = i3;
                }
                jeVar = null;
                break;
            } else {
                i2 = i3;
                jeVar = null;
                break;
            }
            if (jeVar != null) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(jeVar);
            }
            i5++;
            i3 = i2;
            i = 2;
        }
        if (arrayList2 != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList2);
            yn0.l(listUnmodifiableList, "{\n        Collections.un…ableList(cookies)\n      }");
        }
        listUnmodifiableList.isEmpty();
    }
}
