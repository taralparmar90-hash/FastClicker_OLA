package x;

import java.util.ArrayList;

/* JADX INFO: renamed from: x.do, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class Cdo extends ul0 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Object c = null;
    public final /* synthetic */ ArrayList d = null;
    public final /* synthetic */ Object e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ fo g;

    public Cdo(fo foVar, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.g = foVar;
        this.a = obj;
        this.b = arrayList;
        this.e = obj2;
        this.f = arrayList2;
    }

    @Override // x.rl0
    public final void b(tl0 tl0Var) {
        tl0Var.z(this);
    }

    @Override // x.ul0, x.rl0
    public final void c(tl0 tl0Var) {
        fo foVar = this.g;
        Object obj = this.a;
        if (obj != null) {
            foVar.s(obj, this.b, null);
        }
        Object obj2 = this.c;
        if (obj2 != null) {
            foVar.s(obj2, this.d, null);
        }
        Object obj3 = this.e;
        if (obj3 != null) {
            foVar.s(obj3, this.f, null);
        }
    }
}
