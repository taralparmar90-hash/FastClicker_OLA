package x;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class av {
    public final LinkedHashMap a;

    public av() {
        this.a = new LinkedHashMap();
    }

    public final synchronized boolean a(int i, long j, int i2, int i3) {
        if (i < 0 || i2 < 240 || i3 < 160) {
            return false;
        }
        Long l = (Long) this.a.get(Integer.valueOf(i));
        if (l != null && j >= l.longValue() && j - l.longValue() < 500) {
            return false;
        }
        this.a.put(Integer.valueOf(i), Long.valueOf(j));
        if (this.a.size() > 4) {
            LinkedHashMap linkedHashMap = this.a;
            linkedHashMap.remove(linkedHashMap.keySet().iterator().next());
        }
        return true;
    }

    public av(int i) {
        this.a = new LinkedHashMap(0, 0.75f, true);
    }
}
