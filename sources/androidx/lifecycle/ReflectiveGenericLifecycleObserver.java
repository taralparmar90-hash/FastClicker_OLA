package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;
import x.bt;
import x.ft;
import x.ht;
import x.mb;
import x.ob;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
class ReflectiveGenericLifecycleObserver implements ft {
    public final Object a;
    public final mb b;

    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.a = obj;
        ob obVar = ob.c;
        Class<?> cls = obj.getClass();
        mb mbVar = (mb) obVar.a.get(cls);
        this.b = mbVar == null ? obVar.a(cls, null) : mbVar;
    }

    @Override // x.ft
    public final void b(ht htVar, bt btVar) {
        HashMap map = this.b.a;
        List list = (List) map.get(btVar);
        Object obj = this.a;
        mb.a(list, htVar, btVar, obj);
        mb.a((List) map.get(bt.ON_ANY), htVar, btVar, obj);
    }
}
