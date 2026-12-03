package x;

import android.content.Context;
import android.view.View;
import com.fastclicker.R;

/* JADX INFO: loaded from: classes.dex */
public final class e1 extends ny {
    public final /* synthetic */ int m = 1;
    public final /* synthetic */ k1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(k1 k1Var, Context context, ay ayVar, i1 i1Var) {
        super(R.attr.actionOverflowMenuStyle, 0, context, i1Var, ayVar, true);
        this.n = k1Var;
        this.g = 8388613;
        vs vsVar = k1Var.C;
        this.i = vsVar;
        ly lyVar = this.j;
        if (lyVar != null) {
            lyVar.k(vsVar);
        }
    }

    @Override // x.ny
    public final void c() {
        int i = this.m;
        k1 k1Var = this.n;
        switch (i) {
            case 0:
                k1Var.z = null;
                k1Var.D = 0;
                super.c();
                break;
            default:
                ay ayVar = k1Var.h;
                if (ayVar != null) {
                    ayVar.c(true);
                }
                k1Var.y = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(k1 k1Var, Context context, yi0 yi0Var, View view) {
        super(R.attr.actionOverflowMenuStyle, 0, context, view, yi0Var, false);
        this.n = k1Var;
        if (!yi0Var.A.f()) {
            View view2 = k1Var.o;
            this.f = view2 == null ? (View) k1Var.m : view2;
        }
        vs vsVar = k1Var.C;
        this.i = vsVar;
        ly lyVar = this.j;
        if (lyVar != null) {
            lyVar.k(vsVar);
        }
    }
}
