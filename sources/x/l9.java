package x;

import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes.dex */
public interface l9 extends mh0, WritableByteChannel {
    k9 b();

    l9 d(byte[] bArr);

    l9 e(p9 p9Var);

    @Override // x.mh0, java.io.Flushable
    void flush();

    l9 g();

    l9 h(long j);

    l9 m(int i);

    l9 r(int i);

    l9 v(String str);

    l9 y(int i);
}
