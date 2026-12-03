package x;

import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d80 extends LinkedHashMap {
    public final z4 f = new z4(6);
    public final ArrayList g = new ArrayList();
    public final HashSet h = new HashSet();
    public final HashMap i = new HashMap();

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        HashMap map = this.i;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            ((AccessibilityNodeInfo) it.next()).recycle();
        }
        this.g.clear();
        this.h.clear();
        map.clear();
        z4 z4Var = this.f;
        ((List) z4Var.g).clear();
        ((Map) z4Var.h).clear();
        super.clear();
    }
}
