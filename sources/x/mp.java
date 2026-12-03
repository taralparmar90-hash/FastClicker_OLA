package x;

/* JADX INFO: loaded from: classes.dex */
public final class mp {
    public final lp a;
    public final int[] b;

    public mp(lp lpVar, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.a = lpVar;
        int length = iArr.length;
        int i = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.b = iArr;
            return;
        }
        while (i < length && iArr[i] == 0) {
            i++;
        }
        if (i == length) {
            this.b = new int[]{0};
            return;
        }
        int i2 = length - i;
        int[] iArr2 = new int[i2];
        this.b = iArr2;
        System.arraycopy(iArr, i, iArr2, 0, i2);
    }

    public final mp a(mp mpVar) {
        lp lpVar = mpVar.a;
        lp lpVar2 = this.a;
        if (!lpVar2.equals(lpVar)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (c()) {
            return mpVar;
        }
        if (mpVar.c()) {
            return this;
        }
        int[] iArr = this.b;
        int length = iArr.length;
        int[] iArr2 = mpVar.b;
        if (length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length2 = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length2);
        for (int i = length2; i < iArr.length; i++) {
            iArr3[i] = iArr2[i - length2] ^ iArr[i];
        }
        return new mp(lpVar2, iArr3);
    }

    public final int b() {
        return this.b.length - 1;
    }

    public final boolean c() {
        return this.b[0] == 0;
    }

    public final String toString() {
        char c;
        if (c()) {
            return "0";
        }
        StringBuilder sb = new StringBuilder(b() * 8);
        int iB = b();
        while (iB >= 0) {
            int[] iArr = this.b;
            int i = iArr[(iArr.length - 1) - iB];
            if (i != 0) {
                if (i < 0) {
                    sb.append(iB == b() ? "-" : " - ");
                    i = -i;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (iB == 0 || i != 1) {
                    lp lpVar = this.a;
                    if (i == 0) {
                        lpVar.getClass();
                        throw new IllegalArgumentException();
                    }
                    int i2 = lpVar.b[i];
                    if (i2 == 0) {
                        c = '1';
                    } else if (i2 == 1) {
                        c = 'a';
                    } else {
                        sb.append("a^");
                        sb.append(i2);
                    }
                    sb.append(c);
                }
                if (iB != 0) {
                    if (iB == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(iB);
                    }
                }
            }
            iB--;
        }
        return sb.toString();
    }
}
