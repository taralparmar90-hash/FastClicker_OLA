package x;

import android.os.Bundle;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class uf0 {
    public boolean b;
    public Bundle c;
    public boolean d;
    public p3 e;
    public final mf0 a = new mf0();
    public boolean f = true;

    public final Bundle a(String str) {
        if (!this.d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component".toString());
        }
        Bundle bundle = this.c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        Bundle bundle3 = this.c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.c;
        if (bundle4 == null || bundle4.isEmpty()) {
            this.c = null;
        }
        return bundle2;
    }

    public final void b(String str, tf0 tf0Var) {
        Object obj;
        yn0.m(tf0Var, "provider");
        mf0 mf0Var = this.a;
        if0 if0VarA = mf0Var.a(str);
        if (if0VarA != null) {
            obj = if0VarA.b;
        } else {
            if0 if0Var = new if0(str, tf0Var);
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
        if (((tf0) obj) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered".toString());
        }
    }

    public final void c() {
        if (!this.f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState".toString());
        }
        p3 p3Var = this.e;
        if (p3Var == null) {
            p3Var = new p3(this);
        }
        this.e = p3Var;
        try {
            ys.class.getDeclaredConstructor(new Class[0]);
            p3 p3Var2 = this.e;
            if (p3Var2 != null) {
                ((Set) p3Var2.b).add(ys.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + ys.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }
}
