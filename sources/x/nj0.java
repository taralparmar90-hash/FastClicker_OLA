package x;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class nj0 implements Serializable {
    public io f;
    public volatile Object g = ek.g;
    public final Object h = this;

    public nj0(of0 of0Var) {
        this.f = of0Var;
    }

    public final Object a() {
        Object objA;
        Object obj = this.g;
        ek ekVar = ek.g;
        if (obj != ekVar) {
            return obj;
        }
        synchronized (this.h) {
            objA = this.g;
            if (objA == ekVar) {
                io ioVar = this.f;
                yn0.j(ioVar);
                objA = ioVar.a();
                this.g = objA;
                this.f = null;
            }
        }
        return objA;
    }

    public final String toString() {
        return this.g != ek.g ? String.valueOf(a()) : "Lazy value not initialized yet.";
    }
}
