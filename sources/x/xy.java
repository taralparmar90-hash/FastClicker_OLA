package x;

import java.io.Closeable;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class xy implements Closeable {
    public final /* synthetic */ int f;
    public final boolean g;
    public final k9 h;
    public final Object i;
    public final Closeable j;

    public xy(int i, boolean z) {
        this.f = i;
        if (i != 1) {
            this.g = z;
            k9 k9Var = new k9();
            this.h = k9Var;
            Deflater deflater = new Deflater(-1, true);
            this.i = deflater;
            this.j = new oq(k9Var, deflater);
            return;
        }
        this.g = z;
        k9 k9Var2 = new k9();
        this.h = k9Var2;
        Inflater inflater = new Inflater(true);
        this.i = inflater;
        this.j = new wr(new z80(k9Var2), inflater);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        int i = this.f;
        Closeable closeable = this.j;
        switch (i) {
            case 0:
                ((oq) closeable).close();
                break;
            default:
                ((wr) closeable).close();
                break;
        }
    }
}
