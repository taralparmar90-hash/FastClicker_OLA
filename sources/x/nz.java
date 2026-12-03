package x;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class nz implements Comparator {
    public static final nz a = new nz();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        yn0.m(comparable, "a");
        yn0.m(comparable2, "b");
        return comparable.compareTo(comparable2);
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        return sb0.a;
    }
}
