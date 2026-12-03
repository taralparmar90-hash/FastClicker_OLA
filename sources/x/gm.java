package x;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class gm {
    public final List a;
    public int b;

    public gm() {
        this.b = 1;
        this.a = Collections.singletonList(null);
    }

    public final boolean a() {
        return this.b < this.a.size();
    }

    public gm(ArrayList arrayList) {
        this.b = 0;
        this.a = arrayList;
    }

    public gm(ArrayList arrayList, int i) {
        this.a = arrayList;
    }
}
