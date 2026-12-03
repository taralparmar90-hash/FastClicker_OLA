package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.SavedStateHandleController;
import androidx.lifecycle.a;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import x.bt;
import x.ft;
import x.ht;
import x.sf0;
import x.th0;
import x.tp0;
import x.uf0;
import x.wp0;
import x.xf0;
import x.xp0;
import x.yn0;

/* JADX INFO: loaded from: classes.dex */
public final class Recreator implements ft {
    public final xf0 a;

    public Recreator(xf0 xf0Var) {
        yn0.m(xf0Var, "owner");
        this.a = xf0Var;
    }

    @Override // x.ft
    public final void b(ht htVar, bt btVar) {
        Object obj;
        boolean z;
        if (btVar != bt.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        htVar.h().K(this);
        Bundle bundleA = this.a.b().a("androidx.savedstate.Restarter");
        if (bundleA == null) {
            return;
        }
        ArrayList<String> stringArrayList = bundleA.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        for (String str : stringArrayList) {
            try {
                Class<? extends U> clsAsSubclass = Class.forName(str, false, Recreator.class.getClassLoader()).asSubclass(sf0.class);
                yn0.l(clsAsSubclass, "{\n                Class.…class.java)\n            }");
                try {
                    Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(new Class[0]);
                    declaredConstructor.setAccessible(true);
                    try {
                        Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
                        yn0.l(objNewInstance, "{\n                constr…wInstance()\n            }");
                        xf0 xf0Var = this.a;
                        yn0.m(xf0Var, "owner");
                        if (!(xf0Var instanceof xp0)) {
                            throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner".toString());
                        }
                        wp0 wp0VarE = ((xp0) xf0Var).e();
                        uf0 uf0VarB = xf0Var.b();
                        wp0VarE.getClass();
                        for (String str2 : new HashSet(wp0VarE.a.keySet())) {
                            yn0.m(str2, "key");
                            tp0 tp0Var = (tp0) wp0VarE.a.get(str2);
                            yn0.j(tp0Var);
                            a aVarH = xf0Var.h();
                            yn0.m(uf0VarB, "registry");
                            yn0.m(aVarH, "lifecycle");
                            HashMap map = tp0Var.a;
                            if (map == null) {
                                obj = null;
                            } else {
                                synchronized (map) {
                                    obj = tp0Var.a.get("androidx.lifecycle.savedstate.vm.tag");
                                }
                            }
                            SavedStateHandleController savedStateHandleController = (SavedStateHandleController) obj;
                            if (savedStateHandleController != null && !(z = savedStateHandleController.a)) {
                                if (!(!z)) {
                                    throw new IllegalStateException("Already attached to lifecycleOwner".toString());
                                }
                                savedStateHandleController.a = true;
                                aVarH.b(savedStateHandleController);
                                throw null;
                            }
                        }
                        if (!new HashSet(wp0VarE.a.keySet()).isEmpty()) {
                            uf0VarB.c();
                        }
                    } catch (Exception e) {
                        throw new RuntimeException(th0.q("Failed to instantiate ", str), e);
                    }
                } catch (NoSuchMethodException e2) {
                    throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                }
            } catch (ClassNotFoundException e3) {
                throw new RuntimeException(th0.i("Class ", str, " wasn't found"), e3);
            }
        }
    }
}
