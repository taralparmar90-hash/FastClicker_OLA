package x;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class mr implements Closeable {
    public static final Logger l = Logger.getLogger(rq.class.getName());
    public final l9 f;
    public final boolean g;
    public final k9 h;
    public int i;
    public boolean j;
    public final iq k;

    public mr(l9 l9Var, boolean z) {
        this.f = l9Var;
        this.g = z;
        k9 k9Var = new k9();
        this.h = k9Var;
        this.i = 16384;
        this.k = new iq(k9Var);
    }

    public final synchronized void C(int i, bk bkVar, byte[] bArr) {
        try {
            if (this.j) {
                throw new IOException("closed");
            }
            if (bkVar.f == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1".toString());
            }
            p(0, bArr.length + 8, 7, 0);
            this.f.r(i);
            this.f.r(bkVar.f);
            if (!(bArr.length == 0)) {
                this.f.d(bArr);
            }
            this.f.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void D(int i, int i2, boolean z) {
        if (this.j) {
            throw new IOException("closed");
        }
        p(0, 8, 6, z ? 1 : 0);
        this.f.r(i);
        this.f.r(i2);
        this.f.flush();
    }

    public final synchronized void E(int i, bk bkVar) {
        yn0.m(bkVar, "errorCode");
        if (this.j) {
            throw new IOException("closed");
        }
        if (bkVar.f == -1) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        p(i, 4, 3, 0);
        this.f.r(bkVar.f);
        this.f.flush();
    }

    public final synchronized void F(int i, long j) {
        if (this.j) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
        }
        p(i, 4, 8, 0);
        this.f.r((int) j);
        this.f.flush();
    }

    public final void G(int i, long j) {
        while (j > 0) {
            long jMin = Math.min(this.i, j);
            j -= jMin;
            p(i, (int) jMin, 9, j == 0 ? 4 : 0);
            this.f.o(this.h, jMin);
        }
    }

    public final synchronized void a(pg0 pg0Var) {
        try {
            yn0.m(pg0Var, "peerSettings");
            if (this.j) {
                throw new IOException("closed");
            }
            int i = this.i;
            int i2 = pg0Var.a;
            if ((i2 & 32) != 0) {
                i = pg0Var.b[5];
            }
            this.i = i;
            if (((i2 & 2) != 0 ? pg0Var.b[1] : -1) != -1) {
                iq iqVar = this.k;
                int i3 = (i2 & 2) != 0 ? pg0Var.b[1] : -1;
                iqVar.getClass();
                int iMin = Math.min(i3, 16384);
                int i4 = iqVar.e;
                if (i4 != iMin) {
                    if (iMin < i4) {
                        iqVar.c = Math.min(iqVar.c, iMin);
                    }
                    iqVar.d = true;
                    iqVar.e = iMin;
                    int i5 = iqVar.i;
                    if (iMin < i5) {
                        if (iMin == 0) {
                            wp[] wpVarArr = iqVar.f;
                            Arrays.fill(wpVarArr, 0, wpVarArr.length, (Object) null);
                            iqVar.g = iqVar.f.length - 1;
                            iqVar.h = 0;
                            iqVar.i = 0;
                        } else {
                            iqVar.a(i5 - iMin);
                        }
                    }
                }
            }
            p(0, 0, 4, 1);
            this.f.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.j = true;
        this.f.close();
    }

    public final synchronized void flush() {
        if (this.j) {
            throw new IOException("closed");
        }
        this.f.flush();
    }

    public final synchronized void n(boolean z, int i, k9 k9Var, int i2) {
        if (this.j) {
            throw new IOException("closed");
        }
        p(i, i2, 0, z ? 1 : 0);
        if (i2 > 0) {
            yn0.j(k9Var);
            this.f.o(k9Var, i2);
        }
    }

    public final void p(int i, int i2, int i3, int i4) {
        Level level = Level.FINE;
        Logger logger = l;
        if (logger.isLoggable(level)) {
            logger.fine(rq.a(false, i, i2, i3, i4));
        }
        if (i2 > this.i) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.i + ": " + i2).toString());
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            throw new IllegalArgumentException(th0.f("reserved bit set: ", i).toString());
        }
        byte[] bArr = wn0.a;
        l9 l9Var = this.f;
        yn0.m(l9Var, "<this>");
        l9Var.y((i2 >>> 16) & 255);
        l9Var.y((i2 >>> 8) & 255);
        l9Var.y(i2 & 255);
        l9Var.y(i3 & 255);
        l9Var.y(i4 & 255);
        l9Var.r(i & Integer.MAX_VALUE);
    }
}
