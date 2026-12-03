package x;

import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class hp {
    public int a;
    public int b;
    public int c;
    public Object d;

    public hp(int i, int i2) {
        this.d = null;
        this.a = i;
        this.b = i2;
        int i3 = 1;
        if (i != 1 && i2 != 1) {
            i3 = 2;
            if (i != 2 && i2 != 2) {
                i3 = 0;
            }
        }
        this.c = i3;
    }

    public void a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException("Layout positions must be non-negative");
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("Pixel distance must be non-negative");
        }
        int i3 = this.c;
        int i4 = i3 * 2;
        Object obj = this.d;
        if (((int[]) obj) == null) {
            int[] iArr = new int[4];
            this.d = iArr;
            Arrays.fill(iArr, -1);
        } else if (i4 >= ((int[]) obj).length) {
            int[] iArr2 = (int[]) obj;
            int[] iArr3 = new int[i3 * 4];
            this.d = iArr3;
            System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
        }
        Object obj2 = this.d;
        ((int[]) obj2)[i4] = i;
        ((int[]) obj2)[i4 + 1] = i2;
        this.c++;
    }

    public void b(RecyclerView recyclerView, boolean z) {
        this.c = 0;
        int[] iArr = (int[]) this.d;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        x90 x90Var = recyclerView.q;
        if (recyclerView.p == null || x90Var == null || !x90Var.i) {
            return;
        }
        if (z) {
            if (!recyclerView.i.g()) {
                x90Var.i(recyclerView.p.a(), this);
            }
        } else if (!recyclerView.K()) {
            x90Var.h(this.a, this.b, recyclerView.h0, this);
        }
        int i = this.c;
        if (i > x90Var.j) {
            x90Var.j = i;
            x90Var.k = z;
            recyclerView.g.l();
        }
    }

    public w2 c() {
        return ((w2[]) this.d)[this.a];
    }

    public byte[][] d(int i, int i2) {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, this.b * i2, this.c * i);
        int i3 = this.b * i2;
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = (i3 - i4) - 1;
            byte[] bArr2 = (byte[]) ((w2[]) this.d)[i4 / i2].h;
            int length = bArr2.length * i;
            byte[] bArr3 = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                bArr3[i6] = bArr2[i6 / i];
            }
            bArr[i5] = bArr3;
        }
        return bArr;
    }

    public boolean e(int i) {
        if (((int[]) this.d) != null) {
            int i2 = this.c * 2;
            for (int i3 = 0; i3 < i2; i3 += 2) {
                if (((int[]) this.d)[i3] == i) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hp(int i, int i2, int i3) {
        this(i, i2);
        if (i3 != 2) {
            return;
        }
        this.d = new w2[i];
        for (int i4 = 0; i4 < i; i4++) {
            ((w2[]) this.d)[i4] = new w2(((i2 + 4) * 17) + 1);
        }
        this.c = i2 * 17;
        this.b = i;
        this.a = -1;
    }
}
