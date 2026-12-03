package x;

import com.fastclicker.link.core.LinkWire;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class hd {
    public int b;
    public boolean c;
    public final xd d;
    public final int e;
    public hd f;
    public uh0 i;
    public HashSet a = null;
    public int g = 0;
    public int h = Integer.MIN_VALUE;

    public hd(xd xdVar, int i) {
        this.d = xdVar;
        this.e = i;
    }

    public final void a(hd hdVar, int i) {
        b(hdVar, i, Integer.MIN_VALUE, false);
    }

    public final boolean b(hd hdVar, int i, int i2, boolean z) {
        if (hdVar == null) {
            j();
            return true;
        }
        if (!z && !i(hdVar)) {
            return false;
        }
        this.f = hdVar;
        if (hdVar.a == null) {
            hdVar.a = new HashSet();
        }
        HashSet hashSet = this.f.a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.g = i;
        this.h = i2;
        return true;
    }

    public final void c(int i, lr0 lr0Var, ArrayList arrayList) {
        HashSet hashSet = this.a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                eq.q(((hd) it.next()).d, i, arrayList, lr0Var);
            }
        }
    }

    public final int d() {
        if (this.c) {
            return this.b;
        }
        return 0;
    }

    public final int e() {
        hd hdVar;
        if (this.d.g0 == 8) {
            return 0;
        }
        int i = this.h;
        return (i == Integer.MIN_VALUE || (hdVar = this.f) == null || hdVar.d.g0 != 8) ? this.g : i;
    }

    public final hd f() {
        int i = this.e;
        int iU = th0.u(i);
        xd xdVar = this.d;
        switch (iU) {
            case 0:
            case LinkWire.F_STDIN_CLOSE /* 5 */:
            case LinkWire.F_DESTROY /* 6 */:
            case 7:
            case 8:
                return null;
            case 1:
                return xdVar.K;
            case 2:
                return xdVar.L;
            case LinkWire.F_EXIT /* 3 */:
                return xdVar.I;
            case LinkWire.F_ERROR /* 4 */:
                return xdVar.J;
            default:
                throw new AssertionError(th0.s(i));
        }
    }

    public final boolean g() {
        HashSet hashSet = this.a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((hd) it.next()).f().h()) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        return this.f != null;
    }

    public final boolean i(hd hdVar) {
        if (hdVar == null) {
            return false;
        }
        int i = this.e;
        xd xdVar = hdVar.d;
        int i2 = hdVar.e;
        if (i2 == i) {
            return i != 6 || (xdVar.E && this.d.E);
        }
        switch (th0.u(i)) {
            case 0:
            case 7:
            case 8:
                return false;
            case 1:
            case LinkWire.F_EXIT /* 3 */:
                boolean z = i2 == 2 || i2 == 4;
                if (xdVar instanceof rp) {
                    return z || i2 == 8;
                }
                return z;
            case 2:
            case LinkWire.F_ERROR /* 4 */:
                boolean z2 = i2 == 3 || i2 == 5;
                if (xdVar instanceof rp) {
                    return z2 || i2 == 9;
                }
                return z2;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                return (i2 == 2 || i2 == 4) ? false : true;
            case LinkWire.F_DESTROY /* 6 */:
                return (i2 == 6 || i2 == 8 || i2 == 9) ? false : true;
            default:
                throw new AssertionError(th0.s(i));
        }
    }

    public final void j() {
        HashSet hashSet;
        hd hdVar = this.f;
        if (hdVar != null && (hashSet = hdVar.a) != null) {
            hashSet.remove(this);
            if (this.f.a.size() == 0) {
                this.f.a = null;
            }
        }
        this.a = null;
        this.f = null;
        this.g = 0;
        this.h = Integer.MIN_VALUE;
        this.c = false;
        this.b = 0;
    }

    public final void k() {
        uh0 uh0Var = this.i;
        if (uh0Var == null) {
            this.i = new uh0(1);
        } else {
            uh0Var.c();
        }
    }

    public final void l(int i) {
        this.b = i;
        this.c = true;
    }

    public final String toString() {
        return this.d.h0 + ":" + th0.s(this.e);
    }
}
