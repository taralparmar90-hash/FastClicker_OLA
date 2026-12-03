package x;

import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class ln extends tp0 {
    public static final d70 i = new d70(0);
    public final boolean f;
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public final HashMap e = new HashMap();
    public boolean g = false;
    public boolean h = false;

    public ln(boolean z) {
        this.f = z;
    }

    @Override // x.tp0
    public final void a() {
        if (Log.isLoggable("FragmentManager", 3)) {
            toString();
        }
        this.g = true;
    }

    public final void b(String str) {
        HashMap map = this.d;
        ln lnVar = (ln) map.get(str);
        if (lnVar != null) {
            lnVar.a();
            map.remove(str);
        }
        HashMap map2 = this.e;
        wp0 wp0Var = (wp0) map2.get(str);
        if (wp0Var != null) {
            wp0Var.a();
            map2.remove(str);
        }
    }

    public final void c(rm rmVar) {
        if (this.h) {
            Log.isLoggable("FragmentManager", 2);
        } else {
            if (this.c.remove(rmVar.j) == null || !Log.isLoggable("FragmentManager", 2)) {
                return;
            }
            rmVar.toString();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ln.class != obj.getClass()) {
            return false;
        }
        ln lnVar = (ln) obj;
        return this.c.equals(lnVar.c) && this.d.equals(lnVar.d) && this.e.equals(lnVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + (this.c.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.d.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.e.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
