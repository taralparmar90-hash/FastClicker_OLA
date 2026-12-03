package x;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class zl implements ae {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zl(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final void a(am amVar) {
        switch (this.a) {
            case 0:
                if (amVar == null) {
                    amVar = new am(-3);
                }
                ((z4) this.b).y(amVar);
                return;
            default:
                synchronized (bm.c) {
                    try {
                        kh0 kh0Var = bm.d;
                        ArrayList arrayList = (ArrayList) kh0Var.get((String) this.b);
                        if (arrayList == null) {
                            return;
                        }
                        kh0Var.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((ae) arrayList.get(i)).accept(amVar);
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }

    @Override // x.ae
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        switch (this.a) {
            case 0:
                a((am) obj);
                break;
            default:
                a((am) obj);
                break;
        }
    }
}
