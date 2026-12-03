package x;

import android.graphics.Rect;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class m20 {
    public static final ThreadLocal a = new ThreadLocal();
    public static final ThreadLocal b = new ThreadLocal();
    public static final ThreadLocal c = new ThreadLocal();
    public static final vf0 d = new vf0(2);
    public static final ThreadLocal e = new ThreadLocal();

    public static String a(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo == null ? "" : b20.a(accessibilityNodeInfo.getText(), accessibilityNodeInfo.getContentDescription());
    }

    public static Rect b(AccessibilityNodeInfo accessibilityNodeInfo) {
        Rect rect = new Rect();
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.getBoundsInScreen(rect);
        }
        return rect;
    }

    public static k20 c(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityNodeInfo accessibilityNodeInfo2, yc0 yc0Var, l20 l20Var, String str) throws Throwable {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        int i;
        int i2;
        String strD;
        String strD2;
        String strD3;
        ArrayList arrayList4;
        Rect rectB = b(accessibilityNodeInfo);
        Rect rectB2 = b(accessibilityNodeInfo2);
        if (rectB.isEmpty() || rectB2.isEmpty() || !rectB.contains(rectB2)) {
            return null;
        }
        final ArrayList<String> arrayList5 = new ArrayList();
        final ArrayList arrayList6 = new ArrayList();
        final ArrayList arrayList7 = new ArrayList();
        final ArrayList arrayList8 = new ArrayList();
        final ArrayList arrayList9 = new ArrayList();
        final ArrayList arrayList10 = new ArrayList();
        Integer num = (Integer) a.get();
        int iIntValue = num == null ? 15 : num.intValue();
        int i3 = Boolean.TRUE.equals(b.get()) ? 15 : iIntValue;
        int windowId = accessibilityNodeInfo2.getWindowId();
        String strE = str != null ? str : l20Var.E(windowId, accessibilityNodeInfo);
        if (strE == null) {
            l20Var.C(accessibilityNodeInfo, windowId, yc0Var);
        }
        if (strE == null) {
            strE = l20Var.l;
        }
        boolean z = !i(strE);
        String strD4 = (z || (i3 & 1) == 0) ? null : l20Var.D(accessibilityNodeInfo, "tv_pickup_distance_time", windowId);
        String strD5 = (z || (i3 & 2) == 0) ? null : l20Var.D(accessibilityNodeInfo, "tv_drop_distance_time", windowId);
        String strD6 = (z || (i3 & 8) == 0) ? null : l20Var.D(accessibilityNodeInfo, "tv_detail_pickup_address", windowId);
        String strD7 = (z || (i3 & 4) == 0) ? null : l20Var.D(accessibilityNodeInfo, "tv_detail_drop_address", windowId);
        if (strD4 != null) {
            arrayList7.add(strD4);
        }
        if (strD5 != null) {
            arrayList8.add(strD5);
        }
        if (strD6 != null) {
            arrayList9.add(strD6);
        }
        if (strD7 != null) {
            arrayList10.add(strD7);
        }
        boolean z2 = strD4 != null && f10.a(arrayList7) >= 0.0f;
        boolean z3 = strD5 != null && f10.a(arrayList8) >= 0.0f;
        boolean zK = o6.k(iIntValue, i(strE), z2, z3, strD7 != null, strD6 != null);
        if (strE != null && i(strE)) {
            arrayList6.add(strE);
        }
        if (zK && !yc0Var.getAsBoolean()) {
            arrayList5.addAll(arrayList6);
            arrayList5.addAll(arrayList7);
            arrayList5.addAll(arrayList8);
            arrayList5.addAll(arrayList9);
            arrayList5.addAll(arrayList10);
            return new k20(accessibilityNodeInfo2, rectB, !b20.c(a(accessibilityNodeInfo2)).isEmpty(), true, arrayList5, arrayList6, arrayList7, arrayList8, arrayList9, arrayList10);
        }
        final j20 j20Var = new j20(arrayList6, z2, z3);
        boolean z4 = !b20.c(a(accessibilityNodeInfo2)).isEmpty();
        ArrayList arrayList11 = arrayList6;
        final int i4 = iIntValue;
        oo0.F(accessibilityNodeInfo, l20Var, 127, yc0Var, new e20(windowId, 1), new Predicate() { // from class: x.g20
            /* JADX WARN: Code duplicated, block: B:43:0x00b2  */
            /* JADX WARN: Code duplicated, block: B:45:0x00ba  */
            /* JADX WARN: Code duplicated, block: B:47:0x00c2  */
            /* JADX WARN: Code duplicated, block: B:49:0x00c9  */
            /* JADX WARN: Code duplicated, block: B:51:0x00d1  */
            /* JADX WARN: Code duplicated, block: B:52:0x00d3  */
            /* JADX WARN: Code duplicated, block: B:54:0x00d7  */
            /* JADX WARN: Code duplicated, block: B:56:0x00df  */
            /* JADX WARN: Code duplicated, block: B:59:0x00e9  */
            /* JADX WARN: Code duplicated, block: B:61:0x00f1  */
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                String string;
                List list;
                boolean z5;
                int i5 = i4;
                AccessibilityNodeInfo accessibilityNodeInfo4 = (AccessibilityNodeInfo) obj;
                if (!accessibilityNodeInfo4.isVisibleToUser()) {
                    return false;
                }
                CharSequence text = accessibilityNodeInfo4.getText();
                CharSequence contentDescription = accessibilityNodeInfo4.getContentDescription();
                Pattern pattern = b20.a;
                if (text == null || text.toString().trim().isEmpty()) {
                    string = contentDescription == null ? "" : contentDescription.toString();
                } else {
                    string = text.toString();
                }
                String strTrim = string.trim();
                boolean zIsEmpty = strTrim.isEmpty();
                j20 j20Var2 = j20Var;
                List list2 = arrayList6;
                List list3 = arrayList9;
                List list4 = arrayList10;
                if (!zIsEmpty) {
                    j20Var2.a |= strTrim.indexOf(8377) >= 0;
                    arrayList5.add(strTrim);
                    String viewIdResourceName = accessibilityNodeInfo4.getViewIdResourceName();
                    if (viewIdResourceName != null) {
                        if (viewIdResourceName.endsWith("/tv_compact_price") && !list2.contains(strTrim)) {
                            String strA = z10.a(accessibilityNodeInfo4.getText(), accessibilityNodeInfo4.getContentDescription(), true);
                            if (strA != null) {
                                strTrim = strA;
                            }
                            if (!list2.contains(strTrim)) {
                                list2.add(strTrim);
                            }
                        } else if (viewIdResourceName.endsWith("/tv_pickup_distance_time")) {
                            List list5 = arrayList7;
                            if (!list5.contains(strTrim)) {
                                list5.add(strTrim);
                                if (!j20Var2.b) {
                                    j20Var2.b = f10.a(list5) >= 0.0f;
                                }
                            } else if (viewIdResourceName.endsWith("/tv_drop_distance_time")) {
                                list = arrayList8;
                                if (!list.contains(strTrim)) {
                                    list.add(strTrim);
                                    if (!j20Var2.c) {
                                        if (f10.a(list) >= 0.0f) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        j20Var2.c = z5;
                                    }
                                } else if (!viewIdResourceName.endsWith("/tv_detail_pickup_address") && !list3.contains(strTrim)) {
                                    list3.add(strTrim);
                                } else if (viewIdResourceName.endsWith("/tv_detail_drop_address") && !list4.contains(strTrim)) {
                                    list4.add(strTrim);
                                }
                            } else if (!viewIdResourceName.endsWith("/tv_detail_pickup_address")) {
                                if (viewIdResourceName.endsWith("/tv_detail_drop_address")) {
                                    list4.add(strTrim);
                                }
                            } else if (viewIdResourceName.endsWith("/tv_detail_drop_address")) {
                                list4.add(strTrim);
                            }
                        } else if (viewIdResourceName.endsWith("/tv_drop_distance_time")) {
                            list = arrayList8;
                            if (!list.contains(strTrim)) {
                                list.add(strTrim);
                                if (!j20Var2.c) {
                                    if (f10.a(list) >= 0.0f) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    j20Var2.c = z5;
                                }
                            } else if (!viewIdResourceName.endsWith("/tv_detail_pickup_address")) {
                                if (viewIdResourceName.endsWith("/tv_detail_drop_address")) {
                                    list4.add(strTrim);
                                }
                            } else if (viewIdResourceName.endsWith("/tv_detail_drop_address")) {
                                list4.add(strTrim);
                            }
                        } else if (!viewIdResourceName.endsWith("/tv_detail_pickup_address")) {
                            if (viewIdResourceName.endsWith("/tv_detail_drop_address")) {
                                list4.add(strTrim);
                            }
                        } else if (viewIdResourceName.endsWith("/tv_detail_drop_address")) {
                            list4.add(strTrim);
                        }
                    }
                }
                return j20Var2.a && o6.k(i5, list2.isEmpty() ^ true, j20Var2.b, j20Var2.c, list4.isEmpty() ^ true, list3.isEmpty() ^ true);
            }
        });
        if (yc0Var.getAsBoolean()) {
            return null;
        }
        if (arrayList11.isEmpty()) {
            for (String str2 : arrayList5) {
                if (str2.contains("₹") || str2.toUpperCase(Locale.ROOT).matches(".*\\bRS\\.?\\s*\\d+.*")) {
                    arrayList4 = arrayList11;
                    arrayList4.add(str2);
                } else {
                    arrayList4 = arrayList11;
                }
                arrayList11 = arrayList4;
            }
        }
        ArrayList arrayList12 = arrayList11;
        if (arrayList12.isEmpty()) {
            return null;
        }
        if (z) {
            if ((iIntValue & 1) == 0 || f10.a(arrayList7) >= 0.0f || yc0Var.getAsBoolean()) {
                accessibilityNodeInfo3 = accessibilityNodeInfo;
                arrayList3 = arrayList7;
                i = windowId;
                i2 = 0;
            } else {
                accessibilityNodeInfo3 = accessibilityNodeInfo;
                i = windowId;
                i2 = 0;
                String strD8 = l20Var.D(accessibilityNodeInfo3, "tv_pickup_distance_time", i);
                arrayList3 = arrayList7;
                if (strD8 != null && !arrayList3.contains(strD8)) {
                    arrayList3.add(0, strD8);
                }
            }
            if ((iIntValue & 2) == 0 || f10.a(arrayList8) >= 0.0f || yc0Var.getAsBoolean() || (strD3 = l20Var.D(accessibilityNodeInfo3, "tv_drop_distance_time", i)) == null) {
                arrayList2 = arrayList8;
            } else {
                arrayList2 = arrayList8;
                if (!arrayList2.contains(strD3)) {
                    arrayList2.add(i2, strD3);
                }
            }
            if ((iIntValue & 8) == 0 || !arrayList9.isEmpty() || yc0Var.getAsBoolean() || (strD2 = l20Var.D(accessibilityNodeInfo3, "tv_detail_pickup_address", i)) == null) {
                arrayList = arrayList9;
            } else {
                arrayList = arrayList9;
                if (!arrayList.contains(strD2)) {
                    arrayList.add(i2, strD2);
                }
            }
            if ((iIntValue & 4) != 0 && arrayList10.isEmpty() && !yc0Var.getAsBoolean() && (strD = l20Var.D(accessibilityNodeInfo3, "tv_detail_drop_address", i)) != null && !arrayList10.contains(strD)) {
                arrayList10.add(i2, strD);
            }
            if (yc0Var.getAsBoolean()) {
                return null;
            }
        } else {
            arrayList = arrayList9;
            arrayList2 = arrayList8;
            arrayList3 = arrayList7;
        }
        return new k20(accessibilityNodeInfo2, rectB, z4, j20Var.a, arrayList5, arrayList12, arrayList3, arrayList2, arrayList, arrayList10);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x008d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0092  */
    /* JADX WARN: Code duplicated, block: B:62:0x0097  */
    public static k20 d(AccessibilityNodeInfo accessibilityNodeInfo, yc0 yc0Var, l20 l20Var) throws Throwable {
        AccessibilityNodeInfo accessibilityNodeInfoN;
        AccessibilityNodeInfo accessibilityNodeInfoObtain;
        Throwable th;
        AccessibilityNodeInfo accessibilityNodeInfoObtain2 = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
        accessibilityNodeInfo = null;
        AccessibilityNodeInfo accessibilityNodeInfo2 = null;
        int i = 0;
        AccessibilityNodeInfo accessibilityNodeInfoObtain3 = null;
        while (true) {
            if (i < 3) {
                try {
                    if (yc0Var.getAsBoolean()) {
                        if (accessibilityNodeInfoObtain2 != null) {
                            accessibilityNodeInfoObtain2.recycle();
                        }
                        if (accessibilityNodeInfoObtain3 != null) {
                            accessibilityNodeInfoObtain3.recycle();
                        }
                        return null;
                    }
                    accessibilityNodeInfoN = n(accessibilityNodeInfoObtain2, l20Var);
                    if (k(accessibilityNodeInfoN) && accessibilityNodeInfoN.getWindowId() == accessibilityNodeInfo.getWindowId()) {
                        accessibilityNodeInfoObtain2.recycle();
                        if (accessibilityNodeInfoObtain3 == null) {
                            try {
                                accessibilityNodeInfoObtain3 = AccessibilityNodeInfo.obtain(accessibilityNodeInfoN);
                            } catch (Throwable th2) {
                                th = th2;
                                accessibilityNodeInfoObtain2 = accessibilityNodeInfoN;
                                if (accessibilityNodeInfoObtain2 != null) {
                                    accessibilityNodeInfoObtain2.recycle();
                                }
                                if (accessibilityNodeInfoObtain3 != null) {
                                    accessibilityNodeInfoObtain3.recycle();
                                }
                                if (accessibilityNodeInfo2 != null) {
                                    accessibilityNodeInfo2.recycle();
                                }
                                throw th;
                            }
                        }
                        if (e(accessibilityNodeInfoN, yc0Var, l20Var)) {
                            accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfoN);
                            break;
                        }
                        i++;
                        accessibilityNodeInfoObtain2 = accessibilityNodeInfoN;
                    }
                    if (accessibilityNodeInfoN != null) {
                        accessibilityNodeInfoN.recycle();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (accessibilityNodeInfoObtain2 != null) {
                        accessibilityNodeInfoObtain2.recycle();
                    }
                    if (accessibilityNodeInfoObtain3 != null) {
                        accessibilityNodeInfoObtain3.recycle();
                    }
                    if (accessibilityNodeInfo2 != null) {
                        accessibilityNodeInfo2.recycle();
                    }
                    throw th;
                }
            }
            accessibilityNodeInfoN = accessibilityNodeInfoObtain2;
            accessibilityNodeInfoObtain = null;
            break;
        }
        try {
            if (yc0Var.getAsBoolean()) {
                if (accessibilityNodeInfoN != null) {
                    accessibilityNodeInfoN.recycle();
                }
                if (accessibilityNodeInfoObtain3 != null) {
                    accessibilityNodeInfoObtain3.recycle();
                }
                if (accessibilityNodeInfoObtain != null) {
                    accessibilityNodeInfoObtain.recycle();
                }
                return null;
            }
            AccessibilityNodeInfo accessibilityNodeInfo3 = accessibilityNodeInfoObtain != null ? accessibilityNodeInfoObtain : accessibilityNodeInfoObtain3;
            k20 k20VarC = accessibilityNodeInfo3 != null ? c(accessibilityNodeInfo3, accessibilityNodeInfo, yc0Var, l20Var, null) : null;
            if (accessibilityNodeInfoN != null) {
                accessibilityNodeInfoN.recycle();
            }
            if (accessibilityNodeInfoObtain3 != null) {
                accessibilityNodeInfoObtain3.recycle();
            }
            if (accessibilityNodeInfoObtain != null) {
                accessibilityNodeInfoObtain.recycle();
            }
            return k20VarC;
        } catch (Throwable th4) {
            th = th4;
            accessibilityNodeInfo2 = accessibilityNodeInfoObtain;
            accessibilityNodeInfoObtain2 = accessibilityNodeInfoN;
            if (accessibilityNodeInfoObtain2 != null) {
                accessibilityNodeInfoObtain2.recycle();
            }
            if (accessibilityNodeInfoObtain3 != null) {
                accessibilityNodeInfoObtain3.recycle();
            }
            if (accessibilityNodeInfo2 != null) {
                accessibilityNodeInfo2.recycle();
            }
            throw th;
        }
    }

    public static boolean e(AccessibilityNodeInfo accessibilityNodeInfo, yc0 yc0Var, l20 l20Var) throws Throwable {
        int i = 0;
        if (!k(accessibilityNodeInfo)) {
            return false;
        }
        int windowId = accessibilityNodeInfo.getWindowId();
        if (i(l20Var.E(windowId, accessibilityNodeInfo))) {
            return true;
        }
        if (yc0Var.getAsBoolean()) {
            return false;
        }
        l20Var.C(accessibilityNodeInfo, windowId, yc0Var);
        if (l20Var.k) {
            return true;
        }
        return oo0.F(accessibilityNodeInfo, l20Var, 127, yc0Var, new e20(windowId, 2), new h20(i));
    }

    public static AccessibilityNodeInfo f(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityNodeInfo accessibilityNodeInfo2, l20 l20Var, yc0 yc0Var) {
        AccessibilityNodeInfo[] accessibilityNodeInfoArr = new AccessibilityNodeInfo[1];
        AccessibilityNodeInfo[] accessibilityNodeInfoArr2 = new AccessibilityNodeInfo[1];
        try {
            oo0.E(accessibilityNodeInfo, l20Var, 191, yc0Var, new e20(accessibilityNodeInfo.getWindowId(), 0), new f20(accessibilityNodeInfo2, accessibilityNodeInfoArr2, accessibilityNodeInfoArr));
            if (yc0Var.getAsBoolean()) {
                AccessibilityNodeInfo accessibilityNodeInfo3 = accessibilityNodeInfoArr2[0];
                if (accessibilityNodeInfo3 != null) {
                    accessibilityNodeInfo3.recycle();
                }
                AccessibilityNodeInfo accessibilityNodeInfo4 = accessibilityNodeInfoArr[0];
                if (accessibilityNodeInfo4 != null) {
                    accessibilityNodeInfo4.recycle();
                }
                return null;
            }
            AccessibilityNodeInfo accessibilityNodeInfo5 = accessibilityNodeInfoArr2[0];
            if (accessibilityNodeInfo5 != null) {
                accessibilityNodeInfoArr2[0] = null;
                AccessibilityNodeInfo accessibilityNodeInfo6 = accessibilityNodeInfoArr[0];
                if (accessibilityNodeInfo6 != null) {
                    accessibilityNodeInfo6.recycle();
                }
                return accessibilityNodeInfo5;
            }
            AccessibilityNodeInfo accessibilityNodeInfo7 = accessibilityNodeInfoArr[0];
            accessibilityNodeInfoArr[0] = null;
            AccessibilityNodeInfo accessibilityNodeInfo8 = accessibilityNodeInfoArr2[0];
            if (accessibilityNodeInfo8 != null) {
                accessibilityNodeInfo8.recycle();
            }
            AccessibilityNodeInfo accessibilityNodeInfo9 = accessibilityNodeInfoArr[0];
            if (accessibilityNodeInfo9 != null) {
                accessibilityNodeInfo9.recycle();
            }
            return accessibilityNodeInfo7;
        } catch (Throwable th) {
            AccessibilityNodeInfo accessibilityNodeInfo10 = accessibilityNodeInfoArr2[0];
            if (accessibilityNodeInfo10 != null) {
                accessibilityNodeInfo10.recycle();
            }
            AccessibilityNodeInfo accessibilityNodeInfo11 = accessibilityNodeInfoArr[0];
            if (accessibilityNodeInfo11 != null) {
                accessibilityNodeInfo11.recycle();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static AccessibilityNodeInfo g(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityNodeInfo accessibilityNodeInfo2) throws Throwable {
        List<AccessibilityNodeInfo> listN;
        AccessibilityNodeInfo accessibilityNodeInfoObtain;
        List<AccessibilityNodeInfo> list = null;
        try {
            listN = a10.n(accessibilityNodeInfo, "Accept", true);
            if (listN == null) {
                if (listN != null) {
                    for (AccessibilityNodeInfo accessibilityNodeInfo3 : listN) {
                        if (accessibilityNodeInfo3 != null) {
                            try {
                                accessibilityNodeInfo3.recycle();
                            } catch (RuntimeException unused) {
                            }
                        }
                    }
                }
                return null;
            }
            try {
                try {
                    accessibilityNodeInfoObtain = null;
                    for (AccessibilityNodeInfo accessibilityNodeInfo4 : listN) {
                        try {
                            if (accessibilityNodeInfoObtain == null && accessibilityNodeInfo4 != null && !accessibilityNodeInfo4.equals(accessibilityNodeInfo2) && j(accessibilityNodeInfo.getWindowId(), accessibilityNodeInfo4)) {
                                accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo4);
                            }
                        } catch (RuntimeException unused2) {
                            if (accessibilityNodeInfoObtain != null) {
                                accessibilityNodeInfoObtain.recycle();
                            }
                            if (listN != null) {
                                for (AccessibilityNodeInfo accessibilityNodeInfo5 : listN) {
                                    if (accessibilityNodeInfo5 != null) {
                                        try {
                                            accessibilityNodeInfo5.recycle();
                                        } catch (RuntimeException unused3) {
                                        }
                                    }
                                }
                            }
                            return null;
                        }
                    }
                    for (AccessibilityNodeInfo accessibilityNodeInfo6 : listN) {
                        if (accessibilityNodeInfo6 != null) {
                            try {
                                accessibilityNodeInfo6.recycle();
                            } catch (RuntimeException unused4) {
                            }
                        }
                    }
                    return accessibilityNodeInfoObtain;
                } catch (Throwable th) {
                    th = th;
                    list = listN;
                    if (list != null) {
                        for (AccessibilityNodeInfo accessibilityNodeInfo7 : list) {
                            if (accessibilityNodeInfo7 != null) {
                                try {
                                    accessibilityNodeInfo7.recycle();
                                } catch (RuntimeException unused5) {
                                }
                            }
                        }
                    }
                    throw th;
                }
            } catch (RuntimeException unused6) {
                accessibilityNodeInfoObtain = null;
            }
        } catch (RuntimeException unused7) {
            listN = null;
            accessibilityNodeInfoObtain = null;
        } catch (Throwable th2) {
            th = th2;
            if (list != null) {
                while (r7.hasNext()) {
                    if (accessibilityNodeInfo7 != null) {
                        accessibilityNodeInfo7.recycle();
                    }
                }
            }
            throw th;
        }
    }

    public static AccessibilityNodeInfo h(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityNodeInfo accessibilityNodeInfo2, l20 l20Var, yc0 yc0Var) {
        final AccessibilityNodeInfo[] accessibilityNodeInfoArr = new AccessibilityNodeInfo[1];
        try {
            if (k(accessibilityNodeInfo2) && accessibilityNodeInfo2.getWindowId() >= 0 && accessibilityNodeInfo.getWindowId() == accessibilityNodeInfo2.getWindowId() && !accessibilityNodeInfo2.equals(accessibilityNodeInfo) && accessibilityNodeInfo2.isVisibleToUser() && accessibilityNodeInfo2.getChildCount() != 0) {
                final Rect rectB = b(accessibilityNodeInfo2);
                Rect rectB2 = b(accessibilityNodeInfo);
                if (!rectB.isEmpty() && !rectB.equals(rectB2) && rectB2.contains(rectB)) {
                    final int windowId = accessibilityNodeInfo.getWindowId();
                    oo0.F(accessibilityNodeInfo2, l20Var, 24, yc0Var, new e20(windowId, 3), new Predicate() { // from class: x.i20
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) obj;
                            if (!m20.j(windowId, accessibilityNodeInfo3)) {
                                return false;
                            }
                            if (!rectB.contains(m20.b(accessibilityNodeInfo3))) {
                                return false;
                            }
                            accessibilityNodeInfoArr[0] = AccessibilityNodeInfo.obtain(accessibilityNodeInfo3);
                            return true;
                        }
                    });
                    return accessibilityNodeInfoArr[0];
                }
            }
            return null;
        } catch (RuntimeException unused) {
            AccessibilityNodeInfo accessibilityNodeInfo3 = accessibilityNodeInfoArr[0];
            if (accessibilityNodeInfo3 != null) {
                accessibilityNodeInfo3.recycle();
            }
            return null;
        }
    }

    public static boolean i(String str) {
        if (str == null) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (Character.isDigit(str.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    public static boolean j(int i, AccessibilityNodeInfo accessibilityNodeInfo) {
        return k(accessibilityNodeInfo) && accessibilityNodeInfo.getWindowId() == i && accessibilityNodeInfo.isVisibleToUser() && accessibilityNodeInfo.isEnabled() && !b(accessibilityNodeInfo).isEmpty() && !b20.c(a(accessibilityNodeInfo)).isEmpty();
    }

    public static boolean k(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence packageName;
        return (accessibilityNodeInfo == null || (packageName = accessibilityNodeInfo.getPackageName()) == null || !"com.olacabs.oladriver".contentEquals(packageName)) ? false : true;
    }

    public static k20 l(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityNodeInfo accessibilityNodeInfo2, yc0 yc0Var) {
        if (!k(accessibilityNodeInfo) || !k(accessibilityNodeInfo2) || accessibilityNodeInfo2.getWindowId() != accessibilityNodeInfo.getWindowId() || !accessibilityNodeInfo2.isVisibleToUser() || b(accessibilityNodeInfo2).isEmpty() || !b20.b(a(accessibilityNodeInfo2)) || yc0Var.getAsBoolean()) {
            return null;
        }
        l20 l20Var = new l20();
        try {
            k20 k20VarD = d(accessibilityNodeInfo2, yc0Var, l20Var);
            l20Var.close();
            return k20VarD;
        } catch (Throwable th) {
            try {
                l20Var.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0132  */
    /* JADX WARN: Code duplicated, block: B:108:0x0137  */
    /* JADX WARN: Code duplicated, block: B:112:0x0140  */
    /* JADX WARN: Code duplicated, block: B:114:0x0145  */
    /* JADX WARN: Code duplicated, block: B:117:0x00c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x008f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x00fb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x00eb A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x003d  */
    /* JADX WARN: Code duplicated, block: B:21:0x005b A[Catch: all -> 0x006c, TryCatch #6 {all -> 0x006c, blocks: (B:19:0x0046, B:21:0x005b, B:23:0x0061, B:25:0x0067, B:29:0x0072, B:31:0x0079, B:33:0x007f), top: B:121:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:31:0x0079 A[Catch: all -> 0x006c, TryCatch #6 {all -> 0x006c, blocks: (B:19:0x0046, B:21:0x005b, B:23:0x0061, B:25:0x0067, B:29:0x0072, B:31:0x0079, B:33:0x007f), top: B:121:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    /* JADX WARN: Code duplicated, block: B:46:0x009d  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a9 A[Catch: all -> 0x00e8, TRY_ENTER, TryCatch #5 {all -> 0x00e8, blocks: (B:41:0x008f, B:52:0x00a9, B:54:0x00b3, B:57:0x00be, B:74:0x00ed), top: B:119:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00b3 A[Catch: all -> 0x00e8, TryCatch #5 {all -> 0x00e8, blocks: (B:41:0x008f, B:52:0x00a9, B:54:0x00b3, B:57:0x00be, B:74:0x00ed), top: B:119:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00cf A[Catch: all -> 0x00c8, TryCatch #4 {all -> 0x00c8, blocks: (B:59:0x00c3, B:64:0x00cf, B:68:0x00df, B:66:0x00d9), top: B:117:0x00c3 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00d9 A[Catch: all -> 0x00c8, TryCatch #4 {all -> 0x00c8, blocks: (B:59:0x00c3, B:64:0x00cf, B:68:0x00df, B:66:0x00d9), top: B:117:0x00c3 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ed A[Catch: all -> 0x00e8, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x00e8, blocks: (B:41:0x008f, B:52:0x00a9, B:54:0x00b3, B:57:0x00be, B:74:0x00ed), top: B:119:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:77:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:85:0x0107  */
    /* JADX WARN: Code duplicated, block: B:87:0x010c  */
    public static k20 m(AccessibilityNodeInfo accessibilityNodeInfo, yc0 yc0Var, CharSequence charSequence, CharSequence charSequence2) throws Throwable {
        AccessibilityNodeInfo accessibilityNodeInfoObtain;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        AccessibilityNodeInfo accessibilityNodeInfoObtain2;
        l20 l20Var;
        boolean z;
        String strA;
        int i;
        AccessibilityNodeInfo accessibilityNodeInfoN;
        AccessibilityNodeInfo accessibilityNodeInfoObtain3;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        k20 k20VarC;
        AccessibilityNodeInfo accessibilityNodeInfo4 = null;
        if (k(accessibilityNodeInfo) && !yc0Var.getAsBoolean()) {
            a10 a10Var = (a10) a10.k.get();
            if (a10Var == null) {
                accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
                l20Var = new l20();
                Rect rectB = b(accessibilityNodeInfo);
                String strA2 = b20.a(charSequence, charSequence2);
                z = true;
                if ("com.olacabs.oladriver:id/tv_compact_price".equals(accessibilityNodeInfo.getViewIdResourceName())) {
                    strA = null;
                } else {
                    strA = null;
                }
                i = 0;
                if (accessibilityNodeInfo.isVisibleToUser()) {
                    z = false;
                } else {
                    z = false;
                }
                accessibilityNodeInfoObtain2 = null;
                while (true) {
                    if (i < 3) {
                        if (yc0Var.getAsBoolean()) {
                            l20Var.close();
                            accessibilityNodeInfoObtain.recycle();
                            if (accessibilityNodeInfoObtain2 != null) {
                                accessibilityNodeInfoObtain2.recycle();
                            }
                            return null;
                        }
                        accessibilityNodeInfoN = n(accessibilityNodeInfoObtain, l20Var);
                        if (!k(accessibilityNodeInfoN)) {
                            accessibilityNodeInfoObtain.recycle();
                            if (accessibilityNodeInfoObtain2 == null) {
                                accessibilityNodeInfoObtain2 = AccessibilityNodeInfo.obtain(accessibilityNodeInfoN);
                            }
                            if (!z) {
                                i++;
                                accessibilityNodeInfoObtain = accessibilityNodeInfoN;
                            } else {
                                i++;
                                accessibilityNodeInfoObtain = accessibilityNodeInfoN;
                            }
                            accessibilityNodeInfoObtain3 = AccessibilityNodeInfo.obtain(accessibilityNodeInfoN);
                            if (accessibilityNodeInfoObtain3 != null) {
                                accessibilityNodeInfo3 = accessibilityNodeInfoObtain3;
                            } else {
                                accessibilityNodeInfo3 = accessibilityNodeInfoObtain2;
                            }
                            if (accessibilityNodeInfo3 == null) {
                                k20VarC = null;
                            } else {
                                k20VarC = c(accessibilityNodeInfo3, accessibilityNodeInfo, yc0Var, l20Var, strA);
                            }
                            l20Var.close();
                            accessibilityNodeInfoN.recycle();
                            if (accessibilityNodeInfoObtain2 != null) {
                                accessibilityNodeInfoObtain2.recycle();
                            }
                            if (accessibilityNodeInfoObtain3 != null) {
                                accessibilityNodeInfoObtain3.recycle();
                            }
                            return k20VarC;
                        }
                        if (accessibilityNodeInfoN != null) {
                            accessibilityNodeInfoN.recycle();
                        }
                        accessibilityNodeInfoObtain.recycle();
                        if (accessibilityNodeInfoObtain2 != null) {
                            accessibilityNodeInfoObtain2.recycle();
                        }
                        if (accessibilityNodeInfo2 != null) {
                            accessibilityNodeInfo2.recycle();
                        }
                    }
                    accessibilityNodeInfoN = accessibilityNodeInfoObtain;
                    accessibilityNodeInfoObtain3 = null;
                    if (accessibilityNodeInfoObtain3 != null) {
                        accessibilityNodeInfo3 = accessibilityNodeInfoObtain3;
                    } else {
                        accessibilityNodeInfo3 = accessibilityNodeInfoObtain2;
                    }
                    if (accessibilityNodeInfo3 == null) {
                        k20VarC = null;
                    } else {
                        k20VarC = c(accessibilityNodeInfo3, accessibilityNodeInfo, yc0Var, l20Var, strA);
                    }
                    l20Var.close();
                    accessibilityNodeInfoN.recycle();
                    if (accessibilityNodeInfoObtain2 != null) {
                        accessibilityNodeInfoObtain2.recycle();
                    }
                    if (accessibilityNodeInfoObtain3 != null) {
                        accessibilityNodeInfoObtain3.recycle();
                    }
                    return k20VarC;
                }
            }
            if (a10Var.g != a10Var.f.getAsLong()) {
                accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
                try {
                    l20Var = new l20();
                    try {
                        Rect rectB2 = b(accessibilityNodeInfo);
                        String strA3 = b20.a(charSequence, charSequence2);
                        z = true;
                        if ("com.olacabs.oladriver:id/tv_compact_price".equals(accessibilityNodeInfo.getViewIdResourceName()) || !accessibilityNodeInfo.isVisibleToUser() || rectB2.isEmpty()) {
                            strA = null;
                        } else {
                            strA = z10.a(charSequence, charSequence2, true);
                        }
                        i = 0;
                        if (accessibilityNodeInfo.isVisibleToUser() || rectB2.isEmpty() || (!strA3.contains("₹") && strA == null)) {
                            z = false;
                        }
                        accessibilityNodeInfoObtain2 = null;
                        while (true) {
                            try {
                                if (i < 3) {
                                    try {
                                        if (yc0Var.getAsBoolean()) {
                                            try {
                                                l20Var.close();
                                                accessibilityNodeInfoObtain.recycle();
                                                if (accessibilityNodeInfoObtain2 != null) {
                                                    accessibilityNodeInfoObtain2.recycle();
                                                }
                                                return null;
                                            } catch (RuntimeException unused) {
                                                accessibilityNodeInfo2 = null;
                                            } catch (Throwable th) {
                                                th = th;
                                                accessibilityNodeInfo2 = null;
                                                accessibilityNodeInfo4 = accessibilityNodeInfoObtain2;
                                                accessibilityNodeInfoObtain.recycle();
                                                if (accessibilityNodeInfo4 != null) {
                                                    accessibilityNodeInfo4.recycle();
                                                }
                                                if (accessibilityNodeInfo2 != null) {
                                                    accessibilityNodeInfo2.recycle();
                                                }
                                                throw th;
                                            }
                                        } else {
                                            accessibilityNodeInfoN = n(accessibilityNodeInfoObtain, l20Var);
                                            if (!k(accessibilityNodeInfoN) && accessibilityNodeInfoN.getWindowId() == accessibilityNodeInfo.getWindowId()) {
                                                accessibilityNodeInfoObtain.recycle();
                                                if (accessibilityNodeInfoObtain2 == null) {
                                                    try {
                                                        accessibilityNodeInfoObtain2 = AccessibilityNodeInfo.obtain(accessibilityNodeInfoN);
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        accessibilityNodeInfo2 = null;
                                                        accessibilityNodeInfoObtain = accessibilityNodeInfoN;
                                                        try {
                                                            try {
                                                                l20Var.close();
                                                            } catch (RuntimeException unused2) {
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                accessibilityNodeInfo4 = accessibilityNodeInfoObtain2;
                                                                accessibilityNodeInfoObtain.recycle();
                                                                if (accessibilityNodeInfo4 != null) {
                                                                    accessibilityNodeInfo4.recycle();
                                                                }
                                                                if (accessibilityNodeInfo2 != null) {
                                                                    accessibilityNodeInfo2.recycle();
                                                                }
                                                                throw th;
                                                            }
                                                        } catch (Throwable th4) {
                                                            th.addSuppressed(th4);
                                                        }
                                                        throw th;
                                                    }
                                                }
                                                if ((!z && b(accessibilityNodeInfoN).contains(rectB2)) || e(accessibilityNodeInfoN, yc0Var, l20Var)) {
                                                    accessibilityNodeInfoObtain3 = AccessibilityNodeInfo.obtain(accessibilityNodeInfoN);
                                                    if (accessibilityNodeInfoObtain3 != null) {
                                                        accessibilityNodeInfo3 = accessibilityNodeInfoObtain3;
                                                    } else {
                                                        accessibilityNodeInfo3 = accessibilityNodeInfoObtain2;
                                                    }
                                                    if (accessibilityNodeInfo3 == null) {
                                                        k20VarC = null;
                                                    } else {
                                                        try {
                                                            k20VarC = c(accessibilityNodeInfo3, accessibilityNodeInfo, yc0Var, l20Var, strA);
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            accessibilityNodeInfo2 = accessibilityNodeInfoObtain3;
                                                            accessibilityNodeInfoObtain = accessibilityNodeInfoN;
                                                            l20Var.close();
                                                            throw th;
                                                        }
                                                    }
                                                    l20Var.close();
                                                    accessibilityNodeInfoN.recycle();
                                                    if (accessibilityNodeInfoObtain2 != null) {
                                                        accessibilityNodeInfoObtain2.recycle();
                                                    }
                                                    if (accessibilityNodeInfoObtain3 != null) {
                                                        accessibilityNodeInfoObtain3.recycle();
                                                    }
                                                    return k20VarC;
                                                }
                                                i++;
                                                accessibilityNodeInfoObtain = accessibilityNodeInfoN;
                                            }
                                            if (accessibilityNodeInfoN != null) {
                                                accessibilityNodeInfoN.recycle();
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        accessibilityNodeInfo2 = null;
                                        l20Var.close();
                                        throw th;
                                    }
                                    accessibilityNodeInfoObtain.recycle();
                                    if (accessibilityNodeInfoObtain2 != null) {
                                        accessibilityNodeInfoObtain2.recycle();
                                    }
                                    if (accessibilityNodeInfo2 != null) {
                                        accessibilityNodeInfo2.recycle();
                                    }
                                }
                                l20Var.close();
                                accessibilityNodeInfoN.recycle();
                                if (accessibilityNodeInfoObtain2 != null) {
                                    accessibilityNodeInfoObtain2.recycle();
                                }
                                if (accessibilityNodeInfoObtain3 != null) {
                                    accessibilityNodeInfoObtain3.recycle();
                                }
                                return k20VarC;
                            } catch (RuntimeException unused3) {
                                accessibilityNodeInfo2 = accessibilityNodeInfoObtain3;
                                accessibilityNodeInfoObtain = accessibilityNodeInfoN;
                            } catch (Throwable th7) {
                                th = th7;
                                accessibilityNodeInfo4 = accessibilityNodeInfoObtain2;
                                accessibilityNodeInfo2 = accessibilityNodeInfoObtain3;
                                accessibilityNodeInfoObtain = accessibilityNodeInfoN;
                                accessibilityNodeInfoObtain.recycle();
                                if (accessibilityNodeInfo4 != null) {
                                    accessibilityNodeInfo4.recycle();
                                }
                                if (accessibilityNodeInfo2 != null) {
                                    accessibilityNodeInfo2.recycle();
                                }
                                throw th;
                            }
                            accessibilityNodeInfoN = accessibilityNodeInfoObtain;
                            accessibilityNodeInfoObtain3 = null;
                            if (accessibilityNodeInfoObtain3 != null) {
                                accessibilityNodeInfo3 = accessibilityNodeInfoObtain3;
                            } else {
                                accessibilityNodeInfo3 = accessibilityNodeInfoObtain2;
                            }
                            if (accessibilityNodeInfo3 == null) {
                                k20VarC = null;
                            } else {
                                k20VarC = c(accessibilityNodeInfo3, accessibilityNodeInfo, yc0Var, l20Var, strA);
                            }
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        accessibilityNodeInfo2 = null;
                        accessibilityNodeInfoObtain2 = null;
                    }
                } catch (RuntimeException unused4) {
                    accessibilityNodeInfo2 = null;
                    accessibilityNodeInfoObtain2 = null;
                } catch (Throwable th9) {
                    th = th9;
                    accessibilityNodeInfo2 = null;
                }
            } else {
                HashSet hashSet = a10Var.i;
                if (!hashSet.contains(accessibilityNodeInfo)) {
                    if (hashSet.size() < 40) {
                        hashSet.add(AccessibilityNodeInfo.obtain(accessibilityNodeInfo));
                    }
                    accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
                    l20Var = new l20();
                    Rect rectB3 = b(accessibilityNodeInfo);
                    String strA4 = b20.a(charSequence, charSequence2);
                    z = true;
                    if ("com.olacabs.oladriver:id/tv_compact_price".equals(accessibilityNodeInfo.getViewIdResourceName())) {
                        strA = null;
                    } else {
                        strA = null;
                    }
                    i = 0;
                    if (accessibilityNodeInfo.isVisibleToUser()) {
                        z = false;
                    } else {
                        z = false;
                    }
                    accessibilityNodeInfoObtain2 = null;
                    while (true) {
                        if (i < 3) {
                            if (yc0Var.getAsBoolean()) {
                                l20Var.close();
                                accessibilityNodeInfoObtain.recycle();
                                if (accessibilityNodeInfoObtain2 != null) {
                                    accessibilityNodeInfoObtain2.recycle();
                                }
                                return null;
                            }
                            accessibilityNodeInfoN = n(accessibilityNodeInfoObtain, l20Var);
                            if (!k(accessibilityNodeInfoN)) {
                                accessibilityNodeInfoObtain.recycle();
                                if (accessibilityNodeInfoObtain2 == null) {
                                    accessibilityNodeInfoObtain2 = AccessibilityNodeInfo.obtain(accessibilityNodeInfoN);
                                }
                                if (!z) {
                                    i++;
                                    accessibilityNodeInfoObtain = accessibilityNodeInfoN;
                                } else {
                                    i++;
                                    accessibilityNodeInfoObtain = accessibilityNodeInfoN;
                                }
                                accessibilityNodeInfoObtain3 = AccessibilityNodeInfo.obtain(accessibilityNodeInfoN);
                                if (accessibilityNodeInfoObtain3 != null) {
                                    accessibilityNodeInfo3 = accessibilityNodeInfoObtain3;
                                } else {
                                    accessibilityNodeInfo3 = accessibilityNodeInfoObtain2;
                                }
                                if (accessibilityNodeInfo3 == null) {
                                    k20VarC = null;
                                } else {
                                    k20VarC = c(accessibilityNodeInfo3, accessibilityNodeInfo, yc0Var, l20Var, strA);
                                }
                                l20Var.close();
                                accessibilityNodeInfoN.recycle();
                                if (accessibilityNodeInfoObtain2 != null) {
                                    accessibilityNodeInfoObtain2.recycle();
                                }
                                if (accessibilityNodeInfoObtain3 != null) {
                                    accessibilityNodeInfoObtain3.recycle();
                                }
                                return k20VarC;
                            }
                            if (accessibilityNodeInfoN != null) {
                                accessibilityNodeInfoN.recycle();
                            }
                            accessibilityNodeInfoObtain.recycle();
                            if (accessibilityNodeInfoObtain2 != null) {
                                accessibilityNodeInfoObtain2.recycle();
                            }
                            if (accessibilityNodeInfo2 != null) {
                                accessibilityNodeInfo2.recycle();
                            }
                        }
                        accessibilityNodeInfoN = accessibilityNodeInfoObtain;
                        accessibilityNodeInfoObtain3 = null;
                        if (accessibilityNodeInfoObtain3 != null) {
                            accessibilityNodeInfo3 = accessibilityNodeInfoObtain3;
                        } else {
                            accessibilityNodeInfo3 = accessibilityNodeInfoObtain2;
                        }
                        if (accessibilityNodeInfo3 == null) {
                            k20VarC = null;
                        } else {
                            k20VarC = c(accessibilityNodeInfo3, accessibilityNodeInfo, yc0Var, l20Var, strA);
                        }
                        l20Var.close();
                        accessibilityNodeInfoN.recycle();
                        if (accessibilityNodeInfoObtain2 != null) {
                            accessibilityNodeInfoObtain2.recycle();
                        }
                        if (accessibilityNodeInfoObtain3 != null) {
                            accessibilityNodeInfoObtain3.recycle();
                        }
                        return k20VarC;
                    }
                }
            }
        }
        return null;
    }

    public static AccessibilityNodeInfo n(AccessibilityNodeInfo accessibilityNodeInfo, l20 l20Var) {
        Map map = (Map) e.get();
        AccessibilityNodeInfo accessibilityNodeInfo2 = map == null ? null : (AccessibilityNodeInfo) map.get(accessibilityNodeInfo);
        if (accessibilityNodeInfo2 != null) {
            return AccessibilityNodeInfo.obtain(accessibilityNodeInfo2);
        }
        return Build.VERSION.SDK_INT >= 33 ? accessibilityNodeInfo.getParent(1) : accessibilityNodeInfo.getParent();
    }
}
