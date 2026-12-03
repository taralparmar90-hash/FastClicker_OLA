package x;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nc implements b30 {
    public final /* synthetic */ int a;
    public final /* synthetic */ androidx.activity.a b;

    public /* synthetic */ nc(um umVar, int i) {
        this.a = i;
        this.b = umVar;
    }

    @Override // x.b30
    public final void a() {
        int i = this.a;
        androidx.activity.a aVar = this.b;
        switch (i) {
            case 0:
                Bundle bundleA = aVar.j.b.a("android:support:activity-result");
                if (bundleA != null) {
                    oc ocVar = aVar.o;
                    ocVar.getClass();
                    ArrayList<Integer> integerArrayList = bundleA.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        ocVar.d = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                        Bundle bundle = bundleA.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                        Bundle bundle2 = ocVar.g;
                        bundle2.putAll(bundle);
                        for (int i2 = 0; i2 < stringArrayList.size(); i2++) {
                            String str = stringArrayList.get(i2);
                            HashMap map = ocVar.b;
                            boolean zContainsKey = map.containsKey(str);
                            HashMap map2 = ocVar.a;
                            if (zContainsKey) {
                                Integer num = (Integer) map.remove(str);
                                if (!bundle2.containsKey(str)) {
                                    map2.remove(num);
                                }
                            }
                            int iIntValue = integerArrayList.get(i2).intValue();
                            String str2 = stringArrayList.get(i2);
                            map2.put(Integer.valueOf(iIntValue), str2);
                            map.put(str2, Integer.valueOf(iIntValue));
                        }
                        break;
                    }
                }
                break;
            default:
                tm tmVar = (tm) ((um) aVar).w.g;
                tmVar.C.b(tmVar, tmVar, null);
                break;
        }
    }
}
