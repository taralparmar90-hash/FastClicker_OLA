package x;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class yh0 implements Cloneable {
    public /* synthetic */ int[] f;
    public /* synthetic */ Object[] g;
    public /* synthetic */ int h;

    public yh0() {
        int i;
        int i2 = 4;
        while (true) {
            i = 40;
            if (i2 >= 32) {
                break;
            }
            int i3 = (1 << i2) - 12;
            if (40 <= i3) {
                i = i3;
                break;
            }
            i2++;
        }
        int i4 = i / 4;
        this.f = new int[i4];
        this.g = new Object[i4];
    }

    public final void a(int i, Object obj) {
        int i2 = this.h;
        if (i2 != 0 && i <= this.f[i2 - 1]) {
            d(i, obj);
            return;
        }
        if (i2 >= this.f.length) {
            int i3 = (i2 + 1) * 4;
            for (int i4 = 4; i4 < 32; i4++) {
                int i5 = (1 << i4) - 12;
                if (i3 <= i5) {
                    i3 = i5;
                    break;
                }
            }
            int i6 = i3 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.f, i6);
            yn0.l(iArrCopyOf, "copyOf(this, newSize)");
            this.f = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.g, i6);
            yn0.l(objArrCopyOf, "copyOf(this, newSize)");
            this.g = objArrCopyOf;
        }
        this.f[i2] = i;
        this.g[i2] = obj;
        this.h = i2 + 1;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final yh0 clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        yn0.k(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        yh0 yh0Var = (yh0) objClone;
        yh0Var.f = (int[]) this.f.clone();
        yh0Var.g = (Object[]) this.g.clone();
        return yh0Var;
    }

    public final Object c(int i) {
        Object obj;
        Object obj2 = zh0.a;
        int iH = yn0.h(this.h, i, this.f);
        if (iH < 0 || (obj = this.g[iH]) == zh0.a) {
            return null;
        }
        return obj;
    }

    public final void d(int i, Object obj) {
        int iH = yn0.h(this.h, i, this.f);
        if (iH >= 0) {
            this.g[iH] = obj;
            return;
        }
        int i2 = ~iH;
        int i3 = this.h;
        if (i2 < i3) {
            Object[] objArr = this.g;
            if (objArr[i2] == zh0.a) {
                this.f[i2] = i;
                objArr[i2] = obj;
                return;
            }
        }
        if (i3 >= this.f.length) {
            int i4 = (i3 + 1) * 4;
            for (int i5 = 4; i5 < 32; i5++) {
                int i6 = (1 << i5) - 12;
                if (i4 <= i6) {
                    i4 = i6;
                    break;
                }
            }
            int i7 = i4 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.f, i7);
            yn0.l(iArrCopyOf, "copyOf(this, newSize)");
            this.f = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.g, i7);
            yn0.l(objArrCopyOf, "copyOf(this, newSize)");
            this.g = objArrCopyOf;
        }
        int i8 = this.h;
        if (i8 - i2 != 0) {
            int[] iArr = this.f;
            int i9 = i2 + 1;
            i7.y1(i9, i2, i8, iArr, iArr);
            Object[] objArr2 = this.g;
            i7.z1(objArr2, objArr2, i9, i2, this.h);
        }
        this.f[i2] = i;
        this.g[i2] = obj;
        this.h++;
    }

    public final String toString() {
        int i = this.h;
        if (i <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i * 28);
        sb.append('{');
        int i2 = this.h;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(this.f[i3]);
            sb.append('=');
            Object obj = this.g[i3];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        yn0.l(string, "buffer.toString()");
        return string;
    }
}
