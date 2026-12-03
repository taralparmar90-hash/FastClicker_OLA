package x;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class ng implements fg0 {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final xo d;

    public ng(CharSequence charSequence, int i, int i2, vi0 vi0Var) {
        yn0.m(charSequence, "input");
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = vi0Var;
    }

    @Override // x.fg0
    public final Iterator iterator() {
        return new mg(this);
    }
}
