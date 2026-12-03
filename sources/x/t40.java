package x;

import android.os.Handler;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class t40 {
    public final Object a;
    public final Handler b = null;

    public t40(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t40.class != obj.getClass()) {
            return false;
        }
        t40 t40Var = (t40) obj;
        return Objects.equals(this.a, t40Var.a) && Objects.equals(this.b, t40Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
