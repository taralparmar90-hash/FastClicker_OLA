package x;

import android.graphics.Rect;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;
import java.util.function.LongSupplier;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class v80 implements AutoCloseable {
    public static final Pattern H = Pattern.compile("(?i)\\b\\d+(?:\\.\\d+)?\\s*k(?:m|ms)?\\b");
    public static final Pattern I = Pattern.compile("(?i)(?:₹|\\brs\\.?\\s*)\\s*\\d{1,5}(?:\\.\\d{1,2})?");
    public boolean A;
    public boolean B;
    public boolean C;
    public int G;
    public final LongSupplier j;
    public AccessibilityNodeInfo m;
    public AccessibilityNodeInfo n;
    public AccessibilityNodeInfo o;
    public Rect p;
    public AccessibilityNodeInfo q;
    public CharSequence r;
    public CharSequence s;
    public int t;
    public f80 u;
    public r80 v;
    public zb0 w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f53x;
    public boolean y;
    public boolean z;
    public final HashMap f = new HashMap();
    public final HashMap g = new HashMap();
    public final HashMap h = new HashMap();
    public final HashSet i = new HashSet();
    public long k = Long.MIN_VALUE;
    public int l = Integer.MIN_VALUE;
    public int D = 0;
    public String E = "";
    public boolean F = true;

    public v80(LongSupplier longSupplier) {
        this.j = longSupplier;
    }

    public static int E(int i, ArrayList arrayList) {
        for (int i2 = 0; i >= 0 && i2 <= 4; i2++) {
            if (((s80) arrayList.get(i)).e) {
                return i;
            }
            i = ((s80) arrayList.get(i)).b;
        }
        return -1;
    }

    public static boolean G(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence, CharSequence charSequence2) {
        return oo0.j0(charSequence) || oo0.j0(charSequence2) || va0.L("rapido", accessibilityNodeInfo.getViewIdResourceName());
    }

    public static String H(CharSequence charSequence, CharSequence charSequence2) {
        String strTrim = charSequence == null ? "" : charSequence.toString().trim();
        String strTrim2 = charSequence2 != null ? charSequence2.toString().trim() : "";
        if (strTrim.isEmpty()) {
            return strTrim2;
        }
        if (strTrim2.isEmpty() || strTrim.equals(strTrim2)) {
            return strTrim;
        }
        return strTrim + " " + strTrim2;
    }

    public static ArrayList I(int i, List list) {
        Rect rect = ((s80) list.get(i)).c;
        ArrayList arrayList = new ArrayList();
        int i2 = ((s80) list.get(i)).g;
        while (i < i2) {
            s80 s80Var = (s80) list.get(i);
            if (!s80Var.d.isEmpty()) {
                Rect rect2 = s80Var.c;
                if (!rect2.isEmpty() && rect.contains(rect2)) {
                    arrayList.add(s80Var);
                }
            }
            i++;
        }
        Collections.sort(arrayList, new re(2));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((s80) it.next()).d);
        }
        return new ArrayList(linkedHashSet);
    }

    public static int K(ArrayList arrayList, ArrayList arrayList2, Rect rect, Rect rect2) {
        Iterator it = arrayList2.iterator();
        int i = -1;
        long j = Long.MAX_VALUE;
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            Rect rect3 = ((s80) arrayList.get(iIntValue)).c;
            if (rect.contains(rect3)) {
                long jAbs = (Math.abs(((long) rect3.centerY()) - ((long) rect2.centerY())) * 3) + Math.abs(((long) rect3.centerX()) - ((long) rect2.centerX()));
                if (jAbs < j) {
                    i = iIntValue;
                    j = jAbs;
                }
            }
        }
        return i;
    }

    public static int L(int i, ArrayList arrayList, boolean z) {
        for (int i2 = 0; i >= 0 && i2 < 8; i2++) {
            Rect rect = ((s80) arrayList.get(i)).c;
            if (!rect.isEmpty()) {
                int i3 = ((s80) arrayList.get(i)).g;
                int i4 = 0;
                int i5 = 0;
                boolean z2 = false;
                for (int i6 = i; i6 < i3; i6++) {
                    s80 s80Var = (s80) arrayList.get(i6);
                    if (!s80Var.d.isEmpty()) {
                        Rect rect2 = s80Var.c;
                        if (!rect2.isEmpty() && rect.contains(rect2)) {
                            i4++;
                            if (s80Var.a()) {
                                i5++;
                            }
                            if (!z2 && (s80Var.d.indexOf(8377) >= 0 || s80Var.b())) {
                                z2 = true;
                            }
                            if (i4 >= 3 && (i5 >= 2 || (!z && z2))) {
                                return i;
                            }
                        }
                    }
                }
            }
            i = ((s80) arrayList.get(i)).b;
        }
        return -1;
    }

    public static s80 M(int i, int i2, ArrayList arrayList) {
        Rect rect = ((s80) arrayList.get(i)).c;
        int i3 = ((s80) arrayList.get(i)).b;
        int i4 = 0;
        while (i3 >= 0 && i3 != i2 && i4 < 4) {
            s80 s80Var = (s80) arrayList.get(i3);
            if (s80Var.c.contains(rect)) {
                Rect rect2 = s80Var.c;
                if (oo0.d0(rect2.width(), rect2.height(), true, true, true, false) && s80Var.f.a(s80Var.a)) {
                    return s80Var;
                }
            }
            i4++;
            i3 = s80Var.b;
        }
        return null;
    }

    public static ArrayList Z(int i, int i2, List list) {
        ArrayList arrayList = new ArrayList(2);
        int i3 = ((s80) list.get(i)).b;
        int size = i2;
        for (int i4 = 0; i3 >= 0 && i4 < 8 && arrayList.size() < 2; i4++) {
            int i5 = ((s80) list.get(i3)).g;
            int i6 = 0;
            for (int i7 = i3; i7 < i5; i7++) {
                if (oo0.j0(((s80) list.get(i7)).d)) {
                    i6++;
                }
            }
            if (i6 > 1) {
                break;
            }
            ArrayList arrayListI = I(i3, list);
            if (arrayListI.size() > i2 + 8) {
                break;
            }
            if (arrayListI.size() > size) {
                arrayList.add(arrayListI);
                size = arrayListI.size();
            }
            i3 = ((s80) list.get(i3)).b;
        }
        return arrayList;
    }

    public static r80 n(ArrayList arrayList, ArrayList arrayList2, int i, int i2, int i3, Rect rect) {
        Rect rect2 = ((s80) arrayList.get(i3)).c;
        s80 s80Var = (s80) arrayList.get(i);
        if ((rect == null || rect2.contains(rect)) && rect2.contains(s80Var.c)) {
            Rect rect3 = ((s80) arrayList.get(i2)).c;
            Rect rect4 = s80Var.c;
            if (rect3.contains(rect4)) {
                ArrayList arrayListI = I(i3, arrayList);
                if (arrayListI.size() < 3) {
                    return null;
                }
                int iK = K(arrayList, arrayList2, rect2, rect4);
                s80 s80VarM = M(i, i3, arrayList);
                AccessibilityNodeInfo accessibilityNodeInfo = s80Var.a;
                AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
                AccessibilityNodeInfo accessibilityNodeInfoObtain2 = s80VarM == null ? null : AccessibilityNodeInfo.obtain(s80VarM.a);
                boolean zA = s80Var.f.a(accessibilityNodeInfo);
                AccessibilityNodeInfo accessibilityNodeInfoObtain3 = iK >= 0 ? AccessibilityNodeInfo.obtain(((s80) arrayList.get(iK)).a) : null;
                new Rect(rect2);
                r80 r80Var = new r80(accessibilityNodeInfoObtain, accessibilityNodeInfoObtain2, zA, accessibilityNodeInfoObtain3, new Rect(rect4), accessibilityNodeInfo.getWindowId(), arrayListI);
                r80Var.n = new p80(arrayList, i3, arrayListI, 0);
                return r80Var;
            }
        }
        return null;
    }

    public static int p(int i, ArrayList arrayList) {
        for (int i2 = 0; i >= 0 && i2 < 8; i2++) {
            Rect rect = ((s80) arrayList.get(i)).c;
            if (!rect.isEmpty()) {
                int i3 = ((s80) arrayList.get(i)).g;
                int i4 = 0;
                boolean z = false;
                boolean z2 = false;
                for (int i5 = i; i5 < i3; i5++) {
                    s80 s80Var = (s80) arrayList.get(i5);
                    if (!s80Var.d.isEmpty()) {
                        Rect rect2 = s80Var.c;
                        if (!rect2.isEmpty() && rect.contains(rect2)) {
                            i4++;
                            if (!z && s80Var.a()) {
                                z = true;
                            }
                            if (!z2 && s80Var.b()) {
                                z2 = true;
                            }
                            if (i4 >= 3 && z && z2) {
                                return i;
                            }
                        }
                    }
                }
            }
            i = ((s80) arrayList.get(i)).b;
        }
        return -1;
    }

    public final void C() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.m;
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.recycle();
            this.m = null;
        }
        D();
        AccessibilityNodeInfo accessibilityNodeInfo2 = this.q;
        if (accessibilityNodeInfo2 != null) {
            accessibilityNodeInfo2.recycle();
            this.q = null;
        }
        this.s = null;
        this.r = null;
        HashMap map = this.f;
        for (Map.Entry entry : map.entrySet()) {
            for (AccessibilityNodeInfo accessibilityNodeInfo3 : ((Map) entry.getValue()).values()) {
                if (accessibilityNodeInfo3 != null) {
                    accessibilityNodeInfo3.recycle();
                }
            }
            ((AccessibilityNodeInfo) entry.getKey()).recycle();
        }
        map.clear();
        HashMap map2 = this.g;
        Iterator it = map2.keySet().iterator();
        while (it.hasNext()) {
            ((AccessibilityNodeInfo) it.next()).recycle();
        }
        map2.clear();
        HashMap map3 = this.h;
        for (Map.Entry entry2 : map3.entrySet()) {
            ((AccessibilityNodeInfo) entry2.getKey()).recycle();
            if (entry2.getValue() != null) {
                ((AccessibilityNodeInfo) entry2.getValue()).recycle();
            }
        }
        map3.clear();
        HashSet hashSet = this.i;
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            ((AccessibilityNodeInfo) it2.next()).recycle();
        }
        hashSet.clear();
        r80 r80Var = this.v;
        if (r80Var != null) {
            r80Var.close();
            this.v = null;
        }
    }

    public final void D() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.n;
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.recycle();
        }
        AccessibilityNodeInfo accessibilityNodeInfo2 = this.o;
        if (accessibilityNodeInfo2 != null) {
            accessibilityNodeInfo2.recycle();
        }
        this.o = null;
        this.n = null;
        this.p = null;
    }

    public final r80 F(bc0 bc0Var) throws Throwable {
        AccessibilityNodeInfo accessibilityNodeInfoS;
        AccessibilityNodeInfo accessibilityNodeInfo;
        AccessibilityNodeInfo accessibilityNodeInfo2 = null;
        if (this.n != null && !bc0Var.getAsBoolean()) {
            long j = this.k;
            LongSupplier longSupplier = this.j;
            if (j == longSupplier.getAsLong()) {
                long j2 = this.k;
                AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(this.n);
                AccessibilityNodeInfo accessibilityNodeInfo3 = this.o;
                AccessibilityNodeInfo accessibilityNodeInfoObtain2 = accessibilityNodeInfo3 == null ? null : AccessibilityNodeInfo.obtain(accessibilityNodeInfo3);
                Rect rect = this.p;
                D();
                try {
                    accessibilityNodeInfoS = S(accessibilityNodeInfoObtain, false);
                    if (accessibilityNodeInfoS != null) {
                        try {
                            if (accessibilityNodeInfoS.getWindowId() == accessibilityNodeInfoObtain.getWindowId() && oo0.g0(accessibilityNodeInfoS.getPackageName()) && j2 == longSupplier.getAsLong() && !bc0Var.getAsBoolean()) {
                                HashMap map = this.g;
                                t80 t80Var = (t80) map.get(accessibilityNodeInfoObtain);
                                t80 t80VarR = R(accessibilityNodeInfoObtain.getWindowId(), accessibilityNodeInfoS);
                                if (t80Var != null) {
                                    Rect rect2 = t80Var.a;
                                    if (t80VarR != null && !rect2.isEmpty() && t80VarR.a.contains(rect2)) {
                                        accessibilityNodeInfo = accessibilityNodeInfoS;
                                        try {
                                            r80 r80VarO = O(accessibilityNodeInfoS, Math.min(400, map.size() + 72), 12, bc0Var, accessibilityNodeInfoObtain2, rect, false);
                                            if (r80VarO == null || j2 == longSupplier.getAsLong()) {
                                                accessibilityNodeInfoObtain.recycle();
                                                if (accessibilityNodeInfoObtain2 != null) {
                                                    accessibilityNodeInfoObtain2.recycle();
                                                }
                                                accessibilityNodeInfo.recycle();
                                                return r80VarO;
                                            }
                                            r80VarO.close();
                                            accessibilityNodeInfoObtain.recycle();
                                            if (accessibilityNodeInfoObtain2 != null) {
                                                accessibilityNodeInfoObtain2.recycle();
                                            }
                                            accessibilityNodeInfo.recycle();
                                            return null;
                                        } catch (RuntimeException unused) {
                                            accessibilityNodeInfoS = accessibilityNodeInfo;
                                            accessibilityNodeInfoObtain.recycle();
                                            if (accessibilityNodeInfoObtain2 != null) {
                                                accessibilityNodeInfoObtain2.recycle();
                                            }
                                            if (accessibilityNodeInfoS != null) {
                                                accessibilityNodeInfoS.recycle();
                                            }
                                            return null;
                                        } catch (Throwable th) {
                                            th = th;
                                            accessibilityNodeInfo2 = accessibilityNodeInfo;
                                            accessibilityNodeInfoObtain.recycle();
                                            if (accessibilityNodeInfoObtain2 != null) {
                                                accessibilityNodeInfoObtain2.recycle();
                                            }
                                            if (accessibilityNodeInfo2 != null) {
                                                accessibilityNodeInfo2.recycle();
                                            }
                                            throw th;
                                        }
                                    }
                                }
                                accessibilityNodeInfoObtain.recycle();
                                if (accessibilityNodeInfoObtain2 != null) {
                                    accessibilityNodeInfoObtain2.recycle();
                                }
                                accessibilityNodeInfoS.recycle();
                                return null;
                            }
                        } catch (RuntimeException unused2) {
                        } catch (Throwable th2) {
                            th = th2;
                            accessibilityNodeInfo = accessibilityNodeInfoS;
                        }
                    }
                    accessibilityNodeInfoObtain.recycle();
                    if (accessibilityNodeInfoObtain2 != null) {
                        accessibilityNodeInfoObtain2.recycle();
                    }
                    if (accessibilityNodeInfoS != null) {
                        accessibilityNodeInfoS.recycle();
                    }
                    return null;
                } catch (RuntimeException unused3) {
                    accessibilityNodeInfoS = null;
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        }
        return null;
    }

    public final void J() {
        this.u = new f80(System.nanoTime());
    }

    public final boolean N() {
        f80 f80Var = this.u;
        return (f80Var == null || !f80Var.e || f80Var.b) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:191:0x02fd A[Catch: all -> 0x029d, TryCatch #6 {all -> 0x029d, blocks: (B:195:0x0315, B:196:0x031b, B:198:0x0321, B:202:0x0334, B:205:0x033b, B:218:0x0374, B:221:0x037c, B:223:0x0388, B:147:0x0273, B:151:0x027f, B:153:0x0284, B:155:0x0288, B:157:0x0296, B:164:0x02a5, B:166:0x02a9, B:168:0x02b1, B:170:0x02b7, B:173:0x02c2, B:175:0x02c6, B:176:0x02cc, B:181:0x02d8, B:182:0x02dc, B:189:0x02f0, B:191:0x02fd), top: B:278:0x0273 }] */
    /* JADX WARN: Code duplicated, block: B:263:0x041d A[LOOP:10: B:261:0x0417->B:263:0x041d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:266:0x042f  */
    /* JADX WARN: Code duplicated, block: B:336:0x0439 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x0429 A[SYNTHETIC] */
    public final r80 O(AccessibilityNodeInfo accessibilityNodeInfo, int i, int i2, BooleanSupplier booleanSupplier, AccessibilityNodeInfo accessibilityNodeInfo2, Rect rect, boolean z) throws Throwable {
        ArrayDeque arrayDeque;
        Iterator it;
        u80 u80Var;
        int i3;
        int i4;
        int i5;
        r80 r80VarN;
        int i6;
        int i7;
        byte b;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z2;
        int i12;
        int i13;
        int iIntValue;
        int i14;
        int i15;
        int i16;
        byte b2;
        r80 r80Var = null;
        if (accessibilityNodeInfo == null || !oo0.g0(accessibilityNodeInfo.getPackageName())) {
            return null;
        }
        int windowId = accessibilityNodeInfo.getWindowId();
        Y(windowId);
        ArrayList arrayList = new ArrayList(96);
        ArrayList arrayList2 = new ArrayList(2);
        ArrayList arrayList3 = new ArrayList(2);
        ArrayDeque arrayDeque2 = new ArrayDeque();
        arrayDeque2.add(new u80(-1, 0, AccessibilityNodeInfo.obtain(accessibilityNodeInfo)));
        int i17 = 0;
        int size = -1;
        int i18 = -1;
        int i19 = 1;
        while (true) {
            try {
                if (arrayDeque2.isEmpty()) {
                    i3 = i17;
                    i4 = size;
                    i5 = i19;
                    break;
                }
                try {
                    if (booleanSupplier.getAsBoolean()) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            ((s80) it2.next()).a.recycle();
                        }
                        while (!arrayDeque2.isEmpty()) {
                            u80 u80Var2 = (u80) arrayDeque2.removeLast();
                            if (u80Var2.d < 0) {
                                u80Var2.a.recycle();
                            }
                        }
                        return r80Var;
                    }
                    u80 u80Var3 = (u80) arrayDeque2.peekLast();
                    AccessibilityNodeInfo accessibilityNodeInfo3 = u80Var3.a;
                    int i20 = u80Var3.d;
                    int i21 = i17;
                    int i22 = u80Var3.c;
                    if (i20 >= 0) {
                        int i23 = u80Var3.e;
                        int i24 = windowId;
                        if (i23 >= u80Var3.f || i19 >= i) {
                            ((s80) arrayList.get(i20)).g = arrayList.size();
                            arrayDeque2.removeLast();
                            if (this.w == null || u80Var3.e < u80Var3.f || arrayList2.isEmpty() || (i13 = u80Var3.d) <= 0 || size >= i13 || i22 >= i2 || i19 >= i) {
                                i6 = size;
                                i7 = i19;
                                i9 = i21;
                                b = -1;
                                i8 = i24;
                            } else {
                                int size2 = arrayList.size();
                                int size3 = arrayList2.size();
                                if (size3 != 0 && (iIntValue = ((Integer) arrayList2.get(size3 - 1)).intValue()) >= i13 && iIntValue < size2) {
                                    if (size3 > 1 && ((Integer) arrayList2.get(size3 - 2)).intValue() >= i13) {
                                        iIntValue = -1;
                                    }
                                    i14 = iIntValue;
                                } else {
                                    i14 = -1;
                                }
                                if (i14 < 0) {
                                    i6 = size;
                                    i7 = i19;
                                    i9 = i21;
                                    i8 = i24;
                                    b = -1;
                                } else {
                                    int iE = E(i14, arrayList);
                                    int i25 = iE < 0 ? i14 : iE;
                                    int i26 = u80Var3.d;
                                    if (i25 < i26 || i14 < i26 || i18 == i26 || !(p(i25, arrayList) == u80Var3.d || (this.f53x && L(i25, arrayList, true) == u80Var3.d))) {
                                        i15 = i19;
                                        i16 = i21;
                                        b2 = -1;
                                    } else {
                                        int i27 = u80Var3.d;
                                        int i28 = i19;
                                        int i29 = i14;
                                        i15 = i28;
                                        i16 = i21;
                                        b2 = -1;
                                        r80 r80VarN2 = n(arrayList, arrayList3, i29, i25, i27, rect);
                                        if (r80VarN2 != null) {
                                            try {
                                                we0 we0Var = (we0) this.w.apply(r80VarN2.l);
                                                r80VarN2.m = we0Var;
                                                if (we0Var != null) {
                                                    this.G = i16;
                                                    Iterator it3 = arrayList.iterator();
                                                    while (it3.hasNext()) {
                                                        ((s80) it3.next()).a.recycle();
                                                    }
                                                    while (!arrayDeque2.isEmpty()) {
                                                        u80 u80Var4 = (u80) arrayDeque2.removeLast();
                                                        if (u80Var4.d < 0) {
                                                            u80Var4.a.recycle();
                                                        }
                                                    }
                                                    return r80VarN2;
                                                }
                                                if (we0Var == null) {
                                                    r80VarN2.close();
                                                }
                                            } catch (Throwable th) {
                                                if (r80VarN2.m == null) {
                                                    r80VarN2.close();
                                                }
                                                throw th;
                                            }
                                        }
                                        i18 = i27;
                                    }
                                    i19 = i15;
                                    i17 = i16;
                                    size = size;
                                    windowId = i24;
                                }
                                r80Var = null;
                            }
                            i19 = i7;
                            i17 = i9;
                            windowId = i8;
                            size = i6;
                            r80Var = null;
                        } else {
                            u80Var3.e = i23 + 1;
                            i19++;
                            try {
                                AccessibilityNodeInfo accessibilityNodeInfoQ = Q(i23, accessibilityNodeInfo3);
                                if (accessibilityNodeInfoQ == null) {
                                    size = arrayList.size() - 1;
                                    f80 f80Var = this.u;
                                    if (f80Var != null && f80Var.f && !f80Var.b) {
                                        i4 = size;
                                        i5 = i19;
                                        i3 = i21;
                                        break;
                                    }
                                } else {
                                    arrayDeque2.addLast(new u80(u80Var3.d, i22 + 1, accessibilityNodeInfoQ));
                                }
                            } catch (RuntimeException unused) {
                                size = arrayList.size() - 1;
                            }
                            i17 = i21;
                            windowId = i24;
                            r80Var = null;
                        }
                        th = th;
                        arrayDeque = arrayDeque2;
                    } else {
                        i6 = size;
                        i7 = i19;
                        b = -1;
                        i8 = windowId;
                        i9 = i21;
                        try {
                            t80 t80VarR = R(i8, accessibilityNodeInfo3);
                            if (t80VarR == null) {
                                arrayDeque2.removeLast();
                                accessibilityNodeInfo3.recycle();
                                i19 = i7;
                                i17 = i9;
                                windowId = i8;
                                size = i6;
                                r80Var = null;
                            } else {
                                int size4 = arrayList.size();
                                i10 = i8;
                                try {
                                    i11 = i18;
                                    try {
                                        s80 s80Var = new s80(accessibilityNodeInfo3, u80Var3.b, t80VarR);
                                        s80Var.g = size4 + 1;
                                        arrayList.add(s80Var);
                                        u80Var3.d = size4;
                                        try {
                                            boolean z3 = t80VarR.e;
                                            if (z3 && t80VarR.f && !t80VarR.a.isEmpty() && (accessibilityNodeInfo2 == null || accessibilityNodeInfo3.equals(accessibilityNodeInfo2))) {
                                                if (t80VarR.i == 0) {
                                                    arrayDeque2 = arrayDeque2;
                                                    try {
                                                        try {
                                                            t80VarR.i = G(accessibilityNodeInfo3, t80VarR.b, t80VarR.c) ? 1 : -1;
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            arrayDeque = arrayDeque2;
                                                            it = arrayList.iterator();
                                                            while (it.hasNext()) {
                                                                ((s80) it.next()).a.recycle();
                                                            }
                                                            while (!arrayDeque.isEmpty()) {
                                                                u80Var = (u80) arrayDeque.removeLast();
                                                                if (u80Var.d < 0) {
                                                                    u80Var.a.recycle();
                                                                }
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (RuntimeException unused2) {
                                                        z2 = true;
                                                        int size5 = arrayList.size() - 1;
                                                        arrayDeque2.removeLast();
                                                        if (!z2) {
                                                            accessibilityNodeInfo3.recycle();
                                                        }
                                                        i17 = i9;
                                                        size = size5;
                                                    }
                                                } else {
                                                    arrayDeque2 = arrayDeque2;
                                                }
                                                if (t80VarR.i > 0) {
                                                    arrayList2.add(Integer.valueOf(size4));
                                                    this.A = true;
                                                    f80 f80Var2 = this.u;
                                                    if (f80Var2 != null) {
                                                        f80Var2.b = true;
                                                    }
                                                }
                                            } else {
                                                arrayDeque2 = arrayDeque2;
                                            }
                                            if (z3 && t80VarR.f && !t80VarR.a.isEmpty() && t80VarR.b()) {
                                                arrayList3.add(Integer.valueOf(size4));
                                            }
                                            if (i22 >= i2 || i7 >= i) {
                                                i17 = i9;
                                            } else {
                                                if (t80VarR.h < 0) {
                                                    t80VarR.h = accessibilityNodeInfo3.getChildCount();
                                                }
                                                int i30 = t80VarR.h;
                                                if (!this.F || z3 || i22 <= 0 || i30 <= 0) {
                                                    u80Var3.f = i30;
                                                    i17 = i9;
                                                    i12 = i6;
                                                } else {
                                                    i17 = i9 + 1;
                                                    i12 = size4;
                                                }
                                                size4 = i12;
                                            }
                                            size = size4;
                                        } catch (RuntimeException unused3) {
                                            arrayDeque2 = arrayDeque2;
                                        }
                                    } catch (RuntimeException unused4) {
                                        arrayDeque2 = arrayDeque2;
                                        z2 = false;
                                        int size6 = arrayList.size() - 1;
                                        arrayDeque2.removeLast();
                                        if (!z2) {
                                            accessibilityNodeInfo3.recycle();
                                        }
                                        i17 = i9;
                                        size = size6;
                                        i19 = i7;
                                        windowId = i10;
                                        i18 = i11;
                                        arrayDeque2 = arrayDeque2;
                                        r80Var = null;
                                    }
                                } catch (RuntimeException unused5) {
                                    i11 = i18;
                                    z2 = false;
                                    int size7 = arrayList.size() - 1;
                                    arrayDeque2.removeLast();
                                    if (!z2) {
                                        accessibilityNodeInfo3.recycle();
                                    }
                                    i17 = i9;
                                    size = size7;
                                    i19 = i7;
                                    windowId = i10;
                                    i18 = i11;
                                    arrayDeque2 = arrayDeque2;
                                    r80Var = null;
                                }
                                i19 = i7;
                                windowId = i10;
                                i18 = i11;
                                arrayDeque2 = arrayDeque2;
                                r80Var = null;
                            }
                        } catch (RuntimeException unused6) {
                            i10 = i8;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    arrayDeque2 = arrayDeque2;
                    arrayDeque = arrayDeque2;
                }
                it = arrayList.iterator();
                while (it.hasNext()) {
                    ((s80) it.next()).a.recycle();
                }
                while (!arrayDeque.isEmpty()) {
                    u80Var = (u80) arrayDeque.removeLast();
                    if (u80Var.d < 0) {
                        u80Var.a.recycle();
                    }
                }
                throw th;
            } catch (Throwable th4) {
                th = th4;
                arrayDeque = arrayDeque2;
            }
        }
        this.G = i3;
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            int iIntValue2 = ((Integer) it4.next()).intValue();
            int iE2 = E(iIntValue2, arrayList);
            int i31 = iE2 < 0 ? iIntValue2 : iE2;
            int iP = p(i31, arrayList);
            if (iP >= 0 && (r80VarN = n(arrayList, arrayList3, iIntValue2, i31, iP, rect)) != null) {
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    ((s80) it5.next()).a.recycle();
                }
                while (!arrayDeque2.isEmpty()) {
                    u80 u80Var5 = (u80) arrayDeque2.removeLast();
                    if (u80Var5.d < 0) {
                        u80Var5.a.recycle();
                    }
                }
                return r80VarN;
            }
        }
        boolean z4 = i4 < 0 && arrayDeque2.isEmpty() && i5 < i && this.k == this.j.getAsLong() && !booleanSupplier.getAsBoolean();
        arrayDeque = arrayDeque2;
        try {
            r80 r80VarU = U(arrayList, arrayList2, arrayList3, rect, z4);
            if (r80VarU != null) {
                Iterator it6 = arrayList.iterator();
                while (it6.hasNext()) {
                    ((s80) it6.next()).a.recycle();
                }
                while (!arrayDeque.isEmpty()) {
                    u80 u80Var6 = (u80) arrayDeque.removeLast();
                    if (u80Var6.d < 0) {
                        u80Var6.a.recycle();
                    }
                }
                return r80VarU;
            }
            this.C = z && arrayList2.size() == 1 && z4;
            Iterator it7 = arrayList.iterator();
            while (it7.hasNext()) {
                ((s80) it7.next()).a.recycle();
            }
            while (!arrayDeque.isEmpty()) {
                u80 u80Var7 = (u80) arrayDeque.removeLast();
                if (u80Var7.d < 0) {
                    u80Var7.a.recycle();
                }
            }
            return null;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public final r80 P(AccessibilityNodeInfo accessibilityNodeInfo, boolean z, boolean z2, BooleanSupplier booleanSupplier) throws Throwable {
        if (!booleanSupplier.getAsBoolean() && accessibilityNodeInfo != null && oo0.g0(accessibilityNodeInfo.getPackageName()) && (z || z2)) {
            Y(accessibilityNodeInfo.getWindowId());
            HashSet hashSet = this.i;
            if (hashSet.contains(accessibilityNodeInfo)) {
                return null;
            }
            hashSet.add(AccessibilityNodeInfo.obtain(accessibilityNodeInfo));
            AccessibilityNodeInfo accessibilityNodeInfo2 = z2 ? accessibilityNodeInfo : null;
            AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
            int windowId = accessibilityNodeInfo.getWindowId();
            try {
                t80 t80VarR = R(windowId, accessibilityNodeInfo);
                if (t80VarR == null) {
                    accessibilityNodeInfoObtain.recycle();
                    return null;
                }
                Rect rect = t80VarR.a;
                int i = 0;
                while (i < 8) {
                    if (!booleanSupplier.getAsBoolean()) {
                        AccessibilityNodeInfo accessibilityNodeInfoS = S(accessibilityNodeInfoObtain, true);
                        if (accessibilityNodeInfoS == null) {
                            break;
                        }
                        CharSequence packageName = accessibilityNodeInfoS.getPackageName();
                        if (packageName == null || packageName.length() <= 0 || oo0.g0(packageName)) {
                            if (windowId < 0 || accessibilityNodeInfoS.getWindowId() == windowId) {
                                accessibilityNodeInfoObtain.recycle();
                                try {
                                    Rect rect2 = new Rect();
                                    accessibilityNodeInfoS.getBoundsInScreen(rect2);
                                    if (!rect.isEmpty() && rect2.contains(rect) && rect2.height() >= ((long) rect.height()) * 3) {
                                        r80 r80VarO = O(accessibilityNodeInfoS, 400, 50, booleanSupplier, accessibilityNodeInfo2, null, false);
                                        V(accessibilityNodeInfoS, accessibilityNodeInfo2, null);
                                        accessibilityNodeInfoS.recycle();
                                        return r80VarO;
                                    }
                                    i++;
                                    accessibilityNodeInfoObtain = accessibilityNodeInfoS;
                                } catch (RuntimeException unused) {
                                    accessibilityNodeInfoObtain = accessibilityNodeInfoS;
                                } catch (Throwable th) {
                                    th = th;
                                    accessibilityNodeInfoObtain = accessibilityNodeInfoS;
                                    accessibilityNodeInfoObtain.recycle();
                                    throw th;
                                }
                            }
                        }
                        accessibilityNodeInfoS.recycle();
                        break;
                    }
                    accessibilityNodeInfoObtain.recycle();
                    return null;
                }
                r80 r80VarO2 = O(accessibilityNodeInfoObtain, 400, 50, booleanSupplier, accessibilityNodeInfo2, null, false);
                V(accessibilityNodeInfoObtain, accessibilityNodeInfo2, null);
                accessibilityNodeInfoObtain.recycle();
                return r80VarO2;
            } catch (RuntimeException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
            accessibilityNodeInfoObtain.recycle();
        }
        return null;
    }

    public final AccessibilityNodeInfo Q(int i, AccessibilityNodeInfo accessibilityNodeInfo) {
        AccessibilityNodeInfo child;
        HashMap map = this.f;
        Map map2 = (Map) map.get(accessibilityNodeInfo);
        AccessibilityNodeInfo accessibilityNodeInfo2 = map2 == null ? null : (AccessibilityNodeInfo) map2.get(Integer.valueOf(i));
        if (accessibilityNodeInfo2 != null) {
            return AccessibilityNodeInfo.obtain(accessibilityNodeInfo2);
        }
        if (map2 != null && map2.containsKey(Integer.valueOf(i))) {
            return null;
        }
        f80 f80Var = this.u;
        boolean z = f80Var != null && (f80Var.b ^ true);
        if (z) {
            long jNanoTime = System.nanoTime();
            if (!f80Var.b) {
                int i2 = f80Var.c;
                if (i2 >= 48 || jNanoTime - f80Var.a >= 45000000) {
                    f80Var.f = true;
                    f80Var.e = true;
                    return null;
                }
                f80Var.c = i2 + 1;
            }
        }
        if (Build.VERSION.SDK_INT >= 33) {
            child = accessibilityNodeInfo.getChild(i, z ? 0 : 8);
        } else {
            child = accessibilityNodeInfo.getChild(i);
        }
        if (this.k == this.j.getAsLong()) {
            if (map2 == null) {
                map2 = new HashMap();
                map.put(AccessibilityNodeInfo.obtain(accessibilityNodeInfo), map2);
            }
            map2.put(Integer.valueOf(i), child != null ? AccessibilityNodeInfo.obtain(child) : null);
        }
        return child;
    }

    public final t80 R(int i, AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo.getWindowId() != i) {
            return null;
        }
        HashMap map = this.g;
        t80 t80Var = (t80) map.get(accessibilityNodeInfo);
        if (t80Var != null) {
            return t80Var;
        }
        CharSequence packageName = accessibilityNodeInfo.getPackageName();
        if (packageName != null && packageName.length() > 0 && !oo0.g0(packageName)) {
            return null;
        }
        AccessibilityNodeInfo accessibilityNodeInfo2 = this.q;
        boolean z = accessibilityNodeInfo2 != null && accessibilityNodeInfo2.equals(accessibilityNodeInfo);
        t80 t80Var2 = new t80(accessibilityNodeInfo, z ? this.r : accessibilityNodeInfo.getText(), z ? this.s : accessibilityNodeInfo.getContentDescription(), z ? this.t : 0);
        map.put(AccessibilityNodeInfo.obtain(accessibilityNodeInfo), t80Var2);
        return t80Var2;
    }

    public final AccessibilityNodeInfo S(AccessibilityNodeInfo accessibilityNodeInfo, boolean z) {
        HashMap map = this.h;
        AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) map.get(accessibilityNodeInfo);
        if (accessibilityNodeInfo2 != null) {
            return AccessibilityNodeInfo.obtain(accessibilityNodeInfo2);
        }
        if (map.containsKey(accessibilityNodeInfo)) {
            return null;
        }
        AccessibilityNodeInfo parent = Build.VERSION.SDK_INT >= 33 ? accessibilityNodeInfo.getParent(z ? 1 : 0) : accessibilityNodeInfo.getParent();
        LongSupplier longSupplier = this.j;
        if (parent != null && parent.getWindowId() == this.l && this.k == longSupplier.getAsLong()) {
            map.put(AccessibilityNodeInfo.obtain(accessibilityNodeInfo), AccessibilityNodeInfo.obtain(parent));
        } else if (parent == null && this.k == longSupplier.getAsLong()) {
            map.put(AccessibilityNodeInfo.obtain(accessibilityNodeInfo), null);
        }
        return parent;
    }

    public final r80 T(AccessibilityNodeInfo accessibilityNodeInfo, ac0 ac0Var) throws Throwable {
        AccessibilityNodeInfo accessibilityNodeInfoS;
        Throwable th;
        if (accessibilityNodeInfo != null && !ac0Var.getAsBoolean() && accessibilityNodeInfo.isVisibleToUser() && oo0.g0(accessibilityNodeInfo.getPackageName())) {
            Y(accessibilityNodeInfo.getWindowId());
            Rect rect = new Rect();
            accessibilityNodeInfo.getBoundsInScreen(rect);
            if (rect.isEmpty()) {
                return null;
            }
            int windowId = accessibilityNodeInfo.getWindowId();
            AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
            int i = 0;
            while (i < 3) {
                try {
                    if (ac0Var.getAsBoolean()) {
                        break;
                    }
                    accessibilityNodeInfoS = S(accessibilityNodeInfoObtain, false);
                    if (accessibilityNodeInfoS == null) {
                        accessibilityNodeInfoObtain.recycle();
                        return null;
                    }
                    accessibilityNodeInfoObtain.recycle();
                    try {
                        if (accessibilityNodeInfoS.getWindowId() == windowId && oo0.g0(accessibilityNodeInfoS.getPackageName())) {
                            Rect rect2 = new Rect();
                            accessibilityNodeInfoS.getBoundsInScreen(rect2);
                            if (rect2.contains(rect) && rect2.height() >= ((long) rect.height()) * 3 && accessibilityNodeInfoS.getChildCount() > 1) {
                                r80 r80VarO = O(accessibilityNodeInfoS, 72, 12, ac0Var, null, rect, false);
                                V(accessibilityNodeInfoS, null, rect);
                                accessibilityNodeInfoS.recycle();
                                return r80VarO;
                            }
                            i++;
                            accessibilityNodeInfoObtain = accessibilityNodeInfoS;
                        }
                        accessibilityNodeInfoS.recycle();
                        return null;
                    } catch (RuntimeException unused) {
                        accessibilityNodeInfoObtain = accessibilityNodeInfoS;
                    } catch (Throwable th2) {
                        th = th2;
                        accessibilityNodeInfoS.recycle();
                        throw th;
                    }
                } catch (RuntimeException unused2) {
                } catch (Throwable th3) {
                    accessibilityNodeInfoS = accessibilityNodeInfoObtain;
                    th = th3;
                }
                accessibilityNodeInfoObtain.recycle();
                return null;
            }
            accessibilityNodeInfoObtain.recycle();
        }
        return null;
    }

    public final r80 U(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Rect rect, boolean z) {
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            int iE = E(iIntValue, arrayList);
            if (iE < 0) {
                iE = iIntValue;
            }
            int iL = L(iE, arrayList, false);
            if (iL >= 0) {
                Rect rect2 = ((s80) arrayList.get(iL)).c;
                s80 s80Var = (s80) arrayList.get(iIntValue);
                if (rect == null || rect2.contains(rect)) {
                    if (rect2.contains(s80Var.c)) {
                        Rect rect3 = ((s80) arrayList.get(iE)).c;
                        Rect rect4 = s80Var.c;
                        if (rect3.contains(rect4)) {
                            int iK = K(arrayList, arrayList3, rect2, rect4);
                            s80 s80VarM = M(iIntValue, iL, arrayList);
                            r80 r80Var = this.v;
                            if (r80Var != null) {
                                r80Var.close();
                            }
                            ArrayList arrayListI = I(iL, arrayList);
                            AccessibilityNodeInfo accessibilityNodeInfo = s80Var.a;
                            AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
                            AccessibilityNodeInfo accessibilityNodeInfoObtain2 = s80VarM == null ? null : AccessibilityNodeInfo.obtain(s80VarM.a);
                            boolean zA = s80Var.f.a(accessibilityNodeInfo);
                            AccessibilityNodeInfo accessibilityNodeInfoObtain3 = iK < 0 ? null : AccessibilityNodeInfo.obtain(((s80) arrayList.get(iK)).a);
                            new Rect(rect2);
                            r80 r80Var2 = new r80(accessibilityNodeInfoObtain, accessibilityNodeInfoObtain2, zA, accessibilityNodeInfoObtain3, new Rect(rect4), accessibilityNodeInfo.getWindowId(), arrayListI);
                            r80Var2.n = new p80(arrayList, iL, arrayListI, 1);
                            this.v = r80Var2;
                            if (z && arrayList2.size() == 1 && this.w != null && L(iE, arrayList, true) == iL) {
                                we0 we0Var = (we0) this.w.apply(arrayListI);
                                r80Var2.m = we0Var;
                                if (we0Var != null) {
                                    r80 r80Var3 = this.k == this.j.getAsLong() ? this.v : null;
                                    if (r80Var3 != null) {
                                        this.v = null;
                                    }
                                    return r80Var3;
                                }
                            }
                            return null;
                        }
                    }
                }
            }
        }
        return null;
    }

    public final void V(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityNodeInfo accessibilityNodeInfo2, Rect rect) {
        if (this.k == this.j.getAsLong() && this.l == accessibilityNodeInfo.getWindowId()) {
            D();
            this.n = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
            this.o = accessibilityNodeInfo2 == null ? null : AccessibilityNodeInfo.obtain(accessibilityNodeInfo2);
            this.p = rect != null ? new Rect(rect) : null;
        }
    }

    public final void W(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2, long j) {
        int i;
        Y(accessibilityNodeInfo.getWindowId());
        if (this.k != j) {
            return;
        }
        AccessibilityNodeInfo accessibilityNodeInfo2 = this.q;
        if (accessibilityNodeInfo2 != null) {
            accessibilityNodeInfo2.recycle();
        }
        this.q = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
        this.r = charSequence;
        this.s = charSequence2;
        if (z) {
            i = z2 ? 1 : -1;
        } else {
            i = 0;
        }
        this.t = i;
    }

    public final void X(AccessibilityNodeInfo accessibilityNodeInfo) {
        Y(accessibilityNodeInfo.getWindowId());
        AccessibilityNodeInfo accessibilityNodeInfo2 = this.m;
        if (accessibilityNodeInfo2 != null) {
            accessibilityNodeInfo2.recycle();
        }
        this.m = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
    }

    public final void Y(int i) {
        long asLong = this.j.getAsLong();
        if (this.l == i && this.k == asLong) {
            return;
        }
        C();
        this.l = i;
        this.k = asLong;
    }

    public final boolean a() {
        f80 f80Var = this.u;
        if (f80Var == null || !(!f80Var.b)) {
            return true;
        }
        long jNanoTime = System.nanoTime();
        if (f80Var.b || jNanoTime - f80Var.a < 45000000) {
            return true;
        }
        f80Var.e = true;
        return false;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        C();
        this.k = Long.MIN_VALUE;
        this.l = Integer.MIN_VALUE;
    }
}
