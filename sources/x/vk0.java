package x;

import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
public final class vk0 {
    public boolean a;
    public boolean b;
    public Object c;
    public Object d;

    public vk0(int i) {
        if (i != 1) {
            return;
        }
        this.c = new SparseIntArray();
        this.d = new SparseIntArray();
        this.a = false;
        this.b = false;
    }

    public final int a(int i, int i2) {
        if (!this.b) {
            return c(i, i2);
        }
        int i3 = ((SparseIntArray) this.d).get(i, -1);
        if (i3 != -1) {
            return i3;
        }
        int iC = c(i, i2);
        ((SparseIntArray) this.d).put(i, iC);
        return iC;
    }

    public final int b(int i, int i2) {
        if (!this.a) {
            return i % i2;
        }
        int i3 = ((SparseIntArray) this.c).get(i, -1);
        if (i3 != -1) {
            return i3;
        }
        int i4 = i % i2;
        ((SparseIntArray) this.c).put(i, i4);
        return i4;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0049  */
    public final int c(int i, int i2) {
        int iB;
        int i3;
        int i4;
        if (this.b) {
            SparseIntArray sparseIntArray = (SparseIntArray) this.d;
            int size = sparseIntArray.size() - 1;
            int i5 = 0;
            while (i5 <= size) {
                int i6 = (i5 + size) >>> 1;
                if (sparseIntArray.keyAt(i6) < i) {
                    i5 = i6 + 1;
                } else {
                    size = i6 - 1;
                }
            }
            int i7 = i5 - 1;
            int iKeyAt = (i7 < 0 || i7 >= sparseIntArray.size()) ? -1 : sparseIntArray.keyAt(i7);
            if (iKeyAt != -1) {
                i3 = ((SparseIntArray) this.d).get(iKeyAt);
                i4 = iKeyAt + 1;
                iB = b(iKeyAt, i2) + 1;
                if (iB == i2) {
                    i3++;
                    iB = 0;
                }
            } else {
                iB = 0;
                i3 = 0;
                i4 = 0;
            }
        } else {
            iB = 0;
            i3 = 0;
            i4 = 0;
        }
        while (i4 < i) {
            iB++;
            if (iB == i2) {
                i3++;
                iB = 0;
            } else if (iB > i2) {
                i3++;
                iB = 1;
            }
            i4++;
        }
        return iB + 1 > i2 ? i3 + 1 : i3;
    }

    public final void d() {
        ((SparseIntArray) this.c).clear();
    }
}
