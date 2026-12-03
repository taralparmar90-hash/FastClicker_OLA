package x;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class mf0 implements Iterable {
    public if0 f;
    public if0 g;
    public final WeakHashMap h = new WeakHashMap();
    public int i = 0;

    public if0 a(Object obj) {
        if0 if0Var = this.f;
        while (if0Var != null && !if0Var.a.equals(obj)) {
            if0Var = if0Var.c;
        }
        return if0Var;
    }

    public Object b(Object obj) {
        if0 if0VarA = a(obj);
        if (if0VarA == null) {
            return null;
        }
        this.i--;
        WeakHashMap weakHashMap = this.h;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((lf0) it.next()).a(if0VarA);
            }
        }
        if0 if0Var = if0VarA.d;
        if0 if0Var2 = if0VarA.c;
        if (if0Var != null) {
            if0Var.c = if0Var2;
        } else {
            this.f = if0Var2;
        }
        if0 if0Var3 = if0VarA.c;
        if (if0Var3 != null) {
            if0Var3.d = if0Var;
        } else {
            this.g = if0Var;
        }
        if0VarA.c = null;
        if0VarA.d = null;
        return if0VarA.b;
    }

    public final boolean equals(Object obj) {
        kf0 kf0Var;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mf0)) {
            return false;
        }
        mf0 mf0Var = (mf0) obj;
        if (this.i != mf0Var.i) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = mf0Var.iterator();
        while (true) {
            kf0Var = (kf0) it;
            if (!kf0Var.hasNext()) {
                break;
            }
            kf0 kf0Var2 = (kf0) it2;
            if (!kf0Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) kf0Var.next();
            Object next = kf0Var2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (kf0Var.hasNext() || ((kf0) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            kf0 kf0Var = (kf0) it;
            if (!kf0Var.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) kf0Var.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        hf0 hf0Var = new hf0(this.f, this.g, 0);
        this.h.put(hf0Var, Boolean.FALSE);
        return hf0Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            kf0 kf0Var = (kf0) it;
            if (!kf0Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) kf0Var.next()).toString());
            if (kf0Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
