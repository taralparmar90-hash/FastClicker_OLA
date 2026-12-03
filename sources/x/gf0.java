package x;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class gf0 {
    public mr0 a;
    public ArrayList b;

    public static long a(qg qgVar, long j) {
        mr0 mr0Var = qgVar.d;
        if (mr0Var instanceof cq) {
            return j;
        }
        ArrayList arrayList = qgVar.k;
        int size = arrayList.size();
        long jMin = j;
        for (int i = 0; i < size; i++) {
            og ogVar = (og) arrayList.get(i);
            if (ogVar instanceof qg) {
                qg qgVar2 = (qg) ogVar;
                if (qgVar2.d != mr0Var) {
                    jMin = Math.min(jMin, a(qgVar2, ((long) qgVar2.f) + j));
                }
            }
        }
        if (qgVar != mr0Var.i) {
            return jMin;
        }
        long j2 = mr0Var.j();
        qg qgVar3 = mr0Var.h;
        long j3 = j - j2;
        return Math.min(Math.min(jMin, a(qgVar3, j3)), j3 - ((long) qgVar3.f));
    }

    public static long b(qg qgVar, long j) {
        mr0 mr0Var = qgVar.d;
        if (mr0Var instanceof cq) {
            return j;
        }
        ArrayList arrayList = qgVar.k;
        int size = arrayList.size();
        long jMax = j;
        for (int i = 0; i < size; i++) {
            og ogVar = (og) arrayList.get(i);
            if (ogVar instanceof qg) {
                qg qgVar2 = (qg) ogVar;
                if (qgVar2.d != mr0Var) {
                    jMax = Math.max(jMax, b(qgVar2, ((long) qgVar2.f) + j));
                }
            }
        }
        if (qgVar != mr0Var.h) {
            return jMax;
        }
        long j2 = mr0Var.j();
        qg qgVar3 = mr0Var.i;
        long j3 = j + j2;
        return Math.max(Math.max(jMax, b(qgVar3, j3)), j3 - ((long) qgVar3.f));
    }
}
