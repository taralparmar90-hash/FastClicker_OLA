package x;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class gg0 implements Iterable {
    public final /* synthetic */ fg0 f;

    public gg0(ng ngVar) {
        this.f = ngVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f.iterator();
    }
}
