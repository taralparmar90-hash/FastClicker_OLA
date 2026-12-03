package x;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketException;

/* JADX INFO: loaded from: classes.dex */
public final class hk {
    public final d90 a;
    public final ek b;
    public final jk c;
    public final ik d;
    public boolean e;
    public boolean f;
    public final g90 g;

    public hk(d90 d90Var, ek ekVar, jk jkVar, ik ikVar) {
        yn0.m(ekVar, "eventListener");
        this.a = d90Var;
        this.b = ekVar;
        this.c = jkVar;
        this.d = ikVar;
        this.g = ikVar.h();
    }

    public final IOException a(boolean z, boolean z2, IOException iOException) {
        if (iOException != null) {
            e(iOException);
        }
        ek ekVar = this.b;
        d90 d90Var = this.a;
        if (z2) {
            if (iOException != null) {
                ekVar.getClass();
                yn0.m(d90Var, "call");
            } else {
                ekVar.getClass();
                yn0.m(d90Var, "call");
            }
        }
        if (z) {
            ekVar.getClass();
            if (iOException != null) {
                yn0.m(d90Var, "call");
            } else {
                yn0.m(d90Var, "call");
            }
        }
        return d90Var.g(this, z2, z, iOException);
    }

    public final f90 b() throws SocketException {
        d90 d90Var = this.a;
        if (!(!d90Var.p)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        d90Var.p = true;
        d90Var.k.j();
        g90 g90VarH = this.d.h();
        g90VarH.getClass();
        Socket socket = g90VarH.d;
        yn0.j(socket);
        z80 z80Var = g90VarH.h;
        yn0.j(z80Var);
        y80 y80Var = g90VarH.i;
        yn0.j(y80Var);
        socket.setSoTimeout(0);
        g90VarH.k();
        return new f90(z80Var, y80Var, this);
    }

    public final pb0 c(ob0 ob0Var) throws IOException {
        ik ikVar = this.d;
        try {
            ob0.a(ob0Var, "Content-Type");
            long jC = ikVar.c(ob0Var);
            return new pb0(jC, new z80(new gk(this, ikVar.d(ob0Var), jC)));
        } catch (IOException e) {
            this.b.getClass();
            yn0.m(this.a, "call");
            e(e);
            throw e;
        }
    }

    public final nb0 d(boolean z) throws IOException {
        try {
            nb0 nb0VarG = this.d.g(z);
            if (nb0VarG != null) {
                nb0VarG.m = this;
            }
            return nb0VarG;
        } catch (IOException e) {
            this.b.getClass();
            yn0.m(this.a, "call");
            e(e);
            throw e;
        }
    }

    public final void e(IOException iOException) {
        int i;
        this.f = true;
        this.c.c(iOException);
        g90 g90VarH = this.d.h();
        d90 d90Var = this.a;
        synchronized (g90VarH) {
            try {
                yn0.m(d90Var, "call");
                if (iOException instanceof qi0) {
                    if (((qi0) iOException).f == bk.REFUSED_STREAM) {
                        int i2 = g90VarH.n + 1;
                        g90VarH.n = i2;
                        if (i2 > 1) {
                            g90VarH.j = true;
                            g90VarH.l++;
                        }
                    } else if (((qi0) iOException).f != bk.CANCEL || !d90Var.u) {
                        g90VarH.j = true;
                        i = g90VarH.l;
                        g90VarH.l = i + 1;
                    }
                } else if (g90VarH.g == null || (iOException instanceof yc)) {
                    g90VarH.j = true;
                    if (g90VarH.m == 0) {
                        g90.d(d90Var.f, g90VarH.b, iOException);
                        i = g90VarH.l;
                        g90VarH.l = i + 1;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
