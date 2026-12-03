package x;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class pr {
    public static final char[] j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final List f;
    public final String g;
    public final String h;
    public final boolean i;

    public pr(String str, String str2, String str3, String str4, int i, ArrayList arrayList, ArrayList arrayList2, String str5, String str6) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = arrayList2;
        this.g = str5;
        this.h = str6;
        this.i = yn0.d(str, "https");
    }

    public final String a() {
        if (this.c.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.h;
        String strSubstring = str.substring(wi0.Y(str, ':', length, false, 4) + 1, wi0.Y(str, '@', 0, false, 6));
        yn0.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String b() {
        int length = this.a.length() + 3;
        String str = this.h;
        int iY = wi0.Y(str, '/', length, false, 4);
        String strSubstring = str.substring(iY, wn0.e(str, "?#", iY, str.length()));
        yn0.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final ArrayList c() {
        int length = this.a.length() + 3;
        String str = this.h;
        int iY = wi0.Y(str, '/', length, false, 4);
        int iE = wn0.e(str, "?#", iY, str.length());
        ArrayList arrayList = new ArrayList();
        while (iY < iE) {
            int i = iY + 1;
            int iD = wn0.d(str, '/', i, iE);
            String strSubstring = str.substring(i, iD);
            yn0.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList.add(strSubstring);
            iY = iD;
        }
        return arrayList;
    }

    public final String d() {
        if (this.f == null) {
            return null;
        }
        String str = this.h;
        int iY = wi0.Y(str, '?', 0, false, 6) + 1;
        String strSubstring = str.substring(iY, wn0.d(str, '#', iY, str.length()));
        yn0.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String e() {
        if (this.b.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.h;
        String strSubstring = str.substring(length, wn0.e(str, ":@", length, str.length()));
        yn0.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof pr) && yn0.d(((pr) obj).h, this.h);
    }

    public final String f() {
        or orVar;
        try {
            orVar = new or();
            orVar.b(this, "/...");
        } catch (IllegalArgumentException unused) {
            orVar = null;
        }
        yn0.j(orVar);
        orVar.b = vf0.g("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, 251);
        orVar.c = vf0.g("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, 251);
        return orVar.a().h;
    }

    public final URI g() {
        String strSubstring;
        String strReplaceAll;
        or orVar = new or();
        String str = this.a;
        orVar.a = str;
        orVar.b = e();
        orVar.c = a();
        orVar.d = this.d;
        int iO = vf0.o(str);
        int i = this.e;
        if (i == iO) {
            i = -1;
        }
        orVar.e = i;
        ArrayList arrayList = orVar.f;
        arrayList.clear();
        arrayList.addAll(c());
        String strD = d();
        orVar.g = strD != null ? vf0.G(vf0.g(strD, 0, 0, " \"'<>#", true, false, true, false, 211)) : null;
        if (this.g == null) {
            strSubstring = null;
        } else {
            String str2 = this.h;
            strSubstring = str2.substring(wi0.Y(str2, '#', 0, false, 6) + 1);
            yn0.l(strSubstring, "this as java.lang.String).substring(startIndex)");
        }
        orVar.h = strSubstring;
        String str3 = orVar.d;
        if (str3 != null) {
            Pattern patternCompile = Pattern.compile("[\"<>^`{|}]");
            yn0.l(patternCompile, "compile(pattern)");
            strReplaceAll = patternCompile.matcher(str3).replaceAll("");
            yn0.l(strReplaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
        } else {
            strReplaceAll = null;
        }
        orVar.d = strReplaceAll;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.set(i2, vf0.g((String) arrayList.get(i2), 0, 0, "[]", true, true, false, false, 227));
        }
        ArrayList arrayList2 = orVar.g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                String str4 = (String) arrayList2.get(i3);
                arrayList2.set(i3, str4 != null ? vf0.g(str4, 0, 0, "\\^`{|}", true, true, true, false, 195) : null);
            }
        }
        String str5 = orVar.h;
        orVar.h = str5 != null ? vf0.g(str5, 0, 0, " \"#<>\\^`{|}", true, true, false, true, 163) : null;
        String string = orVar.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                Pattern patternCompile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                yn0.l(patternCompile2, "compile(pattern)");
                String strReplaceAll2 = patternCompile2.matcher(string).replaceAll("");
                yn0.l(strReplaceAll2, "nativePattern.matcher(in…).replaceAll(replacement)");
                URI uriCreate = URI.create(strReplaceAll2);
                yn0.l(uriCreate, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public final int hashCode() {
        return this.h.hashCode();
    }

    public final String toString() {
        return this.h;
    }
}
