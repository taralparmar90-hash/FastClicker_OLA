package x;

import android.app.NotificationManager;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityEvent;
import com.fastclicker.KeepaliveReceiver;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ub0 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ RideAutoAcceptService g;

    public /* synthetic */ ub0(RideAutoAcceptService rideAutoAcceptService, int i) {
        this.f = i;
        this.g = rideAutoAcceptService;
    }

    private final void a() {
        AccessibilityEvent accessibilityEvent;
        int i;
        RideAutoAcceptService rideAutoAcceptService = this.g;
        RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
        rideAutoAcceptService.getClass();
        SystemClock.elapsedRealtimeNanos();
        synchronized (rideAutoAcceptService.K2) {
            try {
                accessibilityEvent = rideAutoAcceptService.L2;
                if (accessibilityEvent != null) {
                    AccessibilityEvent accessibilityEvent2 = rideAutoAcceptService.M2;
                    if (accessibilityEvent2 != null && accessibilityEvent.getWindowId() >= 0 && accessibilityEvent.getWindowId() == accessibilityEvent2.getWindowId() && TextUtils.equals(accessibilityEvent.getPackageName(), accessibilityEvent2.getPackageName()) && rideAutoAcceptService.N2 >= rideAutoAcceptService.O2 && rideAutoAcceptService.P2 == 4) {
                        rideAutoAcceptService.M2 = null;
                        accessibilityEvent2.recycle();
                    }
                    rideAutoAcceptService.L2 = null;
                    i = rideAutoAcceptService.P2;
                    rideAutoAcceptService.P2 = 0;
                } else {
                    accessibilityEvent = rideAutoAcceptService.M2;
                    rideAutoAcceptService.M2 = null;
                    i = rideAutoAcceptService.Q2;
                }
                rideAutoAcceptService.W2 = (accessibilityEvent == null || !oo0.g0(accessibilityEvent.getPackageName())) ? -1 : accessibilityEvent.getWindowId();
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            rideAutoAcceptService.t1.set(true);
            rideAutoAcceptService.T2.set(Boolean.TRUE);
            rideAutoAcceptService.U2.set(new g80());
            if (accessibilityEvent != null && accessibilityEvent.getEventType() != 64 && oo0.g0(accessibilityEvent.getPackageName()) && accessibilityEvent.getWindowId() >= 0) {
                rideAutoAcceptService.V2.set(Integer.valueOf(accessibilityEvent.getWindowId()));
            }
            if (accessibilityEvent != null && rideAutoAcceptService.v6(i, accessibilityEvent)) {
                rideAutoAcceptService.N.incrementAndGet();
                rideAutoAcceptService.c3();
            }
            rideAutoAcceptService.T2.remove();
            rideAutoAcceptService.t1.set(false);
            rideAutoAcceptService.U2.remove();
            rideAutoAcceptService.V2.remove();
            if (accessibilityEvent != null) {
                accessibilityEvent.recycle();
            }
            synchronized (rideAutoAcceptService.K2) {
                rideAutoAcceptService.W2 = -1;
                rideAutoAcceptService.R2 = false;
                rideAutoAcceptService.s1.set(rideAutoAcceptService.P2 == 4);
            }
        } catch (RuntimeException unused) {
            rideAutoAcceptService.T2.remove();
            rideAutoAcceptService.t1.set(false);
            rideAutoAcceptService.U2.remove();
            rideAutoAcceptService.V2.remove();
            if (accessibilityEvent != null) {
                accessibilityEvent.recycle();
            }
            synchronized (rideAutoAcceptService.K2) {
                rideAutoAcceptService.W2 = -1;
                rideAutoAcceptService.R2 = false;
                rideAutoAcceptService.s1.set(rideAutoAcceptService.P2 == 4);
            }
        } catch (Throwable th2) {
            rideAutoAcceptService.T2.remove();
            rideAutoAcceptService.t1.set(false);
            rideAutoAcceptService.U2.remove();
            rideAutoAcceptService.V2.remove();
            if (accessibilityEvent != null) {
                accessibilityEvent.recycle();
            }
            synchronized (rideAutoAcceptService.K2) {
                rideAutoAcceptService.W2 = -1;
                rideAutoAcceptService.R2 = false;
                rideAutoAcceptService.s1.set(rideAutoAcceptService.P2 == 4);
                rideAutoAcceptService.C4();
                throw th2;
            }
        }
        rideAutoAcceptService.C4();
    }

    /* JADX WARN: Code duplicated, block: B:186:0x0362  */
    /* JADX WARN: Code duplicated, block: B:189:0x0369 A[ADDED_TO_REGION] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        AccessibilityEvent accessibilityEvent;
        boolean z;
        boolean z2;
        Handler handler;
        Throwable th;
        Handler handler2;
        Runnable kd0Var;
        boolean z3;
        String[] strArr;
        switch (this.f) {
            case 0:
                RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
                this.g.z2();
                return;
            case 1:
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                RideAutoAcceptService rideAutoAcceptService3 = this.g;
                rideAutoAcceptService3.getClass();
                if (!KeepaliveReceiver.a(rideAutoAcceptService3)) {
                    rideAutoAcceptService3.S6();
                    return;
                }
                rideAutoAcceptService3.c3();
                NotificationManager notificationManager = (NotificationManager) rideAutoAcceptService3.getSystemService("notification");
                if (notificationManager != null) {
                    notificationManager.cancel(1003);
                }
                if (rideAutoAcceptService3.N6()) {
                    rideAutoAcceptService3.d7();
                    rideAutoAcceptService3.c6("interrupt-recovery", false);
                    rideAutoAcceptService3.u6("interrupt-recovery");
                    return;
                }
                return;
            case 2:
                RideAutoAcceptService.b(this.g);
                return;
            case LinkWire.F_EXIT /* 3 */:
                RideAutoAcceptService rideAutoAcceptService4 = this.g;
                if (RideAutoAcceptService.O4 == rideAutoAcceptService4 && rideAutoAcceptService4.a7()) {
                    boolean zN6 = rideAutoAcceptService4.N6();
                    rideAutoAcceptService4.B0();
                    if (zN6) {
                        return;
                    }
                    rideAutoAcceptService4.W5();
                    return;
                }
                return;
            case LinkWire.F_ERROR /* 4 */:
                RideAutoAcceptService rideAutoAcceptService5 = this.g;
                rideAutoAcceptService5.S2.set(false);
                if (rideAutoAcceptService5.N6() && rideAutoAcceptService5.z4()) {
                    rideAutoAcceptService5.d7();
                    rideAutoAcceptService5.c7();
                    rideAutoAcceptService5.C4();
                    return;
                }
                return;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                a();
                return;
            case LinkWire.F_DESTROY /* 6 */:
                RideAutoAcceptService rideAutoAcceptService6 = RideAutoAcceptService.O4;
                this.g.c6("entitlement-online", false);
                return;
            case 7:
                RideAutoAcceptService rideAutoAcceptService7 = RideAutoAcceptService.O4;
                this.g.u6("entitlement-online");
                return;
            case 8:
                RideAutoAcceptService rideAutoAcceptService8 = RideAutoAcceptService.O4;
                this.g.C6("entitlement-online");
                return;
            case 9:
                RideAutoAcceptService rideAutoAcceptService9 = this.g;
                rideAutoAcceptService9.w3.set(false);
                if (rideAutoAcceptService9.N6() && rideAutoAcceptService9.A4()) {
                    rideAutoAcceptService9.d7();
                    rideAutoAcceptService9.D4();
                    return;
                }
                return;
            case LinkWire.IN_TAP /* 10 */:
                RideAutoAcceptService.a(this.g);
                return;
            case LinkWire.IN_TAP_DIRECT /* 11 */:
                RideAutoAcceptService rideAutoAcceptService10 = RideAutoAcceptService.O4;
                this.g.d7();
                return;
            case LinkWire.IN_SWIPE /* 12 */:
                RideAutoAcceptService rideAutoAcceptService11 = RideAutoAcceptService.O4;
                RideAutoAcceptService rideAutoAcceptService12 = this.g;
                if (rideAutoAcceptService12.N6() && rideAutoAcceptService12.A4()) {
                    rideAutoAcceptService12.l1();
                    rideAutoAcceptService12.D4();
                    return;
                }
                return;
            case LinkWire.IN_PING /* 13 */:
                RideAutoAcceptService rideAutoAcceptService13 = this.g;
                RideAutoAcceptService rideAutoAcceptService14 = RideAutoAcceptService.O4;
                rideAutoAcceptService13.getClass();
                do {
                    try {
                        synchronized (rideAutoAcceptService13.Z1) {
                            accessibilityEvent = (AccessibilityEvent) rideAutoAcceptService13.Y1.getAndSet(null);
                            rideAutoAcceptService13.a2.set(false);
                            rideAutoAcceptService13.b2.set(0);
                            break;
                        }
                        if (accessibilityEvent != null) {
                            try {
                                rideAutoAcceptService13.r6(accessibilityEvent);
                                accessibilityEvent.recycle();
                            } catch (Throwable th2) {
                                accessibilityEvent.recycle();
                                throw th2;
                            }
                        }
                        rideAutoAcceptService13.c2.set(false);
                        if (rideAutoAcceptService13.Y1.get() != null || rideAutoAcceptService13.G.get()) {
                            return;
                        }
                        rideAutoAcceptService13.a6();
                        return;
                    } catch (Throwable th3) {
                        rideAutoAcceptService13.c2.set(false);
                        if (rideAutoAcceptService13.Y1.get() != null && !rideAutoAcceptService13.G.get()) {
                            rideAutoAcceptService13.a6();
                        }
                        throw th3;
                    }
                } while (!rideAutoAcceptService13.G.get());
                rideAutoAcceptService13.c2.set(false);
                if (rideAutoAcceptService13.Y1.get() != null) {
                    return;
                } else {
                    return;
                }
            case 14:
                RideAutoAcceptService rideAutoAcceptService15 = RideAutoAcceptService.O4;
                RideAutoAcceptService rideAutoAcceptService16 = this.g;
                if (rideAutoAcceptService16.N6() && rideAutoAcceptService16.z4()) {
                    rideAutoAcceptService16.c7();
                    rideAutoAcceptService16.C4();
                    return;
                }
                return;
            case 15:
                RideAutoAcceptService rideAutoAcceptService17 = this.g;
                AtomicBoolean atomicBoolean = rideAutoAcceptService17.X0;
                HashSet hashSet = new HashSet();
                try {
                    try {
                        JSONArray jSONArray = new JSONArray(rideAutoAcceptService17.g.getString("pendingRideLogsJson", "[]"));
                        if (jSONArray.length() != 0) {
                            z2 = false;
                            for (int length = jSONArray.length() - 1; length >= 0; length--) {
                                try {
                                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(length);
                                    if (jSONObjectOptJSONObject != null) {
                                        int iL6 = rideAutoAcceptService17.L6(jSONObjectOptJSONObject);
                                        if (iL6 == 200) {
                                            String strOptString = jSONObjectOptJSONObject.optString("eventId", "");
                                            if (strOptString.isEmpty()) {
                                                continue;
                                            } else {
                                                hashSet.add(strOptString);
                                            }
                                        } else {
                                            if (iL6 == 401 || iL6 == 403) {
                                                try {
                                                    rideAutoAcceptService17.Y2(iL6 == 401 ? "Secure session expired. Login again on this phone." : "Trial completed. Choose a plan to continue.");
                                                    rideAutoAcceptService17.U5(hashSet);
                                                    atomicBoolean.set(false);
                                                    if (!z2 || (handler2 = rideAutoAcceptService17.f) == null) {
                                                        return;
                                                    }
                                                    kd0Var = new ub0(rideAutoAcceptService17, 29);
                                                    handler2.postDelayed(kd0Var, 10000L);
                                                    return;
                                                } catch (Exception e) {
                                                    e = e;
                                                    z = true;
                                                    try {
                                                        e.getMessage();
                                                        rideAutoAcceptService17.U5(hashSet);
                                                        atomicBoolean.set(false);
                                                        if (!z) {
                                                            rideAutoAcceptService17.v4();
                                                        }
                                                        Handler handler3 = rideAutoAcceptService17.f;
                                                        if (handler3 != null) {
                                                            handler3.postDelayed(new kd0(rideAutoAcceptService17, 1), 10000L);
                                                            return;
                                                        }
                                                        return;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        z2 = true;
                                                        th = th;
                                                        rideAutoAcceptService17.U5(hashSet);
                                                        atomicBoolean.set(false);
                                                        if (((z && rideAutoAcceptService17.v4()) || z2) && (handler = rideAutoAcceptService17.f) != null) {
                                                            handler.postDelayed(new kd0(rideAutoAcceptService17, 2), 10000L);
                                                        }
                                                        throw th;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    z = true;
                                                    th = th;
                                                    rideAutoAcceptService17.U5(hashSet);
                                                    atomicBoolean.set(false);
                                                    if (z) {
                                                        handler.postDelayed(new kd0(rideAutoAcceptService17, 2), 10000L);
                                                    } else {
                                                        handler.postDelayed(new kd0(rideAutoAcceptService17, 2), 10000L);
                                                    }
                                                    throw th;
                                                }
                                            }
                                            z2 = true;
                                        }
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    z = false;
                                    rideAutoAcceptService17.U5(hashSet);
                                    atomicBoolean.set(false);
                                    if (z) {
                                        handler.postDelayed(new kd0(rideAutoAcceptService17, 2), 10000L);
                                    } else {
                                        handler.postDelayed(new kd0(rideAutoAcceptService17, 2), 10000L);
                                    }
                                    throw th;
                                }
                            }
                        } else {
                            z2 = false;
                        }
                        rideAutoAcceptService17.U5(hashSet);
                        atomicBoolean.set(false);
                        if (!(rideAutoAcceptService17.v4() || z2) || (handler2 = rideAutoAcceptService17.f) == null) {
                            return;
                        }
                        kd0Var = new kd0(rideAutoAcceptService17, 0);
                        handler2.postDelayed(kd0Var, 10000L);
                        return;
                    } catch (Exception e2) {
                        e = e2;
                        z = false;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    z = false;
                    z2 = false;
                }
                break;
            case 16:
                RideAutoAcceptService rideAutoAcceptService18 = RideAutoAcceptService.O4;
                RideAutoAcceptService rideAutoAcceptService19 = this.g;
                rideAutoAcceptService19.E6();
                rideAutoAcceptService19.B0();
                return;
            case 17:
                RideAutoAcceptService rideAutoAcceptService20 = this.g;
                a80 a80Var = rideAutoAcceptService20.N0;
                if (a80Var != null) {
                    a80Var.P();
                }
                w00 w00Var = rideAutoAcceptService20.O0;
                if (w00Var != null) {
                    w00Var.e();
                }
                m40 m40Var = rideAutoAcceptService20.P0;
                if (m40Var != null) {
                    m40Var.a(rideAutoAcceptService20.g.getString("porterAcceptMode", "aggressive"));
                }
                rideAutoAcceptService20.M();
                if (rideAutoAcceptService20.N6()) {
                    if (rideAutoAcceptService20.z4()) {
                        rideAutoAcceptService20.c6("profile-change", false);
                    }
                    if (rideAutoAcceptService20.x4()) {
                        rideAutoAcceptService20.u6("profile-change");
                    }
                    if (rideAutoAcceptService20.y4() && rideAutoAcceptService20.P0 != null) {
                        rideAutoAcceptService20.b6("profile-change");
                    }
                    if (rideAutoAcceptService20.A4()) {
                        rideAutoAcceptService20.d6("profile-change");
                        return;
                    }
                    return;
                }
                return;
            case 18:
                RideAutoAcceptService rideAutoAcceptService21 = this.g;
                rideAutoAcceptService21.h1 = null;
                rideAutoAcceptService21.B0();
                return;
            case 19:
                RideAutoAcceptService rideAutoAcceptService22 = this.g;
                AtomicBoolean atomicBoolean2 = rideAutoAcceptService22.U0;
                AtomicBoolean atomicBoolean3 = rideAutoAcceptService22.V0;
                try {
                    oo0.q1(rideAutoAcceptService22, rideAutoAcceptService22.g, atomicBoolean3.getAndSet(false));
                    rideAutoAcceptService22.Q0 = rideAutoAcceptService22.g.getLong("planExpiry", 0L);
                    if (z3) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    atomicBoolean2.set(false);
                    if (atomicBoolean3.get()) {
                        rideAutoAcceptService22.W5();
                    }
                }
            case 20:
                RideAutoAcceptService rideAutoAcceptService23 = this.g;
                if (!rideAutoAcceptService23.T0.get() || !rideAutoAcceptService23.g0()) {
                    rideAutoAcceptService23.m7();
                    return;
                }
                if (rideAutoAcceptService23.g.getBoolean("loggedIn", false)) {
                    String string = rideAutoAcceptService23.g.getString("userId", "");
                    String string2 = rideAutoAcceptService23.g.getString("deviceId", "");
                    if (!string.isEmpty() && !string2.isEmpty() && !"unknown-device".equals(string2)) {
                        if (rideAutoAcceptService23.W0.compareAndSet(false, true)) {
                            try {
                                String str = "wss://api.fastclicker.online/api/fc/sync/socket?userId=" + URLEncoder.encode(string, "UTF-8") + "&deviceId=" + URLEncoder.encode(string2, "UTF-8") + "&autoAcceptOn=" + rideAutoAcceptService23.g.getBoolean("autoAccept", false) + "&accessibilityOn=true&category=" + URLEncoder.encode(vt.P(rideAutoAcceptService23.g.getString("category", "rapido"), rideAutoAcceptService23.g.getString("planCategory", ""), rideAutoAcceptService23.g.getString("planPlatforms", "")), "UTF-8");
                                ab0 ab0Var = new ab0();
                                ab0Var.d(str);
                                String strL = oo0.L(rideAutoAcceptService23);
                                if (!strL.isEmpty()) {
                                    ab0Var.b("x-session-token", strL);
                                }
                                for (Map.Entry entry : lz.d(rideAutoAcceptService23, new URL(str.replaceFirst("^wss:", "https:").replaceFirst("^ws:", "http:")), "GET", new byte[0], strL).entrySet()) {
                                    ab0Var.b((String) entry.getKey(), (String) entry.getValue());
                                }
                                rideAutoAcceptService23.Z0 = rideAutoAcceptService23.Y0.a(ab0Var.a(), new z1(rideAutoAcceptService23, string, string2));
                                return;
                            } catch (Exception e3) {
                                rideAutoAcceptService23.W0.set(false);
                                e3.getMessage();
                                rideAutoAcceptService23.H6(rideAutoAcceptService23.b1, true);
                                return;
                            }
                        }
                        return;
                    }
                }
                rideAutoAcceptService23.H6(1500L, false);
                return;
            case 21:
                RideAutoAcceptService rideAutoAcceptService24 = this.g;
                rideAutoAcceptService24.O.set(false);
                synchronized (rideAutoAcceptService24.b0) {
                    strArr = (String[]) rideAutoAcceptService24.b0.toArray(new String[0]);
                    break;
                }
                StringBuilder sb = new StringBuilder();
                for (int iMax = Math.max(0, strArr.length - 80); iMax < strArr.length; iMax++) {
                    sb.append(strArr[iMax]);
                    if (iMax < strArr.length - 1) {
                        sb.append("\n");
                    }
                }
                rideAutoAcceptService24.g.edit().putString("olaDebugLog", sb.toString()).apply();
                NotificationManager notificationManager2 = (NotificationManager) rideAutoAcceptService24.getSystemService(NotificationManager.class);
                if (notificationManager2 != null) {
                    notificationManager2.cancel(2001);
                    return;
                }
                return;
            case 22:
                RideAutoAcceptService.a(this.g);
                return;
            case 23:
                RideAutoAcceptService.a(this.g);
                return;
            case 24:
                RideAutoAcceptService.a(this.g);
                return;
            case 25:
                RideAutoAcceptService rideAutoAcceptService25 = this.g;
                RideAutoAcceptService rideAutoAcceptService26 = RideAutoAcceptService.O4;
                if (rideAutoAcceptService25.N6() && rideAutoAcceptService25.z4()) {
                    rideAutoAcceptService25.c7();
                    Handler handler4 = rideAutoAcceptService25.n1;
                    if (handler4 != null) {
                        handler4.post(new ub0(rideAutoAcceptService25, 28));
                    }
                    rideAutoAcceptService25.C4();
                    rideAutoAcceptService25.c6("worker-recovery", false);
                    return;
                }
                return;
            case 26:
                RideAutoAcceptService rideAutoAcceptService27 = RideAutoAcceptService.O4;
                RideAutoAcceptService rideAutoAcceptService28 = this.g;
                if (rideAutoAcceptService28.N6() && rideAutoAcceptService28.z4()) {
                    rideAutoAcceptService28.c7();
                    return;
                }
                return;
            case 27:
                RideAutoAcceptService rideAutoAcceptService29 = this.g;
                rideAutoAcceptService29.a1 = null;
                rideAutoAcceptService29.c0();
                return;
            case 28:
                a80 a80Var2 = this.g.N0;
                if (a80Var2 != null) {
                    a80Var2.P();
                    return;
                }
                return;
            default:
                RideAutoAcceptService.b(this.g);
                return;
        }
    }
}
