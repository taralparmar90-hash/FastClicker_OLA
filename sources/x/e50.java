package x;

import android.accessibilityservice.AccessibilityService;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes.dex */
public final class e50 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ AccessibilityService g;

    public /* synthetic */ e50(AccessibilityService accessibilityService, int i) {
        this.f = i;
        this.g = accessibilityService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zP;
        AccessibilityNodeInfo rootInActiveWindow;
        switch (this.f) {
            case 0:
                h50.u(this.g, "stopped by the user");
                break;
            case 1:
                if (h50.d) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        h50.a(this.g);
                    } catch (Throwable th) {
                        wt.b(this.g, "auto setup error", th);
                    }
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    if (jElapsedRealtime2 > 400 && !h50.y) {
                        h50.y = true;
                        wt.a(this.g, "reading the screen is slow here (" + jElapsedRealtime2 + " ms): looking less often");
                    }
                    if (h50.d) {
                        h50.B().postDelayed(this, Math.max(550L, Math.min(3000L, jElapsedRealtime2 * 3)));
                    }
                    break;
                }
                break;
            case 2:
                if (h50.d && v50.P("smart-setup") && (rootInActiveWindow = this.g.getRootInActiveWindow()) != null) {
                    try {
                        AccessibilityNodeInfo accessibilityNodeInfoJ = h50.j(rootInActiveWindow);
                        if (h50.i(this.g, rootInActiveWindow) && !h50.l(this.g, rootInActiveWindow) && accessibilityNodeInfoJ != null) {
                            h50.q(accessibilityNodeInfoJ);
                        }
                        break;
                    } catch (Throwable unused) {
                    }
                    try {
                        rootInActiveWindow.recycle();
                    } catch (Throwable unused2) {
                        return;
                    }
                    break;
                }
                break;
            default:
                try {
                    zP = y10.p();
                } catch (Throwable unused3) {
                    zP = false;
                }
                z50.m = zP;
                if (!zP) {
                    z50.i(this.g);
                }
                z50.a.postDelayed(new fh(8, this), 1200L);
                break;
        }
    }
}
