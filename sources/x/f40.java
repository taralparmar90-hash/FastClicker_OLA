package x;

import android.graphics.Rect;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityNodeInfo;
import com.fastclicker.RideAutoAcceptService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f40 implements Runnable {
    public final /* synthetic */ m40 f;
    public final /* synthetic */ String g;
    public final /* synthetic */ we0 h;
    public final /* synthetic */ Rect i;
    public final /* synthetic */ int j;
    public final /* synthetic */ int k;
    public final /* synthetic */ int l;
    public final /* synthetic */ int m;
    public final /* synthetic */ boolean n;

    public /* synthetic */ f40(m40 m40Var, String str, we0 we0Var, Rect rect, int i, int i2, int i3, int i4, boolean z) {
        this.f = m40Var;
        this.g = str;
        this.h = we0Var;
        this.i = rect;
        this.j = i;
        this.k = i2;
        this.l = i3;
        this.m = i4;
        this.n = z;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x013a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0155  */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        boolean z;
        AccessibilityNodeInfo accessibilityNodeInfoQ;
        AccessibilityNodeInfo accessibilityNodeInfo;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        String str;
        String str2;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        String str3;
        String str4;
        Rect rectD;
        RideAutoAcceptService rideAutoAcceptService;
        String str5;
        m40 m40Var = this.f;
        String str6 = this.g;
        we0 we0Var = this.h;
        Rect rect = this.i;
        int i = this.j;
        int i2 = this.k;
        int i3 = this.l;
        int i4 = this.m;
        boolean z2 = this.n;
        if (m40Var.h.D0() && str6.equals(m40Var.i) && !str6.equals(m40Var.q)) {
            m40Var.h.O6("porter");
            AccessibilityNodeInfo accessibilityNodeInfoK0 = m40Var.h.K0("com.theporter.android.driverapp");
            String str7 = "missed";
            String str8 = "";
            boolean z3 = false;
            if (accessibilityNodeInfoK0 == null) {
                m40Var.l = false;
                z = false;
                str8 = "";
            } else {
                try {
                    boolean zK = m40Var.k(accessibilityNodeInfoK0);
                    AccessibilityNodeInfo accessibilityNodeInfoH = m40Var.h(accessibilityNodeInfoK0, null);
                    m40Var.e.set(null);
                    if (accessibilityNodeInfoH == null) {
                        m40Var.l = false;
                        z = false;
                        str8 = "";
                        accessibilityNodeInfoK0 = accessibilityNodeInfoK0;
                    } else {
                        Rect rectB = m40.b(accessibilityNodeInfoH);
                        try {
                            try {
                                if (zK) {
                                    z = false;
                                } else {
                                    if (m40Var.v || m40Var.w || !accessibilityNodeInfoH.isVisibleToUser() || m40Var.j.get() || (accessibilityNodeInfoQ = m40.q(accessibilityNodeInfoH)) == null) {
                                        z = false;
                                    } else {
                                        try {
                                            we0 we0VarQ0 = m40Var.h.Q0(accessibilityNodeInfoQ);
                                            m40Var.h.getClass();
                                            try {
                                                if (RideAutoAcceptService.h1(we0Var, we0VarQ0) && m40Var.h.z1(we0VarQ0) && m40Var.h.n7(we0VarQ0) && m40Var.h.t4(we0VarQ0) && m40Var.h.D0() && str6.equals(m40Var.i)) {
                                                    m40Var.l = true;
                                                    Rect rectR = m40.r(accessibilityNodeInfoH);
                                                    Rect rectB2 = m40.b(accessibilityNodeInfoQ);
                                                    if (rectR.isEmpty()) {
                                                        accessibilityNodeInfo3 = accessibilityNodeInfoQ;
                                                        str3 = "";
                                                    } else {
                                                        accessibilityNodeInfo3 = accessibilityNodeInfoQ;
                                                        try {
                                                            str3 = "";
                                                            if (rectR.width() >= 160 && rectR.height() >= 36) {
                                                                str4 = "missed";
                                                            }
                                                            rectD = m40.d(rectR, rectB2);
                                                            if (m40.y(rectD, rectB2, accessibilityNodeInfoH)) {
                                                                accessibilityNodeInfo2 = accessibilityNodeInfo3;
                                                                str = str3;
                                                                rectB = rectB;
                                                                str2 = str4;
                                                                accessibilityNodeInfoH = accessibilityNodeInfoH;
                                                                accessibilityNodeInfoK0 = accessibilityNodeInfoK0;
                                                                m40Var.f(rectD, str6, accessibilityNodeInfoH, we0Var, false);
                                                            } else {
                                                                rectB = rectB;
                                                                accessibilityNodeInfo2 = accessibilityNodeInfo3;
                                                                str = str3;
                                                                str2 = str4;
                                                                accessibilityNodeInfoH = accessibilityNodeInfoH;
                                                                accessibilityNodeInfoK0 = accessibilityNodeInfoK0;
                                                            }
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            accessibilityNodeInfo = accessibilityNodeInfo3;
                                                            accessibilityNodeInfo.recycle();
                                                            throw th;
                                                        }
                                                    }
                                                    rectR = m40.w(rectB2, accessibilityNodeInfoH);
                                                    AccessibilityNodeInfo accessibilityNodeInfoI = m40.i(rectB2, rectR, accessibilityNodeInfoK0);
                                                    if (accessibilityNodeInfoI != null || rectR.isEmpty()) {
                                                        str4 = "missed";
                                                        if (accessibilityNodeInfoI != null) {
                                                            accessibilityNodeInfoI.recycle();
                                                        }
                                                    } else {
                                                        str4 = "missed";
                                                        rectR.right = rectB2.right - Math.max(8, Math.round(rectB2.width() * 0.03f));
                                                    }
                                                    rectD = m40.d(rectR, rectB2);
                                                    if (m40.y(rectD, rectB2, accessibilityNodeInfoH)) {
                                                        accessibilityNodeInfo2 = accessibilityNodeInfo3;
                                                        str = str3;
                                                        rectB = rectB;
                                                        str2 = str4;
                                                        accessibilityNodeInfoH = accessibilityNodeInfoH;
                                                        accessibilityNodeInfoK0 = accessibilityNodeInfoK0;
                                                        m40Var.f(rectD, str6, accessibilityNodeInfoH, we0Var, false);
                                                    } else {
                                                        rectB = rectB;
                                                        accessibilityNodeInfo2 = accessibilityNodeInfo3;
                                                        str = str3;
                                                        str2 = str4;
                                                        accessibilityNodeInfoH = accessibilityNodeInfoH;
                                                        accessibilityNodeInfoK0 = accessibilityNodeInfoK0;
                                                    }
                                                } else {
                                                    accessibilityNodeInfo2 = accessibilityNodeInfoQ;
                                                    str = "";
                                                    str2 = "missed";
                                                    accessibilityNodeInfoK0 = accessibilityNodeInfoK0;
                                                    rectB = rectB;
                                                    accessibilityNodeInfoH = accessibilityNodeInfoH;
                                                    if (m40Var.h.z1(we0VarQ0)) {
                                                        z = false;
                                                        m40Var.l = false;
                                                        str8 = str;
                                                        m40Var.i = str8;
                                                        str7 = str2;
                                                        m40Var.h.d1(we0Var, str7, "Offer changed or filters changed before confirmation");
                                                        m40Var.h.S0(new gl(5, m40Var), 4L);
                                                    }
                                                    accessibilityNodeInfo2.recycle();
                                                }
                                                str8 = str;
                                                str7 = str2;
                                                z = false;
                                                accessibilityNodeInfo2.recycle();
                                            } catch (Throwable th2) {
                                                th = th2;
                                                accessibilityNodeInfo.recycle();
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            accessibilityNodeInfo = accessibilityNodeInfoQ;
                                        }
                                    }
                                    accessibilityNodeInfoH.recycle();
                                    rectB.equals(rect);
                                }
                                accessibilityNodeInfoH.recycle();
                            } catch (Throwable unused) {
                            }
                            rectB.equals(rect);
                        } catch (Throwable th4) {
                            th = th4;
                            try {
                                accessibilityNodeInfoK0.recycle();
                            } catch (Throwable unused2) {
                            }
                            throw th;
                        }
                    }
                    try {
                        accessibilityNodeInfoK0.recycle();
                    } catch (Throwable unused3) {
                    }
                    z3 = zK;
                } catch (Throwable th5) {
                    th = th5;
                }
            }
            if (!z3 && m40Var.w && str6.equals(m40Var.i)) {
                m40Var.i = str8;
                m40Var.l = z;
                rideAutoAcceptService = m40Var.h;
                str5 = "Porter: You missed this order (another driver accepted first)";
            } else {
                if (z3) {
                    if (str6.equals(m40Var.i)) {
                        m40Var.i = str8;
                        m40Var.h.U(we0Var);
                        return;
                    }
                    return;
                }
                if (SystemClock.uptimeMillis() - m40Var.n < 14000) {
                    int i5 = i + 1;
                    m40Var.h.S0(new f40(m40Var, str6, we0Var, rect, i5, i2, i3, i4, z2), i5 == 0 ? 0L : m40Var.c);
                    return;
                } else {
                    if (!str6.equals(m40Var.i)) {
                        return;
                    }
                    m40Var.i = str8;
                    rideAutoAcceptService = m40Var.h;
                    str5 = "Porter assignment was not confirmed after swipe";
                }
            }
            rideAutoAcceptService.d1(we0Var, str7, str5);
        }
    }
}
