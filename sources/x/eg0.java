package x;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
public final class eg0 extends p9 {
    public final transient byte[][] j;
    public final transient int[] k;

    public eg0(byte[][] bArr, int[] iArr) {
        super(p9.i.f);
        this.j = bArr;
        this.k = iArr;
    }

    @Override // x.p9
    public final String a() {
        throw null;
    }

    @Override // x.p9
    public final p9 b(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.j;
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.k;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            messageDigest.update(bArr[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        byte[] bArrDigest = messageDigest.digest();
        yn0.j(bArrDigest);
        return new p9(bArrDigest);
    }

    @Override // x.p9
    public final int c() {
        return this.k[this.j.length - 1];
    }

    @Override // x.p9
    public final String d() {
        return new p9(l()).d();
    }

    @Override // x.p9
    public final byte[] e() {
        return l();
    }

    @Override // x.p9
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p9) {
            p9 p9Var = (p9) obj;
            if (p9Var.c() == c() && h(p9Var, c())) {
                return true;
            }
        }
        return false;
    }

    @Override // x.p9
    public final byte f(int i) {
        byte[][] bArr = this.j;
        int length = bArr.length - 1;
        int[] iArr = this.k;
        o6.g(iArr[length], i, 1L);
        int iL = eq.L(this, i);
        return bArr[iL][(i - (iL == 0 ? 0 : iArr[iL - 1])) + iArr[bArr.length + iL]];
    }

    @Override // x.p9
    public final boolean g(int i, int i2, int i3, byte[] bArr) {
        yn0.m(bArr, "other");
        if (i < 0 || i > c() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int i4 = i3 + i;
        int iL = eq.L(this, i);
        while (i < i4) {
            int[] iArr = this.k;
            int i5 = iL == 0 ? 0 : iArr[iL - 1];
            int i6 = iArr[iL] - i5;
            byte[][] bArr2 = this.j;
            int i7 = iArr[bArr2.length + iL];
            int iMin = Math.min(i4, i6 + i5) - i;
            if (!o6.d((i - i5) + i7, i2, iMin, bArr2[iL], bArr)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iL++;
        }
        return true;
    }

    @Override // x.p9
    public final boolean h(p9 p9Var, int i) {
        yn0.m(p9Var, "other");
        if (c() - i < 0) {
            return false;
        }
        int iL = eq.L(this, 0);
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            int[] iArr = this.k;
            int i4 = iL == 0 ? 0 : iArr[iL - 1];
            int i5 = iArr[iL] - i4;
            byte[][] bArr = this.j;
            int i6 = iArr[bArr.length + iL];
            int iMin = Math.min(i, i5 + i4) - i2;
            if (!p9Var.g(i3, (i2 - i4) + i6, iMin, bArr[iL])) {
                return false;
            }
            i3 += iMin;
            i2 += iMin;
            iL++;
        }
        return true;
    }

    @Override // x.p9
    public final int hashCode() {
        int i = this.g;
        if (i != 0) {
            return i;
        }
        byte[][] bArr = this.j;
        int length = bArr.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            int[] iArr = this.k;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            byte[] bArr2 = bArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr2[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.g = i3;
        return i3;
    }

    @Override // x.p9
    public final p9 i() {
        return new p9(l()).i();
    }

    @Override // x.p9
    public final void k(k9 k9Var, int i) {
        yn0.m(k9Var, "buffer");
        int iL = eq.L(this, 0);
        int i2 = 0;
        while (i2 < i) {
            int[] iArr = this.k;
            int i3 = iL == 0 ? 0 : iArr[iL - 1];
            int i4 = iArr[iL] - i3;
            byte[][] bArr = this.j;
            int i5 = iArr[bArr.length + iL];
            int iMin = Math.min(i, i4 + i3) - i2;
            int i6 = (i2 - i3) + i5;
            cg0 cg0Var = new cg0(bArr[iL], i6, i6 + iMin, true, false);
            cg0 cg0Var2 = k9Var.f;
            if (cg0Var2 == null) {
                cg0Var.g = cg0Var;
                cg0Var.f = cg0Var;
                k9Var.f = cg0Var;
            } else {
                cg0 cg0Var3 = cg0Var2.g;
                yn0.j(cg0Var3);
                cg0Var3.b(cg0Var);
            }
            i2 += iMin;
            iL++;
        }
        k9Var.g += (long) i;
    }

    public final byte[] l() {
        byte[] bArr = new byte[c()];
        byte[][] bArr2 = this.j;
        int length = bArr2.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.k;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            int i6 = i5 - i2;
            i7.x1(i3, i4, i4 + i6, bArr2[i], bArr);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    @Override // x.p9
    public final String toString() {
        return new p9(l()).toString();
    }
}
