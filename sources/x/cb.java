package x;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class cb {
    public final /* synthetic */ int a;
    public long b;
    public Object c;

    public cb(int i) {
        this.a = i;
        if (i != 2) {
            this.b = 0L;
        } else {
            this.c = new LinkedHashMap();
        }
    }

    public final synchronized long a(int i, long j, String str) {
        pn0 pn0Var = (pn0) ((LinkedHashMap) this.c).get(Integer.valueOf(i));
        if (pn0Var != null && Objects.equals(pn0Var.a, str)) {
            long j2 = pn0Var.b;
            if (j >= j2 && j - j2 < 15000) {
                return 0L;
            }
        }
        long j3 = this.b + 1;
        this.b = j3;
        ((LinkedHashMap) this.c).put(Integer.valueOf(i), new pn0(j, j3, str));
        if (((LinkedHashMap) this.c).size() > 32) {
            Object obj = this.c;
            ((LinkedHashMap) obj).remove(((LinkedHashMap) obj).keySet().iterator().next());
        }
        return j3;
    }

    public final void b(int i) {
        if (i < 64) {
            this.b &= ~(1 << i);
            return;
        }
        Object obj = this.c;
        if (((cb) obj) != null) {
            ((cb) obj).b(i - 64);
        }
    }

    public final int c(int i) {
        long j;
        Object obj = this.c;
        if (((cb) obj) == null) {
            j = this.b;
            if (i >= 64) {
                return Long.bitCount(j);
            }
        } else {
            if (i >= 64) {
                return Long.bitCount(this.b) + ((cb) obj).c(i - 64);
            }
            j = this.b;
        }
        return Long.bitCount(j & ((1 << i) - 1));
    }

    public final void d() {
        if (((cb) this.c) == null) {
            this.c = new cb(0);
        }
    }

    public final boolean e(int i) {
        if (i < 64) {
            return (this.b & (1 << i)) != 0;
        }
        d();
        return ((cb) this.c).e(i - 64);
    }

    public final void f(int i, boolean z) {
        if (i >= 64) {
            d();
            ((cb) this.c).f(i - 64, z);
            return;
        }
        long j = this.b;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.b = ((j & (~j2)) << 1) | (j & j2);
        if (z) {
            k(i);
        } else {
            b(i);
        }
        if (z2 || ((cb) this.c) != null) {
            d();
            ((cb) this.c).f(0, z2);
        }
    }

    public final synchronized void g(int i) {
        try {
            if (i < 0) {
                ((LinkedHashMap) this.c).clear();
            } else {
                ((LinkedHashMap) this.c).remove(Integer.valueOf(i));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void h(int i, long j) {
        pn0 pn0Var = (pn0) ((LinkedHashMap) this.c).get(Integer.valueOf(i));
        if (pn0Var != null && pn0Var.c == j) {
            ((LinkedHashMap) this.c).remove(Integer.valueOf(i));
        }
    }

    public final boolean i(int i) {
        if (i >= 64) {
            d();
            return ((cb) this.c).i(i - 64);
        }
        long j = 1 << i;
        long j2 = this.b;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.b = j3;
        long j4 = j - 1;
        this.b = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
        Object obj = this.c;
        if (((cb) obj) != null) {
            if (((cb) obj).e(0)) {
                k(63);
            }
            ((cb) this.c).i(0);
        }
        return z;
    }

    public final void j() {
        this.b = 0L;
        Object obj = this.c;
        if (((cb) obj) != null) {
            ((cb) obj).j();
        }
    }

    public final void k(int i) {
        if (i < 64) {
            this.b |= 1 << i;
        } else {
            d();
            ((cb) this.c).k(i - 64);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                if (((cb) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((cb) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    public cb(long j, HashMap map) {
        this.a = 1;
        this.b = j;
        this.c = Collections.unmodifiableMap(map);
    }
}
