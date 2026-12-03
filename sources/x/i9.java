package x;

/* JADX INFO: loaded from: classes.dex */
public final class i9 implements ks {
    public final ke a;

    public i9(ke keVar) {
        yn0.m(keVar, "cookieJar");
        this.a = keVar;
    }

    @Override // x.ks
    public final ob0 a(i90 i90Var) {
        qb0 qb0Var;
        v4 v4Var = i90Var.e;
        ab0 ab0VarE = v4Var.e();
        Object obj = v4Var.e;
        boolean z = false;
        Object obj2 = v4Var.d;
        String strA = ((zp) obj2).a("Host");
        Object obj3 = v4Var.b;
        if (strA == null) {
            ab0VarE.b("Host", wn0.u((pr) obj3, false));
        }
        if (((zp) obj2).a("Connection") == null) {
            ab0VarE.b("Connection", "Keep-Alive");
        }
        if (((zp) obj2).a("Accept-Encoding") == null && ((zp) obj2).a("Range") == null) {
            ab0VarE.b("Accept-Encoding", "gzip");
            z = true;
        }
        pr prVar = (pr) obj3;
        ke keVar = this.a;
        ((ek) keVar).getClass();
        yn0.m(prVar, "url");
        if (((zp) obj2).a("User-Agent") == null) {
            ab0VarE.b("User-Agent", "okhttp/4.12.0");
        }
        ob0 ob0VarB = i90Var.b(ab0VarE.a());
        zp zpVar = ob0VarB.k;
        nr.b(keVar, prVar, zpVar);
        nb0 nb0VarN = ob0VarB.n();
        nb0VarN.a = v4Var;
        if (z && wi0.V("gzip", ob0.a(ob0VarB, "Content-Encoding")) && nr.a(ob0VarB) && (qb0Var = ob0VarB.l) != null) {
            tp tpVar = new tp(((pb0) qb0Var).g);
            yp ypVarC = zpVar.c();
            ypVarC.c("Content-Encoding");
            ypVarC.c("Content-Length");
            nb0VarN.f = ypVarC.b().c();
            ob0.a(ob0VarB, "Content-Type");
            nb0VarN.g = new pb0(-1L, new z80(tpVar));
        }
        return nb0VarN.a();
    }
}
