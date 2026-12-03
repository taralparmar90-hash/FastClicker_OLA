package x;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class iq {
    public final k9 b;
    public boolean d;
    public int h;
    public int i;
    public final boolean a = true;
    public int c = Integer.MAX_VALUE;
    public int e = 4096;
    public wp[] f = new wp[8];
    public int g = 7;

    public iq(k9 k9Var) {
        this.b = k9Var;
    }

    public final void a(int i) {
        int i2;
        if (i > 0) {
            int length = this.f.length - 1;
            int i3 = 0;
            while (true) {
                i2 = this.g;
                if (length < i2 || i <= 0) {
                    break;
                }
                wp wpVar = this.f[length];
                yn0.j(wpVar);
                i -= wpVar.c;
                int i4 = this.i;
                wp wpVar2 = this.f[length];
                yn0.j(wpVar2);
                this.i = i4 - wpVar2.c;
                this.h--;
                i3++;
                length--;
            }
            wp[] wpVarArr = this.f;
            int i5 = i2 + 1;
            System.arraycopy(wpVarArr, i5, wpVarArr, i5 + i3, this.h);
            wp[] wpVarArr2 = this.f;
            int i6 = this.g + 1;
            Arrays.fill(wpVarArr2, i6, i6 + i3, (Object) null);
            this.g += i3;
        }
    }

    public final void b(wp wpVar) {
        int i = this.e;
        int i2 = wpVar.c;
        if (i2 > i) {
            wp[] wpVarArr = this.f;
            Arrays.fill(wpVarArr, 0, wpVarArr.length, (Object) null);
            this.g = this.f.length - 1;
            this.h = 0;
            this.i = 0;
            return;
        }
        a((this.i + i2) - i);
        int i3 = this.h + 1;
        wp[] wpVarArr2 = this.f;
        if (i3 > wpVarArr2.length) {
            wp[] wpVarArr3 = new wp[wpVarArr2.length * 2];
            System.arraycopy(wpVarArr2, 0, wpVarArr3, wpVarArr2.length, wpVarArr2.length);
            this.g = this.f.length - 1;
            this.f = wpVarArr3;
        }
        int i4 = this.g;
        this.g = i4 - 1;
        this.f[i4] = wpVar;
        this.h++;
        this.i += i2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x008d  */
    public final void c(p9 p9Var) {
        int iC;
        yn0.m(p9Var, "data");
        boolean z = this.a;
        k9 k9Var = this.b;
        int i = 0;
        if (z) {
            int[] iArr = qr.a;
            int iC2 = p9Var.c();
            long j = 0;
            for (int i2 = 0; i2 < iC2; i2++) {
                byte bF = p9Var.f(i2);
                byte[] bArr = wn0.a;
                j += (long) qr.b[bF & 255];
            }
            if (((int) ((j + ((long) 7)) >> 3)) < p9Var.c()) {
                k9 k9Var2 = new k9();
                int[] iArr2 = qr.a;
                int iC3 = p9Var.c();
                long j2 = 0;
                int i3 = 0;
                while (i < iC3) {
                    byte bF2 = p9Var.f(i);
                    byte[] bArr2 = wn0.a;
                    int i4 = bF2 & 255;
                    int i5 = qr.a[i4];
                    byte b = qr.b[i4];
                    j2 = (j2 << b) | ((long) i5);
                    i3 += b;
                    while (i3 >= 8) {
                        i3 -= 8;
                        k9Var2.N((int) (j2 >> i3));
                    }
                    i++;
                }
                if (i3 > 0) {
                    k9Var2.N((int) ((255 >>> i3) | (j2 << (8 - i3))));
                }
                p9Var = k9Var2.i(k9Var2.g);
                iC = p9Var.c();
                i = 128;
            } else {
                iC = p9Var.c();
            }
        } else {
            iC = p9Var.c();
        }
        e(iC, 127, i);
        k9Var.J(p9Var);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    public final void d(ArrayList arrayList) {
        int length;
        int length2;
        if (this.d) {
            int i = this.c;
            if (i < this.e) {
                e(i, 31, 32);
            }
            this.d = false;
            this.c = Integer.MAX_VALUE;
            e(this.e, 31, 32);
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            wp wpVar = (wp) arrayList.get(i2);
            p9 p9VarI = wpVar.a.i();
            Integer num = (Integer) jq.b.get(p9VarI);
            p9 p9Var = wpVar.b;
            if (num != null) {
                int iIntValue = num.intValue();
                length2 = iIntValue + 1;
                if (2 > length2 || length2 >= 8) {
                    length = length2;
                    length2 = -1;
                } else {
                    wp[] wpVarArr = jq.a;
                    if (yn0.d(wpVarArr[iIntValue].b, p9Var)) {
                        length = length2;
                    } else if (yn0.d(wpVarArr[length2].b, p9Var)) {
                        length2 = iIntValue + 2;
                        length = length2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                }
            } else {
                length = -1;
                length2 = -1;
            }
            if (length2 == -1) {
                int length3 = this.f.length;
                for (int i3 = this.g + 1; i3 < length3; i3++) {
                    wp wpVar2 = this.f[i3];
                    yn0.j(wpVar2);
                    if (yn0.d(wpVar2.a, p9VarI)) {
                        wp wpVar3 = this.f[i3];
                        yn0.j(wpVar3);
                        if (yn0.d(wpVar3.b, p9Var)) {
                            length2 = jq.a.length + (i3 - this.g);
                            break;
                        } else if (length == -1) {
                            length = (i3 - this.g) + jq.a.length;
                        }
                    }
                }
            }
            if (length2 != -1) {
                e(length2, 127, 128);
            } else {
                if (length == -1) {
                    this.b.N(64);
                    c(p9VarI);
                } else {
                    p9 p9Var2 = wp.d;
                    p9VarI.getClass();
                    yn0.m(p9Var2, "prefix");
                    if (!p9VarI.h(p9Var2, p9Var2.c()) || yn0.d(wp.i, p9VarI)) {
                        e(length, 63, 64);
                    } else {
                        e(length, 15, 0);
                        c(p9Var);
                    }
                }
                c(p9Var);
                b(wpVar);
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        k9 k9Var = this.b;
        if (i < i2) {
            k9Var.N(i | i3);
            return;
        }
        k9Var.N(i3 | i2);
        int i4 = i - i2;
        while (i4 >= 128) {
            k9Var.N(128 | (i4 & 127));
            i4 >>>= 7;
        }
        k9Var.N(i4);
    }
}
