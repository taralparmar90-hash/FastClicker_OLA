package x;

/* JADX INFO: loaded from: classes.dex */
public final class sp extends mr0 {
    @Override // x.og
    public final void a(og ogVar) {
        qg qgVar = this.h;
        if (qgVar.c && !qgVar.j) {
            qgVar.d((int) ((((qg) qgVar.l.get(0)).g * ((rp) this.b).q0) + 0.5f));
        }
    }

    @Override // x.mr0
    public final void d() {
        mr0 mr0Var;
        xd xdVar = this.b;
        rp rpVar = (rp) xdVar;
        int i = rpVar.r0;
        int i2 = rpVar.s0;
        int i3 = rpVar.u0;
        qg qgVar = this.h;
        if (i3 == 1) {
            if (i != -1) {
                qgVar.l.add(xdVar.T.d.h);
                this.b.T.d.h.k.add(qgVar);
                qgVar.f = i;
            } else if (i2 != -1) {
                qgVar.l.add(xdVar.T.d.i);
                this.b.T.d.i.k.add(qgVar);
                qgVar.f = -i2;
            } else {
                qgVar.b = true;
                qgVar.l.add(xdVar.T.d.i);
                this.b.T.d.i.k.add(qgVar);
            }
            m(this.b.d.h);
            mr0Var = this.b.d;
        } else {
            if (i != -1) {
                qgVar.l.add(xdVar.T.e.h);
                this.b.T.e.h.k.add(qgVar);
                qgVar.f = i;
            } else if (i2 != -1) {
                qgVar.l.add(xdVar.T.e.i);
                this.b.T.e.i.k.add(qgVar);
                qgVar.f = -i2;
            } else {
                qgVar.b = true;
                qgVar.l.add(xdVar.T.e.i);
                this.b.T.e.i.k.add(qgVar);
            }
            m(this.b.e.h);
            mr0Var = this.b.e;
        }
        m(mr0Var.i);
    }

    @Override // x.mr0
    public final void e() {
        xd xdVar = this.b;
        int i = ((rp) xdVar).u0;
        qg qgVar = this.h;
        if (i == 1) {
            xdVar.Y = qgVar.g;
        } else {
            xdVar.Z = qgVar.g;
        }
    }

    @Override // x.mr0
    public final void f() {
        this.h.c();
    }

    @Override // x.mr0
    public final boolean k() {
        return false;
    }

    public final void m(qg qgVar) {
        qg qgVar2 = this.h;
        qgVar2.k.add(qgVar);
        qgVar.l.add(qgVar2);
    }
}
