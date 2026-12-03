package x;

import android.os.Looper;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class jg extends oo0 {
    public final Object v;

    public jg() {
        Executors.newFixedThreadPool(4, new hg());
    }

    public final boolean w1() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
