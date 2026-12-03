package x;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class rp extends xd {
    public float q0 = -1.0f;
    public int r0 = -1;
    public int s0 = -1;
    public hd t0 = this.J;
    public int u0 = 0;
    public boolean v0;

    public rp() {
        this.R.clear();
        this.R.add(this.t0);
        int length = this.Q.length;
        for (int i = 0; i < length; i++) {
            this.Q[i] = this.t0;
        }
    }

    @Override // x.xd
    public final boolean B() {
        return this.v0;
    }

    @Override // x.xd
    public final boolean C() {
        return this.v0;
    }

    @Override // x.xd
    public final void R(st stVar, boolean z) {
        if (this.T == null) {
            return;
        }
        hd hdVar = this.t0;
        stVar.getClass();
        int iN = st.n(hdVar);
        if (this.u0 == 1) {
            this.Y = iN;
            this.Z = 0;
            M(this.T.l());
            P(0);
            return;
        }
        this.Y = 0;
        this.Z = iN;
        P(this.T.r());
        M(0);
    }

    public final void S(int i) {
        this.t0.l(i);
        this.v0 = true;
    }

    public final void T(int i) {
        if (this.u0 == i) {
            return;
        }
        this.u0 = i;
        ArrayList arrayList = this.R;
        arrayList.clear();
        this.t0 = this.u0 == 1 ? this.I : this.J;
        arrayList.add(this.t0);
        hd[] hdVarArr = this.Q;
        int length = hdVarArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            hdVarArr[i2] = this.t0;
        }
    }

    @Override // x.xd
    public final void c(st stVar, boolean z) {
        uh0 uh0VarK;
        uh0 uh0VarK2;
        uh0 uh0VarK3;
        yd ydVar = (yd) this.T;
        if (ydVar == null) {
            return;
        }
        Object objJ = ydVar.j(2);
        Object objJ2 = ydVar.j(4);
        xd xdVar = this.T;
        boolean z2 = xdVar != null && xdVar.p0[0] == 2;
        if (this.u0 == 0) {
            objJ = ydVar.j(3);
            objJ2 = ydVar.j(5);
            xd xdVar2 = this.T;
            z2 = xdVar2 != null && xdVar2.p0[1] == 2;
        }
        if (this.v0) {
            hd hdVar = this.t0;
            if (hdVar.c) {
                uh0 uh0VarK4 = stVar.k(hdVar);
                stVar.d(uh0VarK4, this.t0.d());
                if (this.r0 != -1) {
                    if (z2) {
                        uh0VarK3 = stVar.k(objJ2);
                        stVar.f(uh0VarK3, uh0VarK4, 0, 5);
                    }
                } else if (this.s0 != -1 && z2) {
                    uh0VarK3 = stVar.k(objJ2);
                    stVar.f(uh0VarK4, stVar.k(objJ), 0, 5);
                    stVar.f(uh0VarK3, uh0VarK4, 0, 5);
                }
                this.v0 = false;
                return;
            }
        }
        if (this.r0 != -1) {
            uh0VarK = stVar.k(this.t0);
            stVar.e(uh0VarK, stVar.k(objJ), this.r0, 8);
            if (!z2) {
                return;
            } else {
                uh0VarK2 = stVar.k(objJ2);
            }
        } else {
            if (this.s0 == -1) {
                if (this.q0 != -1.0f) {
                    uh0 uh0VarK5 = stVar.k(this.t0);
                    uh0 uh0VarK6 = stVar.k(objJ2);
                    float f = this.q0;
                    g7 g7VarL = stVar.l();
                    g7VarL.d.e(uh0VarK5, -1.0f);
                    g7VarL.d.e(uh0VarK6, f);
                    stVar.c(g7VarL);
                    return;
                }
                return;
            }
            uh0VarK = stVar.k(this.t0);
            uh0VarK2 = stVar.k(objJ2);
            stVar.e(uh0VarK, uh0VarK2, -this.s0, 8);
            if (!z2) {
                return;
            } else {
                stVar.f(uh0VarK, stVar.k(objJ), 0, 5);
            }
        }
        stVar.f(uh0VarK2, uh0VarK, 0, 5);
    }

    @Override // x.xd
    public final boolean d() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0011  */
    /* JADX WARN: Code duplicated, block: B:15:0x0015  */
    /* JADX WARN: Code duplicated, block: B:17:0x0018  */
    /* JADX WARN: Code duplicated, block: B:19:0x001c  */
    @Override // x.xd
    public final hd j(int i) {
        if (i == 0) {
            throw null;
        }
        int i2 = i - 1;
        if (i2 == 1) {
            if (this.u0 == 1) {
                return this.t0;
            }
        } else if (i2 == 2) {
            if (this.u0 == 0) {
                return this.t0;
            }
        } else if (i2 != 3) {
            if (i2 == 4) {
                if (this.u0 == 0) {
                    return this.t0;
                }
            }
        } else if (this.u0 == 1) {
            return this.t0;
        }
        return null;
    }
}
