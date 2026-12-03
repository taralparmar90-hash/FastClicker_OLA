package x;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class z80 implements m9 {
    public final vh0 f;
    public final k9 g;
    public boolean h;

    public z80(vh0 vh0Var) {
        yn0.m(vh0Var, "source");
        this.f = vh0Var;
        this.g = new k9();
    }

    @Override // x.m9
    public final byte A() throws EOFException {
        u(1L);
        return this.g.A();
    }

    @Override // x.m9
    public final void B(k9 k9Var, long j) throws EOFException {
        k9 k9Var2 = this.g;
        yn0.m(k9Var, "sink");
        try {
            u(j);
            k9Var2.B(k9Var, j);
        } catch (EOFException e) {
            k9Var.M(k9Var2);
            throw e;
        }
    }

    public final long a(byte b, long j, long j2) {
        if (!(!this.h)) {
            throw new IllegalStateException("closed".toString());
        }
        long jMax = 0;
        if (0 > j2) {
            throw new IllegalArgumentException(("fromIndex=0 toIndex=" + j2).toString());
        }
        while (jMax < j2) {
            long jP = this.g.p(b, jMax, j2);
            if (jP != -1) {
                return jP;
            }
            k9 k9Var = this.g;
            long j3 = k9Var.g;
            if (j3 >= j2 || this.f.x(k9Var, 8192L) == -1) {
                return -1L;
            }
            jMax = Math.max(jMax, j3);
        }
        return -1L;
    }

    @Override // x.m9, x.l9
    public final k9 b() {
        return this.g;
    }

    @Override // x.vh0
    public final tk0 c() {
        return this.f.c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        if (this.h) {
            return;
        }
        this.h = true;
        this.f.close();
        k9 k9Var = this.g;
        k9Var.k(k9Var.g);
    }

    @Override // x.m9
    public final void f(byte[] bArr) throws EOFException {
        k9 k9Var = this.g;
        try {
            u(bArr.length);
            k9Var.f(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                long j = k9Var.g;
                if (j <= 0) {
                    throw e;
                }
                int iC = k9Var.C(bArr, i, (int) j);
                if (iC == -1) {
                    throw new AssertionError();
                }
                i += iC;
            }
        }
    }

    @Override // x.m9
    public final p9 i(long j) throws EOFException {
        u(j);
        return this.g.i(j);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.h;
    }

    @Override // x.m9
    public final String j(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j).toString());
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jA = a((byte) 10, 0L, j2);
        k9 k9Var = this.g;
        if (jA != -1) {
            return b.a(k9Var, jA);
        }
        if (j2 < Long.MAX_VALUE && p(j2) && k9Var.n(j2 - 1) == 13 && p(1 + j2) && k9Var.n(j2) == 10) {
            return b.a(k9Var, j2);
        }
        k9 k9Var2 = new k9();
        k9Var.a(k9Var2, 0L, Math.min(32, k9Var.g));
        throw new EOFException("\\n not found: limit=" + Math.min(k9Var.g, j) + " content=" + k9Var2.i(k9Var2.g).d() + (char) 8230);
    }

    @Override // x.m9
    public final void k(long j) throws EOFException {
        if (!(!this.h)) {
            throw new IllegalStateException("closed".toString());
        }
        while (j > 0) {
            k9 k9Var = this.g;
            if (k9Var.g == 0 && this.f.x(k9Var, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, k9Var.g);
            k9Var.k(jMin);
            j -= jMin;
        }
    }

    @Override // x.m9
    public final short l() throws EOFException {
        u(2L);
        return this.g.l();
    }

    public final int n() throws EOFException {
        u(4L);
        int iQ = this.g.q();
        return ((iQ & 255) << 24) | (((-16777216) & iQ) >>> 24) | ((16711680 & iQ) >>> 8) | ((65280 & iQ) << 8);
    }

    public final boolean p(long j) {
        k9 k9Var;
        if (j < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (!(!this.h)) {
            throw new IllegalStateException("closed".toString());
        }
        do {
            k9Var = this.g;
            if (k9Var.g >= j) {
                return true;
            }
        } while (this.f.x(k9Var, 8192L) != -1);
        return false;
    }

    @Override // x.m9
    public final int q() throws EOFException {
        u(4L);
        return this.g.q();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        yn0.m(byteBuffer, "sink");
        k9 k9Var = this.g;
        if (k9Var.g == 0 && this.f.x(k9Var, 8192L) == -1) {
            return -1;
        }
        return k9Var.read(byteBuffer);
    }

    @Override // x.m9
    public final long s() throws EOFException {
        u(8L);
        return this.g.s();
    }

    @Override // x.m9
    public final String t() {
        return j(Long.MAX_VALUE);
    }

    public final String toString() {
        return "buffer(" + this.f + ')';
    }

    @Override // x.m9
    public final void u(long j) throws EOFException {
        if (!p(j)) {
            throw new EOFException();
        }
    }

    @Override // x.m9
    public final boolean w() {
        if (!(!this.h)) {
            throw new IllegalStateException("closed".toString());
        }
        k9 k9Var = this.g;
        return k9Var.w() && this.f.x(k9Var, 8192L) == -1;
    }

    @Override // x.vh0
    public final long x(k9 k9Var, long j) {
        yn0.m(k9Var, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (!(!this.h)) {
            throw new IllegalStateException("closed".toString());
        }
        k9 k9Var2 = this.g;
        if (k9Var2.g == 0 && this.f.x(k9Var2, 8192L) == -1) {
            return -1L;
        }
        return k9Var2.x(k9Var, Math.min(j, k9Var2.g));
    }

    @Override // x.m9
    public final long z() throws EOFException {
        k9 k9Var;
        u(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            boolean zP = p(i2);
            k9Var = this.g;
            if (!zP) {
                break;
            }
            byte bN = k9Var.n(i);
            if ((bN < 48 || bN > 57) && ((bN < 97 || bN > 102) && (bN < 65 || bN > 70))) {
                if (i != 0) {
                    break;
                }
                eq.i(16);
                eq.i(16);
                String string = Integer.toString(bN, 16);
                yn0.l(string, "toString(this, checkRadix(radix))");
                throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
            }
            i = i2;
        }
        return k9Var.z();
    }
}
