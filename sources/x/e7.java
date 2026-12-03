package x;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class e7 extends kh0 implements Map {
    public z6 i;
    public b7 j;
    public d7 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7(e7 e7Var) {
        super(0);
        if (e7Var != null) {
            int i = e7Var.h;
            b(this.h + i);
            if (this.h != 0) {
                for (int i2 = 0; i2 < i; i2++) {
                    put(e7Var.f(i2), e7Var.i(i2));
                }
            } else if (i > 0) {
                i7.y1(0, 0, i, e7Var.f, this.f);
                i7.z1(e7Var.g, this.g, 0, 0, i << 1);
                this.h = i;
            }
        }
    }

    @Override // x.kh0, java.util.Map
    public final boolean containsKey(Object obj) {
        return super.containsKey(obj);
    }

    @Override // x.kh0, java.util.Map
    public final boolean containsValue(Object obj) {
        return super.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        z6 z6Var = this.i;
        if (z6Var != null) {
            return z6Var;
        }
        z6 z6Var2 = new z6(this);
        this.i = z6Var2;
        return z6Var2;
    }

    @Override // x.kh0, java.util.Map
    public final Object get(Object obj) {
        return super.get(obj);
    }

    public final boolean j(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean k(Collection collection) {
        int i = this.h;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.h;
    }

    @Override // java.util.Map
    public final Set keySet() {
        b7 b7Var = this.j;
        if (b7Var != null) {
            return b7Var;
        }
        b7 b7Var2 = new b7(this);
        this.j = b7Var2;
        return b7Var2;
    }

    public final boolean l(Collection collection) {
        int i = this.h;
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (!collection.contains(f(i2))) {
                g(i2);
            }
        }
        return i != this.h;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.h);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // x.kh0, java.util.Map
    public final Object remove(Object obj) {
        return super.remove(obj);
    }

    @Override // java.util.Map
    public final Collection values() {
        d7 d7Var = this.k;
        if (d7Var != null) {
            return d7Var;
        }
        d7 d7Var2 = new d7(this);
        this.k = d7Var2;
        return d7Var2;
    }
}
