package x;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class y80 implements l9 {
    public final mh0 f;
    public final k9 g;
    public boolean h;

    public y80(mh0 mh0Var) {
        yn0.m(mh0Var, "sink");
        this.f = mh0Var;
        this.g = new k9();
    }

    public final l9 a(byte[] bArr, int i, int i2) {
        yn0.m(bArr, "source");
        if (!(!this.h)) {
            throw new IllegalStateException("closed".toString());
        }
        this.g.L(bArr, i, i2);
        g();
        return this;
    }

    @Override // x.l9
    public final k9 b() {
        return this.g;
    }

    @Override // x.mh0
    public final tk0 c() {
        return this.f.c();
    }

    @Override // x.mh0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        mh0 mh0Var = this.f;
        if (this.h) {
            return;
        }
        k9 k9Var = this.g;
        long j = k9Var.g;
        if (j > 0) {
            mh0Var.o(k9Var, j);
        }
        th = null;
        try {
            mh0Var.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.h = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // x.l9
    public final l9 d(byte[] bArr) {
        if (!(!this.h)) {
            throw new IllegalStateException("closed".toString());
        }
        this.g.K(bArr);
        g();
        return this;
    }

    @Override // x.l9
    public final l9 e(p9 p9Var) {
        yn0.m(p9Var, "byteString");
        if (!(!this.h)) {
            throw new IllegalStateException("closed".toString());
        }
        this.g.J(p9Var);
        g();
        return this;
    }

    @Override // x.l9, x.mh0, java.io.Flushable
    public final void flush() {
        if (!(!this.h)) {
            throw new IllegalStateException("closed".toString());
        }
        k9 k9Var = this.g;
        long j = k9Var.g;
        mh0 mh0Var = this.f;
        if (j > 0) {
            mh0Var.o(k9Var, j);
        }
        mh0Var.flush();
    }

    @Override // x.l9
    public final l9 g() {
        if (!(!this.h)) {
            throw new IllegalStateException("closed".toString());
        }
        k9 k9Var = this.g;
        long j = k9Var.g;
        if (j == 0) {
            j = 0;
        } else {
            cg0 cg0Var = k9Var.f;
            yn0.j(cg0Var);
            cg0 cg0Var2 = cg0Var.g;
            yn0.j(cg0Var2);
            int i = cg0Var2.c;
            if (i < 8192 && cg0Var2.e) {
                j -= (long) (i - cg0Var2.b);
            }
        }
        if (j > 0) {
            this.f.o(k9Var, j);
        }
        return this;
    }

    @Override // x.l9
    public final l9 h(long j) {
        if (!(!this.h)) {
            throw new IllegalStateException("closed".toString());
        }
        this.g.O(j);
        g();
        return this;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.h;
    }

    @Override // x.l9
    public final l9 m(int i) {
        if (!(!this.h)) {
            throw new IllegalStateException("closed".toString());
        }
        this.g.Q(i);
        g();
        return this;
    }

    @Override // x.mh0
    public final void o(k9 k9Var, long j) {
        yn0.m(k9Var, "source");
        if (!(!this.h)) {
            throw new IllegalStateException("closed".toString());
        }
        this.g.o(k9Var, j);
        g();
    }

    @Override // x.l9
    public final l9 r(int i) {
        if (!(!this.h)) {
            throw new IllegalStateException("closed".toString());
        }
        this.g.P(i);
        g();
        return this;
    }

    public final String toString() {
        return "buffer(" + this.f + ')';
    }

    @Override // x.l9
    public final l9 v(String str) {
        yn0.m(str, "string");
        if (!(!this.h)) {
            throw new IllegalStateException("closed".toString());
        }
        this.g.R(str);
        g();
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        yn0.m(byteBuffer, "source");
        if (!(!this.h)) {
            throw new IllegalStateException("closed".toString());
        }
        int iWrite = this.g.write(byteBuffer);
        g();
        return iWrite;
    }

    @Override // x.l9
    public final l9 y(int i) {
        if (!(!this.h)) {
            throw new IllegalStateException("closed".toString());
        }
        this.g.N(i);
        g();
        return this;
    }
}
