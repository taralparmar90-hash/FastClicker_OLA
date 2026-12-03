package x;

import com.fastclicker.link.core.LinkWire;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class er0 implements Closeable {
    public final boolean f;
    public final m9 g;
    public final dr0 h;
    public final boolean i;
    public final boolean j;
    public boolean k;
    public int l;
    public long m;
    public boolean n;
    public boolean o;
    public boolean p;
    public final k9 q;
    public final k9 r;
    public xy s;
    public final byte[] t;
    public final j9 u;

    public er0(boolean z, m9 m9Var, m90 m90Var, boolean z2, boolean z3) {
        yn0.m(m9Var, "source");
        yn0.m(m90Var, "frameCallback");
        this.f = z;
        this.g = m9Var;
        this.h = m90Var;
        this.i = z2;
        this.j = z3;
        this.q = new k9();
        this.r = new k9();
        this.t = z ? null : new byte[4];
        this.u = z ? null : new j9();
    }

    public final void a() {
        String strG;
        short sL;
        er0 er0Var;
        fr0 fr0Var;
        long j = this.m;
        if (j > 0) {
            this.g.B(this.q, j);
            if (!this.f) {
                k9 k9Var = this.q;
                j9 j9Var = this.u;
                yn0.j(j9Var);
                k9Var.D(j9Var);
                this.u.a(0L);
                j9 j9Var2 = this.u;
                byte[] bArr = this.t;
                yn0.j(bArr);
                va0.o0(j9Var2, bArr);
                this.u.close();
            }
        }
        switch (this.l) {
            case 8:
                k9 k9Var2 = this.q;
                long j2 = k9Var2.g;
                if (j2 == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                f90 f90Var = null;
                if (j2 != 0) {
                    sL = k9Var2.l();
                    strG = this.q.G();
                    String strF = (sL < 1000 || sL >= 5000) ? th0.f("Code must be in range [1000,5000): ", sL) : ((1004 > sL || sL >= 1007) && (1015 > sL || sL >= 3000)) ? null : th0.g("Code ", sL, " is reserved and may not be used.");
                    if (strF != null) {
                        throw new ProtocolException(strF);
                    }
                } else {
                    strG = "";
                    sL = 1005;
                }
                m90 m90Var = (m90) this.h;
                m90Var.getClass();
                if (sL == -1) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                synchronized (m90Var) {
                    if (m90Var.r != -1) {
                        throw new IllegalStateException("already closed".toString());
                    }
                    m90Var.r = sL;
                    m90Var.s = strG;
                    if (m90Var.q && m90Var.p.isEmpty()) {
                        f90 f90Var2 = m90Var.n;
                        m90Var.n = null;
                        er0Var = m90Var.j;
                        m90Var.j = null;
                        fr0Var = m90Var.k;
                        m90Var.k = null;
                        m90Var.l.e();
                        f90Var = f90Var2;
                    } else {
                        er0Var = null;
                        fr0Var = null;
                    }
                }
                try {
                    m90Var.b.getClass();
                    m90Var.b(strG, sL);
                    if (f90Var != null) {
                        m90Var.b.w(m90Var);
                        break;
                    }
                    if (f90Var != null) {
                        wn0.b(f90Var);
                    }
                    if (er0Var != null) {
                        wn0.b(er0Var);
                    }
                    if (fr0Var != null) {
                        wn0.b(fr0Var);
                    }
                    this.k = true;
                    return;
                } catch (Throwable th) {
                    if (f90Var != null) {
                        wn0.b(f90Var);
                    }
                    if (er0Var != null) {
                        wn0.b(er0Var);
                    }
                    if (fr0Var != null) {
                        wn0.b(fr0Var);
                    }
                    throw th;
                }
            case 9:
                dr0 dr0Var = this.h;
                k9 k9Var3 = this.q;
                p9 p9VarI = k9Var3.i(k9Var3.g);
                m90 m90Var2 = (m90) dr0Var;
                synchronized (m90Var2) {
                    try {
                        yn0.m(p9VarI, "payload");
                        if (!m90Var2.t && (!m90Var2.q || !m90Var2.p.isEmpty())) {
                            m90Var2.o.add(p9VarI);
                            byte[] bArr2 = wn0.a;
                            k90 k90Var = m90Var2.i;
                            if (k90Var != null) {
                                m90Var2.l.c(k90Var, 0L);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            case LinkWire.IN_TAP /* 10 */:
                dr0 dr0Var2 = this.h;
                k9 k9Var4 = this.q;
                p9 p9VarI2 = k9Var4.i(k9Var4.g);
                m90 m90Var3 = (m90) dr0Var2;
                synchronized (m90Var3) {
                    yn0.m(p9VarI2, "payload");
                    m90Var3.v = false;
                }
                return;
            default:
                int i = this.l;
                byte[] bArr3 = wn0.a;
                String hexString = Integer.toHexString(i);
                yn0.l(hexString, "toHexString(this)");
                throw new ProtocolException("Unknown control opcode: ".concat(hexString));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        xy xyVar = this.s;
        if (xyVar != null) {
            xyVar.close();
        }
    }

    public final void n() {
        boolean z;
        if (this.k) {
            throw new IOException("closed");
        }
        m9 m9Var = this.g;
        long jH = m9Var.c().h();
        m9Var.c().b();
        try {
            byte bA = m9Var.A();
            byte[] bArr = wn0.a;
            m9Var.c().g(jH, TimeUnit.NANOSECONDS);
            int i = bA & 15;
            this.l = i;
            boolean z2 = (bA & 128) != 0;
            this.n = z2;
            boolean z3 = (bA & 8) != 0;
            this.o = z3;
            if (z3 && !z2) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z4 = (bA & 64) != 0;
            if (i == 1 || i == 2) {
                if (!z4) {
                    z = false;
                } else {
                    if (!this.i) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z = true;
                }
                this.p = z;
            } else if (z4) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((bA & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((bA & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            byte bA2 = m9Var.A();
            boolean z5 = (bA2 & 128) != 0;
            boolean z6 = this.f;
            if (z5 == z6) {
                throw new ProtocolException(z6 ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
            }
            long j = bA2 & 127;
            this.m = j;
            if (j == 126) {
                this.m = m9Var.l() & 65535;
            } else if (j == 127) {
                long jS = m9Var.s();
                this.m = jS;
                if (jS < 0) {
                    StringBuilder sb = new StringBuilder("Frame length 0x");
                    String hexString = Long.toHexString(this.m);
                    yn0.l(hexString, "toHexString(this)");
                    sb.append(hexString);
                    sb.append(" > 0x7FFFFFFFFFFFFFFF");
                    throw new ProtocolException(sb.toString());
                }
            }
            if (this.o && this.m > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z5) {
                byte[] bArr2 = this.t;
                yn0.j(bArr2);
                m9Var.f(bArr2);
            }
        } catch (Throwable th) {
            m9Var.c().g(jH, TimeUnit.NANOSECONDS);
            throw th;
        }
    }
}
