package x;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public final class rj0 {
    public final uj0 a;
    public final String b;
    public boolean c;
    public pj0 d;
    public final ArrayList e;
    public boolean f;

    public rj0(uj0 uj0Var, String str) {
        yn0.m(uj0Var, "taskRunner");
        yn0.m(str, "name");
        this.a = uj0Var;
        this.b = str;
        this.e = new ArrayList();
    }

    public final void a() {
        byte[] bArr = wn0.a;
        synchronized (this.a) {
            if (b()) {
                this.a.e(this);
            }
        }
    }

    public final boolean b() {
        pj0 pj0Var = this.d;
        if (pj0Var != null && pj0Var.b) {
            this.f = true;
        }
        ArrayList arrayList = this.e;
        boolean z = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((pj0) arrayList.get(size)).b) {
                pj0 pj0Var2 = (pj0) arrayList.get(size);
                if (uj0.h.i().isLoggable(Level.FINE)) {
                    eq.a(pj0Var2, this, "canceled");
                }
                arrayList.remove(size);
                z = true;
            }
        }
        return z;
    }

    public final void c(pj0 pj0Var, long j) {
        yn0.m(pj0Var, "task");
        synchronized (this.a) {
            if (!this.c) {
                if (d(pj0Var, j, false)) {
                    this.a.e(this);
                }
            } else if (pj0Var.b) {
                if (uj0.h.i().isLoggable(Level.FINE)) {
                    eq.a(pj0Var, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (uj0.h.i().isLoggable(Level.FINE)) {
                    eq.a(pj0Var, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final boolean d(pj0 pj0Var, long j, boolean z) {
        String strR;
        String str;
        yn0.m(pj0Var, "task");
        rj0 rj0Var = pj0Var.c;
        if (rj0Var != this) {
            if (rj0Var != null) {
                throw new IllegalStateException("task is in multiple queues".toString());
            }
            pj0Var.c = this;
        }
        this.a.a.getClass();
        long jNanoTime = System.nanoTime();
        long j2 = jNanoTime + j;
        ArrayList arrayList = this.e;
        int iIndexOf = arrayList.indexOf(pj0Var);
        if (iIndexOf != -1) {
            if (pj0Var.d <= j2) {
                if (uj0.h.i().isLoggable(Level.FINE)) {
                    eq.a(pj0Var, this, "already scheduled");
                }
                return false;
            }
            arrayList.remove(iIndexOf);
        }
        pj0Var.d = j2;
        if (uj0.h.i().isLoggable(Level.FINE)) {
            long j3 = j2 - jNanoTime;
            if (z) {
                strR = eq.r(j3);
                str = "run again after ";
            } else {
                strR = eq.r(j3);
                str = "scheduled after ";
            }
            eq.a(pj0Var, this, str.concat(strR));
        }
        Iterator it = arrayList.iterator();
        int size = 0;
        while (true) {
            if (!it.hasNext()) {
                size = -1;
                break;
            }
            if (((pj0) it.next()).d - jNanoTime > j) {
                break;
            }
            size++;
        }
        if (size == -1) {
            size = arrayList.size();
        }
        arrayList.add(size, pj0Var);
        return size == 0;
    }

    public final void e() {
        byte[] bArr = wn0.a;
        synchronized (this.a) {
            this.c = true;
            if (b()) {
                this.a.e(this);
            }
        }
    }

    public final String toString() {
        return this.b;
    }
}
