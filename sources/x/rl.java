package x;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class rl {
    public String a;
    public String b;
    public List c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rl)) {
            return false;
        }
        rl rlVar = (rl) obj;
        return Objects.equals(this.a, rlVar.a) && Objects.equals(this.b, rlVar.b) && Objects.equals(this.c, rlVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
