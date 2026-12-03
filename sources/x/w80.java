package x;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class w80 extends AbstractList implements RandomAccess {
    public final List f;
    public final int g;
    public final int h;

    public w80(int i, int i2, ArrayList arrayList) {
        this.f = arrayList;
        this.g = i;
        this.h = i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        if (i < 0 || i >= this.h) {
            throw new IndexOutOfBoundsException();
        }
        return (String) this.f.get(this.g + i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.h;
    }
}
