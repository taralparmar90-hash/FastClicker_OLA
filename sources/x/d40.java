package x;

/* JADX INFO: loaded from: classes.dex */
public class d40 {
    public final /* synthetic */ int a;
    public final Object[] b;
    public int c;

    public d40(int i, int i2) {
        this.a = i2;
        if (i2 != 1) {
            if (i <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0");
            }
            this.b = new Object[i];
        } else {
            if (i <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0".toString());
            }
            this.b = new Object[i];
        }
    }

    public Object a() {
        int i = this.a;
        Object[] objArr = this.b;
        switch (i) {
            case 0:
                int i2 = this.c;
                if (i2 <= 0) {
                    return null;
                }
                int i3 = i2 - 1;
                Object obj = objArr[i3];
                objArr[i3] = null;
                this.c = i3;
                return obj;
            default:
                int i4 = this.c;
                if (i4 <= 0) {
                    return null;
                }
                int i5 = i4 - 1;
                Object obj2 = objArr[i5];
                yn0.k(obj2, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
                objArr[i5] = null;
                this.c--;
                return obj2;
        }
    }

    public boolean b(Object obj) {
        boolean z;
        int i = this.a;
        Object[] objArr = this.b;
        switch (i) {
            case 0:
                int i2 = this.c;
                if (i2 >= objArr.length) {
                    return false;
                }
                objArr[i2] = obj;
                this.c = i2 + 1;
                return true;
            default:
                yn0.m(obj, "instance");
                int i3 = this.c;
                int i4 = 0;
                while (true) {
                    if (i4 >= i3) {
                        z = false;
                    } else if (objArr[i4] == obj) {
                        z = true;
                    } else {
                        i4++;
                    }
                }
                if (!(!z)) {
                    throw new IllegalStateException("Already in the pool!".toString());
                }
                int i5 = this.c;
                if (i5 >= objArr.length) {
                    return false;
                }
                objArr[i5] = obj;
                this.c = i5 + 1;
                return true;
        }
    }
}
