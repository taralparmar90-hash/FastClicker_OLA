package x;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class jq {
    public static final wp[] a;
    public static final Map b;

    static {
        wp wpVar = new wp(wp.i, "");
        p9 p9Var = wp.f;
        wp wpVar2 = new wp(p9Var, "GET");
        wp wpVar3 = new wp(p9Var, "POST");
        p9 p9Var2 = wp.g;
        wp wpVar4 = new wp(p9Var2, "/");
        wp wpVar5 = new wp(p9Var2, "/index.html");
        p9 p9Var3 = wp.h;
        wp wpVar6 = new wp(p9Var3, "http");
        wp wpVar7 = new wp(p9Var3, "https");
        p9 p9Var4 = wp.e;
        wp[] wpVarArr = {wpVar, wpVar2, wpVar3, wpVar4, wpVar5, wpVar6, wpVar7, new wp(p9Var4, "200"), new wp(p9Var4, "204"), new wp(p9Var4, "206"), new wp(p9Var4, "304"), new wp(p9Var4, "400"), new wp(p9Var4, "404"), new wp(p9Var4, "500"), new wp("accept-charset", ""), new wp("accept-encoding", "gzip, deflate"), new wp("accept-language", ""), new wp("accept-ranges", ""), new wp("accept", ""), new wp("access-control-allow-origin", ""), new wp("age", ""), new wp("allow", ""), new wp("authorization", ""), new wp("cache-control", ""), new wp("content-disposition", ""), new wp("content-encoding", ""), new wp("content-language", ""), new wp("content-length", ""), new wp("content-location", ""), new wp("content-range", ""), new wp("content-type", ""), new wp("cookie", ""), new wp("date", ""), new wp("etag", ""), new wp("expect", ""), new wp("expires", ""), new wp("from", ""), new wp("host", ""), new wp("if-match", ""), new wp("if-modified-since", ""), new wp("if-none-match", ""), new wp("if-range", ""), new wp("if-unmodified-since", ""), new wp("last-modified", ""), new wp("link", ""), new wp("location", ""), new wp("max-forwards", ""), new wp("proxy-authenticate", ""), new wp("proxy-authorization", ""), new wp("range", ""), new wp("referer", ""), new wp("refresh", ""), new wp("retry-after", ""), new wp("server", ""), new wp("set-cookie", ""), new wp("strict-transport-security", ""), new wp("transfer-encoding", ""), new wp("user-agent", ""), new wp("vary", ""), new wp("via", ""), new wp("www-authenticate", "")};
        a = wpVarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i = 0; i < 61; i++) {
            if (!linkedHashMap.containsKey(wpVarArr[i].a)) {
                linkedHashMap.put(wpVarArr[i].a, Integer.valueOf(i));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        yn0.l(mapUnmodifiableMap, "unmodifiableMap(result)");
        b = mapUnmodifiableMap;
    }

    public static void a(p9 p9Var) {
        yn0.m(p9Var, "name");
        int iC = p9Var.c();
        for (int i = 0; i < iC; i++) {
            byte bF = p9Var.f(i);
            if (65 <= bF && bF < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(p9Var.j()));
            }
        }
    }
}
