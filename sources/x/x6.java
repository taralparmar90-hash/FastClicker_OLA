package x;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class x6 extends k {
    public static final Object[] i = new Object[0];
    public int f;
    public Object[] g = i;
    public int h;

    public final void a(int i2, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.g.length;
        while (i2 < length && it.hasNext()) {
            this.g[i2] = it.next();
            i2++;
        }
        int i3 = this.f;
        for (int i4 = 0; i4 < i3 && it.hasNext(); i4++) {
            this.g[i4] = it.next();
        }
        this.h = collection.size() + this.h;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int length;
        vf0.j(i2, this.h);
        int i3 = this.h;
        if (i2 == i3) {
            addLast(obj);
            return;
        }
        if (i2 == 0) {
            addFirst(obj);
            return;
        }
        b(i3 + 1);
        int iD = d(this.f + i2);
        int i4 = this.h;
        if (i2 < ((i4 + 1) >> 1)) {
            if (iD == 0) {
                Object[] objArr = this.g;
                yn0.m(objArr, "<this>");
                iD = objArr.length;
            }
            int i5 = iD - 1;
            int i6 = this.f;
            if (i6 == 0) {
                Object[] objArr2 = this.g;
                yn0.m(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = i6 - 1;
            }
            int i7 = this.f;
            Object[] objArr3 = this.g;
            if (i5 >= i7) {
                objArr3[length] = objArr3[i7];
                i7.z1(objArr3, objArr3, i7, i7 + 1, i5 + 1);
            } else {
                i7.z1(objArr3, objArr3, i7 - 1, i7, objArr3.length);
                Object[] objArr4 = this.g;
                objArr4[objArr4.length - 1] = objArr4[0];
                i7.z1(objArr4, objArr4, 0, 1, i5 + 1);
            }
            this.g[i5] = obj;
            this.f = length;
        } else {
            int iD2 = d(this.f + i4);
            Object[] objArr5 = this.g;
            if (iD < iD2) {
                i7.z1(objArr5, objArr5, iD + 1, iD, iD2);
            } else {
                i7.z1(objArr5, objArr5, 1, 0, iD2);
                Object[] objArr6 = this.g;
                objArr6[0] = objArr6[objArr6.length - 1];
                i7.z1(objArr6, objArr6, iD + 1, iD, objArr6.length - 1);
            }
            this.g[iD] = obj;
        }
        this.h++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        yn0.m(collection, "elements");
        vf0.j(i2, this.h);
        if (collection.isEmpty()) {
            return false;
        }
        int i3 = this.h;
        if (i2 == i3) {
            return addAll(collection);
        }
        b(collection.size() + i3);
        int iD = d(this.f + this.h);
        int iD2 = d(this.f + i2);
        int size = collection.size();
        if (i2 < ((this.h + 1) >> 1)) {
            int i4 = this.f;
            int length = i4 - size;
            if (iD2 < i4) {
                Object[] objArr = this.g;
                i7.z1(objArr, objArr, length, i4, objArr.length);
                Object[] objArr2 = this.g;
                if (size >= iD2) {
                    i7.z1(objArr2, objArr2, objArr2.length - size, 0, iD2);
                } else {
                    i7.z1(objArr2, objArr2, objArr2.length - size, 0, size);
                    Object[] objArr3 = this.g;
                    i7.z1(objArr3, objArr3, 0, size, iD2);
                }
            } else if (length >= 0) {
                Object[] objArr4 = this.g;
                i7.z1(objArr4, objArr4, length, i4, iD2);
            } else {
                Object[] objArr5 = this.g;
                length += objArr5.length;
                int i5 = iD2 - i4;
                int length2 = objArr5.length - length;
                if (length2 >= i5) {
                    i7.z1(objArr5, objArr5, length, i4, iD2);
                } else {
                    i7.z1(objArr5, objArr5, length, i4, i4 + length2);
                    Object[] objArr6 = this.g;
                    i7.z1(objArr6, objArr6, 0, this.f + length2, iD2);
                }
            }
            this.f = length;
            iD2 -= size;
            if (iD2 < 0) {
                iD2 += this.g.length;
            }
        } else {
            int length3 = iD2 + size;
            if (iD2 < iD) {
                int i6 = size + iD;
                Object[] objArr7 = this.g;
                if (i6 <= objArr7.length) {
                    i7.z1(objArr7, objArr7, length3, iD2, iD);
                } else if (length3 >= objArr7.length) {
                    length3 -= objArr7.length;
                    i7.z1(objArr7, objArr7, length3, iD2, iD);
                } else {
                    int length4 = iD - (i6 - objArr7.length);
                    i7.z1(objArr7, objArr7, 0, length4, iD);
                    Object[] objArr8 = this.g;
                    i7.z1(objArr8, objArr8, length3, iD2, length4);
                }
            } else {
                Object[] objArr9 = this.g;
                i7.z1(objArr9, objArr9, size, 0, iD);
                Object[] objArr10 = this.g;
                if (length3 >= objArr10.length) {
                    i7.z1(objArr10, objArr10, length3 - objArr10.length, iD2, objArr10.length);
                } else {
                    i7.z1(objArr10, objArr10, 0, objArr10.length - size, objArr10.length);
                    Object[] objArr11 = this.g;
                    i7.z1(objArr11, objArr11, length3, iD2, objArr11.length - size);
                }
            }
        }
        a(iD2, collection);
        return true;
    }

    public final void addFirst(Object obj) {
        b(this.h + 1);
        int length = this.f;
        if (length == 0) {
            Object[] objArr = this.g;
            yn0.m(objArr, "<this>");
            length = objArr.length;
        }
        int i2 = length - 1;
        this.f = i2;
        this.g[i2] = obj;
        this.h++;
    }

    public final void addLast(Object obj) {
        b(this.h + 1);
        this.g[d(this.f + this.h)] = obj;
        this.h++;
    }

    public final void b(int i2) {
        if (i2 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.g;
        if (i2 <= objArr.length) {
            return;
        }
        if (objArr == i) {
            if (i2 < 10) {
                i2 = 10;
            }
            this.g = new Object[i2];
            return;
        }
        int length = objArr.length;
        int i3 = length + (length >> 1);
        if (i3 - i2 < 0) {
            i3 = i2;
        }
        if (i3 - 2147483639 > 0) {
            i3 = i2 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i3];
        i7.z1(objArr, objArr2, 0, this.f, objArr.length);
        Object[] objArr3 = this.g;
        int length2 = objArr3.length;
        int i4 = this.f;
        i7.z1(objArr3, objArr2, length2 - i4, 0, i4);
        this.f = 0;
        this.g = objArr2;
    }

    public final int c(int i2) {
        Object[] objArr = this.g;
        yn0.m(objArr, "<this>");
        if (i2 == objArr.length - 1) {
            return 0;
        }
        return i2 + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int iD = d(this.f + this.h);
        int i2 = this.f;
        if (i2 < iD) {
            Object[] objArr = this.g;
            yn0.m(objArr, "<this>");
            Arrays.fill(objArr, i2, iD, (Object) null);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.g;
            Arrays.fill(objArr2, this.f, objArr2.length, (Object) null);
            Object[] objArr3 = this.g;
            yn0.m(objArr3, "<this>");
            Arrays.fill(objArr3, 0, iD, (Object) null);
        }
        this.f = 0;
        this.h = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final int d(int i2) {
        Object[] objArr = this.g;
        return i2 >= objArr.length ? i2 - objArr.length : i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        vf0.h(i2, this.h);
        return this.g[d(this.f + i2)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int iD = d(this.f + this.h);
        int length = this.f;
        if (length < iD) {
            while (length < iD) {
                if (!yn0.d(obj, this.g[length])) {
                    length++;
                }
            }
            return -1;
        }
        if (length < iD) {
            return -1;
        }
        int length2 = this.g.length;
        while (length < length2) {
            if (!yn0.d(obj, this.g[length])) {
                length++;
            }
        }
        for (int i2 = 0; i2 < iD; i2++) {
            if (yn0.d(obj, this.g[i2])) {
                length = i2 + this.g.length;
            }
        }
        return -1;
        return length - this.f;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.h == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int iD = d(this.f + this.h);
        int i2 = this.f;
        if (i2 < iD) {
            length = iD - 1;
            if (i2 <= length) {
                while (!yn0.d(obj, this.g[length])) {
                    if (length != i2) {
                        length--;
                    }
                }
                return length - this.f;
            }
            return -1;
        }
        if (i2 > iD) {
            for (int i3 = iD - 1; -1 < i3; i3--) {
                if (yn0.d(obj, this.g[i3])) {
                    length = i3 + this.g.length;
                    return length - this.f;
                }
            }
            Object[] objArr = this.g;
            yn0.m(objArr, "<this>");
            length = objArr.length - 1;
            int i4 = this.f;
            if (i4 <= length) {
                while (!yn0.d(obj, this.g[length])) {
                    if (length != i4) {
                        length--;
                    }
                }
                return length - this.f;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iD;
        yn0.m(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.g.length != 0) {
            int iD2 = d(this.f + this.h);
            int i2 = this.f;
            if (i2 < iD2) {
                iD = i2;
                while (i2 < iD2) {
                    Object obj = this.g[i2];
                    if (!collection.contains(obj)) {
                        this.g[iD] = obj;
                        iD++;
                    } else {
                        z = true;
                    }
                    i2++;
                }
                Object[] objArr = this.g;
                yn0.m(objArr, "<this>");
                Arrays.fill(objArr, iD, iD2, (Object) null);
            } else {
                int length = this.g.length;
                boolean z2 = false;
                int i3 = i2;
                while (i2 < length) {
                    Object[] objArr2 = this.g;
                    Object obj2 = objArr2[i2];
                    objArr2[i2] = null;
                    if (!collection.contains(obj2)) {
                        this.g[i3] = obj2;
                        i3++;
                    } else {
                        z2 = true;
                    }
                    i2++;
                }
                iD = d(i3);
                for (int i4 = 0; i4 < iD2; i4++) {
                    Object[] objArr3 = this.g;
                    Object obj3 = objArr3[i4];
                    objArr3[i4] = null;
                    if (!collection.contains(obj3)) {
                        this.g[iD] = obj3;
                        iD = c(iD);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                int length2 = iD - this.f;
                if (length2 < 0) {
                    length2 += this.g.length;
                }
                this.h = length2;
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        Object[] objArr = this.g;
        int i2 = this.f;
        Object obj = objArr[i2];
        objArr[i2] = null;
        this.f = c(i2);
        this.h--;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        int iD = d(oo0.Q(this) + this.f);
        Object[] objArr = this.g;
        Object obj = objArr[iD];
        objArr[iD] = null;
        this.h--;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iD;
        yn0.m(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.g.length != 0) {
            int iD2 = d(this.f + this.h);
            int i2 = this.f;
            if (i2 < iD2) {
                iD = i2;
                while (i2 < iD2) {
                    Object obj = this.g[i2];
                    if (collection.contains(obj)) {
                        this.g[iD] = obj;
                        iD++;
                    } else {
                        z = true;
                    }
                    i2++;
                }
                Object[] objArr = this.g;
                yn0.m(objArr, "<this>");
                Arrays.fill(objArr, iD, iD2, (Object) null);
            } else {
                int length = this.g.length;
                boolean z2 = false;
                int i3 = i2;
                while (i2 < length) {
                    Object[] objArr2 = this.g;
                    Object obj2 = objArr2[i2];
                    objArr2[i2] = null;
                    if (collection.contains(obj2)) {
                        this.g[i3] = obj2;
                        i3++;
                    } else {
                        z2 = true;
                    }
                    i2++;
                }
                iD = d(i3);
                for (int i4 = 0; i4 < iD2; i4++) {
                    Object[] objArr3 = this.g;
                    Object obj3 = objArr3[i4];
                    objArr3[i4] = null;
                    if (collection.contains(obj3)) {
                        this.g[iD] = obj3;
                        iD = c(iD);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                int length2 = iD - this.f;
                if (length2 < 0) {
                    length2 += this.g.length;
                }
                this.h = length2;
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        vf0.h(i2, this.h);
        int iD = d(this.f + i2);
        Object[] objArr = this.g;
        Object obj2 = objArr[iD];
        objArr[iD] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[this.h]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        yn0.m(objArr, "array");
        int length = objArr.length;
        int i2 = this.h;
        if (length < i2) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i2);
            yn0.k(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            objArr = (Object[]) objNewInstance;
        }
        int iD = d(this.f + this.h);
        int i3 = this.f;
        if (i3 < iD) {
            i7.A1(this.g, objArr, i3, iD, 2);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.g;
            i7.z1(objArr2, objArr, 0, this.f, objArr2.length);
            Object[] objArr3 = this.g;
            i7.z1(objArr3, objArr, objArr3.length - this.f, 0, iD);
        }
        int length2 = objArr.length;
        int i4 = this.h;
        if (length2 > i4) {
            objArr[i4] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        yn0.m(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        b(collection.size() + this.h);
        a(d(this.f + this.h), collection);
        return true;
    }
}
