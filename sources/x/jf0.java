package x;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class jf0 extends lf0 implements Iterator {
    public if0 a;
    public boolean b = true;
    public final /* synthetic */ mf0 c;

    public jf0(mf0 mf0Var) {
        this.c = mf0Var;
    }

    @Override // x.lf0
    public final void a(if0 if0Var) {
        if0 if0Var2 = this.a;
        if (if0Var == if0Var2) {
            if0 if0Var3 = if0Var2.d;
            this.a = if0Var3;
            this.b = if0Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.f != null;
        }
        if0 if0Var = this.a;
        return (if0Var == null || if0Var.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if0 if0Var;
        if (this.b) {
            this.b = false;
            if0Var = this.c.f;
        } else {
            if0 if0Var2 = this.a;
            if0Var = if0Var2 != null ? if0Var2.c : null;
        }
        this.a = if0Var;
        return this.a;
    }
}
