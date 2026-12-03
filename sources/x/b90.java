package x;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class b90 extends WeakReference {
    public final Object a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b90(d90 d90Var, Object obj) {
        super(d90Var);
        yn0.m(d90Var, "referent");
        this.a = obj;
    }
}
