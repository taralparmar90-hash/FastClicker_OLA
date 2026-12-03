package x;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class jp implements Runnable {
    public static final ThreadLocal j = new ThreadLocal();
    public static final re k = new re(1);
    public ArrayList f;
    public long g;
    public long h;
    public ArrayList i;

    public static ma0 c(RecyclerView recyclerView, int i, long j2) {
        int iH = recyclerView.j.h();
        for (int i2 = 0; i2 < iH; i2++) {
            ma0 ma0VarI = RecyclerView.I(recyclerView.j.g(i2));
            if (ma0VarI.c == i && !ma0VarI.h()) {
                return null;
            }
        }
        ea0 ea0Var = recyclerView.g;
        try {
            recyclerView.P();
            ma0 ma0VarJ = ea0Var.j(i, j2);
            if (ma0VarJ != null) {
                if (!ma0VarJ.g() || ma0VarJ.h()) {
                    ea0Var.a(ma0VarJ, false);
                } else {
                    ea0Var.g(ma0VarJ.a);
                }
            }
            return ma0VarJ;
        } finally {
            recyclerView.Q(false);
        }
    }

    public final void a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow() && this.g == 0) {
            this.g = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        hp hpVar = recyclerView.g0;
        hpVar.a = i;
        hpVar.b = i2;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x013d  */
    public final void b(long j2) {
        ip ipVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        ip ipVar2;
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList.get(i2);
            if (recyclerView3.getWindowVisibility() == 0) {
                hp hpVar = recyclerView3.g0;
                hpVar.b(recyclerView3, false);
                i += hpVar.c;
            }
        }
        ArrayList arrayList2 = this.i;
        arrayList2.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                hp hpVar2 = recyclerView4.g0;
                int iAbs = Math.abs(hpVar2.b) + Math.abs(hpVar2.a);
                for (int i5 = 0; i5 < hpVar2.c * 2; i5 += 2) {
                    if (i3 >= arrayList2.size()) {
                        ipVar2 = new ip();
                        arrayList2.add(ipVar2);
                    } else {
                        ipVar2 = (ip) arrayList2.get(i3);
                    }
                    int[] iArr = (int[]) hpVar2.d;
                    int i6 = iArr[i5 + 1];
                    ipVar2.a = i6 <= iAbs;
                    ipVar2.b = iAbs;
                    ipVar2.c = i6;
                    ipVar2.d = recyclerView4;
                    ipVar2.e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList2, k);
        for (int i7 = 0; i7 < arrayList2.size() && (recyclerView = (ipVar = (ip) arrayList2.get(i7)).d) != null; i7++) {
            ma0 ma0VarC = c(recyclerView, ipVar.e, ipVar.a ? Long.MAX_VALUE : j2);
            if (ma0VarC != null && ma0VarC.b != null && ma0VarC.g() && !ma0VarC.h() && (recyclerView2 = (RecyclerView) ma0VarC.b.get()) != null) {
                if (recyclerView2.D && recyclerView2.j.h() != 0) {
                    u90 u90Var = recyclerView2.M;
                    if (u90Var != null) {
                        u90Var.e();
                    }
                    x90 x90Var = recyclerView2.q;
                    ea0 ea0Var = recyclerView2.g;
                    if (x90Var != null) {
                        x90Var.g0(ea0Var);
                        recyclerView2.q.h0(ea0Var);
                    }
                    ea0Var.a.clear();
                    ea0Var.e();
                }
                hp hpVar3 = recyclerView2.g0;
                hpVar3.b(recyclerView2, true);
                if (hpVar3.c != 0) {
                    try {
                        int i8 = ol0.a;
                        Trace.beginSection("RV Nested Prefetch");
                        ja0 ja0Var = recyclerView2.h0;
                        p90 p90Var = recyclerView2.p;
                        ja0Var.d = 1;
                        ja0Var.e = p90Var.a();
                        ja0Var.g = false;
                        ja0Var.h = false;
                        ja0Var.i = false;
                        for (int i9 = 0; i9 < hpVar3.c * 2; i9 += 2) {
                            c(recyclerView2, ((int[]) hpVar3.d)[i9], j2);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i10 = ol0.a;
                        Trace.endSection();
                        throw th;
                    }
                }
            }
            ipVar.a = false;
            ipVar.b = 0;
            ipVar.c = 0;
            ipVar.d = null;
            ipVar.e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i = ol0.a;
            Trace.beginSection("RV Prefetch");
            ArrayList arrayList = this.f;
            if (arrayList.isEmpty()) {
                this.g = 0L;
                return;
            }
            int size = arrayList.size();
            long jMax = 0;
            for (int i2 = 0; i2 < size; i2++) {
                RecyclerView recyclerView = (RecyclerView) arrayList.get(i2);
                if (recyclerView.getWindowVisibility() == 0) {
                    jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                this.g = 0L;
            } else {
                b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.h);
                this.g = 0L;
            }
        } finally {
            this.g = 0L;
            int i3 = ol0.a;
            Trace.endSection();
        }
    }
}
