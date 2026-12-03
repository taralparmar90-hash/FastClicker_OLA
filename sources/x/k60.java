package x;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public abstract class k60 {
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static volatile String[] b = new String[0];
    public static volatile long c;
    public static volatile boolean d;

    public static void a(String... strArr) {
        if (strArr == null) {
            strArr = new String[0];
        }
        b = strArr;
        c = b.length == 0 ? 0L : SystemClock.elapsedRealtime() + 14000;
    }
}
