package x;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class x1 extends va0 {
    @Override // x.va0
    public final Object e0(Intent intent, int i) {
        rj rjVar = rj.f;
        if (i != -1 || intent == null) {
            return rjVar;
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra == null || stringArrayExtra == null) {
            return rjVar;
        }
        ArrayList arrayList = new ArrayList(intArrayExtra.length);
        for (int i2 : intArrayExtra) {
            arrayList.add(Boolean.valueOf(i2 == 0));
        }
        ArrayList arrayListB1 = i7.B1(stringArrayExtra);
        Iterator it = arrayListB1.iterator();
        Iterator it2 = arrayList.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(i7.w1(arrayListB1), i7.w1(arrayList)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList2.add(new u30(it.next(), it2.next()));
        }
        return xb.r0(arrayList2);
    }
}
