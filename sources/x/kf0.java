package x;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class kf0 extends lf0 implements Iterator {
    public if0 a;
    public if0 b;

    @Override // x.lf0
    public final void a(if0 if0Var) {
        if0 if0Var2;
        if0 if0Var3;
        if0 if0Var4 = null;
        if (this.a == if0Var && if0Var == this.b) {
            this.b = null;
            this.a = null;
        }
        if0 if0Var5 = this.a;
        if (if0Var5 == if0Var) {
            switch (((hf0) this).c) {
                case 0:
                    if0Var3 = if0Var5.d;
                    break;
                default:
                    if0Var3 = if0Var5.c;
                    break;
            }
            this.a = if0Var3;
        }
        if0 if0Var6 = this.b;
        if (if0Var6 == if0Var) {
            if0 if0Var7 = this.a;
            if (if0Var6 != if0Var7 && if0Var7 != null) {
                switch (((hf0) this).c) {
                    case 0:
                        if0Var2 = if0Var6.c;
                        break;
                    default:
                        if0Var2 = if0Var6.d;
                        break;
                }
                if0Var4 = if0Var2;
            }
            this.b = if0Var4;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if0 if0Var;
        if0 if0Var2 = this.b;
        if0 if0Var3 = this.a;
        if (if0Var2 != if0Var3 && if0Var3 != null) {
            switch (((hf0) this).c) {
                case 0:
                    if0Var = if0Var2.c;
                    break;
                default:
                    if0Var = if0Var2.d;
                    break;
            }
        } else {
            if0Var = null;
        }
        this.b = if0Var;
        return if0Var2;
    }
}
