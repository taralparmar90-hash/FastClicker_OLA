package x;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class s8 implements Cloneable {
    public static final int[] h = new int[0];
    public int g = 0;
    public int[] f = h;

    public final void a(boolean z) {
        c(this.g + 1);
        if (z) {
            int[] iArr = this.f;
            int i = this.g;
            int i2 = i / 32;
            iArr[i2] = (1 << (i & 31)) | iArr[i2];
        }
        this.g++;
    }

    public final void b(int i, int i2) {
        if (i2 < 0 || i2 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        int i3 = this.g;
        c(i3 + i2);
        for (int i4 = i2 - 1; i4 >= 0; i4--) {
            if (((1 << i4) & i) != 0) {
                int[] iArr = this.f;
                int i5 = i3 / 32;
                iArr[i5] = iArr[i5] | (1 << (i3 & 31));
            }
            i3++;
        }
        this.g = i3;
    }

    public final void c(int i) {
        if (i > this.f.length * 32) {
            int[] iArr = new int[(((int) Math.ceil(i / 0.75f)) + 31) / 32];
            int[] iArr2 = this.f;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            this.f = iArr;
        }
    }

    public final Object clone() {
        int[] iArr = (int[]) this.f.clone();
        int i = this.g;
        s8 s8Var = new s8();
        s8Var.f = iArr;
        s8Var.g = i;
        return s8Var;
    }

    public final boolean d(int i) {
        return ((1 << (i & 31)) & this.f[i / 32]) != 0;
    }

    public final int e() {
        return (this.g + 7) / 8;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s8)) {
            return false;
        }
        s8 s8Var = (s8) obj;
        return this.g == s8Var.g && Arrays.equals(this.f, s8Var.f);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f) + (this.g * 31);
    }

    public final String toString() {
        int i = this.g;
        StringBuilder sb = new StringBuilder((i / 8) + i + 1);
        for (int i2 = 0; i2 < this.g; i2++) {
            if ((i2 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(d(i2) ? 'X' : '.');
        }
        return sb.toString();
    }
}
