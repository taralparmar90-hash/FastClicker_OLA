package androidx.activity;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import x.bn;
import x.ct;
import x.ht;
import x.jn;
import x.r20;
import x.s20;
import x.u20;
import x.w20;
import x.x6;
import x.y20;
import x.yn0;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final Runnable a;
    public final x6 b = new x6();
    public bn c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public b(Runnable runnable) {
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            this.d = i >= 34 ? w20.a.a(new r20(this, 0), new r20(this, 1), new s20(this, 0), new s20(this, 1)) : u20.a.a(new s20(this, 2));
        }
    }

    public final void a(ht htVar, bn bnVar) {
        yn0.m(bnVar, "onBackPressedCallback");
        androidx.lifecycle.a aVarH = htVar.h();
        if (aVarH.q == ct.f) {
            return;
        }
        bnVar.b.add(new OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(this, aVarH, bnVar));
        d();
        bnVar.c = new y20(0, this);
    }

    public final void b() {
        Object objPrevious;
        x6 x6Var = this.b;
        x6Var.getClass();
        ListIterator listIterator = x6Var.listIterator(x6Var.h);
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((bn) objPrevious).a);
        bn bnVar = (bn) objPrevious;
        this.c = null;
        if (bnVar == null) {
            Runnable runnable = this.a;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        jn jnVar = bnVar.d;
        jnVar.y(true);
        if (jnVar.h.a) {
            jnVar.N();
        } else {
            jnVar.g.b();
        }
    }

    public final void c(boolean z) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.e;
        if (onBackInvokedDispatcher == null || (onBackInvokedCallback = this.d) == null) {
            return;
        }
        u20 u20Var = u20.a;
        if (z && !this.f) {
            u20Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f = true;
        } else {
            if (z || !this.f) {
                return;
            }
            u20Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f = false;
        }
    }

    public final void d() {
        boolean z = this.g;
        x6 x6Var = this.b;
        boolean z2 = false;
        if (!(x6Var instanceof Collection) || !x6Var.isEmpty()) {
            Iterator<E> it = x6Var.iterator();
            while (it.hasNext()) {
                if (((bn) it.next()).a) {
                    z2 = true;
                    break;
                }
            }
        }
        this.g = z2;
        if (z2 == z || Build.VERSION.SDK_INT < 33) {
            return;
        }
        c(z2);
    }
}
