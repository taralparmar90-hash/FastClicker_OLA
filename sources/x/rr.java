package x;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class rr extends h30 {
    public static final int[] g = {1, 1, 1, 1};
    public static final int[] h = {3, 1, 1};
    public static final int[][] i = {new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    @Override // x.h30
    public final boolean[] d(String str) {
        int length = str.length();
        if (length % 2 != 0) {
            throw new IllegalArgumentException("The length of the input should be even");
        }
        if (length > 80) {
            throw new IllegalArgumentException(th0.f("Requested contents should be less than 80 digits long, but got ", length));
        }
        h30.b(str);
        boolean[] zArr = new boolean[(length * 9) + 9];
        int iA = h30.a(zArr, 0, g, true);
        for (int i2 = 0; i2 < length; i2 += 2) {
            int iDigit = Character.digit(str.charAt(i2), 10);
            int iDigit2 = Character.digit(str.charAt(i2 + 1), 10);
            int[] iArr = new int[10];
            for (int i3 = 0; i3 < 5; i3++) {
                int i4 = i3 * 2;
                int[][] iArr2 = i;
                iArr[i4] = iArr2[iDigit][i3];
                iArr[i4 + 1] = iArr2[iDigit2][i3];
            }
            iA += h30.a(zArr, iA, iArr, true);
        }
        h30.a(zArr, iA, h, true);
        return zArr;
    }

    @Override // x.h30
    public final Set g() {
        return Collections.singleton(d8.n);
    }
}
