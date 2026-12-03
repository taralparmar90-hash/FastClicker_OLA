package x;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class g4 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ s4 g;

    public /* synthetic */ g4(s4 s4Var, int i) {
        this.f = i;
        this.g = s4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        int i = this.f;
        s4 s4Var = this.g;
        switch (i) {
            case 0:
                if ((1 & s4Var.e0) != 0) {
                    s4Var.u(0);
                }
                if ((s4Var.e0 & 4096) != 0) {
                    s4Var.u(108);
                }
                s4Var.d0 = false;
                s4Var.e0 = 0;
                break;
            default:
                s4Var.B.showAtLocation(s4Var.A, 55, 0, 0);
                cq0 cq0Var = s4Var.D;
                if (cq0Var != null) {
                    cq0Var.b();
                }
                if (!(s4Var.E && (viewGroup = s4Var.F) != null && viewGroup.isLaidOut())) {
                    s4Var.A.setAlpha(1.0f);
                    s4Var.A.setVisibility(0);
                } else {
                    s4Var.A.setAlpha(0.0f);
                    cq0 cq0VarA = lp0.a(s4Var.A);
                    cq0VarA.a(1.0f);
                    s4Var.D = cq0VarA;
                    cq0VarA.d(new i4(0, this));
                }
                break;
        }
    }
}
