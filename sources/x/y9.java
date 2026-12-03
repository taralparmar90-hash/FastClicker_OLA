package x;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.ProtocolException;

/* JADX INFO: loaded from: classes.dex */
public final class y9 implements ks {
    public final boolean a;

    public y9(boolean z) {
        this.a = z;
    }

    @Override // x.ks
    public final ob0 a(i90 i90Var) throws IllegalAccessException, IOException, InvocationTargetException {
        IOException iOException;
        IOException iOException2;
        ob0 ob0VarA;
        hk hkVar = i90Var.d;
        yn0.j(hkVar);
        ik ikVar = hkVar.d;
        ek ekVar = hkVar.b;
        d90 d90Var = hkVar.a;
        g90 g90Var = hkVar.g;
        v4 v4Var = i90Var.e;
        Object obj = v4Var.e;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                ekVar.getClass();
                yn0.m(d90Var, "call");
                ikVar.b(v4Var);
                va0.f0((String) v4Var.c);
                d90Var.g(hkVar, true, false, null);
                try {
                    ikVar.e();
                    iOException = null;
                    try {
                        nb0 nb0VarD = hkVar.d(false);
                        yn0.j(nb0VarD);
                        ekVar.getClass();
                        yn0.m(d90Var, "call");
                        nb0VarD.a = v4Var;
                        nb0VarD.e = g90Var.e;
                        nb0VarD.k = jCurrentTimeMillis;
                        iOException2 = iOException;
                        try {
                            nb0VarD.l = System.currentTimeMillis();
                            ob0 ob0VarA2 = nb0VarD.a();
                            int i = ob0VarA2.i;
                            if (i == 100 || (102 <= i && i < 200)) {
                                nb0 nb0VarD2 = hkVar.d(false);
                                yn0.j(nb0VarD2);
                                nb0VarD2.a = v4Var;
                                nb0VarD2.e = g90Var.e;
                                nb0VarD2.k = jCurrentTimeMillis;
                                nb0VarD2.l = System.currentTimeMillis();
                                ob0VarA2 = nb0VarD2.a();
                                i = ob0VarA2.i;
                            }
                            ekVar.getClass();
                            yn0.m(d90Var, "call");
                            try {
                                if (this.a && i == 101) {
                                    nb0 nb0VarN = ob0VarA2.n();
                                    nb0VarN.g = wn0.c;
                                    ob0VarA = nb0VarN.a();
                                } else {
                                    nb0 nb0VarN2 = ob0VarA2.n();
                                    nb0VarN2.g = hkVar.c(ob0VarA2);
                                    ob0VarA = nb0VarN2.a();
                                }
                                if (wi0.V("close", ((zp) ob0VarA.f.d).a("Connection")) || wi0.V("close", ob0.a(ob0VarA, "Connection"))) {
                                    ikVar.h().k();
                                }
                                if (i == 204 || i == 205) {
                                    qb0 qb0Var = ob0VarA.l;
                                    if ((qb0Var != null ? ((pb0) qb0Var).f : -1L) > 0) {
                                        StringBuilder sb = new StringBuilder("HTTP ");
                                        sb.append(i);
                                        sb.append(" had non-zero Content-Length: ");
                                        qb0 qb0Var2 = ob0VarA.l;
                                        sb.append(qb0Var2 != null ? Long.valueOf(((pb0) qb0Var2).f) : null);
                                        throw new ProtocolException(sb.toString());
                                    }
                                }
                                return ob0VarA;
                            } catch (IOException e) {
                                e = e;
                                if (iOException2 == null) {
                                    throw e;
                                }
                                IOException iOException3 = iOException2;
                                yn0.b(iOException3, e);
                                throw iOException3;
                            }
                        } catch (IOException e2) {
                            e = e2;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        iOException2 = iOException;
                    }
                } catch (IOException e4) {
                    hkVar.e(e4);
                    throw e4;
                }
            } catch (IOException e5) {
                ekVar.getClass();
                yn0.m(d90Var, "call");
                hkVar.e(e5);
                throw e5;
            }
        } catch (IOException e6) {
            if (e6 instanceof yc) {
                throw e6;
            }
            if (!hkVar.f) {
                throw e6;
            }
            iOException = e6;
        }
    }
}
