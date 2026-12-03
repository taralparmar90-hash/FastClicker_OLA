package x;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class dg0 {
    public static final cg0 a = new cg0(new byte[0], 0, 0, false, false);
    public static final int b;
    public static final AtomicReference[] c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        c = atomicReferenceArr;
    }

    public static final void a(cg0 cg0Var) {
        if (cg0Var.f != null || cg0Var.g != null) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (cg0Var.d) {
            return;
        }
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        cg0 cg0Var2 = a;
        cg0 cg0Var3 = (cg0) atomicReference.getAndSet(cg0Var2);
        if (cg0Var3 == cg0Var2) {
            return;
        }
        int i = cg0Var3 != null ? cg0Var3.c : 0;
        if (i >= 65536) {
            atomicReference.set(cg0Var3);
            return;
        }
        cg0Var.f = cg0Var3;
        cg0Var.b = 0;
        cg0Var.c = i + 8192;
        atomicReference.set(cg0Var);
    }

    public static final cg0 b() {
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        cg0 cg0Var = a;
        cg0 cg0Var2 = (cg0) atomicReference.getAndSet(cg0Var);
        if (cg0Var2 == cg0Var) {
            return new cg0();
        }
        if (cg0Var2 == null) {
            atomicReference.set(null);
            return new cg0();
        }
        atomicReference.set(cg0Var2.f);
        cg0Var2.f = null;
        cg0Var2.c = 0;
        return cg0Var2;
    }
}
