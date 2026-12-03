package x;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class wu implements Cloneable {
    public /* synthetic */ boolean f;
    public /* synthetic */ long[] g;
    public /* synthetic */ Object[] h;
    public /* synthetic */ int i;

    public wu() {
        int i;
        int i2 = 4;
        while (true) {
            i = 80;
            if (i2 >= 32) {
                break;
            }
            int i3 = (1 << i2) - 12;
            if (80 <= i3) {
                i = i3;
                break;
            }
            i2++;
        }
        int i4 = i / 8;
        this.g = new long[i4];
        this.h = new Object[i4];
    }

    public final void a() {
        int i = this.i;
        Object[] objArr = this.h;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.i = 0;
        this.f = false;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final wu clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        yn0.k(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        wu wuVar = (wu) objClone;
        wuVar.g = (long[]) this.g.clone();
        wuVar.h = (Object[]) this.h.clone();
        return wuVar;
    }

    public final Object c(long j) {
        Object obj;
        int i = yn0.i(this.g, this.i, j);
        if (i < 0 || (obj = this.h[i]) == xu.a) {
            return null;
        }
        return obj;
    }

    public final long d(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.i)) {
            throw new IllegalArgumentException(th0.f("Expected index to be within 0..size()-1, but was ", i).toString());
        }
        if (this.f) {
            long[] jArr = this.g;
            Object[] objArr = this.h;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != xu.a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.f = false;
            this.i = i3;
        }
        return this.g[i];
    }

    public final void e(long j, Object obj) {
        int i = yn0.i(this.g, this.i, j);
        if (i >= 0) {
            this.h[i] = obj;
            return;
        }
        int i2 = ~i;
        int i3 = this.i;
        if (i2 < i3) {
            Object[] objArr = this.h;
            if (objArr[i2] == xu.a) {
                this.g[i2] = j;
                objArr[i2] = obj;
                return;
            }
        }
        if (this.f) {
            long[] jArr = this.g;
            if (i3 >= jArr.length) {
                Object[] objArr2 = this.h;
                int i4 = 0;
                for (int i5 = 0; i5 < i3; i5++) {
                    Object obj2 = objArr2[i5];
                    if (obj2 != xu.a) {
                        if (i5 != i4) {
                            jArr[i4] = jArr[i5];
                            objArr2[i4] = obj2;
                            objArr2[i5] = null;
                        }
                        i4++;
                    }
                }
                this.f = false;
                this.i = i4;
                i2 = ~yn0.i(this.g, i4, j);
            }
        }
        int i6 = this.i;
        if (i6 >= this.g.length) {
            int i7 = (i6 + 1) * 8;
            for (int i8 = 4; i8 < 32; i8++) {
                int i9 = (1 << i8) - 12;
                if (i7 <= i9) {
                    i7 = i9;
                    break;
                }
            }
            int i10 = i7 / 8;
            long[] jArrCopyOf = Arrays.copyOf(this.g, i10);
            yn0.l(jArrCopyOf, "copyOf(this, newSize)");
            this.g = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.h, i10);
            yn0.l(objArrCopyOf, "copyOf(this, newSize)");
            this.h = objArrCopyOf;
        }
        int i11 = this.i - i2;
        if (i11 != 0) {
            long[] jArr2 = this.g;
            int i12 = i2 + 1;
            yn0.m(jArr2, "<this>");
            System.arraycopy(jArr2, i2, jArr2, i12, i11);
            Object[] objArr3 = this.h;
            i7.z1(objArr3, objArr3, i12, i2, this.i);
        }
        this.g[i2] = j;
        this.h[i2] = obj;
        this.i++;
    }

    public final int f() {
        if (this.f) {
            int i = this.i;
            long[] jArr = this.g;
            Object[] objArr = this.h;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != xu.a) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.f = false;
            this.i = i2;
        }
        return this.i;
    }

    public final Object g(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.i)) {
            throw new IllegalArgumentException(th0.f("Expected index to be within 0..size()-1, but was ", i).toString());
        }
        if (this.f) {
            long[] jArr = this.g;
            Object[] objArr = this.h;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != xu.a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.f = false;
            this.i = i3;
        }
        return this.h[i];
    }

    public final String toString() {
        if (f() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.i * 28);
        sb.append('{');
        int i = this.i;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(d(i2));
            sb.append('=');
            Object objG = g(i2);
            if (objG != sb) {
                sb.append(objG);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        yn0.l(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }
}
