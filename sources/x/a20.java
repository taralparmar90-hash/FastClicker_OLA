package x;

import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public abstract class a20 {
    public static final AtomicLong a;

    static {
        Executors.newSingleThreadExecutor(new c10(13));
        Executors.newSingleThreadScheduledExecutor(new c10(14));
        Executors.newSingleThreadExecutor(new c10(15));
        new AtomicBoolean();
        a = new AtomicLong();
        new AtomicLong();
    }
}
