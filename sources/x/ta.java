package x;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ta {
    public static final ta c;
    public final Set a;
    public final o6 b;

    static {
        ArrayList arrayList = new ArrayList();
        Set setSingleton = sj.f;
        int size = arrayList.size();
        if (size != 0) {
            if (size != 1) {
                setSingleton = new LinkedHashSet(yn0.K(arrayList.size()));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    setSingleton.add(it.next());
                }
            } else {
                setSingleton = Collections.singleton(arrayList.get(0));
                yn0.l(setSingleton, "singleton(element)");
            }
        }
        c = new ta(setSingleton, null);
    }

    public ta(Set set, o6 o6Var) {
        yn0.m(set, "pins");
        this.a = set;
        this.b = o6Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ta) {
            ta taVar = (ta) obj;
            if (yn0.d(taVar.a, this.a) && yn0.d(taVar.b, this.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() + 1517) * 41;
        o6 o6Var = this.b;
        return iHashCode + (o6Var != null ? o6Var.hashCode() : 0);
    }
}
