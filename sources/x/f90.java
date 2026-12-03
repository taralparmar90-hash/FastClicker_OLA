package x;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class f90 implements Closeable {
    public final boolean f = true;
    public final m9 g;
    public final l9 h;
    public final /* synthetic */ hk i;

    public f90(m9 m9Var, l9 l9Var, hk hkVar) {
        this.i = hkVar;
        this.g = m9Var;
        this.h = l9Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.i.a(true, true, null);
    }
}
