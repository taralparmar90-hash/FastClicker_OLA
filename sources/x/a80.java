package x;

import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.Handler;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityNodeInfo;
import com.fastclicker.RideAutoAcceptService;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TreeSet;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class a80 {
    public static final String[] t;
    public static final String[] u;
    public final RideAutoAcceptService a;
    public volatile we0 c;
    public volatile Rect d;
    public volatile long g;
    public volatile long h;
    public volatile long i;
    public volatile long k;
    public int o;
    public volatile String p;
    public int q;
    public volatile int r;
    public final ThreadLocal b = new ThreadLocal();
    public final AtomicLong e = new AtomicLong();
    public final h80 f = new h80();
    public volatile String j = "";
    public final AtomicBoolean l = new AtomicBoolean();
    public final AtomicBoolean m = new AtomicBoolean();
    public final AtomicLong n = new AtomicLong();
    public volatile String s = "";

    static {
        Pattern.compile("(?:\\u20b9|rs\\.?|inr)\\s*([0-9][0-9,]*(?:\\.[0-9]+)?)", 2);
        Pattern.compile("(\\d+(?:\\.\\d+)?)\\s*k(?:m|ms)?", 2);
        t = new String[]{"com.rapido.rider:id/btn_reject_ride", "com.rapido.rider:id/reject_button", "com.rapido.rider:id/ivRejectRide", "com.rapido.rider:id/iv_reject_ride", "com.rapido.rider:id/btnReject", "com.rapido.rider:id/btn_reject", "com.rapido.rider:id/decline_button", "com.rapido.rider:id/action_reject"};
        u = new String[]{"Reject", "REJECT", "Decline", "DECLINE", "Skip", "SKIP", "Dismiss", "DISMISS", "अस्वीकार"};
    }

    public a80(RideAutoAcceptService rideAutoAcceptService) {
        this.a = rideAutoAcceptService;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x005b, please report this as an issue */
    public static boolean A(we0 we0Var, we0 we0Var2) {
        boolean z;
        String str;
        String strTrim;
        if (we0Var == null || we0Var2 == null || !v(we0Var2)) {
            return false;
        }
        float f = we0Var.f;
        if (f >= 0.0f) {
            float f2 = we0Var2.f;
            if (f2 < 0.0f) {
                z = false;
            } else {
                if (Math.abs(f - f2) > 0.1f) {
                    return true;
                }
                z = true;
            }
        } else {
            z = false;
        }
        float f3 = we0Var.g;
        if (f3 >= 0.0f) {
            float f4 = we0Var2.g;
            if (f4 >= 0.0f) {
                if (Math.abs(f3 - f4) > 0.1f) {
                    return true;
                }
                z = true;
            }
        }
        float f5 = we0Var.h;
        if (f5 >= 0.0f) {
            float f6 = we0Var2.h;
            if (f6 >= 0.0f) {
                if (Math.abs(f5 - f6) > 0.1f) {
                    return true;
                }
            } else if (!z) {
                str = we0Var.j;
                if (str == null) {
                    strTrim = "";
                } else {
                    strTrim = str.trim();
                }
                String str2 = we0Var2.j;
                String strTrim2 = str2 != null ? str2.trim() : "";
                return strTrim.isEmpty() ? false : false;
            }
        } else if (!z) {
            str = we0Var.j;
            if (str == null) {
                strTrim = "";
            } else {
                strTrim = str.trim();
            }
            String str3 = we0Var2.j;
            if (str3 != null) {
            }
            return strTrim.isEmpty() ? false : false;
        }
        return false;
    }

    public static void L(AccessibilityNodeInfo accessibilityNodeInfo, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) it.next();
            if (accessibilityNodeInfo2 != accessibilityNodeInfo) {
                try {
                    accessibilityNodeInfo2.recycle();
                } catch (Exception unused) {
                }
            }
        }
    }

    public static we0 S(we0 we0Var) {
        we0 we0Var2 = new we0();
        we0Var2.c = we0Var.c;
        we0Var2.f = we0Var.f;
        we0Var2.g = we0Var.g;
        we0Var2.h = we0Var.h;
        we0Var2.i = we0Var.i;
        we0Var2.j = we0Var.j;
        we0Var2.k = we0Var.k;
        we0Var2.l = we0Var.l;
        we0Var2.m = we0Var.m;
        we0Var2.A = we0Var.A == null ? null : new ArrayList(we0Var.A);
        return we0Var2;
    }

    public static Rect a(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null) {
            return new Rect();
        }
        Rect rectT = t(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isVisibleToUser() && accessibilityNodeInfo.isEnabled() && !rectT.isEmpty() && ((accessibilityNodeInfo.isClickable() || (accessibilityNodeInfo.getActions() & 16) != 0) && rectT.width() >= Math.round(rectT.height() * 2.2f) && rectT.height() <= 240)) {
            return rectT;
        }
        AccessibilityNodeInfo parent = null;
        try {
            int i = 0;
            Rect rect = null;
            parent = accessibilityNodeInfo.getParent();
            while (i < 8 && parent != null) {
                Rect rectT2 = t(parent);
                boolean z = !rectT2.isEmpty() && rectT2.width() >= Math.round(((float) rectT2.height()) * 2.2f) && rectT2.height() <= 240;
                if (parent.isClickable() && parent.isVisibleToUser() && parent.isEnabled() && z) {
                    try {
                        parent.recycle();
                    } catch (Exception unused) {
                    }
                    return rectT2;
                }
                if (rect == null && parent.isVisibleToUser() && parent.isEnabled() && !rectT2.isEmpty() && rectT2.width() >= Math.max(rectT.width() * 2, Math.round(rectT2.height() * 2.5f)) && rectT2.height() <= Math.max(rectT.height() * 4, 240)) {
                    rect = new Rect(rectT2);
                }
                AccessibilityNodeInfo parent2 = parent.getParent();
                parent.recycle();
                i++;
                parent = parent2;
            }
            if (parent != null) {
                try {
                    parent.recycle();
                } catch (Exception unused2) {
                }
            }
            if (rect != null) {
                return rect;
            }
            if (accessibilityNodeInfo.isClickable() && accessibilityNodeInfo.isVisibleToUser() && accessibilityNodeInfo.isEnabled()) {
                rectT.isEmpty();
            }
            return rectT;
        } catch (Throwable th) {
            if (parent != null) {
                try {
                    parent.recycle();
                } catch (Exception unused3) {
                }
            }
            throw th;
        }
    }

    public static AccessibilityNodeInfo m(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByText = accessibilityNodeInfo.findAccessibilityNodeInfosByText(str);
        AccessibilityNodeInfo accessibilityNodeInfo2 = null;
        if (listFindAccessibilityNodeInfosByText == null) {
            return null;
        }
        try {
            Iterator<AccessibilityNodeInfo> it = listFindAccessibilityNodeInfosByText.iterator();
            while (it.hasNext()) {
                AccessibilityNodeInfo next = it.next();
                CharSequence packageName = next == null ? null : next.getPackageName();
                if (next != null && next.isVisibleToUser() && next.isEnabled() && packageName != null && oo0.g0(packageName) && (oo0.j0(next.getText()) || oo0.j0(next.getContentDescription()))) {
                    if (!t(next).isEmpty()) {
                        accessibilityNodeInfo2 = next;
                        break;
                    }
                }
            }
            for (AccessibilityNodeInfo accessibilityNodeInfo3 : listFindAccessibilityNodeInfosByText) {
                if (accessibilityNodeInfo3 != null && accessibilityNodeInfo3 != accessibilityNodeInfo2 && accessibilityNodeInfo3 != accessibilityNodeInfo) {
                    try {
                        accessibilityNodeInfo3.recycle();
                    } catch (Exception unused) {
                    }
                }
            }
            return accessibilityNodeInfo2;
        } catch (Throwable th) {
            for (AccessibilityNodeInfo accessibilityNodeInfo4 : listFindAccessibilityNodeInfosByText) {
                if (accessibilityNodeInfo4 != null && accessibilityNodeInfo4 != accessibilityNodeInfo) {
                    try {
                        accessibilityNodeInfo4.recycle();
                    } catch (Exception unused2) {
                    }
                }
            }
            throw th;
        }
    }

    public static Rect t(AccessibilityNodeInfo accessibilityNodeInfo) {
        Rect rect = new Rect();
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.getBoundsInScreen(rect);
        }
        return rect;
    }

    public static boolean v(we0 we0Var) {
        String str;
        String str2;
        return we0Var != null && (we0Var.f >= 0.0f || we0Var.g >= 0.0f || we0Var.h >= 0.0f || !(((str = we0Var.i) == null || str.isEmpty()) && ((str2 = we0Var.j) == null || str2.isEmpty())));
    }

    public static boolean x(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (!accessibilityNodeInfo.isVisibleToUser() || !accessibilityNodeInfo.isEnabled()) {
            return false;
        }
        String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
        if (viewIdResourceName != null) {
            for (String str : va0.g("rapido")) {
                if (str.equals(viewIdResourceName)) {
                    return !t(accessibilityNodeInfo).isEmpty();
                }
            }
        }
        CharSequence text = accessibilityNodeInfo.getText();
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        StringBuilder sb = new StringBuilder();
        sb.append(text == null ? "" : text.toString());
        sb.append(" ");
        sb.append(contentDescription != null ? contentDescription.toString() : "");
        sb.toString().trim().toLowerCase(Locale.ROOT);
        if (va0.l0("rapido", "accept", text) || va0.l0("rapido", "accept", contentDescription)) {
            return !t(accessibilityNodeInfo).isEmpty();
        }
        return false;
    }

    public final boolean B(AccessibilityNodeInfo accessibilityNodeInfo) {
        ArrayList arrayList = new ArrayList();
        try {
            g(accessibilityNodeInfo, arrayList, new HashSet(), 0, new int[]{0});
            boolean zIsEmpty = arrayList.isEmpty();
            L(null, arrayList);
            if (!zIsEmpty) {
                return false;
            }
            if (this.a.p2("com.rapido.rider", true)) {
                return true;
            }
            ArrayList arrayList2 = new ArrayList();
            RideAutoAcceptService.T(accessibilityNodeInfo, arrayList2);
            StringBuilder sb = new StringBuilder();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                sb.append(((String) it.next()).toUpperCase(Locale.ROOT));
                sb.append(' ');
            }
            String string = sb.toString();
            return o6.v(string) || va0.l0("rapido", "legacy", string);
        } catch (Throwable th) {
            L(null, arrayList);
            throw th;
        }
    }

    public final boolean C(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        y70 y70Var = (y70) this.b.get();
        boolean z = false;
        if (y70Var != null) {
            d80 d80Var = y70Var.i;
            if (d80Var.containsKey(accessibilityNodeInfo)) {
                Iterator it = ((List) d80Var.get(accessibilityNodeInfo)).iterator();
                boolean zEquals = false;
                while (it.hasNext()) {
                    String strA = ak.a((String) it.next());
                    if (!oo0.c(strA, "", str)) {
                        return false;
                    }
                    zEquals |= strA.equals(str);
                }
                return zEquals;
            }
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        if (childCount <= 0 || childCount > 4) {
            return false;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i);
            if (child != null) {
                arrayDeque.addLast(child);
            }
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            try {
                boolean z3 = true;
                if (arrayDeque.isEmpty()) {
                    break;
                }
                int i3 = i2 + 1;
                if (i2 >= 24) {
                    break;
                }
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) arrayDeque.removeFirst();
                try {
                    String strA2 = ak.a(accessibilityNodeInfo2.getText());
                    String strA3 = ak.a(accessibilityNodeInfo2.getContentDescription());
                    if (!oo0.c(strA2, strA3, str)) {
                        accessibilityNodeInfo2.recycle();
                        while (!arrayDeque.isEmpty()) {
                            ((AccessibilityNodeInfo) arrayDeque.removeFirst()).recycle();
                        }
                        return false;
                    }
                    if (!strA2.equals(str) && !strA3.equals(str)) {
                        z3 = false;
                    }
                    z2 |= z3;
                    int childCount2 = accessibilityNodeInfo2.getChildCount();
                    if (childCount2 > 4) {
                        accessibilityNodeInfo2.recycle();
                        while (!arrayDeque.isEmpty()) {
                            ((AccessibilityNodeInfo) arrayDeque.removeFirst()).recycle();
                        }
                        return false;
                    }
                    for (int i4 = 0; i4 < childCount2; i4++) {
                        AccessibilityNodeInfo child2 = accessibilityNodeInfo2.getChild(i4);
                        if (child2 != null) {
                            arrayDeque.addLast(child2);
                        }
                    }
                    accessibilityNodeInfo2.recycle();
                    i2 = i3;
                } catch (Throwable th) {
                    accessibilityNodeInfo2.recycle();
                    throw th;
                }
            } catch (Throwable th2) {
                while (!arrayDeque.isEmpty()) {
                    ((AccessibilityNodeInfo) arrayDeque.removeFirst()).recycle();
                }
                throw th2;
            }
        }
        if (z2 && arrayDeque.isEmpty()) {
            z = true;
        }
        while (!arrayDeque.isEmpty()) {
            ((AccessibilityNodeInfo) arrayDeque.removeFirst()).recycle();
        }
        return z;
    }

    public final we0 D(AccessibilityNodeInfo accessibilityNodeInfo, boolean z, AccessibilityNodeInfo accessibilityNodeInfo2) {
        y70 y70Var = (y70) this.b.get();
        HashMap map = y70Var == null ? new HashMap() : y70Var.i;
        try {
            return E(accessibilityNodeInfo, z, accessibilityNodeInfo2, map);
        } finally {
            if (y70Var == null) {
                Iterator it = map.keySet().iterator();
                while (it.hasNext()) {
                    ((AccessibilityNodeInfo) it.next()).recycle();
                }
            }
        }
    }

    public final we0 E(AccessibilityNodeInfo accessibilityNodeInfo, boolean z, AccessibilityNodeInfo accessibilityNodeInfo2, HashMap map) {
        RideAutoAcceptService rideAutoAcceptService = this.a;
        we0 we0Var = new we0();
        AccessibilityNodeInfo accessibilityNodeInfo3 = null;
        try {
            AccessibilityNodeInfo accessibilityNodeInfoObtain = accessibilityNodeInfo2 != null ? AccessibilityNodeInfo.obtain(accessibilityNodeInfo2) : H(accessibilityNodeInfo);
            int i = 0;
            while (true) {
                accessibilityNodeInfo3 = accessibilityNodeInfoObtain;
                if (i >= 10 || accessibilityNodeInfo3 == null) {
                    break;
                }
                if (rideAutoAcceptService.a1()) {
                    try {
                        accessibilityNodeInfo3.recycle();
                    } catch (Exception unused) {
                    }
                    return we0Var;
                }
                we0 we0VarP0 = rideAutoAcceptService.P0(accessibilityNodeInfo3, map);
                if (v(we0VarP0)) {
                    we0Var = we0VarP0;
                }
                if (v(we0VarP0) && (!z || rideAutoAcceptService.z1(we0VarP0))) {
                    try {
                        accessibilityNodeInfo3.recycle();
                    } catch (Exception unused2) {
                    }
                    return we0VarP0;
                }
                accessibilityNodeInfoObtain = H(accessibilityNodeInfo3);
                accessibilityNodeInfo3.recycle();
                i++;
            }
            if (accessibilityNodeInfo3 != null) {
                try {
                    accessibilityNodeInfo3.recycle();
                } catch (Exception unused3) {
                }
            }
            return we0Var;
        } catch (Throwable th) {
            if (accessibilityNodeInfo3 != null) {
                try {
                    accessibilityNodeInfo3.recycle();
                } catch (Exception unused4) {
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0047 A[Catch: all -> 0x002c, EDGE_INSN: B:29:0x0047->B:56:0x009e BREAK  A[LOOP:0: B:7:0x0018->B:46:0x007b], PHI: r3
  0x0047: PHI (r3v3 x.we0) = (r3v1 x.we0), (r3v1 x.we0), (r3v5 x.we0) binds: [B:47:0x007f, B:28:0x0045, B:39:0x006d] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {all -> 0x002c, blocks: (B:15:0x0027, B:22:0x0033, B:25:0x003b, B:26:0x003f, B:29:0x0047, B:30:0x004b, B:35:0x0058, B:37:0x005f, B:34:0x0055, B:42:0x0072, B:45:0x0078), top: B:68:0x0027 }] */
    public final we0 F(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityNodeInfo accessibilityNodeInfo2, we0 we0Var) {
        AccessibilityNodeInfo parent;
        RideAutoAcceptService rideAutoAcceptService = this.a;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = accessibilityNodeInfo2 != null ? AccessibilityNodeInfo.obtain(accessibilityNodeInfo2) : accessibilityNodeInfo.getParent();
        HashMap map = new HashMap();
        we0 we0VarS = S(we0Var);
        int i = 0;
        while (accessibilityNodeInfoObtain != null && i < 10) {
            boolean z = i == 0 && accessibilityNodeInfo2 != null;
            if (z) {
                parent = null;
            } else {
                try {
                    try {
                        parent = accessibilityNodeInfoObtain.getParent();
                    } catch (Throwable th) {
                        accessibilityNodeInfoObtain.recycle();
                        Iterator it = map.keySet().iterator();
                        while (it.hasNext()) {
                            try {
                                ((AccessibilityNodeInfo) it.next()).recycle();
                            } catch (RuntimeException unused) {
                            }
                        }
                        throw th;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            if (parent == null && !z && !z(accessibilityNodeInfoObtain, accessibilityNodeInfo)) {
                break;
            }
            try {
                we0 we0VarP0 = rideAutoAcceptService.P0(accessibilityNodeInfoObtain, map);
                if (A(we0Var, we0VarP0)) {
                    if (parent == null) {
                        break;
                    }
                    parent.recycle();
                    break;
                }
                if (v(we0VarP0)) {
                    if (we0VarS == null) {
                        we0VarS = we0VarP0;
                    } else {
                        RideAutoAcceptService.Y0(we0VarS, we0VarP0);
                    }
                    if (we0VarS.f >= 0.0f && o6.j(we0VarS.g, we0VarS.h, we0VarS.i, we0VarS.j)) {
                        if (parent == null) {
                            break;
                        }
                        parent.recycle();
                        break;
                    }
                }
                AccessibilityNodeInfo parent2 = z ? accessibilityNodeInfoObtain.getParent() : parent;
                accessibilityNodeInfoObtain.recycle();
                i++;
                accessibilityNodeInfoObtain = parent2;
            } catch (RuntimeException unused3) {
                if (parent != null) {
                    parent.recycle();
                    break;
                }
            }
        }
        if (accessibilityNodeInfoObtain != null) {
            accessibilityNodeInfoObtain.recycle();
        }
        Iterator it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            try {
                ((AccessibilityNodeInfo) it2.next()).recycle();
            } catch (RuntimeException unused4) {
            }
        }
        return we0VarS;
    }

    public final z70 G(AccessibilityNodeInfo accessibilityNodeInfo) throws Throwable {
        Rect rectT = t(accessibilityNodeInfo);
        Rect rect = new Rect(rectT);
        String strA = ak.a(accessibilityNodeInfo.getText());
        if (strA.isEmpty()) {
            strA = ak.a(accessibilityNodeInfo.getContentDescription());
        }
        AccessibilityNodeInfo accessibilityNodeInfo2 = null;
        boolean z = strA.isEmpty() && oo0.j0(null);
        if (z) {
            strA = ak.a(null);
        }
        boolean zIsVisibleToUser = accessibilityNodeInfo.isVisibleToUser();
        boolean zIsEnabled = accessibilityNodeInfo.isEnabled();
        boolean zIsClickable = accessibilityNodeInfo.isClickable();
        boolean z2 = (accessibilityNodeInfo.getActions() & 16) != 0;
        if (zIsVisibleToUser && zIsEnabled && (zIsClickable || z2)) {
            z70 z70Var = new z70(this, accessibilityNodeInfo, accessibilityNodeInfo, rectT);
            if (strA.isEmpty()) {
                return z70Var;
            }
            z70Var.i = n(accessibilityNodeInfo, accessibilityNodeInfo, strA, z);
            return z70Var;
        }
        if (strA.isEmpty()) {
            return new z70(this, accessibilityNodeInfo, null, rectT);
        }
        AccessibilityNodeInfo accessibilityNodeInfoH = H(accessibilityNodeInfo);
        int i = 0;
        boolean z3 = false;
        while (accessibilityNodeInfoH != null && i < 8) {
            try {
                CharSequence packageName = accessibilityNodeInfoH.getPackageName();
                if (accessibilityNodeInfoH.getWindowId() != accessibilityNodeInfo.getWindowId() || !va0.m(packageName, e(accessibilityNodeInfo.getWindowId()))) {
                    break;
                    break;
                }
                Rect rectT2 = t(accessibilityNodeInfoH);
                if (rectT2.contains(rectT) && rectT2.height() > 240) {
                    int i2 = this.a.getResources().getDisplayMetrics().heightPixels;
                    if (i2 <= 0) {
                        break;
                    }
                    if (rectT2.height() >= i2 * 0.8f) {
                        break;
                    }
                    if (!z) {
                        if (!w(accessibilityNodeInfoH, accessibilityNodeInfo, strA)) {
                            break;
                        }
                    }
                    z70 z70Var2 = new z70(this, accessibilityNodeInfo, null, rectT);
                    z70Var2.i = accessibilityNodeInfoH;
                    return z70Var2;
                }
                if (!z3 && rectT2.contains(rectT) && accessibilityNodeInfoH.isVisibleToUser() && accessibilityNodeInfoH.isEnabled() && !rectT2.isEmpty() && rectT2.width() >= Math.max(rectT.width() * 2, Math.round(rectT2.height() * 2.5f)) && rectT2.height() <= Math.max(rectT.height() * 4, 240)) {
                    rect.set(rectT2);
                    z3 = true;
                }
                boolean z4 = !strA.isEmpty() && (strA.equals(ak.a(accessibilityNodeInfoH.getText())) || strA.equals(ak.a(accessibilityNodeInfoH.getContentDescription())));
                boolean zL = va0.L("rapido", accessibilityNodeInfoH.getViewIdResourceName());
                boolean z5 = !z4 && !zL && z3 && i < 4 && rectT2.equals(rect) && C(accessibilityNodeInfoH, strA);
                if (rectT2.contains(rectT) && (z4 || zL || z5)) {
                    if (oo0.d0(rectT2.width(), rectT2.height(), accessibilityNodeInfoH.isVisibleToUser(), accessibilityNodeInfoH.isEnabled(), accessibilityNodeInfoH.isClickable(), (accessibilityNodeInfoH.getActions() & 16) != 0)) {
                        try {
                            z70 z70Var3 = new z70(this, accessibilityNodeInfo, accessibilityNodeInfoH, rectT2);
                            z70Var3.i = n(accessibilityNodeInfoH, accessibilityNodeInfo, strA, z);
                            return z70Var3;
                        } catch (Throwable th) {
                            th = th;
                        }
                    }
                }
                AccessibilityNodeInfo accessibilityNodeInfoH2 = H(accessibilityNodeInfoH);
                accessibilityNodeInfoH.recycle();
                i++;
                accessibilityNodeInfoH = accessibilityNodeInfoH2;
                if (accessibilityNodeInfo2 != null) {
                    accessibilityNodeInfo2.recycle();
                }
                throw th;
            } catch (Throwable th2) {
                th = th2;
                accessibilityNodeInfo2 = accessibilityNodeInfoH;
            }
        }
        if (accessibilityNodeInfoH != null) {
            accessibilityNodeInfoH.recycle();
        }
        return new z70(this, accessibilityNodeInfo, null, rect);
    }

    public final AccessibilityNodeInfo H(AccessibilityNodeInfo accessibilityNodeInfo) {
        y70 y70Var = (y70) this.b.get();
        if (y70Var != null) {
            HashMap map = y70Var.j;
            if (map.containsKey(accessibilityNodeInfo)) {
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) map.get(accessibilityNodeInfo);
                if (accessibilityNodeInfo2 == null) {
                    return null;
                }
                return AccessibilityNodeInfo.obtain(accessibilityNodeInfo2);
            }
        }
        return accessibilityNodeInfo.getParent();
    }

    public final boolean I(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (this.p != null && !this.a.W0(accessibilityNodeInfo.getWindowId())) {
            int i = this.o + 1;
            this.o = i;
            if ((i & 7) != 0) {
                return true;
            }
        }
        return false;
    }

    public final we0 J(z70 z70Var, AccessibilityNodeInfo accessibilityNodeInfo, boolean z) {
        RideAutoAcceptService rideAutoAcceptService = this.a;
        String strG1 = rideAutoAcceptService.g1();
        String strQ = th0.q("smartLogic.capture.rapido.near.", strG1);
        boolean z2 = false;
        SharedPreferences sharedPreferences = rideAutoAcceptService.getSharedPreferences("capture_routes", 0);
        if (!strG1.isEmpty() && sharedPreferences.getBoolean(strQ, false)) {
            z2 = true;
        }
        we0 we0VarD = z2 ? D(accessibilityNodeInfo, z, z70Var.i) : z70Var.a();
        boolean zT1 = rideAutoAcceptService.t1();
        if (we0VarD != null && ((zT1 || we0VarD.f > 0.0f) && (!z || rideAutoAcceptService.z1(we0VarD)))) {
            return we0VarD;
        }
        we0 we0VarA = z2 ? z70Var.a() : D(accessibilityNodeInfo, z, z70Var.i);
        if (we0VarA == null || ((!zT1 && we0VarA.f <= 0.0f) || (z && !rideAutoAcceptService.z1(we0VarA)))) {
            if (we0VarD != null) {
                return we0VarD;
            }
        } else if (!strG1.isEmpty() && strG1.equals(rideAutoAcceptService.g1())) {
            sharedPreferences.edit().putBoolean(strQ, !z2).apply();
        }
        return we0VarA;
    }

    public final we0 K(AccessibilityNodeInfo accessibilityNodeInfo) {
        we0 we0VarL5;
        RideAutoAcceptService rideAutoAcceptService = this.a;
        rideAutoAcceptService.getClass();
        AccessibilityNodeInfo parent = accessibilityNodeInfo.getParent();
        if (parent == null) {
            we0VarL5 = null;
        } else {
            try {
                we0VarL5 = rideAutoAcceptService.l5(parent);
                try {
                    parent.recycle();
                } catch (Throwable unused) {
                }
            } catch (Throwable th) {
                try {
                    parent.recycle();
                } catch (Throwable unused2) {
                }
                throw th;
            }
        }
        return (v(we0VarL5) && rideAutoAcceptService.z1(we0VarL5)) ? we0VarL5 : D(accessibilityNodeInfo, true, null);
    }

    public final void M() {
        String strG1 = this.a.g1();
        if (strG1.equals(this.s)) {
            return;
        }
        this.s = strG1;
        this.r = strG1.isEmpty() ? 0 : this.a.getSharedPreferences("capture_routes", 0).getInt("smartLogic.find.rapido.".concat(strG1), 0);
    }

    public final void N(AtomicBoolean atomicBoolean, long j) {
        synchronized (this.n) {
            try {
                if (j == this.n.get()) {
                    atomicBoolean.set(false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void O(int i, AccessibilityNodeInfo accessibilityNodeInfo) {
        y70 y70Var = (y70) this.b.get();
        if (accessibilityNodeInfo == null || y70Var == null) {
            return;
        }
        AccessibilityNodeInfo accessibilityNodeInfo2 = y70Var.g;
        if (accessibilityNodeInfo2 != null) {
            accessibilityNodeInfo2.recycle();
        }
        y70Var.g = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
        y70Var.h = i;
    }

    public final void P() {
        this.f.a();
        synchronized (this.n) {
            this.n.incrementAndGet();
            this.l.set(false);
            this.m.set(false);
        }
        this.e.incrementAndGet();
        this.g = 0L;
        this.c = null;
        this.d = null;
        this.h = 0L;
        this.i = 0L;
        this.j = "";
        this.k = 0L;
        this.a.F0();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00dd  */
    public final void Q(AccessibilityNodeInfo accessibilityNodeInfo, we0 we0Var, we0 we0Var2, long j) {
        boolean zH0;
        boolean z;
        we0 we0Var3;
        Rect rect;
        Rect rect2;
        String str;
        byte b;
        if (j != 0 && this.g == j && we0Var2 == this.c) {
            this.a.O6("rapido");
            Rect rectT = t(accessibilityNodeInfo);
            if (rectT.isEmpty() || !accessibilityNodeInfo.isVisibleToUser() || !accessibilityNodeInfo.isEnabled() || !this.a.E0() || we0Var == null || A(we0Var2, we0Var)) {
                return;
            }
            if (!this.a.o2() || this.a.z1(we0Var)) {
                long j2 = this.a.w2.get();
                long j3 = this.a.y2.get();
                String str2 = we0Var.f + "|" + we0Var.g + "|" + we0Var.h + "|" + we0Var.i + "|" + we0Var.j + "|" + rectT;
                h80 h80Var = this.f;
                long jUptimeMillis = SystemClock.uptimeMillis();
                synchronized (h80Var) {
                    try {
                        long j4 = h80Var.a;
                        zH0 = false;
                        b = 0;
                        if (j4 > 0 && j4 == j && h80Var.b == j2 && h80Var.c == j3 && (str = h80Var.e) != null && str.equals(str2)) {
                            long j5 = h80Var.d;
                            if (jUptimeMillis < j5 || jUptimeMillis - j5 > 1500) {
                                z = false;
                            } else {
                                z = true;
                            }
                        } else {
                            z = false;
                        }
                        if (!z) {
                            h80Var.a();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z) {
                    we0Var3 = we0Var2;
                } else {
                    RideAutoAcceptService rideAutoAcceptService = this.a;
                    rideAutoAcceptService.getClass();
                    we0Var3 = we0Var2;
                    if (we0Var3 != null && rideAutoAcceptService.z1(we0Var)) {
                        he0 he0Var = rideAutoAcceptService.f1;
                        String str3 = (String) he0Var.get();
                        try {
                            if (oo0.g0("com.rapido.rider")) {
                                rideAutoAcceptService.O6("rapido");
                            }
                            boolean zT4 = rideAutoAcceptService.t4(we0Var);
                            he0Var.set(str3);
                            if (!zT4) {
                                return;
                            }
                        } catch (Throwable th2) {
                            he0Var.set(str3);
                            throw th2;
                        }
                    }
                    if (j2 != this.a.w2.get() || j3 != this.a.y2.get()) {
                        return;
                    }
                    h80 h80Var2 = this.f;
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    synchronized (h80Var2) {
                        h80Var2.a = j;
                        h80Var2.b = j2;
                        h80Var2.c = j3;
                        h80Var2.e = str2;
                        h80Var2.d = jUptimeMillis2;
                    }
                }
                if (accessibilityNodeInfo.isVisibleToUser() && accessibilityNodeInfo.isEnabled()) {
                    RideAutoAcceptService rideAutoAcceptService2 = this.a;
                    rideAutoAcceptService2.getClass();
                    rideAutoAcceptService2.C1 = System.currentTimeMillis();
                    if (j == this.g && we0Var3 == this.c && j2 == this.a.w2.get() && j3 == this.a.y2.get()) {
                        AtomicBoolean atomicBoolean = this.l;
                        long jF = f(atomicBoolean);
                        if (jF < 0) {
                            rect = rectT;
                        } else {
                            if (rectT.isEmpty()) {
                                rect2 = a(accessibilityNodeInfo);
                                rect = rectT;
                            } else {
                                rect = rectT;
                                rect2 = new Rect(rect);
                            }
                            if (!rect2.isEmpty()) {
                                RideAutoAcceptService rideAutoAcceptService3 = this.a;
                                int iCenterX = rect2.centerX();
                                int iCenterY = rect2.centerY();
                                this.a.L0();
                                Rect rect3 = rect2;
                                zH0 = rideAutoAcceptService3.H0(iCenterX, iCenterY, new s70(jF, rect3, this, we0Var2), new t70(this, jF, b == true ? 1 : 0), new u70(jF, rect3, this, we0Var2));
                            }
                            if (!zH0) {
                                N(atomicBoolean, jF);
                            }
                            if (zH0) {
                                return;
                            }
                        }
                        if (!this.a.u2.get() && y10.j()) {
                            q(rect, we0Var3);
                        }
                    }
                }
            }
        }
    }

    public final boolean R(we0 we0Var) {
        String str = we0Var.j;
        String lowerCase = str == null ? "" : str.trim().toLowerCase(Locale.ROOT);
        if (lowerCase.length() > 48) {
            lowerCase = lowerCase.substring(0, 48);
        }
        String str2 = Math.round(we0Var.f * 10.0f) + "|" + Math.round(we0Var.g * 10.0f) + "|" + Math.round(we0Var.h * 10.0f) + "|" + lowerCase;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (str2.equals(this.j) && jUptimeMillis - this.k < 3000) {
            return false;
        }
        this.j = str2;
        this.k = jUptimeMillis;
        return true;
    }

    public final void T(int i, long j, long j2, we0 we0Var) {
        long j3;
        if (i == 0) {
            j3 = 0;
        } else {
            j3 = i < 10 ? 1L : 4L;
        }
        v70 v70Var = new v70(this, j, j2, we0Var, i);
        Handler handler = this.a.n1;
        if (handler != null) {
            handler.postDelayed(v70Var, Math.max(0L, j3));
        }
    }

    public final CompletableFuture b(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityNodeInfo accessibilityNodeInfo2, we0 we0Var) {
        CompletableFuture completableFuture = new CompletableFuture();
        if (we0Var == null) {
            completableFuture.complete(null);
            return completableFuture;
        }
        RideAutoAcceptService rideAutoAcceptService = this.a;
        rideAutoAcceptService.V0(we0Var);
        if (we0Var.f >= 0.0f && o6.j(we0Var.g, we0Var.h, we0Var.i, we0Var.j)) {
            completableFuture.complete(S(we0Var));
            return completableFuture;
        }
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
        AccessibilityNodeInfo accessibilityNodeInfoObtain2 = accessibilityNodeInfo2 == null ? null : AccessibilityNodeInfo.obtain(accessibilityNodeInfo2);
        try {
            rideAutoAcceptService.I0("com.rapido.rider", new ov(this, rideAutoAcceptService.g1(), completableFuture, S(we0Var), accessibilityNodeInfoObtain, accessibilityNodeInfoObtain2, 2));
        } catch (RejectedExecutionException unused) {
            accessibilityNodeInfoObtain.recycle();
            if (accessibilityNodeInfoObtain2 != null) {
                accessibilityNodeInfoObtain2.recycle();
            }
            completableFuture.complete(null);
        }
        return completableFuture;
    }

    public final boolean c(AccessibilityNodeInfo accessibilityNodeInfo) {
        y70 y70Var = (y70) this.b.get();
        return y70Var != null && y70Var.a(accessibilityNodeInfo) && e(accessibilityNodeInfo.getWindowId());
    }

    public final AccessibilityNodeInfo d(AccessibilityNodeInfo accessibilityNodeInfo) {
        y70 y70Var = (y70) this.b.get();
        if (y70Var != null && y70Var.a(accessibilityNodeInfo)) {
            Rect rectT = t(accessibilityNodeInfo);
            for (AccessibilityNodeInfo accessibilityNodeInfo2 : y70Var.i.g) {
                if (accessibilityNodeInfo2.getWindowId() == accessibilityNodeInfo.getWindowId() && rectT.contains(t(accessibilityNodeInfo2)) && va0.m(accessibilityNodeInfo2.getPackageName(), e(accessibilityNodeInfo.getWindowId())) && x(accessibilityNodeInfo2)) {
                    return AccessibilityNodeInfo.obtain(accessibilityNodeInfo2);
                }
            }
        }
        return null;
    }

    public final boolean e(int i) {
        y70 y70Var = (y70) this.b.get();
        return i >= 0 && (this.a.U0(i) || (y70Var != null && y70Var.i.h.contains(Integer.valueOf(i))));
    }

    public final long f(AtomicBoolean atomicBoolean) {
        long j;
        synchronized (this.n) {
            try {
                j = atomicBoolean.compareAndSet(false, true) ? this.n.get() : -1L;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j;
    }

    public final void g(AccessibilityNodeInfo accessibilityNodeInfo, ArrayList arrayList, HashSet hashSet, int i, int[] iArr) throws Throwable {
        boolean z;
        RideAutoAcceptService rideAutoAcceptService = this.a;
        if (rideAutoAcceptService.a1() || accessibilityNodeInfo == null || arrayList.size() >= 16 || i > 40) {
            return;
        }
        boolean z2 = false;
        int i2 = iArr[0];
        iArr[0] = i2 + 1;
        if (i2 >= 320) {
            return;
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i3 = 0; i3 < childCount && arrayList.size() < 16 && !rideAutoAcceptService.a1(); i3++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i3);
            if (child != null) {
                try {
                    if (x(child)) {
                        Rect rectT = t(child);
                        String strFlattenToString = rectT.flattenToString();
                        if (rectT.isEmpty() || !hashSet.add(strFlattenToString)) {
                            z = false;
                        } else {
                            arrayList.add(child);
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                    try {
                        g(child, arrayList, hashSet, i + 1, iArr);
                        if (!z) {
                            try {
                                child.recycle();
                            } catch (Exception unused) {
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        z2 = z;
                        if (!z2) {
                            try {
                                child.recycle();
                            } catch (Exception unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
    }

    public final void h(AccessibilityNodeInfo accessibilityNodeInfo) {
        AccessibilityNodeInfo accessibilityNodeInfo2;
        y70 y70Var = (y70) this.b.get();
        if (y70Var == null || (accessibilityNodeInfo2 = y70Var.g) == null || !accessibilityNodeInfo2.equals(accessibilityNodeInfo)) {
            return;
        }
        M();
        if (y70Var.f.isEmpty() || !y70Var.f.equals(this.s)) {
            return;
        }
        int i = this.r;
        int i2 = y70Var.h;
        if (i == i2) {
            return;
        }
        this.r = i2;
        this.a.getSharedPreferences("capture_routes", 0).edit().putInt("smartLogic.find.rapido." + y70Var.f, y70Var.h).apply();
    }

    /* JADX WARN: Code duplicated, block: B:141:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:144:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:146:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:147:0x0201  */
    public final AccessibilityNodeInfo i(AccessibilityNodeInfo accessibilityNodeInfo) {
        AccessibilityNodeInfo accessibilityNodeInfoK;
        AccessibilityNodeInfo accessibilityNodeInfoB1;
        ua0 ua0Var;
        String[] strArr;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        CharSequence packageName;
        if (accessibilityNodeInfo == null) {
            return null;
        }
        M();
        y70 y70Var = (y70) this.b.get();
        if (y70Var != null && y70Var.k.contains(accessibilityNodeInfo)) {
            AccessibilityNodeInfo accessibilityNodeInfoD = d(accessibilityNodeInfo);
            O(1, accessibilityNodeInfoD);
            return accessibilityNodeInfoD;
        }
        if (this.a.a1()) {
            return null;
        }
        if (I(accessibilityNodeInfo)) {
            return k(accessibilityNodeInfo, this.p);
        }
        int i = this.r;
        if (i == 1) {
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() + 8000000;
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(AccessibilityNodeInfo.obtain(accessibilityNodeInfo));
            int i2 = 0;
            while (true) {
                try {
                    if (!arrayDeque.isEmpty()) {
                        accessibilityNodeInfo2 = (AccessibilityNodeInfo) arrayDeque.removeFirst();
                        try {
                            if (this.a.a1() || (i2 = i2 + 1) > 160 || SystemClock.elapsedRealtimeNanos() > jElapsedRealtimeNanos) {
                                accessibilityNodeInfo2.recycle();
                            } else {
                                if (accessibilityNodeInfo2.isVisibleToUser() && accessibilityNodeInfo2.isEnabled() && ((packageName = accessibilityNodeInfo2.getPackageName()) == null || packageName.length() == 0 || oo0.g0(packageName))) {
                                    if ((oo0.j0(accessibilityNodeInfo2.getText()) || oo0.j0(accessibilityNodeInfo2.getContentDescription())) && !t(accessibilityNodeInfo2).isEmpty()) {
                                        break;
                                    }
                                }
                                int childCount = accessibilityNodeInfo2.getChildCount();
                                for (int i3 = 0; i3 < childCount; i3++) {
                                    AccessibilityNodeInfo child = accessibilityNodeInfo2.getChild(i3);
                                    if (child != null) {
                                        arrayDeque.addLast(child);
                                    }
                                }
                                accessibilityNodeInfo2.recycle();
                            }
                        } catch (Throwable th) {
                            accessibilityNodeInfo2.recycle();
                            throw th;
                        }
                    }
                    accessibilityNodeInfo2 = null;
                    break;
                } catch (Throwable unused) {
                    while (!arrayDeque.isEmpty()) {
                        ((AccessibilityNodeInfo) arrayDeque.removeFirst()).recycle();
                    }
                    accessibilityNodeInfo2 = null;
                }
            }
            while (!arrayDeque.isEmpty()) {
                ((AccessibilityNodeInfo) arrayDeque.removeFirst()).recycle();
            }
            if (accessibilityNodeInfo2 != null) {
                O(1, accessibilityNodeInfo2);
                return accessibilityNodeInfo2;
            }
        } else if (i == 2) {
            RideAutoAcceptService rideAutoAcceptService = this.a;
            String[] strArrG0 = va0.g0();
            rideAutoAcceptService.getClass();
            AccessibilityNodeInfo accessibilityNodeInfoB2 = RideAutoAcceptService.B1(accessibilityNodeInfo, strArrG0);
            if (accessibilityNodeInfoB2 != null) {
                O(2, accessibilityNodeInfoB2);
                return accessibilityNodeInfoB2;
            }
        }
        String str = this.p;
        if (str == null || (accessibilityNodeInfoK = k(accessibilityNodeInfo, str)) == null) {
            if (this.a.a1()) {
                accessibilityNodeInfoK = null;
            } else {
                boolean zU0 = this.a.U0(accessibilityNodeInfo.getWindowId());
                TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                if (str != null) {
                    treeSet.add(str);
                }
                String[] strArrD = va0.D();
                int length = strArrD.length;
                int i4 = 0;
                while (true) {
                    if (i4 < length) {
                        String str2 = strArrD[i4];
                        if (this.a.a1()) {
                            accessibilityNodeInfoK = null;
                        } else {
                            if (str2 != null && !str2.isEmpty() && treeSet.add(str2)) {
                                AccessibilityNodeInfo accessibilityNodeInfoK2 = k(accessibilityNodeInfo, str2);
                                if (accessibilityNodeInfoK2 != null) {
                                    this.p = str2;
                                    accessibilityNodeInfoK = accessibilityNodeInfoK2;
                                } else if (zU0) {
                                }
                            }
                            i4++;
                        }
                    }
                    if (treeSet.contains("accept") || this.a.a1() || (accessibilityNodeInfoK = k(accessibilityNodeInfo, "Accept")) == null) {
                        this.a.a1();
                        accessibilityNodeInfoK = null;
                    } else {
                        this.p = "Accept";
                    }
                }
            }
        }
        if (accessibilityNodeInfoK != null) {
            O(0, accessibilityNodeInfoK);
            return accessibilityNodeInfoK;
        }
        if (this.a.a1() || this.a.U0(accessibilityNodeInfo.getWindowId())) {
            return null;
        }
        if (i == 2) {
            accessibilityNodeInfoB1 = null;
        } else {
            RideAutoAcceptService rideAutoAcceptService2 = this.a;
            String[] strArrG1 = va0.g0();
            rideAutoAcceptService2.getClass();
            accessibilityNodeInfoB1 = RideAutoAcceptService.B1(accessibilityNodeInfo, strArrG1);
        }
        if (accessibilityNodeInfoB1 == null) {
            if (this.a.a1()) {
                return null;
            }
            if (this.p != null) {
                int i5 = this.q + 1;
                this.q = i5;
                if ((i5 & 7) == 0) {
                    RideAutoAcceptService rideAutoAcceptService3 = this.a;
                    cb cbVar = va0.i;
                    ua0Var = cbVar != null ? (ua0) ((Map) cbVar.c).get("rapido") : null;
                    if (ua0Var == null) {
                        strArr = va0.f;
                    } else {
                        strArr = ua0Var.d;
                    }
                    rideAutoAcceptService3.getClass();
                    accessibilityNodeInfoB1 = RideAutoAcceptService.B1(accessibilityNodeInfo, strArr);
                }
            } else {
                RideAutoAcceptService rideAutoAcceptService4 = this.a;
                cb cbVar2 = va0.i;
                if (cbVar2 != null) {
                }
                if (ua0Var == null) {
                    strArr = va0.f;
                } else {
                    strArr = ua0Var.d;
                }
                rideAutoAcceptService4.getClass();
                accessibilityNodeInfoB1 = RideAutoAcceptService.B1(accessibilityNodeInfo, strArr);
            }
        }
        O(2, accessibilityNodeInfoB1);
        return accessibilityNodeInfoB1;
    }

    public final AccessibilityNodeInfo j(Rect rect, AccessibilityNodeInfo accessibilityNodeInfo) throws Throwable {
        if (rect == null || rect.isEmpty()) {
            return i(accessibilityNodeInfo);
        }
        AccessibilityNodeInfo accessibilityNodeInfoI = i(accessibilityNodeInfo);
        if (accessibilityNodeInfoI != null) {
            try {
                Rect rectA = a(accessibilityNodeInfoI);
                if (rectA.isEmpty()) {
                    rectA = t(accessibilityNodeInfoI);
                }
                int iAbs = Math.abs(rectA.centerX() - rect.centerX()) + Math.abs(rectA.centerY() - rect.centerY());
                if (accessibilityNodeInfoI.isVisibleToUser() && accessibilityNodeInfoI.isEnabled() && !rectA.isEmpty() && (Rect.intersects(rectA, rect) || iAbs < 32)) {
                    return accessibilityNodeInfoI;
                }
                if (accessibilityNodeInfoI != accessibilityNodeInfo) {
                    try {
                        accessibilityNodeInfoI.recycle();
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                if (accessibilityNodeInfoI != accessibilityNodeInfo) {
                    try {
                        accessibilityNodeInfoI.recycle();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
        }
        ArrayList<AccessibilityNodeInfo> arrayList = new ArrayList();
        g(accessibilityNodeInfo, arrayList, new HashSet(), 0, new int[]{0});
        AccessibilityNodeInfo accessibilityNodeInfo2 = null;
        int i = Integer.MAX_VALUE;
        for (AccessibilityNodeInfo accessibilityNodeInfo3 : arrayList) {
            Rect rectA2 = a(accessibilityNodeInfo3);
            if (rectA2.isEmpty()) {
                rectA2 = t(accessibilityNodeInfo3);
            }
            int iAbs2 = Math.abs(rectA2.centerY() - rect.centerY()) + Math.abs(rectA2.centerX() - rect.centerX());
            if (Rect.intersects(rectA2, rect) || iAbs2 < 32) {
                if (iAbs2 < i) {
                    accessibilityNodeInfo2 = accessibilityNodeInfo3;
                    i = iAbs2;
                }
            }
        }
        L(accessibilityNodeInfo2, arrayList);
        return accessibilityNodeInfo2;
    }

    public final AccessibilityNodeInfo k(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByText;
        CharSequence packageName;
        AccessibilityNodeInfo accessibilityNodeInfo2 = null;
        if (this.a.a1() || (listFindAccessibilityNodeInfosByText = accessibilityNodeInfo.findAccessibilityNodeInfosByText(str)) == null) {
            return null;
        }
        try {
            for (AccessibilityNodeInfo accessibilityNodeInfo3 : listFindAccessibilityNodeInfosByText) {
                if (accessibilityNodeInfo3 != null && accessibilityNodeInfo3.isVisibleToUser() && accessibilityNodeInfo3.isEnabled() && ((packageName = accessibilityNodeInfo3.getPackageName()) == null || packageName.length() <= 0 || oo0.g0(packageName))) {
                    if (oo0.j0(accessibilityNodeInfo3.getText()) || oo0.j0(accessibilityNodeInfo3.getContentDescription())) {
                        if (!t(accessibilityNodeInfo3).isEmpty()) {
                            accessibilityNodeInfo2 = accessibilityNodeInfo3;
                            break;
                        }
                    }
                }
            }
            for (AccessibilityNodeInfo accessibilityNodeInfo4 : listFindAccessibilityNodeInfosByText) {
                if (accessibilityNodeInfo4 != null && accessibilityNodeInfo4 != accessibilityNodeInfo2 && accessibilityNodeInfo4 != accessibilityNodeInfo) {
                    try {
                        accessibilityNodeInfo4.recycle();
                    } catch (Exception unused) {
                    }
                }
            }
            return accessibilityNodeInfo2;
        } catch (Throwable th) {
            for (AccessibilityNodeInfo accessibilityNodeInfo5 : listFindAccessibilityNodeInfosByText) {
                if (accessibilityNodeInfo5 != null && accessibilityNodeInfo5 != accessibilityNodeInfo) {
                    try {
                        accessibilityNodeInfo5.recycle();
                    } catch (Exception unused2) {
                    }
                }
            }
            throw th;
        }
    }

    public final AccessibilityNodeInfo l(AccessibilityNodeInfo accessibilityNodeInfo) {
        y70 y70Var = (y70) this.b.get();
        if (y70Var != null && y70Var.k.contains(accessibilityNodeInfo)) {
            return d(accessibilityNodeInfo);
        }
        if (I(accessibilityNodeInfo)) {
            return m(accessibilityNodeInfo, this.p);
        }
        for (String str : va0.D()) {
            if (this.a.a1()) {
                return null;
            }
            AccessibilityNodeInfo accessibilityNodeInfoM = m(accessibilityNodeInfo, str);
            if (accessibilityNodeInfoM != null) {
                return accessibilityNodeInfoM;
            }
        }
        RideAutoAcceptService rideAutoAcceptService = this.a;
        String[] strArrG0 = va0.g0();
        rideAutoAcceptService.getClass();
        AccessibilityNodeInfo accessibilityNodeInfoB1 = RideAutoAcceptService.B1(accessibilityNodeInfo, strArrG0);
        if (accessibilityNodeInfoB1 == null) {
            RideAutoAcceptService rideAutoAcceptService2 = this.a;
            cb cbVar = va0.i;
            ua0 ua0Var = cbVar == null ? null : (ua0) ((Map) cbVar.c).get("rapido");
            String[] strArr = ua0Var == null ? va0.f : ua0Var.d;
            rideAutoAcceptService2.getClass();
            accessibilityNodeInfoB1 = RideAutoAcceptService.B1(accessibilityNodeInfo, strArr);
        }
        CharSequence packageName = accessibilityNodeInfoB1 == null ? null : accessibilityNodeInfoB1.getPackageName();
        if (accessibilityNodeInfoB1 != null && packageName != null && oo0.g0(packageName) && x(accessibilityNodeInfoB1)) {
            return accessibilityNodeInfoB1;
        }
        if (accessibilityNodeInfoB1 != null && accessibilityNodeInfoB1 != accessibilityNodeInfo) {
            try {
                accessibilityNodeInfoB1.recycle();
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final AccessibilityNodeInfo n(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityNodeInfo accessibilityNodeInfo2, String str, boolean z) {
        AccessibilityNodeInfo accessibilityNodeInfoH = H(accessibilityNodeInfo);
        Rect rectT = t(accessibilityNodeInfo2);
        int i = this.a.getResources().getDisplayMetrics().heightPixels;
        int i2 = 0;
        while (accessibilityNodeInfoH != null && i2 < 4) {
            try {
                if (accessibilityNodeInfoH.getWindowId() != accessibilityNodeInfo2.getWindowId()) {
                    accessibilityNodeInfoH.recycle();
                    return null;
                }
                Rect rectT2 = t(accessibilityNodeInfoH);
                if (!rectT2.contains(rectT)) {
                    accessibilityNodeInfoH.recycle();
                    return null;
                }
                if (rectT2.height() > 240) {
                    if (i > 0 && rectT2.height() < i * 0.8f && (z || w(accessibilityNodeInfoH, accessibilityNodeInfo2, str))) {
                        return accessibilityNodeInfoH;
                    }
                    accessibilityNodeInfoH.recycle();
                    return null;
                }
                AccessibilityNodeInfo accessibilityNodeInfoH2 = H(accessibilityNodeInfoH);
                accessibilityNodeInfoH.recycle();
                i2++;
                accessibilityNodeInfoH = accessibilityNodeInfoH2;
            } catch (Throwable th) {
                accessibilityNodeInfoH.recycle();
                throw th;
            }
        }
        if (accessibilityNodeInfoH != null) {
            accessibilityNodeInfoH.recycle();
        }
        return null;
    }

    public final AccessibilityNodeInfo o(AccessibilityNodeInfo accessibilityNodeInfo) {
        AccessibilityNodeInfo accessibilityNodeInfo2;
        this.a.getClass();
        AccessibilityNodeInfo accessibilityNodeInfoB1 = RideAutoAcceptService.B1(accessibilityNodeInfo, t);
        if (accessibilityNodeInfoB1 == null) {
            String[] strArr = u;
            int length = strArr.length;
            int i = 0;
            while (true) {
                accessibilityNodeInfo2 = null;
                if (i >= length) {
                    break;
                }
                List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByText = accessibilityNodeInfo.findAccessibilityNodeInfosByText(strArr[i]);
                if (listFindAccessibilityNodeInfosByText != null && !listFindAccessibilityNodeInfosByText.isEmpty()) {
                    for (AccessibilityNodeInfo accessibilityNodeInfo3 : listFindAccessibilityNodeInfosByText) {
                        if (accessibilityNodeInfo2 == null && RideAutoAcceptService.C2(accessibilityNodeInfo3)) {
                            accessibilityNodeInfo2 = accessibilityNodeInfo3;
                        }
                    }
                    if (accessibilityNodeInfo2 == null) {
                        accessibilityNodeInfo2 = listFindAccessibilityNodeInfosByText.get(0);
                    }
                    for (AccessibilityNodeInfo accessibilityNodeInfo4 : listFindAccessibilityNodeInfosByText) {
                        if (accessibilityNodeInfo4 != accessibilityNodeInfo2) {
                            try {
                                accessibilityNodeInfo4.recycle();
                            } catch (Exception unused) {
                            }
                        }
                    }
                    break;
                }
                i++;
            }
            accessibilityNodeInfoB1 = accessibilityNodeInfo2;
        }
        if (accessibilityNodeInfoB1 == null) {
            accessibilityNodeInfoB1 = RideAutoAcceptService.i0(accessibilityNodeInfo, "REJECT");
        }
        return accessibilityNodeInfoB1 == null ? RideAutoAcceptService.i0(accessibilityNodeInfo, "DECLINE") : accessibilityNodeInfoB1;
    }

    public final void p(we0 we0Var, String str) {
        this.f.a();
        this.g = 0L;
        this.c = null;
        this.d = null;
        RideAutoAcceptService rideAutoAcceptService = this.a;
        rideAutoAcceptService.F0();
        we0 we0VarK1 = rideAutoAcceptService.k1(we0Var, "com.rapido.rider");
        rideAutoAcceptService.m(we0VarK1, "Rapido", "missed", str);
        rideAutoAcceptService.U7("Rapido missed", str);
        rideAutoAcceptService.Y6(we0VarK1, "Rapido");
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [x.x70] */
    /* JADX WARN: Type inference failed for: r15v0, types: [x.w70] */
    public final boolean q(final Rect rect, final we0 we0Var) {
        Objects.toString(rect);
        boolean z = false;
        if (rect != null && !rect.isEmpty()) {
            final int iCenterX = rect.centerX();
            final int iCenterY = rect.centerY();
            if (iCenterX > 0 && iCenterY > 0 && this.a.E0()) {
                AtomicBoolean atomicBoolean = this.m;
                final long jF = f(atomicBoolean);
                if (jF < 0) {
                    return false;
                }
                final long jUptimeMillis = SystemClock.uptimeMillis();
                final ?? r15 = new u10() { // from class: x.w70
                    @Override // x.u10
                    public final boolean a() {
                        a80 a80Var = this.a;
                        long j = jF;
                        long j2 = jUptimeMillis;
                        we0 we0Var2 = we0Var;
                        return j == a80Var.n.get() && a80Var.a.E0() && SystemClock.uptimeMillis() - j2 < 100 && (a80Var.c == null || a80Var.c == we0Var2) && a80Var.y(rect, we0Var2);
                    }
                };
                final ?? r0 = new x10() { // from class: x.x70
                    @Override // x.x10
                    public final void b(boolean z2) {
                        a80 a80Var = this.f;
                        a80Var.N(a80Var.m, jF);
                    }
                };
                if (y10.j() && iCenterX > 0 && iCenterY > 0) {
                    try {
                        y10.c.execute(new Runnable() { // from class: x.g10
                            /* JADX WARN: Code duplicated, block: B:11:0x001f A[DONT_INVERT] */
                            /* JADX WARN: Code duplicated, block: B:12:0x0021  */
                            /* JADX WARN: Code duplicated, block: B:13:0x0022 A[Catch: all -> 0x0048, TRY_LEAVE, TryCatch #0 {all -> 0x0048, blocks: (B:4:0x000d, B:9:0x0019, B:13:0x0022), top: B:20:0x000d, outer: #1 }] */
                            /* JADX WARN: Code duplicated, block: B:15:0x0044 A[Catch: all -> 0x004d, TRY_ENTER, TryCatch #1 {all -> 0x004d, blocks: (B:7:0x0015, B:15:0x0044, B:17:0x004a, B:4:0x000d, B:9:0x0019, B:13:0x0022), top: B:20:0x000d, inners: #0 }] */
                            /* JADX WARN: Code duplicated, block: B:9:0x0019 A[Catch: all -> 0x0048, TRY_ENTER, TryCatch #0 {all -> 0x0048, blocks: (B:4:0x000d, B:9:0x0019, B:13:0x0022), top: B:20:0x000d, outer: #1 }] */
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean zO;
                                int i = iCenterX;
                                int i2 = iCenterY;
                                u10 u10Var = r15;
                                x10 x10Var = r0;
                                if (u10Var != null) {
                                    try {
                                        try {
                                            if (u10Var.a()) {
                                                if (!y10.j()) {
                                                    Method declaredMethod = y40.class.getDeclaredMethod("newProcess", String[].class, String[].class, String.class);
                                                    declaredMethod.setAccessible(true);
                                                    zO = y10.o(declaredMethod, o6.m(i, i2), 0);
                                                    if (x10Var != null) {
                                                        x10Var.b(zO);
                                                    }
                                                } else if (x10Var != null) {
                                                    x10Var.b(false);
                                                }
                                            } else if (x10Var != null) {
                                                x10Var.b(false);
                                            }
                                        } catch (Throwable unused) {
                                            if (x10Var == null) {
                                            } else {
                                                x10Var.b(false);
                                            }
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                } else if (!y10.j()) {
                                    Method declaredMethod2 = y40.class.getDeclaredMethod("newProcess", String[].class, String[].class, String.class);
                                    declaredMethod2.setAccessible(true);
                                    zO = y10.o(declaredMethod2, o6.m(i, i2), 0);
                                    if (x10Var != null) {
                                        x10Var.b(zO);
                                    }
                                } else if (x10Var != null) {
                                    x10Var.b(false);
                                }
                            }
                        });
                        z = true;
                    } catch (RejectedExecutionException unused) {
                    }
                }
                if (!z) {
                    N(atomicBoolean, jF);
                }
            }
        }
        return z;
    }

    public final boolean r(Rect rect, AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityNodeInfo accessibilityNodeInfo2, we0 we0Var) {
        Rect rect2 = rect == null ? new Rect() : new Rect(rect);
        boolean z = false;
        if (rect2.isEmpty()) {
            return false;
        }
        AccessibilityNodeInfo accessibilityNodeInfo3 = accessibilityNodeInfo2 != null ? accessibilityNodeInfo2 : accessibilityNodeInfo;
        RideAutoAcceptService rideAutoAcceptService = this.a;
        rideAutoAcceptService.getClass();
        rideAutoAcceptService.C1 = System.currentTimeMillis();
        long j = this.n.get();
        RideAutoAcceptService rideAutoAcceptService2 = this.a;
        rideAutoAcceptService2.G5();
        boolean z2 = rideAutoAcceptService2.z4 == 2;
        if (z2) {
            RideAutoAcceptService rideAutoAcceptService3 = this.a;
            int iCenterX = rect2.centerX();
            int iCenterY = rect2.centerY();
            this.a.L0();
            if (rideAutoAcceptService3.H0(iCenterX, iCenterY, new s70(this, j, rect2, we0Var, 1), null, null)) {
                return true;
            }
        }
        if (this.a.X0(accessibilityNodeInfo3, accessibilityNodeInfo, rect2)) {
            return true;
        }
        if (!z2) {
            RideAutoAcceptService rideAutoAcceptService4 = this.a;
            int iCenterX2 = rect2.centerX();
            int iCenterY2 = rect2.centerY();
            this.a.L0();
            if (rideAutoAcceptService4.H0(iCenterX2, iCenterY2, new s70(this, j, rect2, we0Var, 2), null, null)) {
                z = true;
            }
        }
        if (z) {
            this.a.R5(2);
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void s(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityNodeInfo accessibilityNodeInfo2) throws Throwable {
        AccessibilityNodeInfo parent;
        AccessibilityNodeInfo accessibilityNodeInfoO = null;
        try {
            parent = accessibilityNodeInfo.getParent();
            int i = 0;
            AccessibilityNodeInfo accessibilityNodeInfoO2 = null;
            while (i < 10 && parent != null) {
                try {
                    accessibilityNodeInfoO2 = o(parent);
                    if (accessibilityNodeInfoO2 != null && this.a.Z0(accessibilityNodeInfoO2)) {
                        if (accessibilityNodeInfoO2 != parent) {
                            try {
                                accessibilityNodeInfoO2.recycle();
                            } catch (Exception unused) {
                            }
                        }
                        try {
                            parent.recycle();
                            return;
                        } catch (Exception unused2) {
                            return;
                        }
                    }
                    if (accessibilityNodeInfoO2 != null) {
                        try {
                            accessibilityNodeInfoO2.recycle();
                        } catch (Exception unused3) {
                        }
                        accessibilityNodeInfoO2 = null;
                    }
                    AccessibilityNodeInfo parent2 = parent.getParent();
                    parent.recycle();
                    i++;
                    parent = parent2;
                } catch (Throwable th) {
                    th = th;
                    accessibilityNodeInfoO = accessibilityNodeInfoO2;
                    if (accessibilityNodeInfoO != null) {
                        try {
                            accessibilityNodeInfoO.recycle();
                        } catch (Exception unused4) {
                        }
                    }
                    if (parent != null) {
                        throw th;
                    }
                    try {
                        parent.recycle();
                        throw th;
                    } catch (Exception unused5) {
                        throw th;
                    }
                }
            }
            if (accessibilityNodeInfo2 != null) {
                accessibilityNodeInfoO = o(accessibilityNodeInfo2);
                if (accessibilityNodeInfoO != null) {
                    try {
                        if (this.a.Z0(accessibilityNodeInfoO)) {
                            if (accessibilityNodeInfoO != parent) {
                                try {
                                    accessibilityNodeInfoO.recycle();
                                } catch (Exception unused6) {
                                }
                            }
                            if (parent != null) {
                                try {
                                    parent.recycle();
                                    return;
                                } catch (Exception unused7) {
                                    return;
                                }
                            }
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (accessibilityNodeInfoO != null && accessibilityNodeInfoO != parent) {
                            accessibilityNodeInfoO.recycle();
                        }
                        if (parent != null) {
                            throw th;
                        }
                        parent.recycle();
                        throw th;
                    }
                }
            } else {
                accessibilityNodeInfoO = accessibilityNodeInfoO2;
            }
            RideAutoAcceptService rideAutoAcceptService = this.a;
            Rect rectA = a(accessibilityNodeInfo);
            if (rideAutoAcceptService.e1() && !rectA.isEmpty()) {
                if (rideAutoAcceptService.Y1(Math.max(1, rectA.left - Math.max(42, Math.round(rectA.height() * 0.8f))), rectA.centerY())) {
                    rideAutoAcceptService.o0 = System.currentTimeMillis();
                    rideAutoAcceptService.U7("Ride skipped", "Filter did not match - ready for next ride");
                }
            }
            if (accessibilityNodeInfoO != null && accessibilityNodeInfoO != parent) {
                try {
                    accessibilityNodeInfoO.recycle();
                } catch (Exception unused8) {
                }
            }
            if (parent != null) {
                try {
                    parent.recycle();
                } catch (Exception unused9) {
                }
            }
        } catch (Throwable th3) {
            th = th3;
            parent = null;
        }
    }

    public final void u(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityNodeInfo accessibilityNodeInfo2, boolean z) throws Throwable {
        AccessibilityNodeInfo accessibilityNodeInfoObtain;
        we0 we0Var;
        AccessibilityNodeInfo accessibilityNodeInfoObtain2;
        boolean z2;
        we0 we0VarJ;
        Rect rect;
        if (this.a.E0() && !this.a.a1()) {
            SystemClock.elapsedRealtimeNanos();
            this.a.O6("rapido");
            if (accessibilityNodeInfo == null) {
                return;
            }
            we0 we0Var2 = this.c;
            AccessibilityNodeInfo accessibilityNodeInfo3 = null;
            if (we0Var2 != null) {
                AccessibilityNodeInfo accessibilityNodeInfoI = accessibilityNodeInfo2 == null ? i(accessibilityNodeInfo) : AccessibilityNodeInfo.obtain(accessibilityNodeInfo2);
                try {
                    if (accessibilityNodeInfoI == null) {
                        if (B(accessibilityNodeInfo)) {
                            this.g = 0L;
                            this.c = null;
                            this.d = null;
                            RideAutoAcceptService rideAutoAcceptService = this.a;
                            rideAutoAcceptService.F0();
                            rideAutoAcceptService.b0(we0Var2);
                        }
                        if (accessibilityNodeInfoI == null || accessibilityNodeInfoI == accessibilityNodeInfo) {
                            return;
                        }
                        try {
                            accessibilityNodeInfoI.recycle();
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    we0 we0VarK = K(accessibilityNodeInfoI);
                    RideAutoAcceptService rideAutoAcceptService2 = this.a;
                    rideAutoAcceptService2.getClass();
                    rideAutoAcceptService2.C1 = System.currentTimeMillis();
                    if (!A(we0Var2, we0VarK)) {
                        Q(accessibilityNodeInfoI, we0VarK, we0Var2, this.g);
                        if (accessibilityNodeInfoI != accessibilityNodeInfo) {
                            try {
                                accessibilityNodeInfoI.recycle();
                                return;
                            } catch (Exception unused2) {
                                return;
                            }
                        }
                        return;
                    }
                    accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfoI);
                    if (accessibilityNodeInfoI != accessibilityNodeInfo) {
                        try {
                            accessibilityNodeInfoI.recycle();
                        } catch (Exception unused3) {
                        }
                    }
                    p(we0Var2, "New Rapido offer arrived; previous result was not confirmed.");
                    we0Var = we0VarK;
                } catch (Throwable th) {
                    if (accessibilityNodeInfoI != null && accessibilityNodeInfoI != accessibilityNodeInfo) {
                        try {
                            accessibilityNodeInfoI.recycle();
                        } catch (Exception unused4) {
                        }
                    }
                    throw th;
                }
            } else {
                accessibilityNodeInfoObtain = null;
                we0Var = null;
            }
            boolean zO2 = this.a.o2();
            ArrayList arrayList = new ArrayList();
            if (accessibilityNodeInfoObtain != null) {
                accessibilityNodeInfoObtain2 = accessibilityNodeInfoObtain;
            } else if (accessibilityNodeInfo2 == null) {
                accessibilityNodeInfoObtain2 = z ? null : i(accessibilityNodeInfo);
            } else {
                accessibilityNodeInfoObtain2 = AccessibilityNodeInfo.obtain(accessibilityNodeInfo2);
            }
            if (accessibilityNodeInfoObtain2 == null || accessibilityNodeInfoObtain2 == accessibilityNodeInfo) {
                y70 y70Var = (y70) this.b.get();
                if (y70Var == null) {
                    g(accessibilityNodeInfo, arrayList, new HashSet(), 0, new int[]{0});
                } else if (y70Var.a(accessibilityNodeInfo)) {
                    Rect rectT = t(accessibilityNodeInfo);
                    HashSet hashSet = new HashSet();
                    try {
                        for (K k : y70Var.i.keySet()) {
                            if (va0.m(k.getPackageName(), e(accessibilityNodeInfo.getWindowId())) && (oo0.j0(k.getText()) || oo0.j0(k.getContentDescription()) || va0.L("rapido", k.getViewIdResourceName()))) {
                                Rect rectT2 = t(k);
                                if (k.getWindowId() == accessibilityNodeInfo.getWindowId() && !rectT2.isEmpty() && rectT.contains(rectT2) && x(k)) {
                                    if (hashSet.add(k.getWindowId() + ":" + rectT2.toShortString())) {
                                        arrayList.add(AccessibilityNodeInfo.obtain(k));
                                    }
                                }
                            }
                        }
                    } catch (RuntimeException unused5) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((AccessibilityNodeInfo) it.next()).recycle();
                        }
                        arrayList.clear();
                    }
                }
            } else {
                arrayList.add(accessibilityNodeInfoObtain2);
            }
            if (arrayList.isEmpty()) {
                return;
            }
            RideAutoAcceptService rideAutoAcceptService3 = this.a;
            rideAutoAcceptService3.getClass();
            rideAutoAcceptService3.C1 = System.currentTimeMillis();
            try {
                Iterator it2 = arrayList.iterator();
                CompletableFuture completableFutureB = null;
                AccessibilityNodeInfo accessibilityNodeInfo4 = null;
                we0 we0Var3 = null;
                boolean z3 = false;
                while (true) {
                    if (!it2.hasNext()) {
                        z2 = false;
                        we0VarJ = null;
                        rect = null;
                        break;
                    }
                    AccessibilityNodeInfo accessibilityNodeInfo5 = (AccessibilityNodeInfo) it2.next();
                    if (this.a.a1()) {
                        L(accessibilityNodeInfo3, arrayList);
                        return;
                    }
                    z70 z70VarG = G(accessibilityNodeInfo5);
                    try {
                        rect = z70VarG.h;
                        we0VarJ = (accessibilityNodeInfo5 != accessibilityNodeInfoObtain || we0Var == null || (zO2 && !this.a.z1(we0Var))) ? J(z70VarG, accessibilityNodeInfo5, zO2) : we0Var;
                        boolean zZ1 = !zO2 || this.a.z1(we0VarJ);
                        if (!zZ1) {
                            if (we0VarJ == null) {
                                we0VarJ = null;
                            }
                            zZ1 = this.a.z1(we0VarJ);
                        }
                        if (zZ1) {
                            if (!zO2 || this.a.t4(we0VarJ)) {
                                boolean zR = r(rect, accessibilityNodeInfo5, z70VarG.g, we0VarJ);
                                if (zR) {
                                    this.a.x2.incrementAndGet();
                                    h(accessibilityNodeInfo5);
                                }
                                if (zR) {
                                    b(accessibilityNodeInfo5, z70VarG.i, we0VarJ).thenAccept((Consumer) new j40(this, this.a.g1(), S(we0VarJ), 1));
                                    SystemClock.elapsedRealtimeNanos();
                                    z70VarG.close();
                                    z2 = true;
                                    break;
                                }
                                long jUptimeMillis = SystemClock.uptimeMillis();
                                Iterator it3 = it2;
                                if (jUptimeMillis - this.i >= 1) {
                                    this.i = jUptimeMillis;
                                }
                                z70VarG.close();
                                accessibilityNodeInfoObtain = accessibilityNodeInfoObtain;
                                it2 = it3;
                                L(null, arrayList);
                                throw th;
                            }
                            completableFutureB = this.a.t1() ? null : b(accessibilityNodeInfo5, z70VarG.i, we0VarJ);
                            z70VarG.close();
                            accessibilityNodeInfo4 = accessibilityNodeInfo5;
                            we0Var3 = we0VarJ;
                        } else if (this.a.G0(we0VarJ)) {
                            completableFutureB = b(accessibilityNodeInfo5, z70VarG.i, we0VarJ);
                            z70VarG.close();
                            accessibilityNodeInfo4 = accessibilityNodeInfo5;
                            we0Var3 = we0VarJ;
                        } else {
                            this.a.b1(accessibilityNodeInfo5, we0VarJ);
                            z70VarG.close();
                            z3 = true;
                        }
                        accessibilityNodeInfo3 = null;
                    } catch (Throwable th2) {
                        try {
                            z70VarG.close();
                            throw th2;
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                            throw th2;
                        }
                    }
                }
                boolean z4 = (z2 || z3 || we0Var3 == null || !R(we0Var3)) ? false : true;
                if (z4 && accessibilityNodeInfo4 != null && this.a.e1()) {
                    s(accessibilityNodeInfo4, accessibilityNodeInfo);
                }
                L(null, arrayList);
                if (z2) {
                    Objects.toString(we0VarJ);
                    this.a.getClass();
                    if (!this.a.F.compareAndSet(false, true) || this.a.t1()) {
                        return;
                    }
                    this.f.a();
                    long jIncrementAndGet = this.e.incrementAndGet();
                    this.c = we0VarJ;
                    this.d = rect == null ? null : new Rect(rect);
                    this.g = jIncrementAndGet;
                    this.a.c1(we0VarJ, "com.rapido.rider");
                    T(0, jIncrementAndGet, SystemClock.uptimeMillis(), we0VarJ);
                    return;
                }
                if (z3) {
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    if (jUptimeMillis2 - this.h >= 1) {
                        this.h = jUptimeMillis2;
                    }
                }
                if (we0Var3 == null || !z4) {
                    return;
                }
                RideAutoAcceptService rideAutoAcceptService4 = this.a;
                String strA1 = rideAutoAcceptService4.A1(we0Var3);
                rideAutoAcceptService4.F0();
                boolean z5 = rideAutoAcceptService4.e1() && System.currentTimeMillis() - rideAutoAcceptService4.o0 < 2000;
                if (z5) {
                    rideAutoAcceptService4.o0 = 0L;
                }
                rideAutoAcceptService4.z5(we0Var3, strA1, z5);
                if (completableFutureB == null) {
                    return;
                }
                completableFutureB.thenAccept((Consumer) new j40(this, this.a.g1(), S(we0Var3), 1));
            } catch (Throwable th4) {
                L(null, arrayList);
                throw th4;
            }
        }
    }

    public final boolean w(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityNodeInfo accessibilityNodeInfo2, String str) {
        y70 y70Var = (y70) this.b.get();
        if (y70Var != null) {
            d80 d80Var = y70Var.i;
            if (d80Var.containsKey(accessibilityNodeInfo)) {
                Rect rectT = t(accessibilityNodeInfo);
                HashSet hashSet = new HashSet();
                boolean z = false;
                for (AccessibilityNodeInfo accessibilityNodeInfo3 : d80Var.g) {
                    Rect rectT2 = t(accessibilityNodeInfo3);
                    if (accessibilityNodeInfo3.getWindowId() == accessibilityNodeInfo.getWindowId() && rectT.contains(rectT2) && x(accessibilityNodeInfo3)) {
                        int windowId = accessibilityNodeInfo3.getWindowId();
                        int i = rectT2.left;
                        int i2 = rectT2.top;
                        int i3 = rectT2.right;
                        int i4 = rectT2.bottom;
                        boolean zEquals = accessibilityNodeInfo3.equals(accessibilityNodeInfo2);
                        if (i3 > i && i4 > i2) {
                            hashSet.add(windowId + ":" + i + ":" + i2 + ":" + i3 + ":" + i4);
                            z |= zEquals;
                        }
                    }
                }
                return z && hashSet.size() == 1;
            }
        }
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByText = accessibilityNodeInfo.findAccessibilityNodeInfosByText(str);
        if (listFindAccessibilityNodeInfosByText == null) {
            return false;
        }
        HashSet hashSet2 = new HashSet();
        try {
            boolean z2 = false;
            for (AccessibilityNodeInfo accessibilityNodeInfo4 : listFindAccessibilityNodeInfosByText) {
                if (accessibilityNodeInfo4 != null && x(accessibilityNodeInfo4)) {
                    Rect rectT3 = t(accessibilityNodeInfo4);
                    int windowId2 = accessibilityNodeInfo4.getWindowId();
                    int i5 = rectT3.left;
                    int i6 = rectT3.top;
                    int i7 = rectT3.right;
                    int i8 = rectT3.bottom;
                    boolean zEquals2 = accessibilityNodeInfo4.equals(accessibilityNodeInfo2);
                    if (i7 > i5 && i8 > i6) {
                        hashSet2.add(windowId2 + ":" + i5 + ":" + i6 + ":" + i7 + ":" + i8);
                        z2 |= zEquals2;
                    }
                }
            }
            return z2 && hashSet2.size() == 1;
        } finally {
            L(accessibilityNodeInfo2, listFindAccessibilityNodeInfosByText);
        }
    }

    public final boolean y(Rect rect, we0 we0Var) {
        bo boVar = new bo(this, rect, we0Var);
        RideAutoAcceptService rideAutoAcceptService = this.a;
        he0 he0Var = rideAutoAcceptService.f1;
        String str = (String) he0Var.get();
        try {
            rideAutoAcceptService.O6("rapido");
            return boVar.a();
        } finally {
            he0Var.set(str);
        }
    }

    public final boolean z(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityNodeInfo accessibilityNodeInfo2) {
        if (accessibilityNodeInfo2 == null || accessibilityNodeInfo.getWindowId() != accessibilityNodeInfo2.getWindowId() || !oo0.g0(accessibilityNodeInfo.getPackageName())) {
            return false;
        }
        Rect rectT = t(accessibilityNodeInfo);
        Rect rectT2 = t(accessibilityNodeInfo2);
        int i = this.a.getResources().getDisplayMetrics().heightPixels;
        if (i <= 0 || rectT.isEmpty() || rectT2.isEmpty() || !rectT.contains(rectT2) || rectT.height() <= rectT2.height() || rectT.height() >= i * 0.85f) {
            return false;
        }
        String strA = ak.a(accessibilityNodeInfo2.getText());
        if (strA.isEmpty()) {
            strA = ak.a(accessibilityNodeInfo2.getContentDescription());
        }
        return !strA.isEmpty() && w(accessibilityNodeInfo, accessibilityNodeInfo2, strA);
    }
}
