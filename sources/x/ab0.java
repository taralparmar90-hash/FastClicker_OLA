package x;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ab0 {
    public pr a;
    public LinkedHashMap d = new LinkedHashMap();
    public String b = "GET";
    public yp c = new yp();

    public final v4 a() {
        Map mapUnmodifiableMap;
        pr prVar = this.a;
        if (prVar == null) {
            throw new IllegalStateException("url == null".toString());
        }
        String str = this.b;
        zp zpVarB = this.c.b();
        LinkedHashMap linkedHashMap = this.d;
        byte[] bArr = wn0.a;
        yn0.m(linkedHashMap, "<this>");
        if (linkedHashMap.isEmpty()) {
            mapUnmodifiableMap = rj.f;
        } else {
            mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
            yn0.l(mapUnmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
        }
        return new v4(prVar, str, zpVarB, null, mapUnmodifiableMap);
    }

    public final void b(String str, String str2) {
        yn0.m(str, "name");
        yn0.m(str2, "value");
        yp ypVar = this.c;
        ypVar.getClass();
        vf0.i(str);
        vf0.k(str2, str);
        ypVar.c(str);
        ypVar.a(str, str2);
    }

    public final void c(String str, o6 o6Var) {
        if (str.length() <= 0) {
            throw new IllegalArgumentException("method.isEmpty() == true".toString());
        }
        if (!(!(yn0.d(str, "POST") || yn0.d(str, "PUT") || yn0.d(str, "PATCH") || yn0.d(str, "PROPPATCH") || yn0.d(str, "REPORT")))) {
            throw new IllegalArgumentException(th0.i("method ", str, " must have a request body.").toString());
        }
        this.b = str;
    }

    public final void d(String str) {
        String strSubstring;
        String str2;
        yn0.m(str, "url");
        if (!wi0.k0(str, "ws:", true)) {
            if (wi0.k0(str, "wss:", true)) {
                strSubstring = str.substring(4);
                yn0.l(strSubstring, "this as java.lang.String).substring(startIndex)");
                str2 = "https:";
            }
            char[] cArr = pr.j;
            yn0.m(str, "<this>");
            or orVar = new or();
            orVar.b(null, str);
            this.a = orVar.a();
        }
        strSubstring = str.substring(3);
        yn0.l(strSubstring, "this as java.lang.String).substring(startIndex)");
        str2 = "http:";
        str = str2.concat(strSubstring);
        char[] cArr2 = pr.j;
        yn0.m(str, "<this>");
        or orVar2 = new or();
        orVar2.b(null, str);
        this.a = orVar2.a();
    }
}
