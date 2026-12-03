package androidx.lifecycle;

import android.util.Log;
import android.view.View;
import java.util.Map;
import java.util.Objects;
import x.ht;
import x.if0;
import x.jf0;
import x.mf0;
import x.nu;
import x.ou;
import x.th0;
import x.v6;
import x.vs;
import x.yg;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public static final Object j = new Object();
    public final Object a;
    public final mf0 b = new mf0();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;

    public b() {
        Object obj = j;
        this.f = obj;
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        if (!v6.w1().v.w1()) {
            throw new IllegalStateException(th0.i("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(ou ouVar) {
        if (ouVar.b) {
            if (!ouVar.e()) {
                ouVar.c(false);
                return;
            }
            int i = ouVar.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            ouVar.c = i2;
            vs vsVar = ouVar.a;
            Object obj = this.e;
            vsVar.getClass();
            if (((ht) obj) != null) {
                yg ygVar = (yg) vsVar.g;
                if (ygVar.f0) {
                    View viewC = ygVar.C();
                    if (viewC.getParent() != null) {
                        throw new IllegalStateException("DialogFragment can not be attached to a container view");
                    }
                    if (((yg) vsVar.g).j0 != null) {
                        if (Log.isLoggable("FragmentManager", 3)) {
                            vsVar.toString();
                            Objects.toString(((yg) vsVar.g).j0);
                        }
                        ((yg) vsVar.g).j0.setContentView(viewC);
                    }
                }
            }
        }
    }

    public final void c(ou ouVar) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (ouVar != null) {
                b(ouVar);
                ouVar = null;
            } else {
                mf0 mf0Var = this.b;
                mf0Var.getClass();
                jf0 jf0Var = new jf0(mf0Var);
                mf0Var.h.put(jf0Var, Boolean.FALSE);
                while (jf0Var.hasNext()) {
                    b((ou) ((Map.Entry) jf0Var.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(vs vsVar) {
        Object obj;
        a("observeForever");
        nu nuVar = new nu(this, vsVar);
        mf0 mf0Var = this.b;
        if0 if0VarA = mf0Var.a(vsVar);
        if (if0VarA != null) {
            obj = if0VarA.b;
        } else {
            if0 if0Var = new if0(vsVar, nuVar);
            mf0Var.i++;
            if0 if0Var2 = mf0Var.g;
            if (if0Var2 == null) {
                mf0Var.f = if0Var;
            } else {
                if0Var2.c = if0Var;
                if0Var.d = if0Var2;
            }
            mf0Var.g = if0Var;
            obj = null;
        }
        ou ouVar = (ou) obj;
        if (ouVar instanceof LiveData$LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (ouVar != null) {
            return;
        }
        nuVar.c(true);
    }

    public final void e(Object obj) {
        a("setValue");
        this.g++;
        this.e = obj;
        c(null);
    }
}
