package x;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class zu {
    public final int a;
    public final av b;
    public final li c;
    public int d;
    public int e;
    public int f;

    public zu(int i) {
        this.a = i;
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0".toString());
        }
        this.b = new av(0);
        this.c = new li(5);
    }

    public final Object a(Object obj) {
        yn0.m(obj, "key");
        synchronized (this.c) {
            av avVar = this.b;
            avVar.getClass();
            Object obj2 = avVar.a.get(obj);
            if (obj2 != null) {
                this.e++;
                return obj2;
            }
            this.f++;
            return null;
        }
    }

    public final Object b(Object obj, Object obj2) {
        Object objPut;
        yn0.m(obj, "key");
        synchronized (this.c) {
            this.d++;
            av avVar = this.b;
            avVar.getClass();
            objPut = avVar.a.put(obj, obj2);
            if (objPut != null) {
                this.d--;
            }
        }
        int i = this.a;
        while (true) {
            synchronized (this.c) {
                try {
                    if (this.d < 0 || (this.b.a.isEmpty() && this.d != 0)) {
                        break;
                    }
                    if (this.d > i && !this.b.a.isEmpty()) {
                        Set setEntrySet = this.b.a.entrySet();
                        yn0.l(setEntrySet, "map.entries");
                        Object next = null;
                        if (setEntrySet instanceof List) {
                            List list = (List) setEntrySet;
                            if (!list.isEmpty()) {
                                next = list.get(0);
                            }
                        } else {
                            Iterator it = setEntrySet.iterator();
                            if (it.hasNext()) {
                                next = it.next();
                            }
                        }
                        Map.Entry entry = (Map.Entry) next;
                        if (entry != null) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            av avVar2 = this.b;
                            avVar2.getClass();
                            yn0.m(key, "key");
                            avVar2.a.remove(key);
                            int i2 = this.d;
                            yn0.m(value, "value");
                            this.d = i2 - 1;
                        }
                    }
                    return objPut;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!".toString());
    }

    public final String toString() {
        String str;
        synchronized (this.c) {
            try {
                int i = this.e;
                int i2 = this.f + i;
                str = "LruCache[maxSize=" + this.a + ",hits=" + this.e + ",misses=" + this.f + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
