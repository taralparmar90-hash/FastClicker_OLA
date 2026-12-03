package x;

import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.fastclicker.RideAutoAcceptService;
import java.util.ArrayDeque;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final class m40 {
    public final RideAutoAcceptService h;
    public volatile boolean k;
    public volatile boolean l;
    public long n;
    public we0 s;
    public volatile boolean t;
    public int u;
    public volatile boolean v;
    public volatile boolean w;
    public long a = 30;
    public volatile long b = 0;
    public long c = 30;
    public String d = "";
    public final ThreadLocal e = new ThreadLocal();
    public int f = 130;
    public long g = 20;
    public volatile String i = "";
    public final AtomicBoolean j = new AtomicBoolean(false);
    public volatile String m = "";
    public volatile long o = 0;
    public pc p = null;
    public volatile String q = "";
    public volatile String r = "";

    public m40(RideAutoAcceptService rideAutoAcceptService) {
        this.h = rideAutoAcceptService;
        SharedPreferences sharedPreferences = rideAutoAcceptService.g;
        a(sharedPreferences != null ? sharedPreferences.getString("porterAcceptMode", "aggressive") : "aggressive");
    }

    public static Rect b(AccessibilityNodeInfo accessibilityNodeInfo) {
        Rect rect = new Rect();
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.getBoundsInScreen(rect);
        }
        return rect;
    }

    public static boolean c(Rect rect) {
        return !rect.isEmpty() && rect.height() >= 36 && rect.height() <= 220 && rect.width() >= rect.height() * 2;
    }

    public static Rect d(Rect rect, Rect rect2) {
        if (rect.isEmpty()) {
            return new Rect();
        }
        if (rect2 == null || rect2.isEmpty()) {
            return new Rect(rect);
        }
        int iWidth = rect2.width();
        if (iWidth < 240) {
            return new Rect(rect);
        }
        float f = iWidth;
        Rect rect3 = new Rect(Math.max(rect.left, Math.max(18, Math.round(0.035f * f)) + rect2.left), rect.top, Math.min(rect.right, Math.min(rect.right, rect2.right - Math.max(8, Math.round(f * 0.03f)))), rect.bottom);
        if (rect3.width() >= 160 && c(rect3)) {
            return rect3;
        }
        if (rect.isEmpty() || rect2.isEmpty()) {
            return new Rect();
        }
        int iWidth2 = rect2.width();
        int iMax = Math.max(56, Math.min(112, rect.height()));
        int iCenterY = rect.centerY() - (iMax / 2);
        float f2 = iWidth2;
        Rect rect4 = new Rect(Math.max(24, Math.round(0.045f * f2)) + rect2.left, iCenterY, Math.round(f2 * 0.79f) + rect2.left, iMax + iCenterY);
        return c(rect4) ? rect4 : new Rect();
    }

    public static boolean e(AccessibilityNodeInfo accessibilityNodeInfo) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(AccessibilityNodeInfo.obtain(accessibilityNodeInfo));
        int i = 0;
        boolean z = false;
        while (true) {
            if (arrayDeque.isEmpty()) {
                break;
            }
            int i2 = i + 1;
            if (i >= 40) {
                break;
            }
            AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) arrayDeque.removeFirst();
            String strL = l(accessibilityNodeInfo2);
            if (strL.equals("skip") || strL.startsWith("skip ") || strL.equals("cancel") || strL.equals("pickup") || strL.equals("drop")) {
                z = true;
            }
            for (int i3 = 0; !z && i3 < accessibilityNodeInfo2.getChildCount(); i3++) {
                AccessibilityNodeInfo child = accessibilityNodeInfo2.getChild(i3);
                if (child != null) {
                    arrayDeque.addLast(child);
                }
            }
            accessibilityNodeInfo2.recycle();
            if (z) {
                break;
            }
            i = i2;
        }
        boolean z2 = (arrayDeque.isEmpty() || z) ? z : true;
        o(arrayDeque);
        return z2;
    }

    public static AccessibilityNodeInfo i(Rect rect, Rect rect2, AccessibilityNodeInfo accessibilityNodeInfo) {
        AccessibilityNodeInfo accessibilityNodeInfoObtain = null;
        if (rect != null && !rect.isEmpty() && !rect2.isEmpty()) {
            int iHeight = rect2.top - rect2.height();
            int iHeight2 = rect2.height() + rect2.bottom;
            int iMax = Math.max(8, rect2.height() / 4) + rect2.right;
            int i = 24;
            int iMax2 = Math.max(24, rect2.height()) + rect.right;
            float fHeight = rect2.height() * 2.4f;
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(AccessibilityNodeInfo.obtain(accessibilityNodeInfo));
            long j = Long.MAX_VALUE;
            int i2 = 0;
            while (!arrayDeque.isEmpty()) {
                int i3 = i2 + 1;
                if (i2 >= 500) {
                    break;
                }
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) arrayDeque.removeFirst();
                try {
                    if (accessibilityNodeInfo2.isClickable() && accessibilityNodeInfo2.isVisibleToUser()) {
                        Rect rectB = b(accessibilityNodeInfo2);
                        boolean z = rectB.centerY() >= iHeight && rectB.centerY() <= iHeight2;
                        boolean z2 = rectB.centerX() >= iMax && rectB.centerX() <= iMax2;
                        boolean z3 = rectB.width() >= i && rectB.height() >= i && ((float) rectB.width()) <= fHeight && ((float) rectB.height()) <= fHeight;
                        if (z && z2 && z3) {
                            long jWidth = ((long) rectB.width()) * ((long) rectB.height());
                            if (jWidth < j) {
                                if (accessibilityNodeInfoObtain != null) {
                                    try {
                                        accessibilityNodeInfoObtain.recycle();
                                    } catch (Throwable unused) {
                                    }
                                }
                                accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo2);
                                j = jWidth;
                            }
                        }
                    }
                    for (int i4 = 0; i4 < accessibilityNodeInfo2.getChildCount(); i4++) {
                        AccessibilityNodeInfo child = accessibilityNodeInfo2.getChild(i4);
                        if (child != null) {
                            arrayDeque.addLast(child);
                        }
                    }
                    try {
                        accessibilityNodeInfo2.recycle();
                    } catch (Throwable unused2) {
                    }
                    i2 = i3;
                    i = 24;
                } catch (Throwable th) {
                    try {
                        accessibilityNodeInfo2.recycle();
                    } catch (Throwable unused3) {
                    }
                    throw th;
                }
            }
            o(arrayDeque);
        }
        return accessibilityNodeInfoObtain;
    }

    public static String l(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence text = accessibilityNodeInfo.getText();
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        String strA = ak.a(text);
        String strA2 = ak.a(contentDescription);
        if (strA2.isEmpty() || strA.equals(strA2) || o6.w(strA)) {
            return strA;
        }
        if (strA.isEmpty() || o6.w(strA2)) {
            return strA2;
        }
        return strA + " " + strA2;
    }

    public static void n(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityNodeInfo accessibilityNodeInfo2) {
        if (accessibilityNodeInfo != accessibilityNodeInfo2) {
            try {
                accessibilityNodeInfo.recycle();
            } catch (Throwable unused) {
            }
        }
    }

    public static void o(ArrayDeque arrayDeque) {
        while (!arrayDeque.isEmpty()) {
            try {
                ((AccessibilityNodeInfo) arrayDeque.removeFirst()).recycle();
            } catch (Throwable unused) {
            }
        }
    }

    public static AccessibilityNodeInfo q(AccessibilityNodeInfo accessibilityNodeInfo) {
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
        int i = 0;
        while (i < 10 && accessibilityNodeInfoObtain != null) {
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(AccessibilityNodeInfo.obtain(accessibilityNodeInfoObtain));
            int i2 = 0;
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            int i3 = 0;
            while (!arrayDeque.isEmpty()) {
                int i4 = i2 + 1;
                if (i2 >= 160) {
                    break;
                }
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) arrayDeque.removeFirst();
                String strL = l(accessibilityNodeInfo2);
                if (strL.contains("₹") || strL.matches(".*\\brs\\.?\\s*\\d+.*")) {
                    z = true;
                }
                if (o6.N(strL) == 1 || strL.equals("pickup") || strL.startsWith("pickup ")) {
                    z3 = true;
                }
                if (o6.N(strL) == 2 || strL.equals("drop") || strL.startsWith("drop ")) {
                    z4 = true;
                }
                if (o6.w(strL)) {
                    z2 = true;
                }
                String lowerCase = strL.trim().toLowerCase(Locale.ROOT);
                if (lowerCase.length() >= 4 && !lowerCase.contains("₹") && !lowerCase.contains("rs") && !o6.w(lowerCase) && !lowerCase.startsWith("skip") && !lowerCase.contains("branded partner") && !lowerCase.contains("benefit") && !lowerCase.equals("pickup") && !lowerCase.equals("drop") && (lowerCase.contains(" km") || ((lowerCase.contains("(") && lowerCase.contains("km)")) || lowerCase.contains(",") || lowerCase.matches(".*\\b(road|rd|nagar|puram|pura|colony|sector|lucknow|pune|vadodara|india|pradesh|karnataka)\\b.*")))) {
                    i3++;
                }
                for (int i5 = 0; i5 < accessibilityNodeInfo2.getChildCount(); i5++) {
                    AccessibilityNodeInfo child = accessibilityNodeInfo2.getChild(i5);
                    if (child != null) {
                        arrayDeque.addLast(child);
                    }
                }
                accessibilityNodeInfo2.recycle();
                i2 = i4;
            }
            o(arrayDeque);
            if (z && z2 && ((z3 && z4) || i3 >= 2)) {
                return accessibilityNodeInfoObtain;
            }
            AccessibilityNodeInfo parent = accessibilityNodeInfoObtain.getParent();
            accessibilityNodeInfoObtain.recycle();
            i++;
            accessibilityNodeInfoObtain = parent;
        }
        if (accessibilityNodeInfoObtain == null) {
            return null;
        }
        try {
            accessibilityNodeInfoObtain.recycle();
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Rect r(AccessibilityNodeInfo accessibilityNodeInfo) throws Throwable {
        Rect rectB = b(accessibilityNodeInfo);
        if (c(rectB) && (accessibilityNodeInfo.isClickable() || accessibilityNodeInfo.getChildCount() > 0)) {
            return rectB;
        }
        AccessibilityNodeInfo accessibilityNodeInfo2 = null;
        rect = null;
        Rect rect = null;
        try {
            AccessibilityNodeInfo parent = accessibilityNodeInfo.getParent();
            int i = 0;
            while (i < 8 && parent != null) {
                try {
                    Rect rectB2 = b(parent);
                    if (parent.isVisibleToUser() && c(rectB2) && rectB2.height() > rectB.height() && rectB2.contains(rectB) && !e(parent)) {
                        rect = new Rect(rectB2);
                        break;
                    }
                    AccessibilityNodeInfo parent2 = parent.getParent();
                    parent.recycle();
                    i++;
                    parent = parent2;
                } catch (Throwable th) {
                    th = th;
                    accessibilityNodeInfo2 = parent;
                    if (accessibilityNodeInfo2 != null) {
                        try {
                            accessibilityNodeInfo2.recycle();
                        } catch (Throwable unused) {
                        }
                    }
                    throw th;
                }
            }
            if (parent != null) {
                try {
                    parent.recycle();
                } catch (Throwable unused2) {
                }
            }
            if (rect != null) {
                return rect;
            }
            return (accessibilityNodeInfo.isClickable() && c(rectB)) ? rectB : new Rect();
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static Rect w(Rect rect, AccessibilityNodeInfo accessibilityNodeInfo) {
        Rect rectB = b(accessibilityNodeInfo);
        if (rect == null || rect.isEmpty() || rectB.isEmpty()) {
            return new Rect();
        }
        if (rectB.centerY() <= rect.top || rectB.centerY() >= rect.bottom) {
            return new Rect();
        }
        int iWidth = rect.width();
        int iHeight = rect.height();
        if (iWidth < 240 || iHeight < 220) {
            return new Rect();
        }
        int iMax = Math.max(56, Math.min(104, Math.max(rectB.height() * 3, iHeight / 7)));
        int iMin = Math.min(rect.bottom - Math.max(12, iHeight / 35), Math.max((iHeight / 2) + rect.top, rectB.centerY() - (iMax / 2)) + iMax);
        Rect rect2 = new Rect(rect.left + Math.max(24, Math.min(52, iWidth / 18)), iMin - iMax, Math.round(iWidth * 0.79f) + rect.left, iMin);
        return c(rect2) ? rect2 : new Rect();
    }

    public static boolean y(Rect rect, Rect rect2, AccessibilityNodeInfo accessibilityNodeInfo) {
        if (rect.isEmpty() || rect2 == null || rect2.isEmpty() || !accessibilityNodeInfo.isVisibleToUser() || !c(rect)) {
            return false;
        }
        Rect rectB = b(accessibilityNodeInfo);
        if (!rectB.isEmpty() && rect.contains(rectB.centerX(), rectB.centerY())) {
            if (rect.centerY() >= Math.round(rect2.height() * 0.45f) + rect2.top && rect.left >= rect2.left && rect.right <= rect2.right && rect.top >= rect2.top && rect.bottom <= rect2.bottom) {
                return true;
            }
        }
        return false;
    }

    public final void a(String str) {
        long j;
        if (str == null) {
            str = "aggressive";
        }
        if (str.equals(this.d)) {
            return;
        }
        this.d = str;
        if (str.equals("safe")) {
            this.a = 60L;
            this.c = 60L;
            this.f = 300;
            j = 280;
        } else {
            str.equals("aggressive");
            j = 180;
            this.a = 4L;
            this.c = 4L;
            this.f = 180;
        }
        this.g = j;
    }

    /* JADX WARN: Code duplicated, block: B:129:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:131:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:132:0x02af  */
    public final boolean f(Rect rect, final String str, AccessibilityNodeInfo accessibilityNodeInfo, final we0 we0Var, boolean z) {
        Rect rect2;
        int iCenterX;
        int iCenterY;
        long j;
        boolean zG;
        boolean z2 = false;
        if (!this.h.D0() || !str.equals(this.i) || !this.j.compareAndSet(false, true)) {
            return false;
        }
        this.m = str;
        int[] iArrR0 = oo0.R0(rect.left, rect.top, rect.right, rect.bottom);
        if (iArrR0 == null) {
            p(str);
            return false;
        }
        int i = iArrR0[0];
        int i2 = iArrR0[1];
        final int i3 = iArrR0[2];
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
        try {
            Rect rect3 = new Rect(rect.left - 4, rect.top - 4, rect.right + 4, rect.bottom + 4);
            int i4 = 0;
            while (i4 < 8 && accessibilityNodeInfoObtain != null) {
                if (rect3.contains(b(accessibilityNodeInfoObtain)) || b(accessibilityNodeInfoObtain).contains(rect)) {
                    if (b(accessibilityNodeInfoObtain).height() >= rect.height() - 4) {
                        break;
                    }
                }
                AccessibilityNodeInfo parent = accessibilityNodeInfoObtain.getParent();
                accessibilityNodeInfoObtain.recycle();
                i4++;
                accessibilityNodeInfoObtain = parent;
            }
            if (accessibilityNodeInfoObtain == null || !b(accessibilityNodeInfoObtain).contains(rect3.left + 4, rect3.top + 4)) {
                if (accessibilityNodeInfoObtain != null) {
                    accessibilityNodeInfoObtain.recycle();
                }
                rect2 = null;
            } else {
                ArrayDeque arrayDeque = new ArrayDeque();
                arrayDeque.add(AccessibilityNodeInfo.obtain(accessibilityNodeInfoObtain));
                int i5 = 0;
                rect2 = null;
                while (!arrayDeque.isEmpty()) {
                    int i6 = i5 + 1;
                    if (i5 >= 64) {
                        break;
                    }
                    AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) arrayDeque.removeFirst();
                    Rect rectB = b(accessibilityNodeInfo2);
                    if (accessibilityNodeInfo2.isVisibleToUser() && rect.contains(rectB) && rectB.width() >= 24 && rectB.height() >= 24 && rectB.width() <= rect.height() * 1.2f && rectB.height() <= rect.height() && rectB.width() >= rectB.height() * 0.7f && rectB.width() <= rectB.height() * 1.3f && rectB.centerX() < rect.left + (rect.width() / 3) && Math.abs(rectB.centerY() - rect.centerY()) <= rect.height() / 4 && (rect2 == null || rectB.width() * rectB.height() > rect2.width() * rect2.height())) {
                        rect2 = rectB;
                    }
                    for (int i7 = 0; i7 < accessibilityNodeInfo2.getChildCount(); i7++) {
                        AccessibilityNodeInfo child = accessibilityNodeInfo2.getChild(i7);
                        if (child != null) {
                            arrayDeque.addLast(child);
                        }
                    }
                    accessibilityNodeInfo2.recycle();
                    i5 = i6;
                }
                o(arrayDeque);
                accessibilityNodeInfoObtain.recycle();
            }
            if (rect2 != null) {
                iCenterX = rect2.centerX();
                iCenterY = rect2.centerY();
            } else {
                iCenterX = i;
                iCenterY = i2;
            }
            int iMax = Math.max(110, this.f);
            rect.toString();
            if (z) {
                this.u = 0;
                this.t = false;
            }
            int i8 = this.u;
            this.u = i8 + 1;
            if (!this.k) {
                this.h.getClass();
                if (y10.j()) {
                    z2 = true;
                }
            }
            if (!this.t && (i8 == 0 || !z2)) {
                ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
                final int i9 = iCenterX;
                final int i10 = iCenterY;
                boolean zR0 = this.h.R0(iCenterX, iCenterY, i3, iCenterY, (i8 != 0 || "safe".equals(this.d)) ? ((long) threadLocalRandomCurrent.nextInt(61)) + 300 : ((long) threadLocalRandomCurrent.nextInt(36)) + 90, new Consumer() { // from class: x.g40
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        m40 m40Var = this.a;
                        String str2 = str;
                        we0 we0Var2 = we0Var;
                        int i11 = i9;
                        int i12 = i10;
                        int i13 = i3;
                        Boolean bool = (Boolean) obj;
                        if (!str2.equals(m40Var.i)) {
                            m40Var.p(str2);
                            return;
                        }
                        m40Var.t = !bool.booleanValue();
                        if (!bool.booleanValue()) {
                            m40Var.h.S0(new l40(m40Var, str2, we0Var2, i11, i12, i13, 0), 0L);
                        } else {
                            m40Var.p(str2);
                            m40Var.v(we0Var2, str2, "gesture_completed");
                        }
                    }
                });
                if (!zR0) {
                    this.t = true;
                    zR0 = t(iCenterX, iCenterY, i3, we0Var, str);
                    if (!zR0) {
                        p(str);
                    }
                }
                return zR0;
            }
            if (this.k) {
                if (this.k) {
                    j = 300;
                } else {
                    j = this.g;
                }
                zG = g(iCenterX, iCenterY, i3, j, we0Var, str);
            } else {
                this.h.getClass();
                if (y10.j()) {
                    AccessibilityNodeInfo accessibilityNodeInfoObtain2 = z ? AccessibilityNodeInfo.obtain(accessibilityNodeInfo) : null;
                    final long jUptimeMillis = SystemClock.uptimeMillis();
                    final Rect rectB2 = accessibilityNodeInfoObtain2 == null ? null : b(accessibilityNodeInfoObtain2);
                    final int windowId = accessibilityNodeInfoObtain2 == null ? -1 : accessibilityNodeInfoObtain2.getWindowId();
                    final String strL = accessibilityNodeInfoObtain2 == null ? "" : l(accessibilityNodeInfoObtain2);
                    final AccessibilityNodeInfo accessibilityNodeInfo3 = accessibilityNodeInfoObtain2;
                    final int i11 = iCenterX;
                    final int i12 = iCenterY;
                    final int i13 = iCenterX;
                    final int i14 = iCenterY;
                    zG = y10.M(iCenterX, iCenterY, i3, iCenterY, iMax, new u10() { // from class: x.h40
                        @Override // x.u10
                        public final boolean a() {
                            m40 m40Var = this.a;
                            AccessibilityNodeInfo accessibilityNodeInfo4 = accessibilityNodeInfo3;
                            long j2 = jUptimeMillis;
                            String str2 = str;
                            we0 we0Var2 = we0Var;
                            int i15 = i11;
                            int i16 = i12;
                            int i17 = i3;
                            int i18 = windowId;
                            Rect rect4 = rectB2;
                            String str3 = strL;
                            if (accessibilityNodeInfo4 != null) {
                                m40Var.getClass();
                                if (oo0.K(0, j2, SystemClock.uptimeMillis())) {
                                    if (!m40Var.l || !m40Var.h.D0() || !str2.equals(m40Var.i)) {
                                        return false;
                                    }
                                    try {
                                        return accessibilityNodeInfo4.refresh() && accessibilityNodeInfo4.isVisibleToUser() && accessibilityNodeInfo4.isEnabled() && accessibilityNodeInfo4.getWindowId() == i18 && rect4.equals(m40.b(accessibilityNodeInfo4)) && str3.equals(m40.l(accessibilityNodeInfo4));
                                    } catch (Throwable unused) {
                                        return false;
                                    }
                                }
                            }
                            return m40Var.m(i15, i16, i17, we0Var2, str2);
                        }
                    }, new x10() { // from class: x.i40
                        @Override // x.x10
                        public final void b(boolean z3) {
                            m40 m40Var = this.f;
                            AccessibilityNodeInfo accessibilityNodeInfo4 = accessibilityNodeInfo3;
                            String str2 = str;
                            we0 we0Var2 = we0Var;
                            int i15 = i13;
                            int i16 = i14;
                            int i17 = i3;
                            m40Var.getClass();
                            if (accessibilityNodeInfo4 != null) {
                                try {
                                    accessibilityNodeInfo4.recycle();
                                } catch (Throwable unused) {
                                }
                            }
                            if (!str2.equals(m40Var.i)) {
                                m40Var.p(str2);
                                return;
                            }
                            m40Var.k = !z3;
                            if (!z3) {
                                m40Var.h.S0(new l40(m40Var, str2, we0Var2, i15, i16, i17, 1), 0L);
                            } else {
                                m40Var.p(str2);
                                m40Var.v(we0Var2, str2, "shizuku_exit_ok");
                            }
                        }
                    });
                    if (!zG) {
                        if (accessibilityNodeInfoObtain2 != null) {
                            try {
                                accessibilityNodeInfoObtain2.recycle();
                            } catch (Throwable unused) {
                            }
                        }
                        j = this.g;
                    }
                } else if (this.k) {
                    j = 300;
                } else {
                    j = this.g;
                }
                zG = g(iCenterX, iCenterY, i3, j, we0Var, str);
            }
            if (!zG) {
                p(str);
            }
            return zG;
        } catch (Throwable th) {
            if (accessibilityNodeInfoObtain != null) {
                accessibilityNodeInfoObtain.recycle();
            }
            throw th;
        }
    }

    public final boolean g(int i, int i2, int i3, long j, we0 we0Var, String str) {
        int i4 = 0;
        if (!str.equals(this.i) || !this.h.D0()) {
            p(str);
            return false;
        }
        try {
            boolean zR0 = this.h.R0(i, i2, i3, i2, j, new j40(this, str, we0Var, i4));
            if (!zR0) {
                p(str);
            }
            return zR0;
        } catch (RuntimeException unused) {
            p(str);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:129:0x00c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0090 A[Catch: all -> 0x0088, TryCatch #6 {all -> 0x0088, blocks: (B:14:0x005c, B:18:0x0066, B:20:0x006a, B:22:0x0070, B:27:0x0085, B:32:0x0090, B:37:0x009d, B:43:0x00af, B:87:0x0148, B:89:0x014e, B:91:0x0154, B:46:0x00b7, B:49:0x00bf, B:50:0x00c3, B:84:0x0143, B:52:0x00c9, B:54:0x00cf, B:59:0x00da, B:63:0x00f6, B:65:0x00fc, B:67:0x0102, B:72:0x010f), top: B:139:0x005c, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0099  */
    /* JADX WARN: Code duplicated, block: B:37:0x009d A[Catch: all -> 0x0088, TryCatch #6 {all -> 0x0088, blocks: (B:14:0x005c, B:18:0x0066, B:20:0x006a, B:22:0x0070, B:27:0x0085, B:32:0x0090, B:37:0x009d, B:43:0x00af, B:87:0x0148, B:89:0x014e, B:91:0x0154, B:46:0x00b7, B:49:0x00bf, B:50:0x00c3, B:84:0x0143, B:52:0x00c9, B:54:0x00cf, B:59:0x00da, B:63:0x00f6, B:65:0x00fc, B:67:0x0102, B:72:0x010f), top: B:139:0x005c, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ad A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b7 A[Catch: all -> 0x0088, TryCatch #6 {all -> 0x0088, blocks: (B:14:0x005c, B:18:0x0066, B:20:0x006a, B:22:0x0070, B:27:0x0085, B:32:0x0090, B:37:0x009d, B:43:0x00af, B:87:0x0148, B:89:0x014e, B:91:0x0154, B:46:0x00b7, B:49:0x00bf, B:50:0x00c3, B:84:0x0143, B:52:0x00c9, B:54:0x00cf, B:59:0x00da, B:63:0x00f6, B:65:0x00fc, B:67:0x0102, B:72:0x010f), top: B:139:0x005c, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00bf A[Catch: all -> 0x0088, TryCatch #6 {all -> 0x0088, blocks: (B:14:0x005c, B:18:0x0066, B:20:0x006a, B:22:0x0070, B:27:0x0085, B:32:0x0090, B:37:0x009d, B:43:0x00af, B:87:0x0148, B:89:0x014e, B:91:0x0154, B:46:0x00b7, B:49:0x00bf, B:50:0x00c3, B:84:0x0143, B:52:0x00c9, B:54:0x00cf, B:59:0x00da, B:63:0x00f6, B:65:0x00fc, B:67:0x0102, B:72:0x010f), top: B:139:0x005c, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00cf A[Catch: all -> 0x00f2, TRY_LEAVE, TryCatch #1 {all -> 0x00f2, blocks: (B:52:0x00c9, B:54:0x00cf, B:59:0x00da, B:63:0x00f6, B:65:0x00fc, B:67:0x0102, B:72:0x010f), top: B:129:0x00c9, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fc A[Catch: all -> 0x00f2, TryCatch #1 {all -> 0x00f2, blocks: (B:52:0x00c9, B:54:0x00cf, B:59:0x00da, B:63:0x00f6, B:65:0x00fc, B:67:0x0102, B:72:0x010f), top: B:129:0x00c9, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x012d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0132  */
    /* JADX WARN: Code duplicated, block: B:78:0x0136 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x0144 A[PHI: r13
  0x0144: PHI (r13v5 android.view.accessibility.AccessibilityNodeInfo) = 
  (r13v1 android.view.accessibility.AccessibilityNodeInfo)
  (r13v2 android.view.accessibility.AccessibilityNodeInfo)
  (r13v1 android.view.accessibility.AccessibilityNodeInfo)
 binds: [B:47:0x00bb, B:51:0x00c7, B:45:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:89:0x014e A[Catch: all -> 0x0088, TryCatch #6 {all -> 0x0088, blocks: (B:14:0x005c, B:18:0x0066, B:20:0x006a, B:22:0x0070, B:27:0x0085, B:32:0x0090, B:37:0x009d, B:43:0x00af, B:87:0x0148, B:89:0x014e, B:91:0x0154, B:46:0x00b7, B:49:0x00bf, B:50:0x00c3, B:84:0x0143, B:52:0x00c9, B:54:0x00cf, B:59:0x00da, B:63:0x00f6, B:65:0x00fc, B:67:0x0102, B:72:0x010f), top: B:139:0x005c, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0154 A[Catch: all -> 0x0088, TRY_LEAVE, TryCatch #6 {all -> 0x0088, blocks: (B:14:0x005c, B:18:0x0066, B:20:0x006a, B:22:0x0070, B:27:0x0085, B:32:0x0090, B:37:0x009d, B:43:0x00af, B:87:0x0148, B:89:0x014e, B:91:0x0154, B:46:0x00b7, B:49:0x00bf, B:50:0x00c3, B:84:0x0143, B:52:0x00c9, B:54:0x00cf, B:59:0x00da, B:63:0x00f6, B:65:0x00fc, B:67:0x0102, B:72:0x010f), top: B:139:0x005c, inners: #1 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r21v8 */
    public final AccessibilityNodeInfo h(AccessibilityNodeInfo accessibilityNodeInfo, boolean[] zArr) {
        boolean z;
        Rect rect;
        boolean z2;
        int i;
        ?? W;
        int i2;
        AccessibilityNodeInfo accessibilityNodeInfoQ;
        we0 we0VarQ0;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        int i3;
        AccessibilityNodeInfo child;
        RideAutoAcceptService rideAutoAcceptService = this.h;
        String strG1 = rideAutoAcceptService.g1();
        SharedPreferences sharedPreferences = rideAutoAcceptService.getSharedPreferences("capture_routes", 0);
        String strQ = th0.q("smartLogic.porter.sliderLabel.", strG1);
        boolean z3 = !strG1.isEmpty() && sharedPreferences.getBoolean(strQ, false);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(AccessibilityNodeInfo.obtain(accessibilityNodeInfo));
        ThreadLocal threadLocal = this.e;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = null;
        threadLocal.set(null);
        int i4 = 0;
        ?? r21 = z3;
        AccessibilityNodeInfo accessibilityNodeInfoObtain2 = null;
        Rect rect2 = null;
        we0 we0Var = null;
        Rect rect3 = null;
        we0 we0Var2 = null;
        float f = -1.0f;
        float f2 = -1.0f;
        AccessibilityNodeInfo accessibilityNodeInfoObtain3 = null;
        while (!arrayDeque.isEmpty()) {
            int i5 = i4 + 1;
            if (i4 >= 500) {
                break;
            }
            AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) arrayDeque.removeFirst();
            try {
                String strL = l(accessibilityNodeInfo3);
                try {
                    if (zArr == null || zArr[0]) {
                        rect = rect2;
                    } else {
                        if (o6.w(strL)) {
                            rect = rect2;
                        } else {
                            rect = rect2;
                            if (va0.l0("porter", "overlay", strL)) {
                            }
                            if (z3 || !o6.w(strL)) {
                                W = i;
                            } else {
                                W = z2;
                            }
                            if (W == 0 || !va0.L("porter", accessibilityNodeInfo3.getViewIdResourceName())) {
                                i2 = i;
                            } else {
                                i2 = 1;
                            }
                            if (!z3 && i2 == 0) {
                                W = o6.w(strL);
                            }
                            if ((i2 == 0 || W != 0) && accessibilityNodeInfo3.isVisibleToUser()) {
                                if (accessibilityNodeInfoObtain2 == null) {
                                    accessibilityNodeInfoObtain2 = AccessibilityNodeInfo.obtain(accessibilityNodeInfo3);
                                }
                                accessibilityNodeInfoQ = q(accessibilityNodeInfo3);
                                if (accessibilityNodeInfoQ != null) {
                                    try {
                                        we0VarQ0 = rideAutoAcceptService.Q0(accessibilityNodeInfoQ);
                                        if (we0VarQ0 != null) {
                                            if (we0VarQ0.f > f) {
                                                if (accessibilityNodeInfoObtain != null) {
                                                    try {
                                                        accessibilityNodeInfoObtain.recycle();
                                                    } catch (Throwable unused) {
                                                    }
                                                }
                                                accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo3);
                                                f = we0VarQ0.f;
                                                rect2 = new Rect(b(accessibilityNodeInfoQ));
                                                we0Var = we0VarQ0;
                                            } else {
                                                rect2 = rect;
                                            }
                                            if (rideAutoAcceptService.z1(we0VarQ0) || !rideAutoAcceptService.t4(we0VarQ0)) {
                                                accessibilityNodeInfo2 = accessibilityNodeInfoObtain;
                                            } else {
                                                accessibilityNodeInfo2 = accessibilityNodeInfoObtain;
                                                if (we0VarQ0.f > f2) {
                                                    if (accessibilityNodeInfoObtain3 != null) {
                                                        try {
                                                            accessibilityNodeInfoObtain3.recycle();
                                                        } catch (Throwable unused2) {
                                                        }
                                                    }
                                                    accessibilityNodeInfoObtain3 = AccessibilityNodeInfo.obtain(accessibilityNodeInfo3);
                                                    f2 = we0VarQ0.f;
                                                    r21 = W;
                                                    accessibilityNodeInfoObtain = accessibilityNodeInfo2;
                                                    we0Var2 = we0VarQ0;
                                                    rect3 = new Rect(b(accessibilityNodeInfoQ));
                                                }
                                            }
                                            accessibilityNodeInfoObtain = accessibilityNodeInfo2;
                                            r21 = r21;
                                        } else {
                                            rect2 = rect;
                                            r21 = r21;
                                        }
                                        if (accessibilityNodeInfoQ != accessibilityNodeInfo3 && accessibilityNodeInfoQ != accessibilityNodeInfo) {
                                            try {
                                                accessibilityNodeInfoQ.recycle();
                                            } catch (Throwable unused3) {
                                            }
                                        }
                                    } catch (Throwable th) {
                                        if (accessibilityNodeInfoQ != accessibilityNodeInfo3 && accessibilityNodeInfoQ != accessibilityNodeInfo) {
                                            try {
                                                accessibilityNodeInfoQ.recycle();
                                            } catch (Throwable unused4) {
                                            }
                                        }
                                        throw th;
                                    }
                                } else {
                                    rect2 = rect;
                                }
                            } else {
                                rect2 = rect;
                            }
                            for (i3 = i; i3 < accessibilityNodeInfo3.getChildCount(); i3++) {
                                child = accessibilityNodeInfo3.getChild(i3);
                                if (child != null) {
                                    arrayDeque.addLast(child);
                                }
                            }
                            accessibilityNodeInfo3.recycle();
                            i4 = i5;
                            r21 = r21;
                        }
                        z2 = true;
                        i = 0;
                        zArr[0] = true;
                        if (z3) {
                            W = i;
                        } else {
                            W = i;
                        }
                        if (W == 0) {
                            i2 = i;
                        } else {
                            i2 = i;
                        }
                        if (!z3) {
                            W = o6.w(strL);
                        }
                        if (i2 == 0) {
                            if (accessibilityNodeInfoObtain2 == null) {
                                accessibilityNodeInfoObtain2 = AccessibilityNodeInfo.obtain(accessibilityNodeInfo3);
                            }
                            accessibilityNodeInfoQ = q(accessibilityNodeInfo3);
                            if (accessibilityNodeInfoQ != null) {
                                we0VarQ0 = rideAutoAcceptService.Q0(accessibilityNodeInfoQ);
                                if (we0VarQ0 != null) {
                                    if (we0VarQ0.f > f) {
                                        if (accessibilityNodeInfoObtain != null) {
                                            accessibilityNodeInfoObtain.recycle();
                                        }
                                        accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo3);
                                        f = we0VarQ0.f;
                                        rect2 = new Rect(b(accessibilityNodeInfoQ));
                                        we0Var = we0VarQ0;
                                    } else {
                                        rect2 = rect;
                                    }
                                    if (rideAutoAcceptService.z1(we0VarQ0)) {
                                        accessibilityNodeInfo2 = accessibilityNodeInfoObtain;
                                        accessibilityNodeInfoObtain = accessibilityNodeInfo2;
                                        r21 = r21;
                                    } else {
                                        accessibilityNodeInfo2 = accessibilityNodeInfoObtain;
                                        accessibilityNodeInfoObtain = accessibilityNodeInfo2;
                                        r21 = r21;
                                    }
                                } else {
                                    rect2 = rect;
                                    r21 = r21;
                                }
                                if (accessibilityNodeInfoQ != accessibilityNodeInfo3) {
                                    accessibilityNodeInfoQ.recycle();
                                }
                            } else {
                                rect2 = rect;
                            }
                        } else {
                            if (accessibilityNodeInfoObtain2 == null) {
                                accessibilityNodeInfoObtain2 = AccessibilityNodeInfo.obtain(accessibilityNodeInfo3);
                            }
                            accessibilityNodeInfoQ = q(accessibilityNodeInfo3);
                            if (accessibilityNodeInfoQ != null) {
                                we0VarQ0 = rideAutoAcceptService.Q0(accessibilityNodeInfoQ);
                                if (we0VarQ0 != null) {
                                    if (we0VarQ0.f > f) {
                                        if (accessibilityNodeInfoObtain != null) {
                                            accessibilityNodeInfoObtain.recycle();
                                        }
                                        accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo3);
                                        f = we0VarQ0.f;
                                        rect2 = new Rect(b(accessibilityNodeInfoQ));
                                        we0Var = we0VarQ0;
                                    } else {
                                        rect2 = rect;
                                    }
                                    if (rideAutoAcceptService.z1(we0VarQ0)) {
                                        accessibilityNodeInfo2 = accessibilityNodeInfoObtain;
                                        accessibilityNodeInfoObtain = accessibilityNodeInfo2;
                                        r21 = r21;
                                    } else {
                                        accessibilityNodeInfo2 = accessibilityNodeInfoObtain;
                                        accessibilityNodeInfoObtain = accessibilityNodeInfo2;
                                        r21 = r21;
                                    }
                                } else {
                                    rect2 = rect;
                                    r21 = r21;
                                }
                                if (accessibilityNodeInfoQ != accessibilityNodeInfo3) {
                                    accessibilityNodeInfoQ.recycle();
                                }
                            } else {
                                rect2 = rect;
                            }
                        }
                        while (i3 < accessibilityNodeInfo3.getChildCount()) {
                            child = accessibilityNodeInfo3.getChild(i3);
                            if (child != null) {
                                arrayDeque.addLast(child);
                            }
                        }
                        accessibilityNodeInfo3.recycle();
                        i4 = i5;
                        r21 = r21;
                    }
                    accessibilityNodeInfo3.recycle();
                } catch (Throwable unused5) {
                }
                z2 = true;
                i = 0;
                if (z3) {
                    W = i;
                } else {
                    W = i;
                }
                if (W == 0) {
                    i2 = i;
                } else {
                    i2 = i;
                }
                if (!z3) {
                    W = o6.w(strL);
                }
                if (i2 == 0) {
                    if (accessibilityNodeInfoObtain2 == null) {
                        accessibilityNodeInfoObtain2 = AccessibilityNodeInfo.obtain(accessibilityNodeInfo3);
                    }
                    accessibilityNodeInfoQ = q(accessibilityNodeInfo3);
                    if (accessibilityNodeInfoQ != null) {
                        we0VarQ0 = rideAutoAcceptService.Q0(accessibilityNodeInfoQ);
                        if (we0VarQ0 != null) {
                            if (we0VarQ0.f > f) {
                                if (accessibilityNodeInfoObtain != null) {
                                    accessibilityNodeInfoObtain.recycle();
                                }
                                accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo3);
                                f = we0VarQ0.f;
                                rect2 = new Rect(b(accessibilityNodeInfoQ));
                                we0Var = we0VarQ0;
                            } else {
                                rect2 = rect;
                            }
                            if (rideAutoAcceptService.z1(we0VarQ0)) {
                                accessibilityNodeInfo2 = accessibilityNodeInfoObtain;
                                accessibilityNodeInfoObtain = accessibilityNodeInfo2;
                                r21 = r21;
                            } else {
                                accessibilityNodeInfo2 = accessibilityNodeInfoObtain;
                                accessibilityNodeInfoObtain = accessibilityNodeInfo2;
                                r21 = r21;
                            }
                        } else {
                            rect2 = rect;
                            r21 = r21;
                        }
                        if (accessibilityNodeInfoQ != accessibilityNodeInfo3) {
                            accessibilityNodeInfoQ.recycle();
                        }
                    } else {
                        rect2 = rect;
                    }
                } else {
                    if (accessibilityNodeInfoObtain2 == null) {
                        accessibilityNodeInfoObtain2 = AccessibilityNodeInfo.obtain(accessibilityNodeInfo3);
                    }
                    accessibilityNodeInfoQ = q(accessibilityNodeInfo3);
                    if (accessibilityNodeInfoQ != null) {
                        we0VarQ0 = rideAutoAcceptService.Q0(accessibilityNodeInfoQ);
                        if (we0VarQ0 != null) {
                            if (we0VarQ0.f > f) {
                                if (accessibilityNodeInfoObtain != null) {
                                    accessibilityNodeInfoObtain.recycle();
                                }
                                accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo3);
                                f = we0VarQ0.f;
                                rect2 = new Rect(b(accessibilityNodeInfoQ));
                                we0Var = we0VarQ0;
                            } else {
                                rect2 = rect;
                            }
                            if (rideAutoAcceptService.z1(we0VarQ0)) {
                                accessibilityNodeInfo2 = accessibilityNodeInfoObtain;
                                accessibilityNodeInfoObtain = accessibilityNodeInfo2;
                                r21 = r21;
                            } else {
                                accessibilityNodeInfo2 = accessibilityNodeInfoObtain;
                                accessibilityNodeInfoObtain = accessibilityNodeInfo2;
                                r21 = r21;
                            }
                        } else {
                            rect2 = rect;
                            r21 = r21;
                        }
                        if (accessibilityNodeInfoQ != accessibilityNodeInfo3) {
                            accessibilityNodeInfoQ.recycle();
                        }
                    } else {
                        rect2 = rect;
                    }
                }
                while (i3 < accessibilityNodeInfo3.getChildCount()) {
                    child = accessibilityNodeInfo3.getChild(i3);
                    if (child != null) {
                        arrayDeque.addLast(child);
                    }
                }
                i4 = i5;
                r21 = r21;
            } catch (Throwable th2) {
                try {
                    accessibilityNodeInfo3.recycle();
                } catch (Throwable unused6) {
                }
                throw th2;
            }
        }
        Rect rect4 = rect2;
        o(arrayDeque);
        if (accessibilityNodeInfoObtain3 == null) {
            if (accessibilityNodeInfoObtain == null) {
                return accessibilityNodeInfoObtain2;
            }
            if (accessibilityNodeInfoObtain2 != null) {
                try {
                    accessibilityNodeInfoObtain2.recycle();
                } catch (Throwable unused7) {
                }
            }
            threadLocal.set(new Object[]{we0Var, rect4});
            return accessibilityNodeInfoObtain;
        }
        if (!strG1.isEmpty() && (z = r21 == true ? 1 : 0) != z3 && strG1.equals(rideAutoAcceptService.g1())) {
            th0.k(sharedPreferences, strQ, z);
        }
        if (accessibilityNodeInfoObtain != null) {
            try {
                accessibilityNodeInfoObtain.recycle();
            } catch (Throwable unused8) {
            }
        }
        if (accessibilityNodeInfoObtain2 != null) {
            try {
                accessibilityNodeInfoObtain2.recycle();
            } catch (Throwable unused9) {
            }
        }
        threadLocal.set(new Object[]{we0Var2, rect3, Boolean.TRUE});
        return accessibilityNodeInfoObtain3;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0054 A[EXC_TOP_SPLITTER, PHI: r0
  0x0054: PHI (r0v5 android.view.accessibility.AccessibilityNodeInfo) = (r0v4 android.view.accessibility.AccessibilityNodeInfo), (r0v6 android.view.accessibility.AccessibilityNodeInfo) binds: [B:33:0x005e, B:27:0x0052] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public final void j(AccessibilityEvent accessibilityEvent) {
        CharSequence packageName;
        if (this.h.D0()) {
            AccessibilityNodeInfo source = null;
            try {
                source = accessibilityEvent.getSource();
                if (source != null && (packageName = source.getPackageName()) != null && "com.theporter.android.driverapp".contentEquals(packageName) && (accessibilityEvent.getWindowId() < 0 || accessibilityEvent.getWindowId() == source.getWindowId())) {
                    if ((o6.w(l(source)) || va0.L("porter", source.getViewIdResourceName())) && x(source, false)) {
                        try {
                            source.recycle();
                            return;
                        } catch (Throwable unused) {
                            return;
                        }
                    }
                }
                if (source != null) {
                    try {
                        source.recycle();
                    } catch (Throwable unused2) {
                    }
                }
            } catch (RuntimeException unused3) {
                if (source != null) {
                    source.recycle();
                }
            } catch (Throwable th) {
                if (source != null) {
                    try {
                        source.recycle();
                    } catch (Throwable unused4) {
                    }
                }
                throw th;
            }
            s();
        }
    }

    public final boolean k(AccessibilityNodeInfo accessibilityNodeInfo) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(AccessibilityNodeInfo.obtain(accessibilityNodeInfo));
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        while (!arrayDeque.isEmpty()) {
            int i2 = i + 1;
            if (i >= 500) {
                break;
            }
            AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) arrayDeque.removeFirst();
            String strL = l(accessibilityNodeInfo2);
            if (o6.w(strL) && accessibilityNodeInfo2.isVisibleToUser()) {
                z4 = true;
            }
            if (va0.B(strL, "porter") || va0.l0("porter", "confirmed", strL) || (accessibilityNodeInfo2.isVisibleToUser() && va0.B(strL, "porter"))) {
                z = true;
            }
            try {
                String viewIdResourceName = accessibilityNodeInfo2.getViewIdResourceName();
                if (viewIdResourceName != null) {
                    String lowerCase = viewIdResourceName.substring(viewIdResourceName.lastIndexOf(47) + 1).toLowerCase(Locale.ROOT);
                    if (lowerCase.startsWith("txt_missed_order") || lowerCase.startsWith("ic_missed_order")) {
                        z3 = true;
                    } else if (lowerCase.equals("card_accept_order_loader")) {
                        z2 = true;
                    }
                }
            } catch (Throwable unused) {
            }
            if (accessibilityNodeInfo2.isVisibleToUser()) {
                String lowerCase2 = strL.toLowerCase(Locale.ROOT);
                if (lowerCase2.matches("(?s).*\\byou\\s+missed\\s+this\\s+order\\b.*") || lowerCase2.matches("(?s).*\\blate\\s+in\\s+accepting\\s+the\\s+order\\b.*") || lowerCase2.matches("(?s).*\\bplease\\s+accept\\s+the\\s+order\\b.*")) {
                    z3 = true;
                }
            }
            for (int i3 = 0; i3 < accessibilityNodeInfo2.getChildCount(); i3++) {
                AccessibilityNodeInfo child = accessibilityNodeInfo2.getChild(i3);
                if (child != null) {
                    arrayDeque.addLast(child);
                }
            }
            accessibilityNodeInfo2.recycle();
            i = i2;
        }
        o(arrayDeque);
        this.v = z2;
        this.w = z3 && !z;
        return z && !z4;
    }

    public final boolean m(int i, int i2, int i3, we0 we0Var, String str) throws Throwable {
        AccessibilityNodeInfo accessibilityNodeInfoK0;
        AccessibilityNodeInfo accessibilityNodeInfoH;
        boolean z = false;
        if (!this.l || !this.h.D0() || !str.equals(this.i) || (accessibilityNodeInfoK0 = this.h.K0("com.theporter.android.driverapp")) == null) {
            return false;
        }
        AccessibilityNodeInfo accessibilityNodeInfo = null;
        try {
            this.h.O6("porter");
            accessibilityNodeInfoH = h(accessibilityNodeInfoK0, null);
            try {
                this.e.set(null);
                if (accessibilityNodeInfoH != null && accessibilityNodeInfoH.isVisibleToUser()) {
                    AccessibilityNodeInfo accessibilityNodeInfoQ = q(accessibilityNodeInfoH);
                    if (accessibilityNodeInfoQ == null) {
                        if (accessibilityNodeInfoQ != null && accessibilityNodeInfoQ != accessibilityNodeInfoH && accessibilityNodeInfoQ != accessibilityNodeInfoK0) {
                            try {
                                accessibilityNodeInfoQ.recycle();
                            } catch (Throwable unused) {
                            }
                        }
                        if (accessibilityNodeInfoH != accessibilityNodeInfoK0) {
                            try {
                                accessibilityNodeInfoH.recycle();
                            } catch (Throwable unused2) {
                            }
                        }
                        accessibilityNodeInfoK0.recycle();
                        return false;
                    }
                    Rect rectB = b(accessibilityNodeInfoQ);
                    Rect rectR = r(accessibilityNodeInfoH);
                    if (rectR.isEmpty() || rectR.width() < 160 || rectR.height() < 36) {
                        rectR = w(rectB, accessibilityNodeInfoH);
                        AccessibilityNodeInfo accessibilityNodeInfoI = i(rectB, rectR, accessibilityNodeInfoK0);
                        if (accessibilityNodeInfoI == null && !rectR.isEmpty()) {
                            rectR.right = rectB.right - Math.max(8, Math.round(rectB.width() * 0.03f));
                        } else if (accessibilityNodeInfoI != null) {
                            accessibilityNodeInfoI.recycle();
                        }
                    }
                    Rect rectD = d(rectR, rectB);
                    if (!y(rectD, rectB, accessibilityNodeInfoH)) {
                        if (accessibilityNodeInfoQ != accessibilityNodeInfoH && accessibilityNodeInfoQ != accessibilityNodeInfoK0) {
                            try {
                                accessibilityNodeInfoQ.recycle();
                            } catch (Throwable unused3) {
                            }
                        }
                        if (accessibilityNodeInfoH != accessibilityNodeInfoK0) {
                            try {
                                accessibilityNodeInfoH.recycle();
                            } catch (Throwable unused4) {
                            }
                        }
                        accessibilityNodeInfoK0.recycle();
                        return false;
                    }
                    if (rectD.contains(i, i2) && rectD.contains(i3, i2)) {
                        we0 we0VarQ0 = this.h.Q0(accessibilityNodeInfoQ);
                        this.h.getClass();
                        if (RideAutoAcceptService.h1(we0Var, we0VarQ0) && this.h.z1(we0VarQ0) && this.h.n7(we0VarQ0) && this.h.t4(we0VarQ0)) {
                            z = true;
                        }
                        if (accessibilityNodeInfoQ != accessibilityNodeInfoH && accessibilityNodeInfoQ != accessibilityNodeInfoK0) {
                            try {
                                accessibilityNodeInfoQ.recycle();
                            } catch (Throwable unused5) {
                            }
                        }
                        if (accessibilityNodeInfoH != accessibilityNodeInfoK0) {
                            try {
                                accessibilityNodeInfoH.recycle();
                            } catch (Throwable unused6) {
                            }
                        }
                        accessibilityNodeInfoK0.recycle();
                        return z;
                    }
                    if (accessibilityNodeInfoQ != accessibilityNodeInfoH && accessibilityNodeInfoQ != accessibilityNodeInfoK0) {
                        try {
                            accessibilityNodeInfoQ.recycle();
                        } catch (Throwable unused7) {
                        }
                    }
                    if (accessibilityNodeInfoH != accessibilityNodeInfoK0) {
                        try {
                            accessibilityNodeInfoH.recycle();
                        } catch (Throwable unused8) {
                        }
                    }
                    accessibilityNodeInfoK0.recycle();
                    return false;
                }
                if (accessibilityNodeInfoH != null && accessibilityNodeInfoH != accessibilityNodeInfoK0) {
                    try {
                        accessibilityNodeInfoH.recycle();
                    } catch (Throwable unused9) {
                    }
                }
                accessibilityNodeInfoK0.recycle();
                return false;
            } catch (Throwable th) {
                th = th;
                if (0 != 0 && null != accessibilityNodeInfoH && null != accessibilityNodeInfoK0) {
                    try {
                        accessibilityNodeInfo.recycle();
                    } catch (Throwable unused10) {
                    }
                }
                if (accessibilityNodeInfoH != null && accessibilityNodeInfoH != accessibilityNodeInfoK0) {
                    try {
                        accessibilityNodeInfoH.recycle();
                    } catch (Throwable unused11) {
                    }
                }
                accessibilityNodeInfoK0.recycle();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            accessibilityNodeInfoH = null;
        }
    }

    public final synchronized void p(String str) {
        if (str.equals(this.m)) {
            this.m = "";
            this.j.set(false);
        }
    }

    public final void s() {
        RideAutoAcceptService rideAutoAcceptService = this.h;
        if (!rideAutoAcceptService.D0()) {
            u();
            return;
        }
        AccessibilityNodeInfo accessibilityNodeInfoK0 = rideAutoAcceptService.K0("com.theporter.android.driverapp");
        if (accessibilityNodeInfoK0 == null) {
            return;
        }
        try {
            x(accessibilityNodeInfoK0, true);
        } finally {
            try {
                accessibilityNodeInfoK0.recycle();
            } catch (Throwable unused) {
            }
        }
    }

    public final boolean t(final int i, final int i2, final int i3, final we0 we0Var, final String str) {
        if (this.k) {
            return false;
        }
        this.h.getClass();
        if (y10.j()) {
            return y10.M(i, i2, i3, i2, Math.max(110, this.f), new u10() { // from class: x.k40
                @Override // x.u10
                public final boolean a() {
                    m40 m40Var = this.a;
                    String str2 = str;
                    return m40Var.m(i, i2, i3, we0Var, str2);
                }
            }, new bo(this, str, we0Var));
        }
        return false;
    }

    public final void u() {
        this.o = 0L;
        pc pcVar = this.p;
        if (pcVar != null) {
            this.h.f.removeCallbacks(pcVar);
        }
    }

    public final void v(we0 we0Var, String str, String str2) {
        this.h.S0(new ew(this, str, this.r, we0Var, str2), 0L);
    }

    /* JADX WARN: Code duplicated, block: B:146:0x022d  */
    /* JADX WARN: Code duplicated, block: B:153:0x0242 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x0244 A[Catch: all -> 0x0223, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0223, blocks: (B:140:0x0220, B:154:0x0244), top: B:269:0x0214 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x0272  */
    /* JADX WARN: Code duplicated, block: B:277:0x023a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final boolean x(AccessibilityNodeInfo accessibilityNodeInfo, boolean z) throws Throwable {
        Rect rectB;
        we0 we0Var;
        boolean z2;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        AccessibilityNodeInfo accessibilityNodeInfoI;
        int iMax;
        RideAutoAcceptService rideAutoAcceptService;
        Object obj;
        Object obj2;
        if (!this.i.isEmpty() && !this.i.equals(this.q)) {
            return true;
        }
        long j = this.h.f0.get();
        this.h.O6("porter");
        boolean[] zArr = z ? new boolean[1] : null;
        AccessibilityNodeInfo accessibilityNodeInfoH = h(accessibilityNodeInfo, zArr);
        boolean zS0 = false;
        if (accessibilityNodeInfoH == null) {
            if (!z) {
                return false;
            }
            if (this.i.equals(this.q)) {
                this.i = "";
            }
            this.q = "";
            this.s = null;
            if (zArr[0]) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (this.o <= jUptimeMillis) {
                    this.b = jUptimeMillis;
                    this.o = jUptimeMillis + 45000;
                    if (this.p == null) {
                        this.p = new pc(13, this);
                    }
                    this.h.S0(this.p, this.a);
                }
            } else {
                u();
            }
            return false;
        }
        if (!this.i.isEmpty() && !this.i.equals(this.q)) {
            n(accessibilityNodeInfoH, accessibilityNodeInfo);
            return true;
        }
        u();
        Object[] objArr = (Object[]) this.e.get();
        this.e.set(null);
        if (objArr == null || (obj = objArr[0]) == null || (obj2 = objArr[1]) == null) {
            AccessibilityNodeInfo accessibilityNodeInfoQ = q(accessibilityNodeInfoH);
            if (accessibilityNodeInfoQ == null) {
                n(accessibilityNodeInfoH, accessibilityNodeInfo);
                return false;
            }
            rectB = b(accessibilityNodeInfoQ);
            try {
                we0 we0VarQ0 = this.h.Q0(accessibilityNodeInfoQ);
                if (accessibilityNodeInfoQ != accessibilityNodeInfoH && accessibilityNodeInfoQ != accessibilityNodeInfo) {
                    try {
                        accessibilityNodeInfoQ.recycle();
                    } catch (Throwable unused) {
                    }
                }
                we0Var = we0VarQ0;
            } catch (Throwable th) {
                if (accessibilityNodeInfoQ != accessibilityNodeInfoH && accessibilityNodeInfoQ != accessibilityNodeInfo) {
                    try {
                        accessibilityNodeInfoQ.recycle();
                    } catch (Throwable unused2) {
                    }
                }
                throw th;
            }
        } else {
            rectB = (Rect) obj2;
            we0Var = (we0) obj;
        }
        if (!this.q.isEmpty()) {
            we0 we0Var2 = this.s;
            if (we0Var2 != null) {
                this.h.getClass();
                if (RideAutoAcceptService.h1(we0Var2, we0Var)) {
                    n(accessibilityNodeInfoH, accessibilityNodeInfo);
                    return true;
                }
            }
            this.q = "";
            this.s = null;
            this.i = "";
        }
        if (!this.h.z1(we0Var)) {
            n(accessibilityNodeInfoH, accessibilityNodeInfo);
            return false;
        }
        Rect rectR = r(accessibilityNodeInfoH);
        if (rectR.isEmpty() || rectR.width() < 160 || rectR.height() < 36) {
            rectR = w(rectB, accessibilityNodeInfoH);
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && !rectR.isEmpty()) {
            if (!z) {
                n(accessibilityNodeInfoH, accessibilityNodeInfo);
                return false;
            }
            AccessibilityNodeInfo accessibilityNodeInfoI2 = i(rectB, rectR, accessibilityNodeInfo);
            if (accessibilityNodeInfoI2 == null) {
                rectR.right = rectB.right - Math.max(8, Math.round(rectB.width() * 0.03f));
            } else {
                try {
                    accessibilityNodeInfoI2.recycle();
                } catch (Throwable unused3) {
                }
            }
        }
        Rect rectD = d(rectR, rectB);
        if (!y(rectD, rectB, accessibilityNodeInfoH)) {
            n(accessibilityNodeInfoH, accessibilityNodeInfo);
            return false;
        }
        if (!this.h.D0() || j != this.h.f0.get()) {
            n(accessibilityNodeInfoH, accessibilityNodeInfo);
            return true;
        }
        if ((objArr != null && objArr.length > 2 && Boolean.TRUE.equals(objArr[2])) || this.h.t4(we0Var)) {
            try {
                if (this.h.D0() && j == this.h.f0.get()) {
                    String str = rectD.flattenToString() + "|" + SystemClock.elapsedRealtimeNanos();
                    SystemClock.uptimeMillis();
                    int[] iArrR0 = oo0.R0(rectD.left, rectD.top, rectD.right, rectD.bottom);
                    if (iArrR0 == null) {
                        return false;
                    }
                    int i = iArrR0[0];
                    int i2 = iArrR0[2];
                    int i3 = iArrR0[1];
                    this.i = str;
                    this.r = this.h.g1();
                    this.l = true;
                    this.n = SystemClock.uptimeMillis();
                    this.k = false;
                    if (!f(rectD, str, accessibilityNodeInfoH, we0Var, true)) {
                        this.i = "";
                        return false;
                    }
                    boolean z3 = false;
                    SystemClock.uptimeMillis();
                    this.i = str;
                    if (this.h.t1()) {
                        this.h.J0(we0Var);
                        return true;
                    }
                    rectD.toString();
                    this.h.c1(we0Var, "com.theporter.android.driverapp");
                    this.h.S0(new f40(this, str, we0Var, new Rect(rectD), 0, i, i3, i2, z3), 0L);
                    return true;
                }
                return true;
            } finally {
                n(accessibilityNodeInfoH, accessibilityNodeInfo);
            }
        }
        if (this.h.t1()) {
            n(accessibilityNodeInfoH, accessibilityNodeInfo);
            return true;
        }
        if (!z) {
            n(accessibilityNodeInfoH, accessibilityNodeInfo);
            return false;
        }
        String strA1 = this.h.A1(we0Var);
        if (this.h.e1()) {
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(AccessibilityNodeInfo.obtain(accessibilityNodeInfo));
            int i4 = 0;
            while (true) {
                if (!arrayDeque.isEmpty()) {
                    int i5 = i4 + 1;
                    if (i4 < 500) {
                        AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) arrayDeque.removeFirst();
                        String strL = l(accessibilityNodeInfo3);
                        if (("skip".equals(strL) || strL.startsWith("skip x") || strL.startsWith("skip in ")) && accessibilityNodeInfo3.isVisibleToUser() && accessibilityNodeInfo3.isEnabled()) {
                            o(arrayDeque);
                            accessibilityNodeInfo2 = accessibilityNodeInfo3;
                            break;
                        }
                        for (int i6 = 0; i6 < accessibilityNodeInfo3.getChildCount(); i6++) {
                            AccessibilityNodeInfo child = accessibilityNodeInfo3.getChild(i6);
                            if (child != null) {
                                arrayDeque.addLast(child);
                            }
                        }
                        accessibilityNodeInfo3.recycle();
                        i4 = i5;
                    }
                }
                o(arrayDeque);
                accessibilityNodeInfo2 = null;
                break;
            }
            try {
                if (accessibilityNodeInfo2 != null) {
                    try {
                        if (this.h.f1(accessibilityNodeInfo2)) {
                            if (accessibilityNodeInfo2 != accessibilityNodeInfo) {
                                accessibilityNodeInfo2.recycle();
                            }
                            zS0 = true;
                        } else {
                            if (accessibilityNodeInfo2 != null && accessibilityNodeInfo2 != accessibilityNodeInfo) {
                                try {
                                    accessibilityNodeInfo2.recycle();
                                } catch (Throwable unused4) {
                                }
                            }
                            accessibilityNodeInfoI = i(rectB, rectD, accessibilityNodeInfo);
                            if (accessibilityNodeInfoI != null) {
                                try {
                                    if (this.h.f1(accessibilityNodeInfoI)) {
                                        if (accessibilityNodeInfoI != accessibilityNodeInfo) {
                                            accessibilityNodeInfoI.recycle();
                                        }
                                        zS0 = true;
                                    }
                                } catch (Throwable th2) {
                                    if (accessibilityNodeInfoI != accessibilityNodeInfo) {
                                        try {
                                            accessibilityNodeInfoI.recycle();
                                        } catch (Throwable unused5) {
                                        }
                                    }
                                    throw th2;
                                }
                            }
                            if (accessibilityNodeInfoI != null && accessibilityNodeInfoI != accessibilityNodeInfo) {
                                try {
                                    accessibilityNodeInfoI.recycle();
                                } catch (Throwable unused6) {
                                }
                            }
                            if (!rectB.isEmpty() && !rectD.isEmpty()) {
                                if (rectD.centerY() >= (rectB.height() / 2) + rectB.top) {
                                    iMax = rectB.right - Math.max(46, Math.min(86, rectB.width() / 9));
                                    int iCenterY = rectD.centerY();
                                    if (iMax > Math.max(24, rectD.height() / 3) + rectD.right && iCenterY > rectB.top && iCenterY < rectB.bottom) {
                                        rideAutoAcceptService = this.h;
                                        if (rideAutoAcceptService.e1() && iMax > 0 && iCenterY > 0 && (zS0 = rideAutoAcceptService.s0(iMax, iCenterY))) {
                                            rideAutoAcceptService.o0 = System.currentTimeMillis();
                                            rideAutoAcceptService.U7("Ride skipped", "Filter did not match - ready for next ride");
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        if (accessibilityNodeInfo2 != accessibilityNodeInfo) {
                            try {
                                accessibilityNodeInfo2.recycle();
                            } catch (Throwable unused7) {
                            }
                        }
                        throw th3;
                    }
                } else {
                    if (accessibilityNodeInfo2 != null) {
                        accessibilityNodeInfo2.recycle();
                    }
                    accessibilityNodeInfoI = i(rectB, rectD, accessibilityNodeInfo);
                    if (accessibilityNodeInfoI != null) {
                        if (this.h.f1(accessibilityNodeInfoI)) {
                            if (accessibilityNodeInfoI != accessibilityNodeInfo) {
                                accessibilityNodeInfoI.recycle();
                            }
                            zS0 = true;
                        }
                    }
                    if (accessibilityNodeInfoI != null) {
                        accessibilityNodeInfoI.recycle();
                    }
                    if (!rectB.isEmpty()) {
                        if (rectD.centerY() >= (rectB.height() / 2) + rectB.top) {
                            iMax = rectB.right - Math.max(46, Math.min(86, rectB.width() / 9));
                            int iCenterY2 = rectD.centerY();
                            if (iMax > Math.max(24, rectD.height() / 3) + rectD.right) {
                                rideAutoAcceptService = this.h;
                                if (rideAutoAcceptService.e1()) {
                                    rideAutoAcceptService.o0 = System.currentTimeMillis();
                                    rideAutoAcceptService.U7("Ride skipped", "Filter did not match - ready for next ride");
                                }
                            }
                        }
                    }
                }
            } catch (Throwable unused8) {
            }
        }
        this.h.d1(we0Var, zS0 ? "rejected" : "filtered", strA1);
        RideAutoAcceptService rideAutoAcceptService2 = this.h;
        String str2 = zS0 ? "Porter rejected" : "Porter filtered";
        rideAutoAcceptService2.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(" ");
        sb.append(strA1 != null ? strA1 : "");
        String lowerCase = sb.toString().toLowerCase(Locale.ROOT);
        if (!lowerCase.contains("tap sent") && !lowerCase.contains("shizuku input") && !lowerCase.contains("accessibility fallback tap") && !lowerCase.contains("lazy engine") && !lowerCase.contains("shizuku tap") && !lowerCase.contains("debug") && !lowerCase.contains("developer")) {
            if (!lowerCase.contains("result not confirmed")) {
                lowerCase.contains("could not be confirmed");
            }
            rideAutoAcceptService2.U7(str2, strA1);
        }
        n(accessibilityNodeInfoH, accessibilityNodeInfo);
        return true;
    }
}
