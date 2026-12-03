package x;

/* JADX INFO: loaded from: classes.dex */
public final class q extends oo0 {
    @Override // x.oo0
    public void T0(r rVar, r rVar2) {
        rVar.b = rVar2;
    }

    @Override // x.oo0
    public void U0(r rVar, Thread thread) {
        rVar.a = thread;
    }

    @Override // x.oo0
    public boolean n(s sVar, o oVar) {
        o oVar2 = o.b;
        synchronized (sVar) {
            try {
                if (sVar.b != oVar) {
                    return false;
                }
                sVar.b = oVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // x.oo0
    public boolean o(s sVar, Object obj, Object obj2) {
        synchronized (sVar) {
            try {
                if (sVar.a != obj) {
                    return false;
                }
                sVar.a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // x.oo0
    public boolean p(s sVar, r rVar, r rVar2) {
        synchronized (sVar) {
            try {
                if (sVar.c != rVar) {
                    return false;
                }
                sVar.c = rVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
