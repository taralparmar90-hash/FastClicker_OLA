package x;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class fr implements ik {
    public static final List g = wn0.k("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    public static final List h = wn0.k("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    public final g90 a;
    public final i90 b;
    public final er c;
    public volatile lr d;
    public final e70 e;
    public volatile boolean f;

    public fr(u00 u00Var, g90 g90Var, i90 i90Var, er erVar) {
        yn0.m(g90Var, "connection");
        this.a = g90Var;
        this.b = i90Var;
        this.c = erVar;
        e70 e70Var = e70.k;
        this.e = u00Var.f48x.contains(e70Var) ? e70Var : e70.j;
    }

    @Override // x.ik
    public final mh0 a(v4 v4Var, long j) {
        lr lrVar = this.d;
        yn0.j(lrVar);
        return lrVar.f();
    }

    @Override // x.ik
    public final void b(v4 v4Var) throws IOException {
        int i;
        lr lrVar;
        if (this.d != null) {
            return;
        }
        Object obj = v4Var.e;
        zp zpVar = (zp) v4Var.d;
        ArrayList arrayList = new ArrayList(zpVar.size() + 4);
        arrayList.add(new wp(wp.f, (String) v4Var.c));
        p9 p9Var = wp.g;
        pr prVar = (pr) v4Var.b;
        yn0.m(prVar, "url");
        String strB = prVar.b();
        String strD = prVar.d();
        if (strD != null) {
            strB = strB + '?' + strD;
        }
        arrayList.add(new wp(p9Var, strB));
        String strA = ((zp) v4Var.d).a("Host");
        if (strA != null) {
            arrayList.add(new wp(wp.i, strA));
        }
        arrayList.add(new wp(wp.h, prVar.a));
        int size = zpVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            String strB2 = zpVar.b(i2);
            Locale locale = Locale.US;
            yn0.l(locale, "US");
            String lowerCase = strB2.toLowerCase(locale);
            yn0.l(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (!g.contains(lowerCase) || (yn0.d(lowerCase, "te") && yn0.d(zpVar.d(i2), "trailers"))) {
                arrayList.add(new wp(lowerCase, zpVar.d(i2)));
            }
        }
        er erVar = this.c;
        erVar.getClass();
        boolean z = !false;
        synchronized (erVar.D) {
            synchronized (erVar) {
                try {
                    if (erVar.k > 1073741823) {
                        erVar.D(bk.REFUSED_STREAM);
                    }
                    if (erVar.l) {
                        throw new yc();
                    }
                    i = erVar.k;
                    erVar.k = i + 2;
                    lrVar = new lr(i, erVar, z, false, null);
                    if (lrVar.h()) {
                        erVar.h.put(Integer.valueOf(i), lrVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            mr mrVar = erVar.D;
            synchronized (mrVar) {
                if (mrVar.j) {
                    throw new IOException("closed");
                }
                mrVar.k.d(arrayList);
                long j = mrVar.h.g;
                long jMin = Math.min(mrVar.i, j);
                int i3 = j == jMin ? 4 : 0;
                if (z) {
                    i3 |= 1;
                }
                mrVar.p(i, (int) jMin, 1, i3);
                mrVar.f.o(mrVar.h, jMin);
                if (j > jMin) {
                    mrVar.G(i, j - jMin);
                }
            }
        }
        erVar.D.flush();
        this.d = lrVar;
        if (this.f) {
            lr lrVar2 = this.d;
            yn0.j(lrVar2);
            lrVar2.e(bk.CANCEL);
            throw new IOException("Canceled");
        }
        lr lrVar3 = this.d;
        yn0.j(lrVar3);
        kr krVar = lrVar3.k;
        long j2 = this.b.g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        krVar.g(j2, timeUnit);
        lr lrVar4 = this.d;
        yn0.j(lrVar4);
        lrVar4.l.g(this.b.h, timeUnit);
    }

    @Override // x.ik
    public final long c(ob0 ob0Var) {
        if (nr.a(ob0Var)) {
            return wn0.j(ob0Var);
        }
        return 0L;
    }

    @Override // x.ik
    public final void cancel() {
        this.f = true;
        lr lrVar = this.d;
        if (lrVar != null) {
            lrVar.e(bk.CANCEL);
        }
    }

    @Override // x.ik
    public final vh0 d(ob0 ob0Var) {
        lr lrVar = this.d;
        yn0.j(lrVar);
        return lrVar.i;
    }

    @Override // x.ik
    public final void e() {
        lr lrVar = this.d;
        yn0.j(lrVar);
        lrVar.f().close();
    }

    @Override // x.ik
    public final void f() {
        this.c.flush();
    }

    @Override // x.ik
    public final nb0 g(boolean z) throws IOException {
        zp zpVar;
        lr lrVar = this.d;
        if (lrVar == null) {
            throw new IOException("stream wasn't created");
        }
        synchronized (lrVar) {
            lrVar.k.i();
            while (lrVar.g.isEmpty() && lrVar.m == null) {
                try {
                    lrVar.k();
                } catch (Throwable th) {
                    lrVar.k.m();
                    throw th;
                }
            }
            lrVar.k.m();
            if (!(!lrVar.g.isEmpty())) {
                IOException iOException = lrVar.n;
                if (iOException != null) {
                    throw iOException;
                }
                bk bkVar = lrVar.m;
                yn0.j(bkVar);
                throw new qi0(bkVar);
            }
            Object objRemoveFirst = lrVar.g.removeFirst();
            yn0.l(objRemoveFirst, "headersQueue.removeFirst()");
            zpVar = (zp) objRemoveFirst;
        }
        e70 e70Var = this.e;
        yn0.m(e70Var, "protocol");
        ArrayList arrayList = new ArrayList(20);
        int size = zpVar.size();
        pi0 pi0VarM = null;
        for (int i = 0; i < size; i++) {
            String strB = zpVar.b(i);
            String strD = zpVar.d(i);
            if (yn0.d(strB, ":status")) {
                pi0VarM = d70.m("HTTP/1.1 " + strD);
            } else if (!h.contains(strB)) {
                yn0.m(strB, "name");
                yn0.m(strD, "value");
                arrayList.add(strB);
                arrayList.add(wi0.o0(strD).toString());
            }
        }
        if (pi0VarM == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        nb0 nb0Var = new nb0();
        nb0Var.b = e70Var;
        nb0Var.c = pi0VarM.b;
        String str = pi0VarM.c;
        yn0.m(str, "message");
        nb0Var.d = str;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        yp ypVar = new yp();
        ArrayList arrayList2 = ypVar.a;
        yn0.m(arrayList2, "<this>");
        yn0.m(strArr, "elements");
        List listAsList = Arrays.asList(strArr);
        yn0.l(listAsList, "asList(this)");
        arrayList2.addAll(listAsList);
        nb0Var.f = ypVar;
        if (z && nb0Var.c == 100) {
            return null;
        }
        return nb0Var;
    }

    @Override // x.ik
    public final g90 h() {
        return this.a;
    }
}
