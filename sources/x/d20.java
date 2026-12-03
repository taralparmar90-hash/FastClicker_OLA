package x;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final class d20 {
    public final /* synthetic */ int a;
    public final AtomicReference b;

    public d20(int i) {
        this.a = i;
        if (i != 1) {
            this.b = new AtomicReference();
        } else {
            this.b = new AtomicReference();
        }
    }

    public static boolean c(List list, CharSequence charSequence, h20 h20Var, Predicate predicate) {
        boolean zTest;
        if (list != null) {
            Iterator it = list.iterator();
            zTest = false;
            while (it.hasNext()) {
                CharSequence charSequence2 = (CharSequence) it.next();
                if (charSequence2 != null) {
                    String string = charSequence2.toString();
                    if (predicate.test(string)) {
                        return false;
                    }
                    if (!zTest) {
                        zTest = h20Var.test(string);
                    }
                }
            }
        } else {
            zTest = false;
        }
        if (charSequence == null) {
            return zTest;
        }
        String string2 = charSequence.toString();
        if (predicate.test(string2)) {
            return false;
        }
        return zTest || h20Var.test(string2);
    }

    public final boolean a(ze0 ze0Var) {
        if (ze0Var != null) {
            AtomicReference atomicReference = this.b;
            while (!atomicReference.compareAndSet(ze0Var, null)) {
                if (atomicReference.get() != ze0Var) {
                }
            }
            return true;
        }
        return false;
    }

    public final void b() {
        AtomicReference atomicReference = this.b;
        switch (this.a) {
            case 0:
                atomicReference.set(null);
                break;
            default:
                atomicReference.set(null);
                break;
        }
    }

    public final void d(c20 c20Var) {
        AtomicReference atomicReference = this.b;
        while (!atomicReference.compareAndSet(c20Var, null)) {
            if (atomicReference.get() != c20Var) {
                return;
            }
        }
        c20Var.d.run();
    }
}
