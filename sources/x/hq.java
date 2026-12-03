package x;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class hq {
    public final z80 d;
    public int g;
    public int h;
    public final int a = 4096;
    public int b = 4096;
    public final ArrayList c = new ArrayList();
    public wp[] e = new wp[8];
    public int f = 7;

    public hq(gr grVar) {
        this.d = new z80(grVar);
    }

    public final int a(int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            int length = this.e.length;
            while (true) {
                length--;
                i2 = this.f;
                if (length < i2 || i <= 0) {
                    break;
                }
                wp wpVar = this.e[length];
                yn0.j(wpVar);
                int i4 = wpVar.c;
                i -= i4;
                this.h -= i4;
                this.g--;
                i3++;
            }
            wp[] wpVarArr = this.e;
            System.arraycopy(wpVarArr, i2 + 1, wpVarArr, i2 + 1 + i3, this.g);
            this.f += i3;
        }
        return i3;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    public final p9 b(int i) throws IOException {
        int length;
        wp[] wpVarArr;
        wp wpVar;
        if (i < 0) {
            length = this.f + 1 + (i - jq.a.length);
            if (length >= 0) {
                wpVarArr = this.e;
                if (length < wpVarArr.length) {
                    wpVar = wpVarArr[length];
                    yn0.j(wpVar);
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }
        wp[] wpVarArr2 = jq.a;
        if (i > wpVarArr2.length - 1) {
            length = this.f + 1 + (i - jq.a.length);
            if (length >= 0) {
                wpVarArr = this.e;
                if (length < wpVarArr.length) {
                    wpVar = wpVarArr[length];
                    yn0.j(wpVar);
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }
        wpVar = wpVarArr2[i];
        return wpVar.a;
    }

    public final void c(wp wpVar) {
        this.c.add(wpVar);
        int i = this.b;
        int i2 = wpVar.c;
        if (i2 > i) {
            wp[] wpVarArr = this.e;
            Arrays.fill(wpVarArr, 0, wpVarArr.length, (Object) null);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
            return;
        }
        a((this.h + i2) - i);
        int i3 = this.g + 1;
        wp[] wpVarArr2 = this.e;
        if (i3 > wpVarArr2.length) {
            wp[] wpVarArr3 = new wp[wpVarArr2.length * 2];
            System.arraycopy(wpVarArr2, 0, wpVarArr3, wpVarArr2.length, wpVarArr2.length);
            this.f = this.e.length - 1;
            this.e = wpVarArr3;
        }
        int i4 = this.f;
        this.f = i4 - 1;
        this.e[i4] = wpVar;
        this.g++;
        this.h += i2;
    }

    public final p9 d() {
        z80 z80Var = this.d;
        byte bA = z80Var.A();
        byte[] bArr = wn0.a;
        int i = bA & 255;
        int i2 = 0;
        boolean z = (bA & 128) == 128;
        long jE = e(i, 127);
        if (!z) {
            return z80Var.i(jE);
        }
        k9 k9Var = new k9();
        int[] iArr = qr.a;
        yn0.m(z80Var, "source");
        zi ziVar = qr.c;
        zi ziVar2 = ziVar;
        int i3 = 0;
        for (long j = 0; j < jE; j++) {
            byte bA2 = z80Var.A();
            byte[] bArr2 = wn0.a;
            i2 = (i2 << 8) | (bA2 & 255);
            i3 += 8;
            while (i3 >= 8) {
                zi[] ziVarArr = (zi[]) ziVar2.d;
                yn0.j(ziVarArr);
                ziVar2 = ziVarArr[(i2 >>> (i3 - 8)) & 255];
                yn0.j(ziVar2);
                if (((zi[]) ziVar2.d) == null) {
                    k9Var.N(ziVar2.b);
                    i3 -= ziVar2.c;
                    ziVar2 = ziVar;
                } else {
                    i3 -= 8;
                }
            }
        }
        while (i3 > 0) {
            zi[] ziVarArr2 = (zi[]) ziVar2.d;
            yn0.j(ziVarArr2);
            zi ziVar3 = ziVarArr2[(i2 << (8 - i3)) & 255];
            yn0.j(ziVar3);
            if (((zi[]) ziVar3.d) != null || ziVar3.c > i3) {
                break;
            }
            k9Var.N(ziVar3.b);
            i3 -= ziVar3.c;
            ziVar2 = ziVar;
        }
        return k9Var.i(k9Var.g);
    }

    public final int e(int i, int i2) {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        int i4 = 0;
        while (true) {
            byte bA = this.d.A();
            byte[] bArr = wn0.a;
            int i5 = bA & 255;
            if ((bA & 128) == 0) {
                return i2 + (i5 << i4);
            }
            i2 += (bA & 127) << i4;
            i4 += 7;
        }
    }
}
