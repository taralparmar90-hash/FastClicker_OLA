package x;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class oi extends af0 {
    public final /* synthetic */ pi s;

    public oi(pi piVar) {
        this.s = piVar;
    }

    @Override // x.af0
    public final void n(Throwable th) {
        ((ui) this.s.g).d(th);
    }

    @Override // x.af0
    public final void o(aj0 aj0Var) {
        pi piVar = this.s;
        piVar.i = aj0Var;
        aj0 aj0Var2 = piVar.i;
        Object obj = piVar.g;
        ui uiVar = (ui) obj;
        li liVar = uiVar.g;
        qf qfVar = uiVar.i;
        ((ui) obj).getClass();
        piVar.h = new jj(aj0Var2, liVar, qfVar, Build.VERSION.SDK_INT >= 34 ? bj.a() : vt.s());
        ((ui) piVar.g).e();
    }
}
