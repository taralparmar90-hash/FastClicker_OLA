package x;

import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;

/* JADX INFO: loaded from: classes.dex */
public final class qq implements ik {
    public final u00 a;
    public final g90 b;
    public final m9 c;
    public final l9 d;
    public int e;
    public final aq f;
    public zp g;

    public qq(u00 u00Var, g90 g90Var, m9 m9Var, l9 l9Var) {
        yn0.m(g90Var, "connection");
        this.a = u00Var;
        this.b = g90Var;
        this.c = m9Var;
        this.d = l9Var;
        this.f = new aq(m9Var);
    }

    @Override // x.ik
    public final mh0 a(v4 v4Var, long j) {
        Object obj = v4Var.e;
        if (wi0.V("chunked", ((zp) v4Var.d).a("Transfer-Encoding"))) {
            if (this.e == 1) {
                this.e = 2;
                return new lq(this);
            }
            throw new IllegalStateException(("state: " + this.e).toString());
        }
        if (j == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.e == 1) {
            this.e = 2;
            return new oq(this);
        }
        throw new IllegalStateException(("state: " + this.e).toString());
    }

    @Override // x.ik
    public final void b(v4 v4Var) {
        Proxy.Type type = this.b.b.b.type();
        yn0.l(type, "connection.route().proxy.type()");
        StringBuilder sb = new StringBuilder();
        sb.append((String) v4Var.c);
        sb.append(' ');
        Object obj = v4Var.b;
        if (((pr) obj).i || type != Proxy.Type.HTTP) {
            pr prVar = (pr) obj;
            yn0.m(prVar, "url");
            String strB = prVar.b();
            String strD = prVar.d();
            if (strD != null) {
                strB = strB + '?' + strD;
            }
            sb.append(strB);
        } else {
            sb.append((pr) obj);
        }
        sb.append(" HTTP/1.1");
        String string = sb.toString();
        yn0.l(string, "StringBuilder().apply(builderAction).toString()");
        j((zp) v4Var.d, string);
    }

    @Override // x.ik
    public final long c(ob0 ob0Var) {
        if (!nr.a(ob0Var)) {
            return 0L;
        }
        if (wi0.V("chunked", ob0.a(ob0Var, "Transfer-Encoding"))) {
            return -1L;
        }
        return wn0.j(ob0Var);
    }

    @Override // x.ik
    public final void cancel() {
        Socket socket = this.b.c;
        if (socket != null) {
            wn0.c(socket);
        }
    }

    @Override // x.ik
    public final vh0 d(ob0 ob0Var) {
        if (!nr.a(ob0Var)) {
            return i(0L);
        }
        if (wi0.V("chunked", ob0.a(ob0Var, "Transfer-Encoding"))) {
            pr prVar = (pr) ob0Var.f.b;
            if (this.e == 4) {
                this.e = 5;
                return new mq(this, prVar);
            }
            throw new IllegalStateException(("state: " + this.e).toString());
        }
        long j = wn0.j(ob0Var);
        if (j != -1) {
            return i(j);
        }
        if (this.e == 4) {
            this.e = 5;
            this.b.k();
            return new pq(this);
        }
        throw new IllegalStateException(("state: " + this.e).toString());
    }

    @Override // x.ik
    public final void e() {
        this.d.flush();
    }

    @Override // x.ik
    public final void f() {
        this.d.flush();
    }

    @Override // x.ik
    public final nb0 g(boolean z) {
        aq aqVar = this.f;
        int i = this.e;
        if (i != 1 && i != 2 && i != 3) {
            throw new IllegalStateException(("state: " + this.e).toString());
        }
        try {
            String strJ = aqVar.a.j(aqVar.b);
            aqVar.b -= (long) strJ.length();
            pi0 pi0VarM = d70.m(strJ);
            int i2 = pi0VarM.b;
            nb0 nb0Var = new nb0();
            e70 e70Var = pi0VarM.a;
            yn0.m(e70Var, "protocol");
            nb0Var.b = e70Var;
            nb0Var.c = i2;
            String str = pi0VarM.c;
            yn0.m(str, "message");
            nb0Var.d = str;
            nb0Var.f = aqVar.a().c();
            if (z && i2 == 100) {
                return null;
            }
            if (i2 != 100 && (102 > i2 || i2 >= 200)) {
                this.e = 4;
                return nb0Var;
            }
            this.e = 3;
            return nb0Var;
        } catch (EOFException e) {
            throw new IOException(th0.q("unexpected end of stream on ", this.b.b.a.i.f()), e);
        }
    }

    @Override // x.ik
    public final g90 h() {
        return this.b;
    }

    public final nq i(long j) {
        if (this.e == 4) {
            this.e = 5;
            return new nq(this, j);
        }
        throw new IllegalStateException(("state: " + this.e).toString());
    }

    public final void j(zp zpVar, String str) {
        yn0.m(zpVar, "headers");
        yn0.m(str, "requestLine");
        if (this.e != 0) {
            throw new IllegalStateException(("state: " + this.e).toString());
        }
        l9 l9Var = this.d;
        l9Var.v(str).v("\r\n");
        int size = zpVar.size();
        for (int i = 0; i < size; i++) {
            l9Var.v(zpVar.b(i)).v(": ").v(zpVar.d(i)).v("\r\n");
        }
        l9Var.v("\r\n");
        this.e = 1;
    }
}
