package x;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class d90 implements x9 {
    public final u00 f;
    public final v4 g;
    public final boolean h;
    public final h90 i;
    public final ek j;
    public final c90 k;
    public final AtomicBoolean l;
    public Object m;
    public jk n;
    public g90 o;
    public boolean p;
    public hk q;
    public boolean r;
    public boolean s;
    public boolean t;
    public volatile boolean u;
    public volatile hk v;
    public volatile g90 w;

    public d90(u00 u00Var, v4 v4Var, boolean z) {
        yn0.m(u00Var, "client");
        yn0.m(v4Var, "originalRequest");
        this.f = u00Var;
        this.g = v4Var;
        this.h = z;
        this.i = (h90) u00Var.g.f;
        ek ekVar = (ek) u00Var.j.a;
        byte[] bArr = wn0.a;
        yn0.m(ekVar, "$this_asFactory");
        this.j = ekVar;
        c90 c90Var = new c90(this);
        c90Var.g(u00Var.B, TimeUnit.MILLISECONDS);
        this.k = c90Var;
        this.l = new AtomicBoolean();
        this.t = true;
    }

    public static final String a(d90 d90Var) {
        StringBuilder sb = new StringBuilder();
        sb.append(d90Var.u ? "canceled " : "");
        sb.append(d90Var.h ? "web socket" : "call");
        sb.append(" to ");
        sb.append(((pr) d90Var.g.b).f());
        return sb.toString();
    }

    public final void b(g90 g90Var) {
        byte[] bArr = wn0.a;
        if (this.o != null) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.o = g90Var;
        g90Var.p.add(new b90(this, this.m));
    }

    public final IOException c(IOException iOException) {
        IOException interruptedIOException;
        ek ekVar;
        Socket socketI;
        byte[] bArr = wn0.a;
        g90 g90Var = this.o;
        if (g90Var != null) {
            synchronized (g90Var) {
                socketI = i();
            }
            if (this.o == null) {
                if (socketI != null) {
                    wn0.c(socketI);
                }
                this.j.getClass();
            } else if (socketI != null) {
                throw new IllegalStateException("Check failed.".toString());
            }
        }
        if (!this.p && this.k.j()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        if (iOException != null) {
            ekVar = this.j;
            yn0.j(interruptedIOException);
        } else {
            ekVar = this.j;
        }
        ekVar.getClass();
        return interruptedIOException;
    }

    public final Object clone() {
        return new d90(this.f, this.g, this.h);
    }

    public final void d() {
        Socket socket;
        if (this.u) {
            return;
        }
        this.u = true;
        hk hkVar = this.v;
        if (hkVar != null) {
            hkVar.d.cancel();
        }
        g90 g90Var = this.w;
        if (g90Var != null && (socket = g90Var.c) != null) {
            wn0.c(socket);
        }
        this.j.getClass();
    }

    public final void e(boolean z) {
        hk hkVar;
        synchronized (this) {
            if (!this.t) {
                throw new IllegalStateException("released".toString());
            }
        }
        if (z && (hkVar = this.v) != null) {
            hkVar.d.cancel();
            hkVar.a.g(hkVar, true, true, null);
        }
        this.q = null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008b  */
    public final ob0 f() throws Throwable {
        ArrayList arrayList = new ArrayList();
        dc.D1(this.f.h, arrayList);
        arrayList.add(new rb0(this.f));
        arrayList.add(new i9(this.f.o));
        this.f.getClass();
        arrayList.add(new r9());
        arrayList.add(xc.a);
        if (!this.h) {
            dc.D1(this.f.i, arrayList);
        }
        arrayList.add(new y9(this.h));
        v4 v4Var = this.g;
        u00 u00Var = this.f;
        boolean z = false;
        try {
            ob0 ob0VarB = new i90(this, arrayList, 0, null, v4Var, u00Var.C, u00Var.D, u00Var.E).b(this.g);
            if (this.u) {
                wn0.b(ob0VarB);
                throw new IOException("Canceled");
            }
            h(null);
            return ob0VarB;
        } catch (IOException e) {
            try {
                IOException iOExceptionH = h(e);
                yn0.k(iOExceptionH, "null cannot be cast to non-null type kotlin.Throwable");
                throw iOExceptionH;
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    h(null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (!z) {
                h(null);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0020 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0022 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:8:0x0013, B:17:0x0022, B:19:0x0026, B:20:0x0028, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:14:0x001c), top: B:53:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0026 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:8:0x0013, B:17:0x0022, B:19:0x0026, B:20:0x0028, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:14:0x001c), top: B:53:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0032  */
    public final IOException g(hk hkVar, boolean z, boolean z2, IOException iOException) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        yn0.m(hkVar, "exchange");
        if (!yn0.d(hkVar, this.v)) {
            return iOException;
        }
        synchronized (this) {
            z3 = false;
            if (z) {
                try {
                    if (this.r) {
                        if (z) {
                            this.r = false;
                        }
                        if (z2) {
                            this.s = false;
                        }
                        z5 = this.r;
                        if (z5) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        if (!z5) {
                            z3 = true;
                        }
                        z4 = z3;
                        z3 = z6;
                    } else if (z2 || !this.s) {
                        z4 = false;
                    } else {
                        if (z) {
                            this.r = false;
                        }
                        if (z2) {
                            this.s = false;
                        }
                        z5 = this.r;
                        if (z5 || this.s) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        if (!z5 && !this.s && !this.t) {
                            z3 = true;
                        }
                        z4 = z3;
                        z3 = z6;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                if (z2) {
                }
                z4 = false;
            }
        }
        if (z3) {
            this.v = null;
            g90 g90Var = this.o;
            if (g90Var != null) {
                synchronized (g90Var) {
                    g90Var.m++;
                }
            }
        }
        return z4 ? c(iOException) : iOException;
    }

    public final IOException h(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.t) {
                this.t = false;
                if (!this.r && !this.s) {
                    z = true;
                }
            }
        }
        return z ? c(iOException) : iOException;
    }

    public final Socket i() {
        g90 g90Var = this.o;
        yn0.j(g90Var);
        byte[] bArr = wn0.a;
        ArrayList arrayList = g90Var.p;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (yn0.d(((Reference) it.next()).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            throw new IllegalStateException("Check failed.".toString());
        }
        arrayList.remove(i);
        this.o = null;
        if (arrayList.isEmpty()) {
            g90Var.q = System.nanoTime();
            h90 h90Var = this.i;
            h90Var.getClass();
            byte[] bArr2 = wn0.a;
            boolean z = g90Var.j;
            rj0 rj0Var = h90Var.c;
            if (z || h90Var.a == 0) {
                g90Var.j = true;
                ConcurrentLinkedQueue concurrentLinkedQueue = h90Var.e;
                concurrentLinkedQueue.remove(g90Var);
                if (concurrentLinkedQueue.isEmpty()) {
                    rj0Var.a();
                }
                Socket socket = g90Var.d;
                yn0.j(socket);
                return socket;
            }
            rj0Var.c(h90Var.d, 0L);
        }
        return null;
    }
}
