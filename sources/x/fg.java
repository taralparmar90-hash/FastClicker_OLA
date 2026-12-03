package x;

import android.transition.Transition;

/* JADX INFO: loaded from: classes.dex */
public final class fg extends p4 {
    public final Object c;
    public final boolean d;
    public final Object e;

    /* JADX WARN: Code duplicated, block: B:15:0x0022  */
    /* JADX WARN: Code duplicated, block: B:16:0x0025  */
    public fg(bi0 bi0Var, ea eaVar, boolean z, boolean z2) {
        Object obj;
        super(bi0Var, eaVar);
        int i = bi0Var.a;
        Object obj2 = null;
        rm rmVar = bi0Var.c;
        if (i == 2) {
            if (z) {
                pm pmVar = rmVar.M;
                if (pmVar == null || (obj = pmVar.j) == rm.X) {
                }
                this.c = obj;
                if (z) {
                    pm pmVar2 = rmVar.M;
                } else {
                    pm pmVar3 = rmVar.M;
                }
            } else {
                rmVar.getClass();
            }
            Object obj3 = null;
            this.c = obj3;
            if (z) {
                pm pmVar4 = rmVar.M;
            } else {
                pm pmVar5 = rmVar.M;
            }
        } else {
            if (z) {
                pm pmVar6 = rmVar.M;
                if (pmVar6 == null || (obj = pmVar6.i) == rm.X) {
                }
                this.c = obj;
            } else {
                rmVar.getClass();
            }
            Object obj4 = null;
            this.c = obj4;
        }
        this.d = true;
        if (z2) {
            if (z) {
                pm pmVar7 = rmVar.M;
                if (pmVar7 != null && (obj = pmVar7.k) != rm.X) {
                    obj2 = obj;
                }
            } else {
                rmVar.getClass();
            }
        }
        this.e = obj2;
    }

    public final ao h(Object obj) {
        if (obj == null) {
            return null;
        }
        yn ynVar = tn.a;
        if (obj instanceof Transition) {
            return ynVar;
        }
        ao aoVar = tn.b;
        if (aoVar != null && aoVar.e(obj)) {
            return aoVar;
        }
        throw new IllegalArgumentException("Transition " + obj + " for fragment " + ((bi0) this.a).c + " is not a valid framework Transition or AndroidX Transition");
    }
}
