package x;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class cq extends mr0 {
    @Override // x.og
    public final void a(og ogVar) {
        f8 f8Var = (f8) this.b;
        int i = f8Var.s0;
        qg qgVar = this.h;
        Iterator it = qgVar.l.iterator();
        int i2 = 0;
        int i3 = -1;
        while (it.hasNext()) {
            int i4 = ((qg) it.next()).g;
            if (i3 == -1 || i4 < i3) {
                i3 = i4;
            }
            if (i2 < i4) {
                i2 = i4;
            }
        }
        if (i == 0 || i == 2) {
            qgVar.d(i3 + f8Var.u0);
        } else {
            qgVar.d(i2 + f8Var.u0);
        }
    }

    @Override // x.mr0
    public final void d() {
        mr0 mr0Var;
        xd xdVar = this.b;
        if (xdVar instanceof f8) {
            qg qgVar = this.h;
            qgVar.b = true;
            f8 f8Var = (f8) xdVar;
            int i = f8Var.s0;
            boolean z = f8Var.t0;
            int i2 = 0;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        qgVar.e = 6;
                        while (i2 < f8Var.r0) {
                            xd xdVar2 = f8Var.q0[i2];
                            if (z || xdVar2.g0 != 8) {
                                qg qgVar2 = xdVar2.e.h;
                                qgVar2.k.add(qgVar);
                                qgVar.l.add(qgVar2);
                            }
                            i2++;
                        }
                    } else {
                        if (i != 3) {
                            return;
                        }
                        qgVar.e = 7;
                        while (i2 < f8Var.r0) {
                            xd xdVar3 = f8Var.q0[i2];
                            if (z || xdVar3.g0 != 8) {
                                qg qgVar3 = xdVar3.e.i;
                                qgVar3.k.add(qgVar);
                                qgVar.l.add(qgVar3);
                            }
                            i2++;
                        }
                    }
                    m(this.b.e.h);
                    mr0Var = this.b.e;
                } else {
                    qgVar.e = 5;
                    while (i2 < f8Var.r0) {
                        xd xdVar4 = f8Var.q0[i2];
                        if (z || xdVar4.g0 != 8) {
                            qg qgVar4 = xdVar4.d.i;
                            qgVar4.k.add(qgVar);
                            qgVar.l.add(qgVar4);
                        }
                        i2++;
                    }
                }
                m(mr0Var.i);
            }
            qgVar.e = 4;
            while (i2 < f8Var.r0) {
                xd xdVar5 = f8Var.q0[i2];
                if (z || xdVar5.g0 != 8) {
                    qg qgVar5 = xdVar5.d.h;
                    qgVar5.k.add(qgVar);
                    qgVar.l.add(qgVar5);
                }
                i2++;
            }
            m(this.b.d.h);
            mr0Var = this.b.d;
            m(mr0Var.i);
        }
    }

    @Override // x.mr0
    public final void e() {
        xd xdVar = this.b;
        if (xdVar instanceof f8) {
            int i = ((f8) xdVar).s0;
            qg qgVar = this.h;
            if (i == 0 || i == 1) {
                xdVar.Y = qgVar.g;
            } else {
                xdVar.Z = qgVar.g;
            }
        }
    }

    @Override // x.mr0
    public final void f() {
        this.c = null;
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
