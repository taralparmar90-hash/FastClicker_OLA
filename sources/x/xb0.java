package x;

import java.util.concurrent.atomic.AtomicLong;
import java.util.function.LongSupplier;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xb0 implements LongSupplier {
    public final /* synthetic */ int a;
    public final /* synthetic */ AtomicLong b;

    public /* synthetic */ xb0(AtomicLong atomicLong, int i) {
        this.a = i;
        this.b = atomicLong;
    }

    @Override // java.util.function.LongSupplier
    public final long getAsLong() {
        int i = this.a;
        AtomicLong atomicLong = this.b;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
        }
        return atomicLong.get();
    }
}
