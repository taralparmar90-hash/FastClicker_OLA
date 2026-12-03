package x;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class nt {
    public m30 a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;

    public nt() {
        d();
    }

    public final void a() {
        this.c = this.d ? this.a.e() : this.a.f();
    }

    public final void b(View view, int i) {
        if (this.d) {
            this.c = this.a.h() + this.a.b(view);
        } else {
            this.c = this.a.d(view);
        }
        this.b = i;
    }

    public final void c(View view, int i) {
        int iMin;
        int iH = this.a.h();
        if (iH >= 0) {
            b(view, i);
            return;
        }
        this.b = i;
        if (this.d) {
            int iE = (this.a.e() - iH) - this.a.b(view);
            this.c = this.a.e() - iE;
            if (iE <= 0) {
                return;
            }
            int iC = this.c - this.a.c(view);
            int iF = this.a.f();
            int iMin2 = iC - (Math.min(this.a.d(view) - iF, 0) + iF);
            if (iMin2 >= 0) {
                return;
            }
            iMin = Math.min(iE, -iMin2) + this.c;
        } else {
            int iD = this.a.d(view);
            int iF2 = iD - this.a.f();
            this.c = iD;
            if (iF2 <= 0) {
                return;
            }
            int iE2 = (this.a.e() - Math.min(0, (this.a.e() - iH) - this.a.b(view))) - (this.a.c(view) + iD);
            if (iE2 >= 0) {
                return;
            } else {
                iMin = this.c - Math.min(iF2, -iE2);
            }
        }
        this.c = iMin;
    }

    public final void d() {
        this.b = -1;
        this.c = Integer.MIN_VALUE;
        this.d = false;
        this.e = false;
    }

    public final String toString() {
        return "AnchorInfo{mPosition=" + this.b + ", mCoordinate=" + this.c + ", mLayoutFromEnd=" + this.d + ", mValid=" + this.e + '}';
    }
}
