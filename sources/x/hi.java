package x;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class hi extends vm0 {
    public final /* synthetic */ int g;

    public hi(int i) {
        this.g = i;
    }

    @Override // x.h30
    public final boolean[] d(String str) {
        switch (this.g) {
            case 0:
                int length = str.length();
                if (length == 12) {
                    try {
                        str = str + um0.s0(str);
                    } catch (jm e) {
                        throw new IllegalArgumentException(e);
                    }
                } else {
                    if (length != 13) {
                        throw new IllegalArgumentException(th0.f("Requested contents should be 12 or 13 digits long, but got ", length));
                    }
                    try {
                        if (!um0.r0(str)) {
                            throw new IllegalArgumentException("Contents do not pass checksum");
                        }
                    } catch (jm unused) {
                        throw new IllegalArgumentException("Illegal contents");
                    }
                }
                h30.b(str);
                int i = gi.u[Character.digit(str.charAt(0), 10)];
                boolean[] zArr = new boolean[95];
                int iA = h30.a(zArr, 0, um0.p, true);
                for (int i2 = 1; i2 <= 6; i2++) {
                    int iDigit = Character.digit(str.charAt(i2), 10);
                    if (((i >> (6 - i2)) & 1) == 1) {
                        iDigit += 10;
                    }
                    iA += h30.a(zArr, iA, um0.t[iDigit], false);
                }
                int iA2 = h30.a(zArr, iA, um0.q, false) + iA;
                for (int i3 = 7; i3 <= 12; i3++) {
                    iA2 += h30.a(zArr, iA2, um0.s[Character.digit(str.charAt(i3), 10)], true);
                }
                h30.a(zArr, iA2, um0.p, true);
                return zArr;
            case 1:
                int length2 = str.length();
                if (length2 == 7) {
                    try {
                        str = str + um0.s0(str);
                    } catch (jm e2) {
                        throw new IllegalArgumentException(e2);
                    }
                } else {
                    if (length2 != 8) {
                        throw new IllegalArgumentException(th0.f("Requested contents should be 7 or 8 digits long, but got ", length2));
                    }
                    try {
                        if (!um0.r0(str)) {
                            throw new IllegalArgumentException("Contents do not pass checksum");
                        }
                    } catch (jm unused2) {
                        throw new IllegalArgumentException("Illegal contents");
                    }
                }
                h30.b(str);
                boolean[] zArr2 = new boolean[67];
                int iA3 = h30.a(zArr2, 0, um0.p, true);
                for (int i4 = 0; i4 <= 3; i4++) {
                    iA3 += h30.a(zArr2, iA3, um0.s[Character.digit(str.charAt(i4), 10)], false);
                }
                int iA4 = h30.a(zArr2, iA3, um0.q, false) + iA3;
                for (int i5 = 4; i5 <= 7; i5++) {
                    iA4 += h30.a(zArr2, iA4, um0.s[Character.digit(str.charAt(i5), 10)], true);
                }
                h30.a(zArr2, iA4, um0.p, true);
                return zArr2;
            default:
                int length3 = str.length();
                if (length3 == 7) {
                    try {
                        str = str + um0.s0(gi.t0(str));
                    } catch (jm e3) {
                        throw new IllegalArgumentException(e3);
                    }
                } else {
                    if (length3 != 8) {
                        throw new IllegalArgumentException(th0.f("Requested contents should be 7 or 8 digits long, but got ", length3));
                    }
                    try {
                        if (!um0.r0(gi.t0(str))) {
                            throw new IllegalArgumentException("Contents do not pass checksum");
                        }
                    } catch (jm unused3) {
                        throw new IllegalArgumentException("Illegal contents");
                    }
                }
                h30.b(str);
                int iDigit2 = Character.digit(str.charAt(0), 10);
                if (iDigit2 != 0 && iDigit2 != 1) {
                    throw new IllegalArgumentException("Number system must be 0 or 1");
                }
                int i6 = gi.v[iDigit2][Character.digit(str.charAt(7), 10)];
                boolean[] zArr3 = new boolean[51];
                int iA5 = h30.a(zArr3, 0, um0.p, true);
                for (int i7 = 1; i7 <= 6; i7++) {
                    int iDigit3 = Character.digit(str.charAt(i7), 10);
                    if (((i6 >> (6 - i7)) & 1) == 1) {
                        iDigit3 += 10;
                    }
                    iA5 += h30.a(zArr3, iA5, um0.t[iDigit3], false);
                }
                h30.a(zArr3, iA5, um0.r, false);
                return zArr3;
        }
    }

    @Override // x.h30
    public final Set g() {
        switch (this.g) {
            case 0:
                return Collections.singleton(d8.m);
            case 1:
                return Collections.singleton(d8.l);
            default:
                return Collections.singleton(d8.r);
        }
    }
}
