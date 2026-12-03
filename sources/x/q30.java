package x;

/* JADX INFO: loaded from: classes.dex */
public final class q30 implements kb {
    public final Class a;

    public q30(Class cls) {
        yn0.m(cls, "jClass");
        this.a = cls;
    }

    @Override // x.kb
    public final Class a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q30) {
            if (yn0.d(this.a, ((q30) obj).a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString() + " (Kotlin reflection is not available)";
    }
}
