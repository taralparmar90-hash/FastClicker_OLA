package x;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class qn {
    public static final pn a = pn.c;

    public static pn a(rm rmVar) {
        while (rmVar != null) {
            if (rmVar.m()) {
                rmVar.j();
            }
            rmVar = rmVar.z;
        }
        return a;
    }

    public static void b(pn pnVar, wq0 wq0Var) {
        rm rmVar = wq0Var.f;
        String name = rmVar.getClass().getName();
        on onVar = on.f;
        Set set = pnVar.a;
        set.contains(onVar);
        if (set.contains(on.g)) {
            c4 c4Var = new c4(name, 3, wq0Var);
            if (rmVar.m()) {
                Handler handler = rmVar.j().t.B;
                yn0.l(handler, "fragment.parentFragmentManager.host.handler");
                if (!yn0.d(handler.getLooper(), Looper.myLooper())) {
                    handler.post(c4Var);
                    return;
                }
            }
            c4Var.run();
        }
    }

    public static final void c(rm rmVar, String str) {
        yn0.m(str, "previousFragmentId");
        rn rnVar = new rn(rmVar, "Attempting to reuse fragment " + rmVar + " with previous ID " + str);
        if (Log.isLoggable("FragmentManager", 3)) {
            rnVar.f.getClass();
        }
        pn pnVarA = a(rmVar);
        if (pnVarA.a.contains(on.h) && d(pnVarA, rmVar.getClass(), rn.class)) {
            b(pnVarA, rnVar);
        }
    }

    public static boolean d(pn pnVar, Class cls, Class cls2) {
        Set set = (Set) pnVar.b.get(cls.getName());
        if (set == null) {
            return true;
        }
        if (yn0.d(cls2.getSuperclass(), wq0.class) || !fc.E1(set, cls2.getSuperclass())) {
            return !set.contains(cls2);
        }
        return false;
    }
}
