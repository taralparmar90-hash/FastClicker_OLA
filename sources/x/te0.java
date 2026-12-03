package x;

import android.os.SystemClock;
import android.view.accessibility.AccessibilityNodeInfo;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class te0 {
    public final WeakReference a;
    public final String b;
    public final String c;
    public final boolean d;
    public final long e = SystemClock.uptimeMillis();

    public te0(AccessibilityNodeInfo accessibilityNodeInfo, String str, String str2, boolean z) {
        this.a = new WeakReference(accessibilityNodeInfo);
        this.b = str;
        this.c = str2;
        this.d = z;
    }
}
