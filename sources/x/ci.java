package x;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class ci implements fg0 {
    public final fg0 a;
    public final int b;

    public ci(fg0 fg0Var, int i) {
        yn0.m(fg0Var, "sequence");
        this.a = fg0Var;
        this.b = i;
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i + '.').toString());
    }

    @Override // x.fg0
    public final Iterator iterator() {
        return new i(this);
    }
}
