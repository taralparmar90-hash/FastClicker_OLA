package x;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class uj0 {
    public static final d70 h = new d70(6, 0);
    public static final uj0 i;
    public static final Logger j;
    public final sj0 a;
    public boolean c;
    public long d;
    public int b = 10000;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final tj0 g = new tj0(this);

    static {
        String str = wn0.f + " TaskRunner";
        yn0.m(str, "name");
        i = new uj0(new sj0(new vn0(str, true)));
        Logger logger = Logger.getLogger(uj0.class.getName());
        yn0.l(logger, "getLogger(TaskRunner::class.java.name)");
        j = logger;
    }

    public uj0(sj0 sj0Var) {
        this.a = sj0Var;
    }

    public static final void a(uj0 uj0Var, pj0 pj0Var) {
        uj0Var.getClass();
        byte[] bArr = wn0.a;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(pj0Var.a);
        try {
            long jA = pj0Var.a();
            synchronized (uj0Var) {
                uj0Var.b(pj0Var, jA);
            }
        } finally {
            synchronized (uj0Var) {
                uj0Var.b(pj0Var, -1L);
                threadCurrentThread.setName(name);
            }
        }
    }

    public final void b(pj0 pj0Var, long j2) {
        byte[] bArr = wn0.a;
        rj0 rj0Var = pj0Var.c;
        yn0.j(rj0Var);
        if (rj0Var.d != pj0Var) {
            throw new IllegalStateException("Check failed.".toString());
        }
        boolean z = rj0Var.f;
        rj0Var.f = false;
        rj0Var.d = null;
        this.e.remove(rj0Var);
        if (j2 != -1 && !z && !rj0Var.c) {
            rj0Var.d(pj0Var, j2, true);
        }
        if (!rj0Var.e.isEmpty()) {
            this.f.add(rj0Var);
        }
    }

    public final pj0 c() {
        boolean z;
        boolean z2;
        byte[] bArr = wn0.a;
        while (true) {
            ArrayList arrayList = this.f;
            if (arrayList.isEmpty()) {
                return null;
            }
            sj0 sj0Var = this.a;
            sj0Var.getClass();
            long jNanoTime = System.nanoTime();
            Iterator it = arrayList.iterator();
            long jMin = Long.MAX_VALUE;
            pj0 pj0Var = null;
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                pj0 pj0Var2 = (pj0) ((rj0) it.next()).e.get(0);
                long jMax = Math.max(0L, pj0Var2.d - jNanoTime);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (pj0Var != null) {
                        z = true;
                        break;
                    }
                    pj0Var = pj0Var2;
                }
            }
            if (pj0Var != null) {
                byte[] bArr2 = wn0.a;
                pj0Var.d = -1L;
                rj0 rj0Var = pj0Var.c;
                yn0.j(rj0Var);
                rj0Var.e.remove(pj0Var);
                arrayList.remove(rj0Var);
                rj0Var.d = pj0Var;
                this.e.add(rj0Var);
                if (z || (!this.c && (!arrayList.isEmpty()))) {
                    tj0 tj0Var = this.g;
                    yn0.m(tj0Var, "runnable");
                    sj0Var.a.execute(tj0Var);
                }
                return pj0Var;
            }
            if (this.c) {
                if (jMin < this.d - jNanoTime) {
                    notify();
                }
                return null;
            }
            this.c = true;
            this.d = jNanoTime + jMin;
            try {
                try {
                    long j2 = jMin / 1000000;
                    long j3 = jMin - (1000000 * j2);
                    if (j2 > 0 || jMin > 0) {
                        wait(j2, (int) j3);
                    }
                    z2 = false;
                } catch (InterruptedException unused) {
                    d();
                    z2 = false;
                }
                this.c = z2;
            } catch (Throwable th) {
                this.c = false;
                throw th;
            }
        }
    }

    public final void d() {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            } else {
                ((rj0) arrayList.get(size)).b();
            }
        }
        ArrayList arrayList2 = this.f;
        for (int size2 = arrayList2.size() - 1; -1 < size2; size2--) {
            rj0 rj0Var = (rj0) arrayList2.get(size2);
            rj0Var.b();
            if (rj0Var.e.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
    }

    public final void e(rj0 rj0Var) {
        yn0.m(rj0Var, "taskQueue");
        byte[] bArr = wn0.a;
        if (rj0Var.d == null) {
            boolean z = !rj0Var.e.isEmpty();
            ArrayList arrayList = this.f;
            if (z) {
                yn0.m(arrayList, "<this>");
                if (!arrayList.contains(rj0Var)) {
                    arrayList.add(rj0Var);
                }
            } else {
                arrayList.remove(rj0Var);
            }
        }
        boolean z2 = this.c;
        sj0 sj0Var = this.a;
        sj0Var.getClass();
        if (z2) {
            notify();
            return;
        }
        tj0 tj0Var = this.g;
        yn0.m(tj0Var, "runnable");
        sj0Var.a.execute(tj0Var);
    }

    public final rj0 f() {
        int i2;
        synchronized (this) {
            i2 = this.b;
            this.b = i2 + 1;
        }
        return new rj0(this, th0.f("Q", i2));
    }
}
