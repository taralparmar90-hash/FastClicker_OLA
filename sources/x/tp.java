package x;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class tp implements vh0 {
    public byte f;
    public final z80 g;
    public final Inflater h;
    public final wr i;
    public final CRC32 j;

    public tp(vh0 vh0Var) {
        yn0.m(vh0Var, "source");
        z80 z80Var = new z80(vh0Var);
        this.g = z80Var;
        Inflater inflater = new Inflater(true);
        this.h = inflater;
        this.i = new wr(z80Var, inflater);
        this.j = new CRC32();
    }

    public static void a(String str, int i, int i2) throws IOException {
        if (i2 == i) {
            return;
        }
        String str2 = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i2), Integer.valueOf(i)}, 3));
        yn0.l(str2, "format(this, *args)");
        throw new IOException(str2);
    }

    @Override // x.vh0
    public final tk0 c() {
        return this.g.f.c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.i.close();
    }

    public final void n(k9 k9Var, long j, long j2) {
        cg0 cg0Var = k9Var.f;
        while (true) {
            yn0.j(cg0Var);
            int i = cg0Var.c;
            int i2 = cg0Var.b;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            cg0Var = cg0Var.f;
        }
        while (j2 > 0) {
            int i3 = (int) (((long) cg0Var.b) + j);
            int iMin = (int) Math.min(cg0Var.c - i3, j2);
            this.j.update(cg0Var.a, i3, iMin);
            j2 -= (long) iMin;
            cg0Var = cg0Var.f;
            yn0.j(cg0Var);
            j = 0;
        }
    }

    @Override // x.vh0
    public final long x(k9 k9Var, long j) throws IOException {
        z80 z80Var;
        long j2;
        yn0.m(k9Var, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (j == 0) {
            return 0L;
        }
        byte b = this.f;
        CRC32 crc32 = this.j;
        z80 z80Var2 = this.g;
        if (b == 0) {
            z80Var2.u(10L);
            k9 k9Var2 = z80Var2.g;
            byte bN = k9Var2.n(3L);
            boolean z = ((bN >> 1) & 1) == 1;
            if (z) {
                n(z80Var2.g, 0L, 10L);
            }
            a("ID1ID2", 8075, z80Var2.l());
            z80Var2.k(8L);
            if (((bN >> 2) & 1) == 1) {
                z80Var2.u(2L);
                if (z) {
                    n(z80Var2.g, 0L, 2L);
                }
                short sL = k9Var2.l();
                long j3 = ((short) (((sL & 255) << 8) | ((sL & 65280) >>> 8))) & 65535;
                z80Var2.u(j3);
                if (z) {
                    n(z80Var2.g, 0L, j3);
                    j2 = j3;
                } else {
                    j2 = j3;
                }
                z80Var2.k(j2);
            }
            if (((bN >> 3) & 1) == 1) {
                z80Var = z80Var2;
                long jA = z80Var2.a((byte) 0, 0L, Long.MAX_VALUE);
                if (jA == -1) {
                    throw new EOFException();
                }
                if (z) {
                    n(z80Var.g, 0L, jA + 1);
                }
                z80Var.k(jA + 1);
            } else {
                z80Var = z80Var2;
            }
            if (((bN >> 4) & 1) == 1) {
                long jA2 = z80Var.a((byte) 0, 0L, Long.MAX_VALUE);
                if (jA2 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    n(z80Var.g, 0L, jA2 + 1);
                }
                z80Var.k(jA2 + 1);
            }
            if (z) {
                z80Var.u(2L);
                short sL2 = k9Var2.l();
                a("FHCRC", (short) (((sL2 & 255) << 8) | ((sL2 & 65280) >>> 8)), (short) crc32.getValue());
                crc32.reset();
            }
            this.f = (byte) 1;
        } else {
            z80Var = z80Var2;
        }
        if (this.f == 1) {
            long j4 = k9Var.g;
            long jX = this.i.x(k9Var, j);
            if (jX != -1) {
                n(k9Var, j4, jX);
                return jX;
            }
            this.f = (byte) 2;
        }
        if (this.f != 2) {
            return -1L;
        }
        a("CRC", z80Var.n(), (int) crc32.getValue());
        a("ISIZE", z80Var.n(), (int) this.h.getBytesWritten());
        this.f = (byte) 3;
        if (z80Var.w()) {
            return -1L;
        }
        throw new IOException("gzip finished without exhausting source");
    }
}
