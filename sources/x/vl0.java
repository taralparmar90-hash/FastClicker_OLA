package x;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class vl0 extends ul0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vl0(Object obj, int i, Object obj2) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    @Override // x.rl0
    public final void b(tl0 tl0Var) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((ArrayList) ((e7) obj).get(((wl0) this.c).g)).remove(tl0Var);
                tl0Var.z(this);
                break;
            default:
                ((tl0) obj).C();
                tl0Var.z(this);
                break;
        }
    }
}
