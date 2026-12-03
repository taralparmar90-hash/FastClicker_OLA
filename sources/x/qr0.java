package x;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class qr0 extends va0 {
    public final /* synthetic */ sr0 A;
    public final /* synthetic */ int z;

    public /* synthetic */ qr0(sr0 sr0Var, int i) {
        this.z = i;
        this.A = sr0Var;
    }

    @Override // x.fq0
    public final void c() {
        View view;
        int i = this.z;
        sr0 sr0Var = this.A;
        switch (i) {
            case 0:
                if (sr0Var.J && (view = sr0Var.B) != null) {
                    view.setTranslationY(0.0f);
                    sr0Var.y.setTranslationY(0.0f);
                }
                sr0Var.y.setVisibility(8);
                sr0Var.y.setTransitioning(false);
                sr0Var.N = null;
                o1 o1Var = sr0Var.F;
                if (o1Var != null) {
                    o1Var.b(sr0Var.E);
                    sr0Var.E = null;
                    sr0Var.F = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = sr0Var.f44x;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = lp0.a;
                    ap0.c(actionBarOverlayLayout);
                }
                break;
            default:
                sr0Var.N = null;
                sr0Var.y.requestLayout();
                break;
        }
    }
}
