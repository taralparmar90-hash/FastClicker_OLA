package x;

import java.io.IOException;
import java.util.zip.Deflater;

/* JADX INFO: loaded from: classes.dex */
public final class oq implements mh0 {
    public final /* synthetic */ int f = 1;
    public boolean g;
    public final Object h;
    public final Object i;

    public oq(k9 k9Var, Deflater deflater) {
        this(eq.e(k9Var), deflater);
    }

    public final void a(boolean z) throws IOException {
        cg0 cg0VarI;
        int iDeflate;
        Object obj = this.h;
        k9 k9VarB = ((l9) obj).b();
        while (true) {
            cg0VarI = k9VarB.I(1);
            Object obj2 = this.i;
            byte[] bArr = cg0VarI.a;
            if (z) {
                try {
                    int i = cg0VarI.c;
                    iDeflate = ((Deflater) obj2).deflate(bArr, i, 8192 - i, 2);
                } catch (NullPointerException e) {
                    throw new IOException("Deflater already closed", e);
                }
            } else {
                int i2 = cg0VarI.c;
                iDeflate = ((Deflater) obj2).deflate(bArr, i2, 8192 - i2);
            }
            if (iDeflate > 0) {
                cg0VarI.c += iDeflate;
                k9VarB.g += (long) iDeflate;
                ((l9) obj).g();
            } else if (((Deflater) obj2).needsInput()) {
                break;
            }
        }
        if (cg0VarI.b == cg0VarI.c) {
            k9VarB.f = cg0VarI.a();
            dg0.a(cg0VarI);
        }
    }

    @Override // x.mh0
    public final tk0 c() {
        int i = this.f;
        Object obj = this.h;
        switch (i) {
            case 0:
                return (mm) obj;
            default:
                return ((l9) obj).c();
        }
    }

    @Override // x.mh0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        int i = this.f;
        Object obj = this.h;
        Object obj2 = this.i;
        switch (i) {
            case 0:
                if (this.g) {
                    return;
                }
                this.g = true;
                qq qqVar = (qq) obj2;
                mm mmVar = (mm) obj;
                qqVar.getClass();
                tk0 tk0Var = mmVar.e;
                mmVar.e = tk0.d;
                tk0Var.a();
                tk0Var.b();
                qqVar.e = 3;
                return;
            default:
                if (this.g) {
                    return;
                }
                ((Deflater) obj2).finish();
                a(false);
                th = null;
                try {
                    ((Deflater) obj2).end();
                    break;
                } catch (Throwable th) {
                    if (th == null) {
                        th = th;
                    }
                }
                try {
                    ((l9) obj).close();
                    break;
                } catch (Throwable th2) {
                    if (th == null) {
                        th = th2;
                    }
                }
                this.g = true;
                if (th != null) {
                    throw th;
                }
                return;
        }
    }

    @Override // x.mh0, java.io.Flushable
    public final void flush() throws IOException {
        switch (this.f) {
            case 0:
                if (!this.g) {
                    ((qq) this.i).d.flush();
                    break;
                }
                break;
            default:
                a(true);
                ((l9) this.h).flush();
                break;
        }
    }

    @Override // x.mh0
    public final void o(k9 k9Var, long j) throws IOException {
        int i = this.f;
        Object obj = this.i;
        switch (i) {
            case 0:
                yn0.m(k9Var, "source");
                if (!(!this.g)) {
                    throw new IllegalStateException("closed".toString());
                }
                long j2 = k9Var.g;
                byte[] bArr = wn0.a;
                if (j < 0 || 0 > j2 || j2 < j) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                ((qq) obj).d.o(k9Var, j);
                return;
            default:
                yn0.m(k9Var, "source");
                o6.g(k9Var.g, 0L, j);
                while (j > 0) {
                    cg0 cg0Var = k9Var.f;
                    yn0.j(cg0Var);
                    int iMin = (int) Math.min(j, cg0Var.c - cg0Var.b);
                    ((Deflater) obj).setInput(cg0Var.a, cg0Var.b, iMin);
                    a(false);
                    long j3 = iMin;
                    k9Var.g -= j3;
                    int i2 = cg0Var.b + iMin;
                    cg0Var.b = i2;
                    if (i2 == cg0Var.c) {
                        k9Var.f = cg0Var.a();
                        dg0.a(cg0Var);
                    }
                    j -= j3;
                }
                return;
        }
    }

    public final String toString() {
        switch (this.f) {
            case 1:
                return "DeflaterSink(" + ((l9) this.h) + ')';
            default:
                return super.toString();
        }
    }

    public oq(qq qqVar) {
        this.i = qqVar;
        this.h = new mm(qqVar.d.c());
    }

    public oq(y80 y80Var, Deflater deflater) {
        this.h = y80Var;
        this.i = deflater;
    }
}
