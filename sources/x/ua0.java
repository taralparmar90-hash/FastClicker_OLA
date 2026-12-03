package x;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ua0 {
    public final boolean a;
    public final String[] b;
    public final String[] c;
    public final String[] d;
    public final String[] e;
    public final Set f;
    public final Map g;
    public final Map h;
    public final Map i;
    public final boolean j;

    public ua0(boolean z, String[] strArr, String[] strArr2, HashMap map, HashMap map2) {
        this.g = Collections.unmodifiableMap(map);
        this.h = Collections.unmodifiableMap(map2);
        HashMap map3 = new HashMap();
        for (Map.Entry entry : map2.entrySet()) {
            String str = (String) entry.getKey();
            String[] strArr3 = (String[]) entry.getValue();
            ArrayList arrayList = new ArrayList();
            for (String str2 : strArr3) {
                if (str2 != null && !str2.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    do {
                        if (!it.hasNext()) {
                            arrayList.add(str2);
                            break;
                        }
                    } while (!str2.contains((String) it.next()));
                }
            }
            map3.put(str, (String[]) arrayList.toArray(new String[0]));
        }
        this.i = Collections.unmodifiableMap(map3);
        boolean z2 = strArr.length > 0;
        String[] strArr4 = {"accept", "plain", "generic"};
        for (int i = 0; i < 3; i++) {
            ak[] akVarArr = (ak[]) map.get(strArr4[i]);
            z2 |= akVarArr != null && akVarArr.length > 0;
        }
        this.j = z2;
        this.a = z;
        this.b = strArr;
        this.e = strArr2;
        int iMin = Math.min(3, strArr.length);
        this.c = (String[]) Arrays.copyOfRange(strArr, 0, iMin);
        this.d = (String[]) Arrays.copyOfRange(strArr, iMin, strArr.length);
        HashSet hashSet = new HashSet();
        Collections.addAll(hashSet, strArr);
        this.f = Collections.unmodifiableSet(hashSet);
    }
}
