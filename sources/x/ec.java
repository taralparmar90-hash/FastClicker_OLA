package x;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ec implements fg0 {
    public final /* synthetic */ Iterable a;

    public ec(List list) {
        this.a = list;
    }

    @Override // x.fg0
    public final Iterator iterator() {
        return this.a.iterator();
    }
}
