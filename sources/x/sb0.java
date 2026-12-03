package x;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class sb0 implements Comparator {
    public static final sb0 a = new sb0();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        yn0.m(comparable, "a");
        yn0.m(comparable2, "b");
        return comparable2.compareTo(comparable);
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        return nz.a;
    }
}
