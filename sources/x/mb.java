package x;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class mb {
    public final HashMap a = new HashMap();
    public final Map b;

    public mb(HashMap map) {
        this.b = map;
        for (Map.Entry entry : map.entrySet()) {
            bt btVar = (bt) entry.getValue();
            List arrayList = (List) this.a.get(btVar);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.a.put(btVar, arrayList);
            }
            arrayList.add((nb) entry.getKey());
        }
    }

    public static void a(List list, ht htVar, bt btVar, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                nb nbVar = (nb) list.get(size);
                nbVar.getClass();
                try {
                    int i = nbVar.a;
                    Method method = nbVar.b;
                    if (i == 0) {
                        method.invoke(obj, new Object[0]);
                    } else if (i == 1) {
                        method.invoke(obj, htVar);
                    } else if (i == 2) {
                        method.invoke(obj, htVar, btVar);
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e2) {
                    throw new RuntimeException("Failed to call observer method", e2.getCause());
                }
            }
        }
    }
}
