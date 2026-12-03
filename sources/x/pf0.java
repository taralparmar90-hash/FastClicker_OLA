package x;

import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class pf0 implements tf0 {
    public final uf0 a;
    public boolean b;
    public Bundle c;
    public final nj0 d;

    public pf0(uf0 uf0Var, xp0 xp0Var) {
        yn0.m(uf0Var, "savedStateRegistry");
        yn0.m(xp0Var, "viewModelStoreOwner");
        this.a = uf0Var;
        this.d = new nj0(new of0(0, xp0Var));
    }

    @Override // x.tf0
    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        Iterator it = ((qf0) this.d.a()).c.entrySet().iterator();
        if (!it.hasNext()) {
            this.b = false;
            return bundle;
        }
        Map.Entry entry = (Map.Entry) it.next();
        th0.n(entry.getValue());
        throw null;
    }
}
