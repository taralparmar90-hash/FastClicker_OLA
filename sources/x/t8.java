package x;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class t8 implements Cloneable {
    public int f;
    public int g;
    public int h;
    public int[] i;

    public t8(int i, int i2) {
        if (i < 1 || i2 < 1) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f = i;
        this.g = i2;
        int i3 = (i + 31) / 32;
        this.h = i3;
        this.i = new int[i3 * i2];
    }

    public final boolean a(int i, int i2) {
        return ((this.i[(i / 32) + (i2 * this.h)] >>> (i & 31)) & 1) != 0;
    }

    public final void b(int i, int i2) {
        int i3 = (i / 32) + (i2 * this.h);
        int[] iArr = this.i;
        iArr[i3] = (1 << (i & 31)) | iArr[i3];
    }

    public final void c(int i, int i2, int i3, int i4) {
        if (i2 < 0 || i < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i4 < 1 || i3 < 1) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i5 = i3 + i;
        int i6 = i4 + i2;
        if (i6 > this.g || i5 > this.f) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i2 < i6) {
            int i7 = this.h * i2;
            for (int i8 = i; i8 < i5; i8++) {
                int i9 = (i8 / 32) + i7;
                int[] iArr = this.i;
                iArr[i9] = iArr[i9] | (1 << (i8 & 31));
            }
            i2++;
        }
    }

    public final Object clone() {
        int[] iArr = (int[]) this.i.clone();
        t8 t8Var = new t8();
        t8Var.f = this.f;
        t8Var.g = this.g;
        t8Var.h = this.h;
        t8Var.i = iArr;
        return t8Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t8)) {
            return false;
        }
        t8 t8Var = (t8) obj;
        return this.f == t8Var.f && this.g == t8Var.g && this.h == t8Var.h && Arrays.equals(this.i, t8Var.i);
    }

    public final int hashCode() {
        int i = this.f;
        return Arrays.hashCode(this.i) + (((((((i * 31) + i) * 31) + this.g) * 31) + this.h) * 31);
    }

    public final String toString() {
        int i = this.f;
        int i2 = this.g;
        StringBuilder sb = new StringBuilder((i + 1) * i2);
        for (int i3 = 0; i3 < i2; i3++) {
            for (int i4 = 0; i4 < i; i4++) {
                sb.append(a(i4, i3) ? "X " : "  ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
