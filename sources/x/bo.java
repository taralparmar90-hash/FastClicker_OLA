package x;

import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;
import com.fastclicker.RideAutoAcceptService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bo implements da, x10, se0 {
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ bo(Object obj, Object obj2, we0 we0Var) {
        this.f = obj;
        this.g = obj2;
        this.h = we0Var;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0030 A[EXC_TOP_SPLITTER, PHI: r4
  0x0030: PHI (r4v6 android.view.accessibility.AccessibilityNodeInfo) = 
  (r4v7 android.view.accessibility.AccessibilityNodeInfo)
  (r4v7 android.view.accessibility.AccessibilityNodeInfo)
  (r4v7 android.view.accessibility.AccessibilityNodeInfo)
  (r4v7 android.view.accessibility.AccessibilityNodeInfo)
  (r4v3 android.view.accessibility.AccessibilityNodeInfo)
 binds: [B:46:0x0089, B:38:0x0075, B:32:0x0066, B:21:0x0041, B:14:0x002e] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // x.se0
    public final boolean a() throws Throwable {
        AccessibilityNodeInfo accessibilityNodeInfoJ;
        a80 a80Var = (a80) this.f;
        Rect rect = (Rect) this.g;
        we0 we0Var = (we0) this.h;
        boolean z = true;
        AccessibilityNodeInfo[] accessibilityNodeInfoArr = new AccessibilityNodeInfo[1];
        RideAutoAcceptService rideAutoAcceptService = a80Var.a;
        AccessibilityNodeInfo accessibilityNodeInfoG2 = rideAutoAcceptService.g2(accessibilityNodeInfoArr);
        if (accessibilityNodeInfoG2 == null) {
            return false;
        }
        try {
            accessibilityNodeInfoJ = accessibilityNodeInfoArr[0];
            try {
                if (accessibilityNodeInfoJ != null) {
                    Rect rectT = a80.t(accessibilityNodeInfoJ);
                    if (rect == null || !Rect.intersects(rectT, rect)) {
                        if (accessibilityNodeInfoJ != accessibilityNodeInfoG2) {
                            try {
                                accessibilityNodeInfoJ.recycle();
                            } catch (Exception unused) {
                            }
                        }
                    }
                    accessibilityNodeInfoG2.recycle();
                    return false;
                }
                accessibilityNodeInfoJ = a80Var.j(rect, accessibilityNodeInfoG2);
                if (accessibilityNodeInfoJ == null) {
                    if (accessibilityNodeInfoJ != null && accessibilityNodeInfoJ != accessibilityNodeInfoG2) {
                        accessibilityNodeInfoJ.recycle();
                    }
                } else if (accessibilityNodeInfoJ.isVisibleToUser() && accessibilityNodeInfoJ.isEnabled()) {
                    rideAutoAcceptService.O6("rapido");
                    we0 we0VarK = a80Var.K(accessibilityNodeInfoJ);
                    if (!rideAutoAcceptService.o2() || rideAutoAcceptService.z1(we0VarK)) {
                        if (!rideAutoAcceptService.o2() || rideAutoAcceptService.t4(we0VarK)) {
                            if (we0Var != null && a80.A(we0Var, we0VarK)) {
                                z = false;
                            }
                            if (accessibilityNodeInfoJ != accessibilityNodeInfoG2) {
                                try {
                                    accessibilityNodeInfoJ.recycle();
                                } catch (Exception unused2) {
                                }
                            }
                            accessibilityNodeInfoG2.recycle();
                            return z;
                        }
                        if (accessibilityNodeInfoJ != accessibilityNodeInfoG2) {
                            accessibilityNodeInfoJ.recycle();
                        }
                    } else if (accessibilityNodeInfoJ != accessibilityNodeInfoG2) {
                        accessibilityNodeInfoJ.recycle();
                    }
                } else if (accessibilityNodeInfoJ != accessibilityNodeInfoG2) {
                    accessibilityNodeInfoJ.recycle();
                }
                accessibilityNodeInfoG2.recycle();
                return false;
            } catch (Throwable th) {
                th = th;
                if (accessibilityNodeInfoJ != null && accessibilityNodeInfoJ != accessibilityNodeInfoG2) {
                    try {
                        accessibilityNodeInfoJ.recycle();
                    } catch (Exception unused3) {
                    }
                }
                accessibilityNodeInfoG2.recycle();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            accessibilityNodeInfoJ = null;
        }
    }

    @Override // x.x10
    public final void b(boolean z) {
        m40 m40Var = (m40) this.f;
        String str = (String) this.g;
        we0 we0Var = (we0) this.h;
        if (str.equals(m40Var.i)) {
            m40Var.k = !z;
        }
        m40Var.p(str);
        if (z) {
            m40Var.v(we0Var, str, "shizuku_exit_ok");
        }
    }

    @Override // x.da
    public final void p() {
        Runnable runnable = (Runnable) this.f;
        tl0 tl0Var = (tl0) this.h;
        Runnable runnable2 = (Runnable) this.g;
        if (runnable != null) {
            runnable.run();
        } else {
            tl0Var.d();
            runnable2.run();
        }
    }

    public /* synthetic */ bo(tl0 tl0Var, z9 z9Var) {
        this.f = null;
        this.h = tl0Var;
        this.g = z9Var;
    }
}
