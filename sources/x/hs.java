package x;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class hs implements Iterable {
    public final int f;
    public final int g;
    public final int h;

    public hs(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i3 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f = i;
        this.g = oo0.S(i, i2, i3);
        this.h = i3;
    }

    public boolean equals(Object obj) {
        if (obj instanceof hs) {
            if (!isEmpty() || !((hs) obj).isEmpty()) {
                hs hsVar = (hs) obj;
                if (this.f != hsVar.f || this.g != hsVar.g || this.h != hsVar.h) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f * 31) + this.g) * 31) + this.h;
    }

    public boolean isEmpty() {
        int i = this.h;
        int i2 = this.g;
        int i3 = this.f;
        if (i > 0) {
            if (i3 <= i2) {
                return false;
            }
        } else if (i3 >= i2) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new is(this.f, this.g, this.h);
    }

    public String toString() {
        StringBuilder sb;
        int i = this.g;
        int i2 = this.f;
        int i3 = this.h;
        if (i3 > 0) {
            sb = new StringBuilder();
            sb.append(i2);
            sb.append("..");
            sb.append(i);
            sb.append(" step ");
            sb.append(i3);
        } else {
            sb = new StringBuilder();
            sb.append(i2);
            sb.append(" downTo ");
            sb.append(i);
            sb.append(" step ");
            sb.append(-i3);
        }
        return sb.toString();
    }
}
