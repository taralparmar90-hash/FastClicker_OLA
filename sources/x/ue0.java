package x;

import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ue0 {
    public final AccessibilityNodeInfo a;
    public ArrayList b;
    public ArrayList c;

    public ue0(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.a = accessibilityNodeInfo;
    }

    public static ArrayList a(List list) {
        if (list == null) {
            return null;
        }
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

    public final void b() {
        for (List list : Arrays.asList(this.b, this.c)) {
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    try {
                        ((AccessibilityNodeInfo) it.next()).recycle();
                    } catch (RuntimeException unused) {
                    }
                }
            }
        }
        this.c = null;
        this.b = null;
    }
}
