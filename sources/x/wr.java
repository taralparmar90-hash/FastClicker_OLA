package x;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class wr implements vh0 {
    public final m9 f;
    public final Inflater g;
    public int h;
    public boolean i;

    public wr(z80 z80Var, Inflater inflater) {
        this.f = z80Var;
        this.g = inflater;
    }

    public final long a(k9 k9Var, long j) {
        Inflater inflater = this.g;
        yn0.m(k9Var, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (!(!this.i)) {
            throw new IllegalStateException("closed".toString());
        }
        if (j == 0) {
            return 0L;
        }
        try {
            cg0 cg0VarI = k9Var.I(1);
            int iMin = (int) Math.min(j, 8192 - cg0VarI.c);
            boolean zNeedsInput = inflater.needsInput();
            m9 m9Var = this.f;
            if (zNeedsInput && !m9Var.w()) {
                cg0 cg0Var = m9Var.b().f;
                yn0.j(cg0Var);
                int i = cg0Var.c;
                int i2 = cg0Var.b;
                int i3 = i - i2;
                this.h = i3;
                inflater.setInput(cg0Var.a, i2, i3);
            }
            int iInflate = inflater.inflate(cg0VarI.a, cg0VarI.c, iMin);
            int i4 = this.h;
            if (i4 != 0) {
                int remaining = i4 - inflater.getRemaining();
                this.h -= remaining;
                m9Var.k(remaining);
            }
            if (iInflate > 0) {
                cg0VarI.c += iInflate;
                long j2 = iInflate;
                k9Var.g += j2;
                return j2;
            }
            if (cg0VarI.b == cg0VarI.c) {
                k9Var.f = cg0VarI.a();
                dg0.a(cg0VarI);
            }
            return 0L;
        } catch (DataFormatException e) {
            throw new IOException(e);
        }
    }

    @Override // x.vh0
    public final tk0 c() {
        return this.f.c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.i) {
            return;
        }
        this.g.end();
        this.i = true;
        this.f.close();
    }

    @Override // x.vh0
    public final long x(k9 k9Var, long j) throws EOFException {
        yn0.m(k9Var, "sink");
        do {
            long jA = a(k9Var, j);
            if (jA > 0) {
                return jA;
            }
            Inflater inflater = this.g;
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
        } while (!this.f.w());
        throw new EOFException("source exhausted prematurely");
    }
}
