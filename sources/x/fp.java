package x;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class fp implements rs, Serializable {
    public transient fp f;
    public final Object g;
    public final Class h = androidx.activity.b.class;
    public final String i = "updateEnabledCallbacks";
    public final String j = "updateEnabledCallbacks()V";
    public final boolean k = false;
    public final int l = 0;
    public final int m = 0;

    public fp(androidx.activity.b bVar) {
        this.g = bVar;
    }

    public final kb b() {
        kb lbVar;
        Class cls = this.h;
        if (cls == null) {
            return null;
        }
        if (this.k) {
            qa0.a.getClass();
            lbVar = new q30(cls);
        } else {
            qa0.a.getClass();
            lbVar = new lb(cls);
        }
        return lbVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fp) {
            fp fpVar = (fp) obj;
            return this.i.equals(fpVar.i) && this.j.equals(fpVar.j) && this.m == fpVar.m && this.l == fpVar.l && yn0.d(this.g, fpVar.g) && yn0.d(b(), fpVar.b());
        }
        if (!(obj instanceof rs)) {
            return false;
        }
        fp fpVar2 = this.f;
        if (fpVar2 == null) {
            qa0.a.getClass();
            this.f = this;
            fpVar2 = this;
        }
        return obj.equals(fpVar2);
    }

    public final int hashCode() {
        return this.j.hashCode() + ((this.i.hashCode() + (b() == null ? 0 : b().hashCode() * 31)) * 31);
    }

    public final String toString() {
        fp fpVar = this.f;
        if (fpVar == null) {
            qa0.a.getClass();
            this.f = this;
            fpVar = this;
        }
        if (fpVar != this) {
            return fpVar.toString();
        }
        String str = this.i;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : th0.i("function ", str, " (Kotlin reflection is not available)");
    }
}
