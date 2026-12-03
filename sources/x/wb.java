package x;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class wb extends h30 {
    public static final char[] g;
    public static final char[] h = {'T', 'N', '*', 'E'};
    public static final char[] i = {'/', ':', '+', '.'};
    public static final char j;

    static {
        char[] cArr = {'A', 'B', 'C', 'D'};
        g = cArr;
        j = cArr[0];
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007b  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:56:0x0102  */
    /* JADX WARN: Code duplicated, block: B:60:0x010a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0113 A[LOOP:2: B:58:0x0105->B:63:0x0113, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x011d  */
    /* JADX WARN: Code duplicated, block: B:76:0x013b  */
    /* JADX WARN: Code duplicated, block: B:87:0x013f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x010e A[SYNTHETIC] */
    @Override // x.h30
    public final boolean[] d(String str) {
        StringBuilder sb;
        int i2;
        int i3;
        boolean[] zArr;
        int i4;
        int i5;
        char upperCase;
        int i6;
        char[] cArr;
        int i7;
        int i8;
        int i9;
        boolean z;
        int length = str.length();
        char c = j;
        if (length >= 2) {
            char upperCase2 = Character.toUpperCase(str.charAt(0));
            char upperCase3 = Character.toUpperCase(str.charAt(str.length() - 1));
            char[] cArr2 = g;
            boolean zR0 = vb.r0(cArr2, upperCase2);
            boolean zR1 = vb.r0(cArr2, upperCase3);
            char[] cArr3 = h;
            boolean zR2 = vb.r0(cArr3, upperCase2);
            boolean zR3 = vb.r0(cArr3, upperCase3);
            if (zR0) {
                if (!zR1) {
                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
                }
            } else if (!zR2) {
                if (zR1 || zR3) {
                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
                }
                sb = new StringBuilder();
            } else if (!zR3) {
                throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
            }
            i2 = 20;
            for (i3 = 1; i3 < str.length() - 1; i3++) {
                if (!Character.isDigit(str.charAt(i3)) || str.charAt(i3) == '-' || str.charAt(i3) == '$') {
                    i2 += 9;
                } else {
                    if (!vb.r0(i, str.charAt(i3))) {
                        throw new IllegalArgumentException("Cannot encode : '" + str.charAt(i3) + '\'');
                    }
                    i2 += 10;
                }
            }
            zArr = new boolean[(str.length() - 1) + i2];
            i5 = 0;
            for (i4 = 0; i4 < str.length(); i4++) {
                upperCase = Character.toUpperCase(str.charAt(i4));
                if (i4 != 0 || i4 == str.length() - 1) {
                    if (upperCase == '*') {
                        upperCase = 'C';
                    } else if (upperCase == 'E') {
                        upperCase = 'D';
                    } else if (upperCase == 'N') {
                        upperCase = 'B';
                    } else if (upperCase == 'T') {
                        upperCase = 'A';
                    }
                }
                i6 = 0;
                while (true) {
                    cArr = vb.p;
                    if (i6 < cArr.length) {
                        i7 = 0;
                        break;
                    }
                    if (upperCase == cArr[i6]) {
                        i7 = vb.q[i6];
                        break;
                    }
                    i6++;
                }
                i8 = 0;
                i9 = 0;
                z = true;
                while (i8 < 7) {
                    zArr[i5] = z;
                    i5++;
                    if (((i7 >> (6 - i8)) & 1) != 0 || i9 == 1) {
                        z = !z;
                        i8++;
                        i9 = 0;
                    } else {
                        i9++;
                    }
                }
                if (i4 < str.length() - 1) {
                    zArr[i5] = false;
                    i5++;
                }
            }
            return zArr;
        }
        sb = new StringBuilder();
        sb.append(c);
        sb.append(str);
        sb.append(c);
        str = sb.toString();
        i2 = 20;
        while (i3 < str.length() - 1) {
            if (Character.isDigit(str.charAt(i3))) {
                i2 += 9;
            } else {
                i2 += 9;
            }
        }
        zArr = new boolean[(str.length() - 1) + i2];
        i5 = 0;
        while (i4 < str.length()) {
            upperCase = Character.toUpperCase(str.charAt(i4));
            if (i4 != 0) {
                if (upperCase == '*') {
                    upperCase = 'C';
                } else if (upperCase == 'E') {
                    upperCase = 'D';
                } else if (upperCase == 'N') {
                    upperCase = 'B';
                } else if (upperCase == 'T') {
                    upperCase = 'A';
                }
            } else if (upperCase == '*') {
                upperCase = 'C';
            } else if (upperCase == 'E') {
                upperCase = 'D';
            } else if (upperCase == 'N') {
                upperCase = 'B';
            } else if (upperCase == 'T') {
                upperCase = 'A';
            }
            i6 = 0;
            while (true) {
                cArr = vb.p;
                if (i6 < cArr.length) {
                    i7 = 0;
                    break;
                }
                if (upperCase == cArr[i6]) {
                    i7 = vb.q[i6];
                    break;
                }
                i6++;
            }
            i8 = 0;
            i9 = 0;
            z = true;
            while (i8 < 7) {
                zArr[i5] = z;
                i5++;
                if (((i7 >> (6 - i8)) & 1) != 0) {
                }
                z = !z;
                i8++;
                i9 = 0;
            }
            if (i4 < str.length() - 1) {
                zArr[i5] = false;
                i5++;
            }
        }
        return zArr;
    }

    @Override // x.h30
    public final Set g() {
        return Collections.singleton(d8.g);
    }
}
