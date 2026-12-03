package x;

import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class h30 implements xs0 {
    public static final Pattern f = Pattern.compile("[0-9]+");

    public static int a(boolean[] zArr, int i, int[] iArr, boolean z) {
        int i2 = 0;
        for (int i3 : iArr) {
            int i4 = 0;
            while (i4 < i3) {
                zArr[i] = z;
                i4++;
                i++;
            }
            i2 += i3;
            z = !z;
        }
        return i2;
    }

    public static void b(String str) {
        if (!f.matcher(str).matches()) {
            throw new IllegalArgumentException("Input should only contain digits 0-9");
        }
    }

    @Override // x.xs0
    public final t8 c(String str, d8 d8Var, int i, int i2) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Negative size is not allowed. Input: " + i + 'x' + i2);
        }
        Set setG = g();
        if (setG != null && !setG.contains(d8Var)) {
            throw new IllegalArgumentException("Can only encode " + setG + ", but got " + d8Var);
        }
        int iF = f();
        boolean[] zArrE = e(str);
        int length = zArrE.length;
        int i3 = iF + length;
        int iMax = Math.max(i, i3);
        int iMax2 = Math.max(1, i2);
        int i4 = iMax / i3;
        int i5 = (iMax - (length * i4)) / 2;
        t8 t8Var = new t8(iMax, iMax2);
        int i6 = 0;
        while (i6 < length) {
            if (zArrE[i6]) {
                t8Var.c(i5, 0, i4, iMax2);
            }
            i6++;
            i5 += i4;
        }
        return t8Var;
    }

    public abstract boolean[] d(String str);

    public boolean[] e(String str) {
        return d(str);
    }

    public int f() {
        return 10;
    }

    public abstract Set g();
}
