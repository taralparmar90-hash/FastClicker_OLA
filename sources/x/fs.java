package x;

import android.graphics.Insets;

/* JADX INFO: loaded from: classes.dex */
public final class fs {
    public static final fs e = new fs(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public fs(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static fs a(fs fsVar, fs fsVar2) {
        return b(Math.max(fsVar.a, fsVar2.a), Math.max(fsVar.b, fsVar2.b), Math.max(fsVar.c, fsVar2.c), Math.max(fsVar.d, fsVar2.d));
    }

    public static fs b(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new fs(i, i2, i3, i4);
    }

    public static fs c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return s6.b(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fs.class != obj.getClass()) {
            return false;
        }
        fs fsVar = (fs) obj;
        return this.d == fsVar.d && this.a == fsVar.a && this.c == fsVar.c && this.b == fsVar.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        return "Insets{left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + '}';
    }
}
