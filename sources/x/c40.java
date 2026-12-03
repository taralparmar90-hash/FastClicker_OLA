package x;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: loaded from: classes.dex */
public final class c40 extends l {
    @Override // x.l
    public final Random a() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        yn0.l(threadLocalRandomCurrent, "current()");
        return threadLocalRandomCurrent;
    }
}
