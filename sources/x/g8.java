package x;

import android.content.Context;
import android.view.MenuItem;

/* JADX INFO: loaded from: classes.dex */
public abstract class g8 {
    public final Context a;
    public kh0 b;

    public g8(Context context) {
        this.a = context;
    }

    public final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof gj0)) {
            return menuItem;
        }
        gj0 gj0Var = (gj0) menuItem;
        if (this.b == null) {
            this.b = new kh0();
        }
        MenuItem menuItem2 = (MenuItem) this.b.get(gj0Var);
        if (menuItem2 != null) {
            return menuItem2;
        }
        ky kyVar = new ky(this.a, gj0Var);
        this.b.put(gj0Var, kyVar);
        return kyVar;
    }
}
