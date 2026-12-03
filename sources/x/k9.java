package x;

import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class k9 implements m9, l9, Cloneable, ByteChannel {
    public cg0 f;
    public long g;

    @Override // x.m9
    public final byte A() {
        if (this.g == 0) {
            throw new EOFException();
        }
        cg0 cg0Var = this.f;
        yn0.j(cg0Var);
        int i = cg0Var.b;
        int i2 = cg0Var.c;
        int i3 = i + 1;
        byte b = cg0Var.a[i];
        this.g--;
        if (i3 == i2) {
            this.f = cg0Var.a();
            dg0.a(cg0Var);
        } else {
            cg0Var.b = i3;
        }
        return b;
    }

    @Override // x.m9
    public final void B(k9 k9Var, long j) throws EOFException {
        yn0.m(k9Var, "sink");
        long j2 = this.g;
        if (j2 >= j) {
            k9Var.o(this, j);
        } else {
            k9Var.o(this, j2);
            throw new EOFException();
        }
    }

    public final int C(byte[] bArr, int i, int i2) {
        o6.g(bArr.length, i, i2);
        cg0 cg0Var = this.f;
        if (cg0Var == null) {
            return -1;
        }
        int iMin = Math.min(i2, cg0Var.c - cg0Var.b);
        int i3 = cg0Var.b;
        i7.x1(i, i3, i3 + iMin, cg0Var.a, bArr);
        int i4 = cg0Var.b + iMin;
        cg0Var.b = i4;
        this.g -= (long) iMin;
        if (i4 == cg0Var.c) {
            this.f = cg0Var.a();
            dg0.a(cg0Var);
        }
        return iMin;
    }

    public final j9 D(j9 j9Var) {
        yn0.m(j9Var, "unsafeCursor");
        byte[] bArr = b.a;
        if (j9Var == o6.d) {
            j9Var = new j9();
        }
        if (j9Var.f != null) {
            throw new IllegalStateException("already attached to a buffer".toString());
        }
        j9Var.f = this;
        j9Var.g = true;
        return j9Var;
    }

    public final byte[] E(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        }
        if (this.g < j) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j];
        f(bArr);
        return bArr;
    }

    public final String F(long j, Charset charset) throws EOFException {
        yn0.m(charset, "charset");
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        }
        if (this.g < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        cg0 cg0Var = this.f;
        yn0.j(cg0Var);
        int i = cg0Var.b;
        if (((long) i) + j > cg0Var.c) {
            return new String(E(j), charset);
        }
        int i2 = (int) j;
        String str = new String(cg0Var.a, i, i2, charset);
        int i3 = cg0Var.b + i2;
        cg0Var.b = i3;
        this.g -= j;
        if (i3 == cg0Var.c) {
            this.f = cg0Var.a();
            dg0.a(cg0Var);
        }
        return str;
    }

    public final String G() {
        return F(this.g, ab.a);
    }

    public final p9 H(int i) {
        if (i == 0) {
            return p9.i;
        }
        o6.g(this.g, 0L, i);
        cg0 cg0Var = this.f;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            yn0.j(cg0Var);
            int i5 = cg0Var.c;
            int i6 = cg0Var.b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            cg0Var = cg0Var.f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        cg0 cg0Var2 = this.f;
        int i7 = 0;
        while (i2 < i) {
            yn0.j(cg0Var2);
            bArr[i7] = cg0Var2.a;
            i2 += cg0Var2.c - cg0Var2.b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = cg0Var2.b;
            cg0Var2.d = true;
            i7++;
            cg0Var2 = cg0Var2.f;
        }
        return new eg0(bArr, iArr);
    }

    public final cg0 I(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        cg0 cg0Var = this.f;
        if (cg0Var == null) {
            cg0 cg0VarB = dg0.b();
            this.f = cg0VarB;
            cg0VarB.g = cg0VarB;
            cg0VarB.f = cg0VarB;
            return cg0VarB;
        }
        cg0 cg0Var2 = cg0Var.g;
        yn0.j(cg0Var2);
        if (cg0Var2.c + i <= 8192 && cg0Var2.e) {
            return cg0Var2;
        }
        cg0 cg0VarB2 = dg0.b();
        cg0Var2.b(cg0VarB2);
        return cg0VarB2;
    }

    public final void J(p9 p9Var) {
        yn0.m(p9Var, "byteString");
        p9Var.k(this, p9Var.c());
    }

    public final void K(byte[] bArr) {
        yn0.m(bArr, "source");
        L(bArr, 0, bArr.length);
    }

    public final void L(byte[] bArr, int i, int i2) {
        yn0.m(bArr, "source");
        long j = i2;
        o6.g(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            cg0 cg0VarI = I(1);
            int iMin = Math.min(i3 - i, 8192 - cg0VarI.c);
            int i4 = i + iMin;
            i7.x1(cg0VarI.c, i, i4, bArr, cg0VarI.a);
            cg0VarI.c += iMin;
            i = i4;
        }
        this.g += j;
    }

    public final void M(k9 k9Var) {
        yn0.m(k9Var, "source");
        while (k9Var.x(this, 8192L) != -1) {
        }
    }

    public final void N(int i) {
        cg0 cg0VarI = I(1);
        int i2 = cg0VarI.c;
        cg0VarI.c = i2 + 1;
        cg0VarI.a[i2] = (byte) i;
        this.g++;
    }

    public final void O(long j) {
        if (j == 0) {
            N(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        cg0 cg0VarI = I(i);
        int i2 = cg0VarI.c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            cg0VarI.a[i3] = b.a[(int) (15 & j)];
            j >>>= 4;
        }
        cg0VarI.c += i;
        this.g += (long) i;
    }

    public final void P(int i) {
        cg0 cg0VarI = I(4);
        int i2 = cg0VarI.c;
        byte[] bArr = cg0VarI.a;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        cg0VarI.c = i2 + 4;
        this.g += 4;
    }

    public final void Q(int i) {
        cg0 cg0VarI = I(2);
        int i2 = cg0VarI.c;
        byte[] bArr = cg0VarI.a;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        cg0VarI.c = i2 + 2;
        this.g += 2;
    }

    public final void R(String str) {
        yn0.m(str, "string");
        S(str, 0, str.length());
    }

    public final void S(String str, int i, int i2) {
        char cCharAt;
        long j;
        long j2;
        yn0.m(str, "string");
        if (i < 0) {
            throw new IllegalArgumentException(th0.f("beginIndex < 0: ", i).toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i2 + " < " + i).toString());
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i2 + " > " + str.length()).toString());
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                cg0 cg0VarI = I(1);
                int i3 = cg0VarI.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                byte[] bArr = cg0VarI.a;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = cg0VarI.c;
                int i6 = (i3 + i) - i5;
                cg0VarI.c = i5 + i6;
                this.g += (long) i6;
            } else {
                if (cCharAt2 < 2048) {
                    cg0 cg0VarI2 = I(2);
                    int i7 = cg0VarI2.c;
                    byte[] bArr2 = cg0VarI2.a;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    cg0VarI2.c = i7 + 2;
                    j = this.g;
                    j2 = 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    cg0 cg0VarI3 = I(3);
                    int i8 = cg0VarI3.c;
                    byte[] bArr3 = cg0VarI3.a;
                    bArr3[i8] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    cg0VarI3.c = i8 + 3;
                    j = this.g;
                    j2 = 3;
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        N(63);
                        i = i9;
                    } else {
                        int i10 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        cg0 cg0VarI4 = I(4);
                        int i11 = cg0VarI4.c;
                        byte[] bArr4 = cg0VarI4.a;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        cg0VarI4.c = i11 + 4;
                        this.g += 4;
                        i += 2;
                    }
                }
                this.g = j + j2;
                i++;
            }
        }
    }

    public final void T(int i) {
        String str;
        long j;
        long j2;
        if (i < 128) {
            N(i);
            return;
        }
        if (i < 2048) {
            cg0 cg0VarI = I(2);
            int i2 = cg0VarI.c;
            byte[] bArr = cg0VarI.a;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            cg0VarI.c = i2 + 2;
            j = this.g;
            j2 = 2;
        } else {
            if (55296 <= i && i < 57344) {
                N(63);
                return;
            }
            if (i < 65536) {
                cg0 cg0VarI2 = I(3);
                int i3 = cg0VarI2.c;
                byte[] bArr2 = cg0VarI2.a;
                bArr2[i3] = (byte) ((i >> 12) | 224);
                bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
                bArr2[i3 + 2] = (byte) ((i & 63) | 128);
                cg0VarI2.c = i3 + 3;
                j = this.g;
                j2 = 3;
            } else {
                if (i > 1114111) {
                    StringBuilder sb = new StringBuilder("Unexpected code point: 0x");
                    if (i != 0) {
                        char[] cArr = va0.k;
                        int i4 = 0;
                        char[] cArr2 = {cArr[(i >> 28) & 15], cArr[(i >> 24) & 15], cArr[(i >> 20) & 15], cArr[(i >> 16) & 15], cArr[(i >> 12) & 15], cArr[(i >> 8) & 15], cArr[(i >> 4) & 15], cArr[i & 15]};
                        while (i4 < 8 && cArr2[i4] == '0') {
                            i4++;
                        }
                        if (i4 < 0) {
                            throw new IndexOutOfBoundsException(th0.g("startIndex: ", i4, ", endIndex: 8, size: 8"));
                        }
                        if (i4 > 8) {
                            throw new IllegalArgumentException(th0.g("startIndex: ", i4, " > endIndex: 8"));
                        }
                        str = new String(cArr2, i4, 8 - i4);
                    } else {
                        str = "0";
                    }
                    sb.append(str);
                    throw new IllegalArgumentException(sb.toString());
                }
                cg0 cg0VarI3 = I(4);
                int i5 = cg0VarI3.c;
                byte[] bArr3 = cg0VarI3.a;
                bArr3[i5] = (byte) ((i >> 18) | 240);
                bArr3[i5 + 1] = (byte) (((i >> 12) & 63) | 128);
                bArr3[i5 + 2] = (byte) (((i >> 6) & 63) | 128);
                bArr3[i5 + 3] = (byte) ((i & 63) | 128);
                cg0VarI3.c = i5 + 4;
                j = this.g;
                j2 = 4;
            }
        }
        this.g = j + j2;
    }

    public final void a(k9 k9Var, long j, long j2) {
        yn0.m(k9Var, "out");
        o6.g(this.g, j, j2);
        if (j2 == 0) {
            return;
        }
        k9Var.g += j2;
        cg0 cg0Var = this.f;
        while (true) {
            yn0.j(cg0Var);
            long j3 = cg0Var.c - cg0Var.b;
            if (j < j3) {
                break;
            }
            j -= j3;
            cg0Var = cg0Var.f;
        }
        while (j2 > 0) {
            yn0.j(cg0Var);
            cg0 cg0VarC = cg0Var.c();
            int i = cg0VarC.b + ((int) j);
            cg0VarC.b = i;
            cg0VarC.c = Math.min(i + ((int) j2), cg0VarC.c);
            cg0 cg0Var2 = k9Var.f;
            if (cg0Var2 == null) {
                cg0VarC.g = cg0VarC;
                cg0VarC.f = cg0VarC;
                k9Var.f = cg0VarC;
            } else {
                cg0 cg0Var3 = cg0Var2.g;
                yn0.j(cg0Var3);
                cg0Var3.b(cg0VarC);
            }
            j2 -= (long) (cg0VarC.c - cg0VarC.b);
            cg0Var = cg0Var.f;
            j = 0;
        }
    }

    @Override // x.m9, x.l9
    public final k9 b() {
        return this;
    }

    @Override // x.vh0
    public final tk0 c() {
        return tk0.d;
    }

    public final Object clone() {
        k9 k9Var = new k9();
        if (this.g != 0) {
            cg0 cg0Var = this.f;
            yn0.j(cg0Var);
            cg0 cg0VarC = cg0Var.c();
            k9Var.f = cg0VarC;
            cg0VarC.g = cg0VarC;
            cg0VarC.f = cg0VarC;
            for (cg0 cg0Var2 = cg0Var.f; cg0Var2 != cg0Var; cg0Var2 = cg0Var2.f) {
                cg0 cg0Var3 = cg0VarC.g;
                yn0.j(cg0Var3);
                yn0.j(cg0Var2);
                cg0Var3.b(cg0Var2.c());
            }
            k9Var.g = this.g;
        }
        return k9Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, x.mh0
    public final void close() {
    }

    @Override // x.l9
    public final /* bridge */ /* synthetic */ l9 d(byte[] bArr) {
        K(bArr);
        return this;
    }

    @Override // x.l9
    public final /* bridge */ /* synthetic */ l9 e(p9 p9Var) {
        J(p9Var);
        return this;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof k9) {
                long j = this.g;
                k9 k9Var = (k9) obj;
                if (j == k9Var.g) {
                    if (j != 0) {
                        cg0 cg0Var = this.f;
                        yn0.j(cg0Var);
                        cg0 cg0Var2 = k9Var.f;
                        yn0.j(cg0Var2);
                        int i = cg0Var.b;
                        int i2 = cg0Var2.b;
                        long j2 = 0;
                        while (j2 < this.g) {
                            long jMin = Math.min(cg0Var.c - i, cg0Var2.c - i2);
                            long j3 = 0;
                            while (j3 < jMin) {
                                int i3 = i + 1;
                                byte b = cg0Var.a[i];
                                int i4 = i2 + 1;
                                if (b == cg0Var2.a[i2]) {
                                    j3++;
                                    i2 = i4;
                                    i = i3;
                                }
                            }
                            if (i == cg0Var.c) {
                                cg0 cg0Var3 = cg0Var.f;
                                yn0.j(cg0Var3);
                                i = cg0Var3.b;
                                cg0Var = cg0Var3;
                            }
                            if (i2 == cg0Var2.c) {
                                cg0Var2 = cg0Var2.f;
                                yn0.j(cg0Var2);
                                i2 = cg0Var2.b;
                            }
                            j2 += jMin;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // x.m9
    public final void f(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int iC = C(bArr, i, bArr.length - i);
            if (iC == -1) {
                throw new EOFException();
            }
            i += iC;
        }
    }

    @Override // x.l9, x.mh0, java.io.Flushable
    public final void flush() {
    }

    @Override // x.l9
    public final l9 g() {
        return this;
    }

    @Override // x.l9
    public final /* bridge */ /* synthetic */ l9 h(long j) {
        O(j);
        return this;
    }

    public final int hashCode() {
        cg0 cg0Var = this.f;
        if (cg0Var == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = cg0Var.c;
            for (int i3 = cg0Var.b; i3 < i2; i3++) {
                i = (i * 31) + cg0Var.a[i3];
            }
            cg0Var = cg0Var.f;
            yn0.j(cg0Var);
        } while (cg0Var != this.f);
        return i;
    }

    @Override // x.m9
    public final p9 i(long j) {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        }
        if (this.g < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new p9(E(j));
        }
        p9 p9VarH = H((int) j);
        k(j);
        return p9VarH;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // x.m9
    public final String j(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j).toString());
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jP = p((byte) 10, 0L, j2);
        if (jP != -1) {
            return b.a(this, jP);
        }
        if (j2 < this.g && n(j2 - 1) == 13 && n(j2) == 10) {
            return b.a(this, j2);
        }
        k9 k9Var = new k9();
        a(k9Var, 0L, Math.min(32, this.g));
        throw new EOFException("\\n not found: limit=" + Math.min(this.g, j) + " content=" + k9Var.i(k9Var.g).d() + (char) 8230);
    }

    @Override // x.m9
    public final void k(long j) throws EOFException {
        while (j > 0) {
            cg0 cg0Var = this.f;
            if (cg0Var == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, cg0Var.c - cg0Var.b);
            long j2 = iMin;
            this.g -= j2;
            j -= j2;
            int i = cg0Var.b + iMin;
            cg0Var.b = i;
            if (i == cg0Var.c) {
                this.f = cg0Var.a();
                dg0.a(cg0Var);
            }
        }
    }

    @Override // x.m9
    public final short l() throws EOFException {
        if (this.g < 2) {
            throw new EOFException();
        }
        cg0 cg0Var = this.f;
        yn0.j(cg0Var);
        int i = cg0Var.b;
        int i2 = cg0Var.c;
        if (i2 - i < 2) {
            return (short) (((A() & 255) << 8) | (A() & 255));
        }
        int i3 = i + 1;
        byte[] bArr = cg0Var.a;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.g -= 2;
        if (i5 == i2) {
            this.f = cg0Var.a();
            dg0.a(cg0Var);
        } else {
            cg0Var.b = i5;
        }
        return (short) i6;
    }

    @Override // x.l9
    public final /* bridge */ /* synthetic */ l9 m(int i) {
        Q(i);
        return this;
    }

    public final byte n(long j) {
        o6.g(this.g, j, 1L);
        cg0 cg0Var = this.f;
        if (cg0Var == null) {
            yn0.j(null);
            throw null;
        }
        long j2 = this.g;
        if (j2 - j < j) {
            while (j2 > j) {
                cg0Var = cg0Var.g;
                yn0.j(cg0Var);
                j2 -= (long) (cg0Var.c - cg0Var.b);
            }
            return cg0Var.a[(int) ((((long) cg0Var.b) + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = cg0Var.c;
            int i2 = cg0Var.b;
            long j4 = ((long) (i - i2)) + j3;
            if (j4 > j) {
                return cg0Var.a[(int) ((((long) i2) + j) - j3)];
            }
            cg0Var = cg0Var.f;
            yn0.j(cg0Var);
            j3 = j4;
        }
    }

    @Override // x.mh0
    public final void o(k9 k9Var, long j) {
        cg0 cg0VarB;
        yn0.m(k9Var, "source");
        if (k9Var == this) {
            throw new IllegalArgumentException("source == this".toString());
        }
        o6.g(k9Var.g, 0L, j);
        while (j > 0) {
            cg0 cg0Var = k9Var.f;
            yn0.j(cg0Var);
            int i = cg0Var.c;
            cg0 cg0Var2 = k9Var.f;
            yn0.j(cg0Var2);
            long j2 = i - cg0Var2.b;
            int i2 = 0;
            if (j < j2) {
                cg0 cg0Var3 = this.f;
                cg0 cg0Var4 = cg0Var3 != null ? cg0Var3.g : null;
                if (cg0Var4 != null && cg0Var4.e) {
                    if ((((long) cg0Var4.c) + j) - ((long) (cg0Var4.d ? 0 : cg0Var4.b)) <= 8192) {
                        cg0 cg0Var5 = k9Var.f;
                        yn0.j(cg0Var5);
                        cg0Var5.d(cg0Var4, (int) j);
                        k9Var.g -= j;
                        this.g += j;
                        return;
                    }
                }
                cg0 cg0Var6 = k9Var.f;
                yn0.j(cg0Var6);
                int i3 = (int) j;
                if (i3 <= 0 || i3 > cg0Var6.c - cg0Var6.b) {
                    throw new IllegalArgumentException("byteCount out of range".toString());
                }
                if (i3 >= 1024) {
                    cg0VarB = cg0Var6.c();
                } else {
                    cg0VarB = dg0.b();
                    int i4 = cg0Var6.b;
                    i7.x1(0, i4, i4 + i3, cg0Var6.a, cg0VarB.a);
                }
                cg0VarB.c = cg0VarB.b + i3;
                cg0Var6.b += i3;
                cg0 cg0Var7 = cg0Var6.g;
                yn0.j(cg0Var7);
                cg0Var7.b(cg0VarB);
                k9Var.f = cg0VarB;
            }
            cg0 cg0Var8 = k9Var.f;
            yn0.j(cg0Var8);
            long j3 = cg0Var8.c - cg0Var8.b;
            k9Var.f = cg0Var8.a();
            cg0 cg0Var9 = this.f;
            if (cg0Var9 == null) {
                this.f = cg0Var8;
                cg0Var8.g = cg0Var8;
                cg0Var8.f = cg0Var8;
            } else {
                cg0 cg0Var10 = cg0Var9.g;
                yn0.j(cg0Var10);
                cg0Var10.b(cg0Var8);
                cg0 cg0Var11 = cg0Var8.g;
                if (cg0Var11 == cg0Var8) {
                    throw new IllegalStateException("cannot compact".toString());
                }
                yn0.j(cg0Var11);
                if (cg0Var11.e) {
                    int i5 = cg0Var8.c - cg0Var8.b;
                    cg0 cg0Var12 = cg0Var8.g;
                    yn0.j(cg0Var12);
                    int i6 = 8192 - cg0Var12.c;
                    cg0 cg0Var13 = cg0Var8.g;
                    yn0.j(cg0Var13);
                    if (!cg0Var13.d) {
                        cg0 cg0Var14 = cg0Var8.g;
                        yn0.j(cg0Var14);
                        i2 = cg0Var14.b;
                    }
                    if (i5 <= i6 + i2) {
                        cg0 cg0Var15 = cg0Var8.g;
                        yn0.j(cg0Var15);
                        cg0Var8.d(cg0Var15, i5);
                        cg0Var8.a();
                        dg0.a(cg0Var8);
                    }
                }
            }
            k9Var.g -= j3;
            this.g += j3;
            j -= j3;
        }
    }

    public final long p(byte b, long j, long j2) {
        cg0 cg0Var;
        long j3 = 0;
        if (0 > j || j > j2) {
            throw new IllegalArgumentException(("size=" + this.g + " fromIndex=" + j + " toIndex=" + j2).toString());
        }
        long j4 = this.g;
        if (j2 > j4) {
            j2 = j4;
        }
        if (j == j2 || (cg0Var = this.f) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                cg0Var = cg0Var.g;
                yn0.j(cg0Var);
                j4 -= (long) (cg0Var.c - cg0Var.b);
            }
            while (j4 < j2) {
                int iMin = (int) Math.min(cg0Var.c, (((long) cg0Var.b) + j2) - j4);
                for (int i = (int) ((((long) cg0Var.b) + j) - j4); i < iMin; i++) {
                    if (cg0Var.a[i] == b) {
                        return ((long) (i - cg0Var.b)) + j4;
                    }
                }
                j4 += (long) (cg0Var.c - cg0Var.b);
                cg0Var = cg0Var.f;
                yn0.j(cg0Var);
                j = j4;
            }
            return -1L;
        }
        while (true) {
            long j5 = ((long) (cg0Var.c - cg0Var.b)) + j3;
            if (j5 > j) {
                break;
            }
            cg0Var = cg0Var.f;
            yn0.j(cg0Var);
            j3 = j5;
        }
        while (j3 < j2) {
            int iMin2 = (int) Math.min(cg0Var.c, (((long) cg0Var.b) + j2) - j3);
            for (int i2 = (int) ((((long) cg0Var.b) + j) - j3); i2 < iMin2; i2++) {
                if (cg0Var.a[i2] == b) {
                    return ((long) (i2 - cg0Var.b)) + j3;
                }
            }
            j3 += (long) (cg0Var.c - cg0Var.b);
            cg0Var = cg0Var.f;
            yn0.j(cg0Var);
            j = j3;
        }
        return -1L;
    }

    @Override // x.m9
    public final int q() throws EOFException {
        if (this.g < 4) {
            throw new EOFException();
        }
        cg0 cg0Var = this.f;
        yn0.j(cg0Var);
        int i = cg0Var.b;
        int i2 = cg0Var.c;
        if (i2 - i < 4) {
            return ((A() & 255) << 24) | ((A() & 255) << 16) | ((A() & 255) << 8) | (A() & 255);
        }
        byte[] bArr = cg0Var.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = i4 | (bArr[i3] & 255);
        this.g -= 4;
        if (i5 == i2) {
            this.f = cg0Var.a();
            dg0.a(cg0Var);
        } else {
            cg0Var.b = i5;
        }
        return i6;
    }

    @Override // x.l9
    public final /* bridge */ /* synthetic */ l9 r(int i) {
        P(i);
        return this;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        yn0.m(byteBuffer, "sink");
        cg0 cg0Var = this.f;
        if (cg0Var == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), cg0Var.c - cg0Var.b);
        byteBuffer.put(cg0Var.a, cg0Var.b, iMin);
        int i = cg0Var.b + iMin;
        cg0Var.b = i;
        this.g -= (long) iMin;
        if (i == cg0Var.c) {
            this.f = cg0Var.a();
            dg0.a(cg0Var);
        }
        return iMin;
    }

    @Override // x.m9
    public final long s() throws EOFException {
        if (this.g < 8) {
            throw new EOFException();
        }
        cg0 cg0Var = this.f;
        yn0.j(cg0Var);
        int i = cg0Var.b;
        int i2 = cg0Var.c;
        if (i2 - i < 8) {
            return ((((long) q()) & 4294967295L) << 32) | (4294967295L & ((long) q()));
        }
        byte[] bArr = cg0Var.a;
        int i3 = i + 7;
        long j = ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8);
        int i4 = i + 8;
        long j2 = j | (((long) bArr[i3]) & 255);
        this.g -= 8;
        if (i4 == i2) {
            this.f = cg0Var.a();
            dg0.a(cg0Var);
        } else {
            cg0Var.b = i4;
        }
        return j2;
    }

    @Override // x.m9
    public final String t() {
        return j(Long.MAX_VALUE);
    }

    public final String toString() {
        long j = this.g;
        if (j <= 2147483647L) {
            return H((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.g).toString());
    }

    @Override // x.m9
    public final void u(long j) throws EOFException {
        if (this.g < j) {
            throw new EOFException();
        }
    }

    @Override // x.l9
    public final /* bridge */ /* synthetic */ l9 v(String str) {
        R(str);
        return this;
    }

    @Override // x.m9
    public final boolean w() {
        return this.g == 0;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        yn0.m(byteBuffer, "source");
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            cg0 cg0VarI = I(1);
            int iMin = Math.min(i, 8192 - cg0VarI.c);
            byteBuffer.get(cg0VarI.a, cg0VarI.c, iMin);
            i -= iMin;
            cg0VarI.c += iMin;
        }
        this.g += (long) iRemaining;
        return iRemaining;
    }

    @Override // x.vh0
    public final long x(k9 k9Var, long j) {
        yn0.m(k9Var, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        long j2 = this.g;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        k9Var.o(this, j);
        return j;
    }

    @Override // x.l9
    public final /* bridge */ /* synthetic */ l9 y(int i) {
        N(i);
        return this;
    }

    @Override // x.m9
    public final long z() throws EOFException {
        int i;
        if (this.g == 0) {
            throw new EOFException();
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            cg0 cg0Var = this.f;
            yn0.j(cg0Var);
            int i3 = cg0Var.b;
            int i4 = cg0Var.c;
            while (i3 < i4) {
                byte b = cg0Var.a[i3];
                if (b >= 48 && b <= 57) {
                    i = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i = b - 87;
                } else {
                    if (b < 65 || b > 70) {
                        z = true;
                        if (i2 != 0) {
                            break;
                        }
                        char[] cArr = va0.k;
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(new String(new char[]{cArr[(b >> 4) & 15], cArr[b & 15]})));
                    }
                    i = b - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    k9 k9Var = new k9();
                    k9Var.O(j);
                    k9Var.N(b);
                    throw new NumberFormatException("Number too large: ".concat(k9Var.G()));
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.f = cg0Var.a();
                dg0.a(cg0Var);
            } else {
                cg0Var.b = i3;
            }
            if (z) {
                break;
            }
        } while (this.f != null);
        this.g -= (long) i2;
        return j;
    }
}
