package x;

import android.graphics.Rect;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class e10 {
    public static final String[] a = {"tv_compact_price", "tv_pickup_distance_time", "tv_drop_distance_time", "tv_detail_pickup_address", "tv_detail_drop_address"};
    public static final int b = 5;
    public static final Pattern c = Pattern.compile("₹ ?\\d[\\d,]*(\\.\\d+)?");
    public static final AtomicInteger d = new AtomicInteger();
    public static final ThreadPoolExecutor e;

    static {
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) Executors.newFixedThreadPool(5, new c10(0));
        threadPoolExecutor.prestartAllCoreThreads();
        e = threadPoolExecutor;
    }

    public static Rect a(AccessibilityNodeInfo accessibilityNodeInfo) {
        Rect rect = new Rect();
        accessibilityNodeInfo.getBoundsInScreen(rect);
        return rect;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    public static k20 b(int i, AccessibilityNodeInfo accessibilityNodeInfo, ArrayList arrayList) {
        AccessibilityNodeInfo accessibilityNodeInfo2;
        ?? EmptyList;
        k20 k20Var = null;
        int i2 = 1;
        if (accessibilityNodeInfo == null) {
            List listI = i(i, (List) arrayList.get(0));
            if (listI.size() != 1) {
                return null;
            }
            accessibilityNodeInfo2 = (AccessibilityNodeInfo) listI.get(0);
        } else {
            accessibilityNodeInfo2 = accessibilityNodeInfo;
        }
        Rect rectA = a(accessibilityNodeInfo2);
        if (rectA.isEmpty()) {
            return null;
        }
        AccessibilityNodeInfo accessibilityNodeInfo3 = null;
        AccessibilityNodeInfo accessibilityNodeInfo4 = null;
        for (AccessibilityNodeInfo accessibilityNodeInfo5 : i(i, (List) arrayList.get(b))) {
            Rect rectA2 = a(accessibilityNodeInfo5);
            if (!rectA2.isEmpty() && rectA2.top >= rectA.bottom) {
                String strA = b20.a(accessibilityNodeInfo5.getText(), accessibilityNodeInfo5.getContentDescription());
                if (b20.c(strA).isEmpty()) {
                    if (accessibilityNodeInfo4 == null && b20.b(strA)) {
                        accessibilityNodeInfo4 = accessibilityNodeInfo5;
                    }
                } else if (!accessibilityNodeInfo5.isEnabled()) {
                    continue;
                } else {
                    if (accessibilityNodeInfo3 != null && !a(accessibilityNodeInfo3).equals(rectA2)) {
                        return null;
                    }
                    accessibilityNodeInfo3 = accessibilityNodeInfo5;
                }
            }
        }
        if (accessibilityNodeInfo3 != null) {
            accessibilityNodeInfo4 = accessibilityNodeInfo3;
        }
        if (accessibilityNodeInfo != null && accessibilityNodeInfo4 == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(5);
        Rect rect = new Rect(rectA);
        ArrayList arrayList3 = new ArrayList(5);
        int i3 = 0;
        for (int i4 = 5; i3 < i4; i4 = 5) {
            List listSingletonList = i3 == 0 ? Collections.singletonList(accessibilityNodeInfo2) : i(i, (List) arrayList.get(i3));
            if (i3 != 0 && listSingletonList.size() > 1) {
                return k20Var;
            }
            ArrayList arrayList4 = new ArrayList(1);
            if (!listSingletonList.isEmpty()) {
                AccessibilityNodeInfo accessibilityNodeInfo6 = (AccessibilityNodeInfo) listSingletonList.get(0);
                String strA2 = b20.a(accessibilityNodeInfo6.getText(), accessibilityNodeInfo6.getContentDescription());
                Rect rectA3 = a((AccessibilityNodeInfo) listSingletonList.get(0));
                if (strA2.length() > 0) {
                    arrayList4.add(strA2.trim());
                    arrayList3.add(new Object[]{Integer.valueOf(rectA3.top), arrayList4.get(0)});
                }
                rect.union(rectA3);
            }
            arrayList2.add(arrayList4);
            i3++;
            k20Var = null;
        }
        if (accessibilityNodeInfo4 != null) {
            rect.union(a(accessibilityNodeInfo4));
        }
        Collections.sort(arrayList3, new ql(i2));
        ArrayList arrayList5 = new ArrayList(arrayList3.size() + 1);
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList5.add((String) ((Object[]) it.next())[1]);
        }
        if (accessibilityNodeInfo4 != null) {
            arrayList5.add(b20.a(accessibilityNodeInfo4.getText(), accessibilityNodeInfo4.getContentDescription()).toString().trim());
        }
        int i5 = 3;
        if (accessibilityNodeInfo4 != null && (((List) arrayList2.get(1)).isEmpty() || ((List) arrayList2.get(2)).isEmpty() || ((List) arrayList2.get(4)).isEmpty())) {
            ArrayList arrayList6 = new ArrayList(32);
            try {
                try {
                    AccessibilityNodeInfo parent = accessibilityNodeInfo4.getParent();
                    if (parent != null) {
                        arrayList6.add(parent);
                    }
                    for (int i6 = 0; parent != null && i6 < 6 && !a(parent).contains(rectA); i6++) {
                        parent = parent.getParent();
                        if (parent != null) {
                            arrayList6.add(parent);
                        }
                    }
                    if (e(i, parent) && a(parent).contains(rectA)) {
                        ArrayList arrayList7 = new ArrayList(32);
                        arrayList7.add(parent);
                        ArrayList arrayList8 = new ArrayList(16);
                        int i7 = 0;
                        while (i7 < arrayList7.size()) {
                            AccessibilityNodeInfo accessibilityNodeInfo7 = (AccessibilityNodeInfo) arrayList7.get(i7);
                            if (e(i, accessibilityNodeInfo7)) {
                                String strA3 = b20.a(accessibilityNodeInfo7.getText(), accessibilityNodeInfo7.getContentDescription());
                                if (accessibilityNodeInfo7.isVisibleToUser() && strA3.length() > 0) {
                                    Rect rectA4 = a(accessibilityNodeInfo7);
                                    Object[] objArr = new Object[i5];
                                    objArr[0] = Integer.valueOf(rectA4.top);
                                    objArr[1] = Integer.valueOf(rectA4.left);
                                    objArr[2] = strA3.trim();
                                    arrayList8.add(objArr);
                                }
                                int childCount = accessibilityNodeInfo7.getChildCount();
                                for (int i8 = 0; i8 < childCount && arrayList7.size() < 120; i8++) {
                                    AccessibilityNodeInfo child = Build.VERSION.SDK_INT >= 33 ? accessibilityNodeInfo7.getChild(i8, 16) : accessibilityNodeInfo7.getChild(i8);
                                    if (child != null) {
                                        arrayList7.add(child);
                                        arrayList6.add(child);
                                    }
                                }
                            }
                            i7++;
                            i5 = 3;
                        }
                        Collections.sort(arrayList8, new ql(2));
                        EmptyList = new ArrayList(arrayList8.size());
                        Iterator it2 = arrayList8.iterator();
                        while (it2.hasNext()) {
                            EmptyList.add((String) ((Object[]) it2.next())[2]);
                        }
                    } else {
                        EmptyList = Collections.emptyList();
                    }
                } catch (RuntimeException unused) {
                    EmptyList = Collections.emptyList();
                }
                g(arrayList6);
                if (EmptyList.size() > arrayList5.size()) {
                    arrayList5.clear();
                    arrayList5.addAll(EmptyList);
                }
            } catch (Throwable th) {
                g(arrayList6);
                throw th;
            }
        }
        return new k20(accessibilityNodeInfo4 != null ? accessibilityNodeInfo4 : accessibilityNodeInfo2, rect, accessibilityNodeInfo3 != null, accessibilityNodeInfo != null, arrayList5, (List) arrayList2.get(0), (List) arrayList2.get(1), (List) arrayList2.get(2), (List) arrayList2.get(3), (List) arrayList2.get(4));
    }

    public static k20 c(int i, AccessibilityNodeInfo accessibilityNodeInfo, ArrayList arrayList) {
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
        int i2 = 0;
        while (accessibilityNodeInfoObtain != null && i2 <= 6) {
            try {
                if (!e(i, accessibilityNodeInfoObtain)) {
                    accessibilityNodeInfoObtain.recycle();
                    return null;
                }
                List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByText = accessibilityNodeInfoObtain.findAccessibilityNodeInfosByText("₹");
                try {
                    ArrayList arrayList2 = new ArrayList(2);
                    for (AccessibilityNodeInfo accessibilityNodeInfo2 : i(i, listFindAccessibilityNodeInfosByText)) {
                        CharSequence text = accessibilityNodeInfo2.getText();
                        if (text != null && c.matcher(text.toString().replace((char) 160, ' ').trim()).matches()) {
                            arrayList2.add(accessibilityNodeInfo2);
                        }
                    }
                    if (arrayList2.size() > 1) {
                        g(listFindAccessibilityNodeInfosByText);
                        accessibilityNodeInfoObtain.recycle();
                        return null;
                    }
                    if (arrayList2.size() == 1) {
                        Rect rectA = a(accessibilityNodeInfoObtain);
                        ArrayList arrayList3 = new ArrayList(arrayList.size());
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            List<AccessibilityNodeInfo> list = (List) it.next();
                            ArrayList arrayList4 = new ArrayList(2);
                            if (list != null) {
                                for (AccessibilityNodeInfo accessibilityNodeInfo3 : list) {
                                    if (accessibilityNodeInfo3 != null && rectA.contains(a(accessibilityNodeInfo3))) {
                                        arrayList4.add(accessibilityNodeInfo3);
                                    }
                                }
                            }
                            arrayList3.add(arrayList4);
                        }
                        k20 k20VarB = b(i, (AccessibilityNodeInfo) arrayList2.get(0), arrayList3);
                        if (k20VarB != null) {
                            g(listFindAccessibilityNodeInfosByText);
                            accessibilityNodeInfoObtain.recycle();
                            return k20VarB;
                        }
                    }
                    g(listFindAccessibilityNodeInfosByText);
                    AccessibilityNodeInfo parent = accessibilityNodeInfoObtain.getParent();
                    accessibilityNodeInfoObtain.recycle();
                    i2++;
                    accessibilityNodeInfoObtain = parent;
                } catch (Throwable th) {
                    g(listFindAccessibilityNodeInfosByText);
                    throw th;
                }
            } catch (Throwable th2) {
                accessibilityNodeInfoObtain.recycle();
                throw th2;
            }
        }
        if (accessibilityNodeInfoObtain != null) {
            accessibilityNodeInfoObtain.recycle();
        }
        return null;
    }

    public static List d(int i, AccessibilityNodeInfo accessibilityNodeInfo) {
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId;
        try {
            if (i == b) {
                listFindAccessibilityNodeInfosByViewId = accessibilityNodeInfo.findAccessibilityNodeInfosByText("Accept");
            } else {
                listFindAccessibilityNodeInfosByViewId = accessibilityNodeInfo.findAccessibilityNodeInfosByViewId("com.olacabs.oladriver:id/" + a[i]);
            }
            return listFindAccessibilityNodeInfosByViewId != null ? listFindAccessibilityNodeInfosByViewId : Collections.emptyList();
        } catch (RuntimeException unused) {
            return Collections.emptyList();
        }
    }

    public static boolean e(int i, AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo != null && accessibilityNodeInfo.getPackageName() != null && "com.olacabs.oladriver".contentEquals(accessibilityNodeInfo.getPackageName()) && (i < 0 || accessibilityNodeInfo.getWindowId() == i);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a7  */
    public static k20 f(final AccessibilityNodeInfo accessibilityNodeInfo, List list, List list2) {
        ArrayList arrayList;
        List listEmptyList;
        int i = -1;
        if (!e(-1, accessibilityNodeInfo)) {
            return null;
        }
        int windowId = accessibilityNodeInfo.getWindowId();
        ArrayList arrayList2 = new ArrayList(Collections.nCopies(6, null));
        int i2 = b;
        arrayList2.set(i2, list);
        int i3 = 0;
        arrayList2.set(0, list2);
        ArrayList arrayList3 = new ArrayList(Collections.nCopies(6, null));
        for (final int i4 = 0; i4 <= 5; i4++) {
            if (arrayList2.get(i4) == null) {
                if (i < 0) {
                    i = i4;
                } else {
                    try {
                        arrayList3.set(i4, e.submit(new Callable() { // from class: x.d10
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return e10.d(i4, accessibilityNodeInfo);
                            }
                        }));
                    } catch (RuntimeException unused) {
                    }
                }
            }
        }
        if (i >= 0) {
            arrayList2.set(i, d(i, accessibilityNodeInfo));
        }
        long nanos = TimeUnit.MILLISECONDS.toNanos(250L) + System.nanoTime();
        int i5 = 0;
        while (i5 <= 5) {
            if (arrayList2.get(i5) != null) {
                arrayList = arrayList3;
            } else {
                Future future = (Future) arrayList3.get(i5);
                if (future != null) {
                    try {
                        arrayList = arrayList3;
                        try {
                            listEmptyList = (List) future.get(Math.max(1L, nanos - System.nanoTime()), TimeUnit.NANOSECONDS);
                        } catch (InterruptedException unused2) {
                            Thread.currentThread().interrupt();
                            listEmptyList = null;
                        } catch (Exception unused3) {
                            future.cancel(true);
                            listEmptyList = null;
                        }
                    } catch (InterruptedException unused4) {
                        arrayList = arrayList3;
                    } catch (Exception unused5) {
                        arrayList = arrayList3;
                    }
                    if (listEmptyList == null) {
                        listEmptyList = Collections.emptyList();
                    }
                    arrayList2.set(i5, listEmptyList);
                } else {
                    arrayList = arrayList3;
                }
                listEmptyList = null;
                if (listEmptyList == null) {
                    listEmptyList = Collections.emptyList();
                }
                arrayList2.set(i5, listEmptyList);
            }
            i5++;
            arrayList3 = arrayList;
            i3 = 0;
        }
        int i6 = i3;
        try {
            try {
                try {
                    if (!i(windowId, (List) arrayList2.get(i6)).isEmpty()) {
                        k20 k20VarB = b(windowId, null, arrayList2);
                        if (list != null) {
                            arrayList2.set(i2, null);
                        }
                        if (list2 != null) {
                            arrayList2.set(0, null);
                        }
                        h(arrayList2);
                        return k20VarB;
                    }
                    for (AccessibilityNodeInfo accessibilityNodeInfo2 : i(windowId, (List) arrayList2.get(i2))) {
                        String strA = b20.a(accessibilityNodeInfo2.getText(), accessibilityNodeInfo2.getContentDescription());
                        if (!b20.c(strA).isEmpty() || b20.b(strA)) {
                            k20 k20VarC = c(windowId, accessibilityNodeInfo2, arrayList2);
                            if (list != null) {
                                arrayList2.set(i2, null);
                            }
                            if (list2 != null) {
                                arrayList2.set(0, null);
                            }
                            h(arrayList2);
                            return k20VarC;
                        }
                    }
                    if (list != null) {
                        arrayList2.set(i2, null);
                    }
                    if (list2 != null) {
                        arrayList2.set(0, null);
                    }
                    h(arrayList2);
                    return null;
                } catch (RuntimeException unused6) {
                    i6 = 0;
                    if (list != null) {
                        arrayList2.set(i2, null);
                    }
                    if (list2 != null) {
                        arrayList2.set(i6, null);
                    }
                    h(arrayList2);
                    return null;
                }
            } catch (RuntimeException unused7) {
            }
        } catch (Throwable th) {
            if (list != null) {
                arrayList2.set(i2, null);
            }
            if (list2 != null) {
                arrayList2.set(0, null);
            }
            h(arrayList2);
            throw th;
        }
    }

    public static void g(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) it.next();
            if (accessibilityNodeInfo != null) {
                try {
                    accessibilityNodeInfo.recycle();
                } catch (RuntimeException unused) {
                }
            }
        }
    }

    public static void h(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            g((List) it.next());
        }
    }

    public static List i(int i, List list) {
        if (list == null || list.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) it.next();
            if (e(i, accessibilityNodeInfo) && accessibilityNodeInfo.isVisibleToUser()) {
                arrayList.add(accessibilityNodeInfo);
            }
        }
        return arrayList;
    }
}
