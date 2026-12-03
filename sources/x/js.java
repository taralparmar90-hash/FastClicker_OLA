package x;

/* JADX INFO: loaded from: classes.dex */
public final class js extends hs {
    public static final js i = new js(1, 0, 1);

    @Override // x.hs
    public final boolean equals(Object obj) {
        if (obj instanceof js) {
            if (!isEmpty() || !((js) obj).isEmpty()) {
                js jsVar = (js) obj;
                if (this.f == jsVar.f) {
                    if (this.g == jsVar.g) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // x.hs
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f * 31) + this.g;
    }

    @Override // x.hs
    public final boolean isEmpty() {
        return this.f > this.g;
    }

    @Override // x.hs
    public final String toString() {
        return this.f + ".." + this.g;
    }
}
