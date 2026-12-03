package x;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class p2 implements se {
    public final se a;
    public final float b;

    public p2(float f, se seVar) {
        while (seVar instanceof p2) {
            seVar = ((p2) seVar).a;
            f += ((p2) seVar).b;
        }
        this.a = seVar;
        this.b = f;
    }

    @Override // x.se
    public final float a(RectF rectF) {
        return Math.max(0.0f, this.a.a(rectF) + this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p2)) {
            return false;
        }
        p2 p2Var = (p2) obj;
        return this.a.equals(p2Var.a) && this.b == p2Var.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b)});
    }
}
