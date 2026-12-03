package x;

import android.content.res.Resources;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ib0 {
    public final Resources a;
    public final Resources.Theme b;

    public ib0(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ib0.class != obj.getClass()) {
            return false;
        }
        ib0 ib0Var = (ib0) obj;
        return this.a.equals(ib0Var.a) && Objects.equals(this.b, ib0Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
