package x;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class sr implements Iterator {
    public int a;
    public int b;
    public boolean c;

    public sr(int i) {
        this.a = i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objF;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.b;
        a7 a7Var = (a7) this;
        int i2 = a7Var.d;
        Object obj = a7Var.e;
        switch (i2) {
            case 0:
                objF = ((e7) obj).f(i);
                break;
            case 1:
                objF = ((e7) obj).i(i);
                break;
            default:
                objF = ((h7) obj).g[i];
                break;
        }
        this.b++;
        this.c = true;
        return objF;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.c) {
            throw new IllegalStateException("Call next() before removing an element.".toString());
        }
        int i = this.b - 1;
        this.b = i;
        a7 a7Var = (a7) this;
        int i2 = a7Var.d;
        Object obj = a7Var.e;
        switch (i2) {
            case 0:
                ((e7) obj).g(i);
                break;
            case 1:
                ((e7) obj).g(i);
                break;
            default:
                ((h7) obj).a(i);
                break;
        }
        this.a--;
        this.c = false;
    }
}
