package x;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class p extends oo0 {
    public final AtomicReferenceFieldUpdater v;
    public final AtomicReferenceFieldUpdater w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f36x;
    public final AtomicReferenceFieldUpdater y;
    public final AtomicReferenceFieldUpdater z;

    public p(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.v = atomicReferenceFieldUpdater;
        this.w = atomicReferenceFieldUpdater2;
        this.f36x = atomicReferenceFieldUpdater3;
        this.y = atomicReferenceFieldUpdater4;
        this.z = atomicReferenceFieldUpdater5;
    }

    @Override // x.oo0
    public final void T0(r rVar, r rVar2) {
        this.w.lazySet(rVar, rVar2);
    }

    @Override // x.oo0
    public final void U0(r rVar, Thread thread) {
        this.v.lazySet(rVar, thread);
    }

    @Override // x.oo0
    public final boolean n(s sVar, o oVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        o oVar2 = o.b;
        do {
            atomicReferenceFieldUpdater = this.y;
            if (atomicReferenceFieldUpdater.compareAndSet(sVar, oVar, oVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(sVar) == oVar);
        return false;
    }

    @Override // x.oo0
    public final boolean o(s sVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.z;
            if (atomicReferenceFieldUpdater.compareAndSet(sVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(sVar) == obj);
        return false;
    }

    @Override // x.oo0
    public final boolean p(s sVar, r rVar, r rVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f36x;
            if (atomicReferenceFieldUpdater.compareAndSet(sVar, rVar, rVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(sVar) == rVar);
        return false;
    }
}
