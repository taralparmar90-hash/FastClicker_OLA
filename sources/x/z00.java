package x;

import android.os.Handler;
import android.os.Looper;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class z00 {
    public final AtomicBoolean a = new AtomicBoolean(false);

    public z00() {
        new Handler(Looper.getMainLooper());
        new Random();
    }
}
