package x;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class sk extends mf0 {
    public final HashMap j = new HashMap();

    @Override // x.mf0
    public final if0 a(Object obj) {
        return (if0) this.j.get(obj);
    }

    @Override // x.mf0
    public final Object b(Object obj) {
        Object objB = super.b(obj);
        this.j.remove(obj);
        return objB;
    }

    public final Object c(Object obj, Object obj2) {
        if0 if0VarA = a(obj);
        if (if0VarA != null) {
            return if0VarA.b;
        }
        HashMap map = this.j;
        if0 if0Var = new if0(obj, obj2);
        this.i++;
        if0 if0Var2 = this.g;
        if (if0Var2 == null) {
            this.f = if0Var;
        } else {
            if0Var2.c = if0Var;
            if0Var.d = if0Var2;
        }
        this.g = if0Var;
        map.put(obj, if0Var);
        return null;
    }
}
