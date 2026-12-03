package x;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class r9 implements ks {
    public static final /* synthetic */ int a = 0;

    @Override // x.ks
    public final ob0 a(i90 i90Var) {
        String str;
        zp zpVar;
        String str2;
        System.currentTimeMillis();
        v4 v4Var = i90Var.e;
        yn0.m(v4Var, "request");
        s9 s9Var = new s9(v4Var, null);
        q9 q9VarC = (q9) v4Var.g;
        if (q9VarC == null) {
            int i = q9.n;
            q9VarC = vf0.C((zp) v4Var.d);
            v4Var.g = q9VarC;
        }
        if (q9VarC.j) {
            s9Var = new s9(null, null);
        }
        d90 d90Var = i90Var.a;
        d90 d90Var2 = d90Var instanceof d90 ? d90Var : null;
        if (d90Var2 != null) {
            ek ekVar = d90Var2.j;
        }
        v4 v4Var2 = s9Var.a;
        ob0 ob0Var = s9Var.b;
        if (v4Var2 == null && ob0Var == null) {
            nb0 nb0Var = new nb0();
            nb0Var.a = v4Var;
            nb0Var.b = e70.h;
            nb0Var.c = 504;
            nb0Var.d = "Unsatisfiable Request (only-if-cached)";
            nb0Var.g = wn0.c;
            nb0Var.k = -1L;
            nb0Var.l = System.currentTimeMillis();
            ob0 ob0VarA = nb0Var.a();
            yn0.m(d90Var, "call");
            return ob0VarA;
        }
        if (v4Var2 == null) {
            yn0.j(ob0Var);
            nb0 nb0VarN = ob0Var.n();
            ob0 ob0VarC = d70.c(ob0Var);
            nb0.b("cacheResponse", ob0VarC);
            nb0VarN.i = ob0VarC;
            ob0 ob0VarA2 = nb0VarN.a();
            yn0.m(d90Var, "call");
            return ob0VarA2;
        }
        if (ob0Var != null) {
            yn0.m(d90Var, "call");
        }
        ob0 ob0VarB = i90Var.b(v4Var2);
        String str3 = "networkResponse";
        if (ob0Var == null) {
            str = "networkResponse";
        } else {
            if (ob0VarB.i == 304) {
                nb0 nb0VarN2 = ob0Var.n();
                ArrayList arrayList = new ArrayList(20);
                zp zpVar2 = ob0Var.k;
                int size = zpVar2.size();
                int i2 = 0;
                while (true) {
                    zpVar = ob0VarB.k;
                    if (i2 >= size) {
                        break;
                    }
                    String strB = zpVar2.b(i2);
                    int i3 = size;
                    String strD = zpVar2.d(i2);
                    zp zpVar3 = zpVar2;
                    if (wi0.V("Warning", strB)) {
                        str2 = str3;
                        if (wi0.k0(strD, "1", false)) {
                        }
                        i2++;
                        size = i3;
                        zpVar2 = zpVar3;
                        str3 = str2;
                    } else {
                        str2 = str3;
                    }
                    if (wi0.V("Content-Length", strB) || wi0.V("Content-Encoding", strB) || wi0.V("Content-Type", strB) || !d70.j(strB) || zpVar.a(strB) == null) {
                        yn0.m(strB, "name");
                        yn0.m(strD, "value");
                        arrayList.add(strB);
                        arrayList.add(wi0.o0(strD).toString());
                    }
                    i2++;
                    size = i3;
                    zpVar2 = zpVar3;
                    str3 = str2;
                }
                String str4 = str3;
                int size2 = zpVar.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    String strB2 = zpVar.b(i4);
                    if (!wi0.V("Content-Length", strB2) && !wi0.V("Content-Encoding", strB2) && !wi0.V("Content-Type", strB2) && d70.j(strB2)) {
                        String strD2 = zpVar.d(i4);
                        yn0.m(strB2, "name");
                        yn0.m(strD2, "value");
                        arrayList.add(strB2);
                        arrayList.add(wi0.o0(strD2).toString());
                    }
                }
                nb0VarN2.f = new zp((String[]) arrayList.toArray(new String[0])).c();
                nb0VarN2.k = ob0VarB.p;
                nb0VarN2.l = ob0VarB.q;
                ob0 ob0VarC2 = d70.c(ob0Var);
                nb0.b("cacheResponse", ob0VarC2);
                nb0VarN2.i = ob0VarC2;
                ob0 ob0VarC3 = d70.c(ob0VarB);
                nb0.b(str4, ob0VarC3);
                nb0VarN2.h = ob0VarC3;
                nb0VarN2.a();
                qb0 qb0Var = ob0VarB.l;
                yn0.j(qb0Var);
                qb0Var.close();
                yn0.j(null);
                throw null;
            }
            str = "networkResponse";
            qb0 qb0Var2 = ob0Var.l;
            if (qb0Var2 != null) {
                wn0.b(qb0Var2);
            }
        }
        nb0 nb0VarN3 = ob0VarB.n();
        ob0 ob0VarC4 = d70.c(ob0Var);
        nb0.b("cacheResponse", ob0VarC4);
        nb0VarN3.i = ob0VarC4;
        ob0 ob0VarC5 = d70.c(ob0VarB);
        nb0.b(str, ob0VarC5);
        nb0VarN3.h = ob0VarC5;
        return nb0VarN3.a();
    }
}
