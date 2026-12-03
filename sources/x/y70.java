package x;

import android.view.accessibility.AccessibilityNodeInfo;
import com.fastclicker.RideAutoAcceptService;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class y70 implements AutoCloseable {
    public final String f;
    public AccessibilityNodeInfo g;
    public int h;
    public final d80 i = new d80();
    public final HashMap j = new HashMap();
    public final HashSet k = new HashSet();
    public final HashSet l = new HashSet();
    public int m = 1;
    public boolean n;
    public final /* synthetic */ a80 o;

    public y70(a80 a80Var) {
        this.o = a80Var;
        this.f = a80Var.a.g1();
    }

    public final boolean a(AccessibilityNodeInfo accessibilityNodeInfo) {
        HashSet hashSet = this.l;
        int i = 0;
        if (hashSet.contains(accessibilityNodeInfo)) {
            return false;
        }
        HashSet hashSet2 = this.k;
        if (!hashSet2.contains(accessibilityNodeInfo)) {
            d80 d80Var = this.i;
            if (!d80Var.containsKey(accessibilityNodeInfo)) {
                RideAutoAcceptService rideAutoAcceptService = this.o.a;
                HashMap map = this.j;
                rideAutoAcceptService.getClass();
                if (!map.containsKey(accessibilityNodeInfo)) {
                    map.put(AccessibilityNodeInfo.obtain(accessibilityNodeInfo), null);
                }
                try {
                    t10 t10Var = new t10();
                    if (accessibilityNodeInfo == null) {
                        Collections.emptyList();
                    } else if (((List) d80Var.get(accessibilityNodeInfo)) == null) {
                        rideAutoAcceptService.R(accessibilityNodeInfo, d80Var, t10Var, 0, map, new f0(i));
                    }
                    hashSet2.add(AccessibilityNodeInfo.obtain(accessibilityNodeInfo));
                    return true;
                } catch (b80 | c80 unused) {
                    hashSet.add(AccessibilityNodeInfo.obtain(accessibilityNodeInfo));
                    return false;
                }
            }
        }
        return true;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.n) {
            return;
        }
        int i = this.m - 1;
        this.m = i;
        if (i > 0) {
            return;
        }
        this.n = true;
        AccessibilityNodeInfo accessibilityNodeInfo = this.g;
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.recycle();
        }
        HashSet hashSet = this.k;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((AccessibilityNodeInfo) it.next()).recycle();
        }
        HashSet hashSet2 = this.l;
        Iterator it2 = hashSet2.iterator();
        while (it2.hasNext()) {
            ((AccessibilityNodeInfo) it2.next()).recycle();
        }
        d80 d80Var = this.i;
        Iterator it3 = d80Var.keySet().iterator();
        while (it3.hasNext()) {
            ((AccessibilityNodeInfo) it3.next()).recycle();
        }
        HashMap map = this.j;
        for (Map.Entry entry : map.entrySet()) {
            ((AccessibilityNodeInfo) entry.getKey()).recycle();
            if (entry.getValue() != null) {
                ((AccessibilityNodeInfo) entry.getValue()).recycle();
            }
        }
        map.clear();
        hashSet.clear();
        hashSet2.clear();
        d80Var.clear();
        this.o.b.remove();
    }
}
