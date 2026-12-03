package x;

import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.LongSupplier;

/* JADX INFO: loaded from: classes.dex */
public final class a10 implements AutoCloseable {
    public static final ThreadLocal k = new ThreadLocal();
    public final LongSupplier f;
    public final long g;
    public final HashMap h = new HashMap();
    public final HashSet i = new HashSet();
    public int j;

    public a10(xb0 xb0Var) {
        this.f = xb0Var;
        this.g = xb0Var.getAsLong();
    }

    public static ArrayList a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) it.next();
            if (accessibilityNodeInfo != null) {
                arrayList.add(AccessibilityNodeInfo.obtain(accessibilityNodeInfo));
            }
        }
        return arrayList;
    }

    public static List n(AccessibilityNodeInfo accessibilityNodeInfo, String str, boolean z) {
        a10 a10Var = (a10) k.get();
        if (a10Var != null) {
            LongSupplier longSupplier = a10Var.f;
            long asLong = longSupplier.getAsLong();
            long j = a10Var.g;
            if (j == asLong) {
                String strJ = th0.j(new StringBuilder(), z ? "text:" : "id:", str);
                HashMap map = a10Var.h;
                Map map2 = (Map) map.get(accessibilityNodeInfo);
                if (map2 != null && map2.containsKey(strJ)) {
                    return a((List) map2.get(strJ));
                }
                List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByText = z ? accessibilityNodeInfo.findAccessibilityNodeInfosByText(str) : accessibilityNodeInfo.findAccessibilityNodeInfosByViewId(str);
                if (listFindAccessibilityNodeInfosByText != null && a10Var.j < 40 && j == longSupplier.getAsLong()) {
                    if (map2 == null) {
                        map2 = new HashMap();
                        map.put(AccessibilityNodeInfo.obtain(accessibilityNodeInfo), map2);
                    }
                    map2.put(strJ, a(listFindAccessibilityNodeInfosByText));
                    a10Var.j++;
                }
                return listFindAccessibilityNodeInfosByText;
            }
        }
        return z ? accessibilityNodeInfo.findAccessibilityNodeInfosByText(str) : accessibilityNodeInfo.findAccessibilityNodeInfosByViewId(str);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        HashMap map = this.h;
        for (Map.Entry entry : map.entrySet()) {
            Iterator it = ((Map) entry.getValue()).values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((List) it.next()).iterator();
                while (it2.hasNext()) {
                    ((AccessibilityNodeInfo) it2.next()).recycle();
                }
            }
            ((AccessibilityNodeInfo) entry.getKey()).recycle();
        }
        map.clear();
        HashSet hashSet = this.i;
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            ((AccessibilityNodeInfo) it3.next()).recycle();
        }
        hashSet.clear();
    }
}
