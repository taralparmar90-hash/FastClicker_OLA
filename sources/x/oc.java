package x;

import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class oc {
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public final transient HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final Bundle g = new Bundle();

    public final boolean a(int i, int i2, Intent intent) {
        w1 w1Var;
        String str = (String) this.a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        a2 a2Var = (a2) this.e.get(str);
        if (a2Var == null || (w1Var = a2Var.a) == null || !this.d.contains(str)) {
            this.f.remove(str);
            this.g.putParcelable(str, new v1(intent, i2));
        } else {
            ((an) w1Var).a(a2Var.b.e0(intent, i2));
            this.d.remove(str);
        }
        return true;
    }

    public final z1 b(String str, va0 va0Var, an anVar) {
        int i;
        HashMap map;
        HashMap map2 = this.b;
        if (((Integer) map2.get(str)) == null) {
            r70.f.getClass();
            int iNextInt = r70.g.a().nextInt(2147418112);
            while (true) {
                i = iNextInt + 65536;
                map = this.a;
                if (!map.containsKey(Integer.valueOf(i))) {
                    break;
                }
                r70.f.getClass();
                iNextInt = r70.g.a().nextInt(2147418112);
            }
            map.put(Integer.valueOf(i), str);
            map2.put(str, Integer.valueOf(i));
        }
        this.e.put(str, new a2(anVar, va0Var));
        HashMap map3 = this.f;
        if (map3.containsKey(str)) {
            Object obj = map3.get(str);
            map3.remove(str);
            anVar.a(obj);
        }
        Bundle bundle = this.g;
        v1 v1Var = (v1) bundle.getParcelable(str);
        if (v1Var != null) {
            bundle.remove(str);
            anVar.a(va0Var.e0(v1Var.g, v1Var.f));
        }
        return new z1(this, str, va0Var);
    }
}
