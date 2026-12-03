package x;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import com.fastclicker.link.core.LinkWire;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class h4 implements q20, zk, be, sy {
    public final /* synthetic */ int f;
    public final /* synthetic */ s4 g;

    public /* synthetic */ h4(s4 s4Var, int i) {
        this.f = i;
        this.g = s4Var;
    }

    @Override // x.sy
    public final void b(ay ayVar, boolean z) {
        r4 r4Var;
        int i = this.f;
        s4 s4Var = this.g;
        switch (i) {
            case LinkWire.F_EXIT /* 3 */:
                s4Var.q(ayVar);
                break;
            default:
                ay ayVarK = ayVar.k();
                int i2 = 0;
                boolean z2 = ayVarK != ayVar;
                if (z2) {
                    ayVar = ayVarK;
                }
                r4[] r4VarArr = s4Var.Q;
                int length = r4VarArr != null ? r4VarArr.length : 0;
                while (true) {
                    if (i2 >= length) {
                        r4Var = null;
                    } else {
                        r4Var = r4VarArr[i2];
                        if (r4Var == null || r4Var.h != ayVar) {
                            i2++;
                        }
                    }
                }
                if (r4Var != null) {
                    if (!z2) {
                        s4Var.r(r4Var, z);
                    } else {
                        s4Var.p(r4Var.a, r4Var, ayVarK);
                        s4Var.r(r4Var, true);
                    }
                }
                break;
        }
    }

    @Override // x.q20
    public final ns0 e(View view, ns0 ns0Var) {
        fs0 ds0Var;
        int iD = ns0Var.d();
        int I = this.g.I(ns0Var, null);
        if (iD != I) {
            int iB = ns0Var.b();
            int iC = ns0Var.c();
            int iA = ns0Var.a();
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                ds0Var = new es0(ns0Var);
            } else {
                ds0Var = i >= 29 ? new ds0(ns0Var) : new cs0(ns0Var);
            }
            ds0Var.g(fs.b(iB, I, iC, iA));
            ns0Var = ds0Var.b();
        }
        WeakHashMap weakHashMap = lp0.a;
        WindowInsets windowInsetsF = ns0Var.f();
        if (windowInsetsF == null) {
            return ns0Var;
        }
        WindowInsets windowInsetsB = ap0.b(view, windowInsetsF);
        return !windowInsetsB.equals(windowInsetsF) ? ns0.g(view, windowInsetsB) : ns0Var;
    }

    @Override // x.sy
    public final boolean s(ay ayVar) {
        Window.Callback callback;
        int i = this.f;
        s4 s4Var = this.g;
        switch (i) {
            case LinkWire.F_EXIT /* 3 */:
                Window.Callback callback2 = s4Var.q.getCallback();
                if (callback2 != null) {
                    callback2.onMenuOpened(108, ayVar);
                }
                break;
            default:
                if (ayVar == ayVar.k() && s4Var.K && (callback = s4Var.q.getCallback()) != null && !s4Var.V) {
                    callback.onMenuOpened(108, ayVar);
                }
                break;
        }
        return true;
    }
}
