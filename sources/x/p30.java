package x;

import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class p30 {
    public static final byte[] c;
    public static final byte[] a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 38, 13, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, 61, 94, 0, 32, 0, 0, 0};
    public static final byte[] b = {59, 60, 62, 64, 91, 92, 93, 95, 96, 126, 33, 13, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, 40, 41, 63, 123, 125, 39, 0};
    public static final byte[] d = new byte[128];
    public static final Charset e = StandardCharsets.ISO_8859_1;

    static {
        byte[] bArr = new byte[128];
        c = bArr;
        Arrays.fill(bArr, (byte) -1);
        int i = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr2 = a;
            if (i2 >= bArr2.length) {
                break;
            }
            byte b2 = bArr2[i2];
            if (b2 > 0) {
                c[b2] = (byte) i2;
            }
            i2++;
        }
        Arrays.fill(d, (byte) -1);
        while (true) {
            byte[] bArr3 = b;
            if (i >= bArr3.length) {
                return;
            }
            byte b3 = bArr3[i];
            if (b3 > 0) {
                d[b3] = (byte) i;
            }
            i++;
        }
    }

    public static void a(byte[] bArr, int i, int i2, StringBuilder sb) {
        sb.append((i == 1 && i2 == 0) ? (char) 913 : i % 6 == 0 ? (char) 924 : (char) 901);
        int i3 = 0;
        if (i >= 6) {
            char[] cArr = new char[5];
            int i4 = 0;
            while (i - i4 >= 6) {
                long j = 0;
                for (int i5 = 0; i5 < 6; i5++) {
                    j = (j << 8) + ((long) (bArr[i4 + i5] & 255));
                }
                for (int i6 = 0; i6 < 5; i6++) {
                    cArr[i6] = (char) (j % 900);
                    j /= 900;
                }
                for (int i7 = 4; i7 >= 0; i7--) {
                    sb.append(cArr[i7]);
                }
                i4 += 6;
            }
            i3 = i4;
        }
        while (i3 < i) {
            sb.append((char) (bArr[i3] & 255));
            i3++;
        }
    }

    public static void b(ii iiVar, int i, int i2, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder((i2 / 3) + 1);
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(0L);
        int i3 = 0;
        while (i3 < i2) {
            sb2.setLength(0);
            int iMin = Math.min(44, i2 - i3);
            StringBuilder sb3 = new StringBuilder("1");
            int i4 = i + i3;
            sb3.append((Object) iiVar.subSequence(i4, i4 + iMin));
            BigInteger bigInteger = new BigInteger(sb3.toString());
            do {
                sb2.append((char) bigInteger.mod(bigIntegerValueOf).intValue());
                bigInteger = bigInteger.divide(bigIntegerValueOf);
            } while (!bigInteger.equals(bigIntegerValueOf2));
            for (int length = sb2.length() - 1; length >= 0; length--) {
                sb.append(sb2.charAt(length));
            }
            i3 += iMin;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x000e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    /* JADX WARN: Code duplicated, block: B:83:0x00cf A[EDGE_INSN: B:83:0x00cf->B:62:0x00cf BREAK  A[LOOP:0: B:3:0x000e->B:101:0x000e], SYNTHETIC] */
    public static int c(int i, int i2, int i3, ii iiVar, StringBuilder sb) throws ys0 {
        byte b2;
        char c2;
        int i4;
        char cCharAt;
        StringBuilder sb2 = new StringBuilder(i2);
        int i5 = i3;
        int i6 = 0;
        while (true) {
            int i7 = i + i6;
            if (!iiVar.a(i7)) {
                char cCharAt2 = iiVar.charAt(i7);
                byte[] bArr = d;
                byte[] bArr2 = c;
                if (i5 == 0) {
                    if (!f(cCharAt2)) {
                        if (!e(cCharAt2)) {
                            if (bArr2[cCharAt2] == -1) {
                                sb2.append((char) 29);
                                b2 = bArr[cCharAt2];
                                c2 = (char) b2;
                                sb2.append(c2);
                                i6++;
                                if (i6 >= i2) {
                                    break;
                                    break;
                                }
                            } else {
                                sb2.append((char) 28);
                                i5 = 2;
                            }
                        } else {
                            sb2.append((char) 27);
                            i5 = 1;
                        }
                    } else {
                        if (cCharAt2 == ' ') {
                            c2 = 26;
                        } else {
                            i4 = cCharAt2 - 'A';
                            c2 = (char) i4;
                        }
                        sb2.append(c2);
                        i6++;
                        if (i6 >= i2) {
                            break;
                            break;
                        }
                    }
                } else {
                    if (i5 == 1) {
                        if (e(cCharAt2)) {
                            if (cCharAt2 == ' ') {
                                c2 = 26;
                            } else {
                                i4 = cCharAt2 - 'a';
                            }
                            sb2.append(c2);
                            i6++;
                            if (i6 >= i2) {
                                break;
                                break;
                            }
                        } else if (f(cCharAt2)) {
                            sb2.append((char) 27);
                            i4 = cCharAt2 - 'A';
                        } else if (bArr2[cCharAt2] != -1) {
                            sb2.append((char) 28);
                            i5 = 2;
                        } else {
                            sb2.append((char) 29);
                            b2 = bArr[cCharAt2];
                        }
                        c2 = (char) i4;
                        sb2.append(c2);
                        i6++;
                        if (i6 >= i2) {
                            break;
                            break;
                        }
                    } else if (i5 != 2) {
                        b2 = bArr[cCharAt2];
                        if (b2 == -1) {
                            sb2.append((char) 29);
                            i5 = 0;
                        }
                    } else {
                        byte b3 = bArr2[cCharAt2];
                        if (b3 != -1) {
                            c2 = (char) b3;
                            sb2.append(c2);
                            i6++;
                            if (i6 >= i2) {
                                break;
                            }
                        } else if (f(cCharAt2)) {
                            sb2.append((char) 28);
                            i5 = 0;
                        } else if (e(cCharAt2)) {
                            sb2.append((char) 27);
                            i5 = 1;
                        } else {
                            int i8 = i7 + 1;
                            if (i8 >= i2 || iiVar.a(i8) || bArr[iiVar.charAt(i8)] == -1) {
                                sb2.append((char) 29);
                                b2 = bArr[cCharAt2];
                            } else {
                                sb2.append((char) 25);
                                i5 = 3;
                            }
                        }
                    }
                    c2 = (char) b2;
                    sb2.append(c2);
                    i6++;
                    if (i6 >= i2) {
                        break;
                        break;
                    }
                }
            } else {
                d(iiVar.c(i7), sb);
                i6++;
            }
        }
        int length = sb2.length();
        char c3 = 0;
        for (int i9 = 0; i9 < length; i9++) {
            if (i9 % 2 != 0) {
                cCharAt = (char) (sb2.charAt(i9) + (c3 * 30));
                sb.append(cCharAt);
            } else {
                cCharAt = sb2.charAt(i9);
            }
            c3 = cCharAt;
        }
        if (length % 2 != 0) {
            sb.append((char) ((c3 * 30) + 29));
        }
        return i5;
    }

    public static void d(int i, StringBuilder sb) throws ys0 {
        char c2;
        if (i < 0 || i >= 900) {
            if (i < 810900) {
                sb.append((char) 926);
                sb.append((char) ((i / 900) - 1));
                i %= 900;
            } else {
                if (i >= 811800) {
                    throw new ys0(th0.f("ECI number not in valid range from 0..811799, but was ", i));
                }
                sb.append((char) 925);
                c2 = (char) (810900 - i);
            }
            sb.append(c2);
        }
        sb.append((char) 927);
        c2 = (char) i;
        sb.append(c2);
    }

    public static boolean e(char c2) {
        return c2 == ' ' || (c2 >= 'a' && c2 <= 'z');
    }

    public static boolean f(char c2) {
        return c2 == ' ' || (c2 >= 'A' && c2 <= 'Z');
    }
}
