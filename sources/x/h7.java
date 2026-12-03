package x;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class h7 implements Collection, Set {
    public int[] f = yn0.a;
    public Object[] g = yn0.b;
    public int h;

    public h7(int i) {
        if (i > 0) {
            eq.c(this, i);
        }
    }

    public final Object a(int i) {
        int i2 = this.h;
        Object[] objArr = this.g;
        Object obj = objArr[i];
        if (i2 <= 1) {
            clear();
        } else {
            int i3 = i2 - 1;
            int[] iArr = this.f;
            if (iArr.length <= 8 || i2 >= iArr.length / 3) {
                if (i < i3) {
                    int i4 = i + 1;
                    i7.y1(i, i4, i2, iArr, iArr);
                    Object[] objArr2 = this.g;
                    i7.z1(objArr2, objArr2, i, i4, i2);
                }
                this.g[i3] = null;
            } else {
                eq.c(this, i2 > 8 ? i2 + (i2 >> 1) : 8);
                if (i > 0) {
                    i7.y1(0, 0, i, iArr, this.f);
                    i7.A1(objArr, this.g, 0, i, 6);
                }
                if (i < i3) {
                    int i5 = i + 1;
                    i7.y1(i, i5, i2, iArr, this.f);
                    i7.z1(objArr, this.g, i, i5, i2);
                }
            }
            if (i2 != this.h) {
                throw new ConcurrentModificationException();
            }
            this.h = i3;
        }
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i;
        int iW;
        int i2 = this.h;
        if (obj == null) {
            iW = eq.w(this, null, 0);
            i = 0;
        } else {
            int iHashCode = obj.hashCode();
            i = iHashCode;
            iW = eq.w(this, obj, iHashCode);
        }
        if (iW >= 0) {
            return false;
        }
        int i3 = ~iW;
        int[] iArr = this.f;
        if (i2 >= iArr.length) {
            int i4 = 8;
            if (i2 >= 8) {
                i4 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.g;
            eq.c(this, i4);
            if (i2 != this.h) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f;
            if (!(iArr2.length == 0)) {
                i7.y1(0, 0, iArr.length, iArr, iArr2);
                i7.A1(objArr, this.g, 0, objArr.length, 6);
            }
        }
        if (i3 < i2) {
            int[] iArr3 = this.f;
            int i5 = i3 + 1;
            i7.y1(i5, i3, i2, iArr3, iArr3);
            Object[] objArr2 = this.g;
            i7.z1(objArr2, objArr2, i5, i3, i2);
        }
        int i6 = this.h;
        if (i2 == i6) {
            int[] iArr4 = this.f;
            if (i3 < iArr4.length) {
                iArr4[i3] = i;
                this.g[i3] = obj;
                this.h = i6 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        yn0.m(collection, "elements");
        int size = collection.size() + this.h;
        int i = this.h;
        int[] iArr = this.f;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.g;
            eq.c(this, size);
            int i2 = this.h;
            if (i2 > 0) {
                i7.y1(0, 0, i2, iArr, this.f);
                i7.A1(objArr, this.g, 0, this.h, 6);
            }
        }
        if (this.h != i) {
            throw new ConcurrentModificationException();
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.h != 0) {
            this.f = yn0.a;
            this.g = yn0.b;
            this.h = 0;
        }
        if (this.h != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? eq.w(this, null, 0) : eq.w(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        yn0.m(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof Set) && this.h == ((Set) obj).size()) {
            try {
                int i = this.h;
                for (int i2 = 0; i2 < i; i2++) {
                    if (((Set) obj).contains(this.g[i2])) {
                    }
                }
                return true;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f;
        int i = this.h;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.h <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new a7(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iW = obj == null ? eq.w(this, null, 0) : eq.w(this, obj, obj.hashCode());
        if (iW < 0) {
            return false;
        }
        a(iW);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        yn0.m(collection, "elements");
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        yn0.m(collection, "elements");
        boolean z = false;
        for (int i = this.h - 1; -1 < i; i--) {
            if (!fc.E1(collection, this.g[i])) {
                a(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.h;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        Object[] objArr = this.g;
        int i = this.h;
        yn0.m(objArr, "<this>");
        oo0.v(i, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, 0, i);
        yn0.l(objArrCopyOfRange, "copyOfRange(this, fromIndex, toIndex)");
        return objArrCopyOfRange;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.h * 14);
        sb.append('{');
        int i = this.h;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object obj = this.g[i2];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        yn0.l(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        yn0.m(objArr, "array");
        int i = this.h;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        } else if (objArr.length > i) {
            objArr[i] = null;
        }
        i7.z1(this.g, objArr, 0, 0, this.h);
        return objArr;
    }
}
