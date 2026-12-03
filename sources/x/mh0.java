package x;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: loaded from: classes.dex */
public interface mh0 extends Closeable, Flushable {
    tk0 c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();

    void o(k9 k9Var, long j);
}
