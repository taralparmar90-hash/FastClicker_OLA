package x;

/* JADX INFO: loaded from: classes.dex */
public final class lp {
    public static final lp g = new lp(4201, 4096, 1);
    public static final lp h = new lp(1033, 1024, 1);
    public static final lp i = new lp(67, 64, 1);
    public static final lp j = new lp(19, 16, 1);
    public static final lp k = new lp(285, 256, 0);
    public static final lp l = new lp(301, 256, 1);
    public final int[] a;
    public final int[] b;
    public final mp c;
    public final int d;
    public final int e;
    public final int f;

    public lp(int i2, int i3, int i4) {
        this.e = i2;
        this.d = i3;
        this.f = i4;
        this.a = new int[i3];
        this.b = new int[i3];
        int i5 = 1;
        int i6 = 1;
        for (int i7 = 0; i7 < i3; i7++) {
            this.a[i7] = i6;
            i6 *= 2;
            if (i6 >= i3) {
                i6 = (i6 ^ i2) & (i3 - 1);
            }
        }
        for (int i8 = 0; i8 < i3 - 1; i8++) {
            this.b[this.a[i8]] = i8;
        }
        this.c = new mp(this, new int[]{0});
        int[] iArr = {1};
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        int length = iArr.length;
        if (length <= 1 || iArr[0] != 0) {
            return;
        }
        while (i5 < length && iArr[i5] == 0) {
            i5++;
        }
        if (i5 == length) {
            return;
        }
        int[] iArr2 = new int[length - i5];
        System.arraycopy(iArr, i5, iArr2, 0, iArr2.length);
    }

    public final int a(int i2, int i3) {
        if (i2 == 0 || i3 == 0) {
            return 0;
        }
        int[] iArr = this.b;
        return this.a[(iArr[i2] + iArr[i3]) % (this.d - 1)];
    }

    public final String toString() {
        return "GF(0x" + Integer.toHexString(this.e) + ',' + this.d + ')';
    }
}
