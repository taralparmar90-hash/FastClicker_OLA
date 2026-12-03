package x;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i4 extends va0 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ int z;

    public /* synthetic */ i4(int i, Object obj) {
        this.z = i;
        this.A = obj;
    }

    @Override // x.fq0
    public final void c() {
        int i = this.z;
        Object obj = this.A;
        switch (i) {
            case 0:
                g4 g4Var = (g4) obj;
                g4Var.g.A.setAlpha(1.0f);
                s4 s4Var = g4Var.g;
                s4Var.D.d(null);
                s4Var.D = null;
                break;
            case 1:
                s4 s4Var2 = (s4) obj;
                s4Var2.A.setAlpha(1.0f);
                s4Var2.D.d(null);
                s4Var2.D = null;
                break;
            default:
                j4 j4Var = (j4) obj;
                j4Var.b.A.setVisibility(8);
                s4 s4Var3 = j4Var.b;
                PopupWindow popupWindow = s4Var3.B;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (s4Var3.A.getParent() instanceof View) {
                    View view = (View) s4Var3.A.getParent();
                    WeakHashMap weakHashMap = lp0.a;
                    ap0.c(view);
                }
                s4Var3.A.e();
                s4Var3.D.d(null);
                s4Var3.D = null;
                ViewGroup viewGroup = s4Var3.F;
                WeakHashMap weakHashMap2 = lp0.a;
                ap0.c(viewGroup);
                break;
        }
    }

    @Override // x.va0, x.fq0
    public final void f() {
        int i = this.z;
        Object obj = this.A;
        switch (i) {
            case 0:
                ((g4) obj).g.A.setVisibility(0);
                break;
            case 1:
                s4 s4Var = (s4) obj;
                s4Var.A.setVisibility(0);
                if (s4Var.A.getParent() instanceof View) {
                    View view = (View) s4Var.A.getParent();
                    WeakHashMap weakHashMap = lp0.a;
                    ap0.c(view);
                }
                break;
        }
    }
}
