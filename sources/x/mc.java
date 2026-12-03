package x;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mc implements tf0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mc(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // x.tf0
    public final Bundle a() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                androidx.activity.a aVar = (androidx.activity.a) obj;
                aVar.getClass();
                Bundle bundle = new Bundle();
                oc ocVar = aVar.o;
                ocVar.getClass();
                HashMap map = ocVar.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(map.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(map.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(ocVar.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) ocVar.g.clone());
                return bundle;
            case 1:
                um umVar = (um) obj;
                int i2 = um.B;
                while (um.q(((tm) umVar.w.g).C)) {
                }
                umVar.f49x.c0(bt.ON_STOP);
                return new Bundle();
            default:
                return ((jn) obj).S();
        }
    }
}
