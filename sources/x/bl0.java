package x;

import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class bl0 implements n1, yx {
    public final /* synthetic */ Toolbar f;

    public /* synthetic */ bl0(Toolbar toolbar) {
        this.f = toolbar;
    }

    @Override // x.yx
    public final void j(ay ayVar) {
        Toolbar toolbar = this.f;
        k1 k1Var = toolbar.f.y;
        if (k1Var == null || !k1Var.l()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.L.h).iterator();
            while (it.hasNext()) {
                ((cn) it.next()).a.s();
            }
        }
    }

    @Override // x.yx
    public final boolean n(ay ayVar, MenuItem menuItem) {
        this.f.getClass();
        return false;
    }
}
