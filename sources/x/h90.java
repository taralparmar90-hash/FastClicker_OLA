package x;

import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class h90 {
    public final int a;
    public final long b;
    public final rj0 c;
    public final qj0 d;
    public final ConcurrentLinkedQueue e;

    public h90(uj0 uj0Var, TimeUnit timeUnit) {
        yn0.m(uj0Var, "taskRunner");
        this.a = 5;
        this.b = timeUnit.toNanos(5L);
        this.c = uj0Var.f();
        this.d = new qj0(this, th0.j(new StringBuilder(), wn0.f, " ConnectionPool"));
        this.e = new ConcurrentLinkedQueue();
    }

    public final boolean a(o2 o2Var, d90 d90Var, List list, boolean z) {
        yn0.m(o2Var, "address");
        yn0.m(d90Var, "call");
        for (g90 g90Var : this.e) {
            yn0.l(g90Var, "connection");
            synchronized (g90Var) {
                if (z) {
                    if (g90Var.g == null) {
                        continue;
                    }
                }
                if (g90Var.h(o2Var, list)) {
                    d90Var.b(g90Var);
                    return true;
                }
            }
        }
        return false;
    }

    public final int b(g90 g90Var, long j) {
        byte[] bArr = wn0.a;
        ArrayList arrayList = g90Var.p;
        int i = 0;
        while (i < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                String str = "A connection to " + g90Var.b.a.i + " was leaked. Did you forget to close a response body?";
                a40 a40Var = a40.a;
                a40.a.j(((b90) reference).a, str);
                arrayList.remove(i);
                g90Var.j = true;
                if (arrayList.isEmpty()) {
                    g90Var.q = j - this.b;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }
}
