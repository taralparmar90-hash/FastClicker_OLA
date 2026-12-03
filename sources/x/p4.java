package x;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class p4 {
    public Object a;
    public final Object b;

    public p4(s4 s4Var) {
        this.b = s4Var;
    }

    public final void a() {
        Object obj = this.a;
        if (((BroadcastReceiver) obj) != null) {
            try {
                ((s4) this.b).p.unregisterReceiver((BroadcastReceiver) obj);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public final void b() {
        bi0 bi0Var = (bi0) this.a;
        ea eaVar = (ea) this.b;
        HashSet hashSet = bi0Var.e;
        if (hashSet.remove(eaVar) && hashSet.isEmpty()) {
            bi0Var.b();
        }
    }

    public abstract IntentFilter c();

    public abstract int d();

    public final boolean e() {
        int iC = th0.c(((bi0) this.a).c.J);
        int i = ((bi0) this.a).a;
        return iC == i || !(iC == 2 || i == 2);
    }

    public abstract void f();

    public final void g() {
        a();
        IntentFilter intentFilterC = c();
        if (intentFilterC == null || intentFilterC.countActions() == 0) {
            return;
        }
        if (((BroadcastReceiver) this.a) == null) {
            this.a = new oe0(3, this);
        }
        ((s4) this.b).p.registerReceiver((BroadcastReceiver) this.a, intentFilterC);
    }

    public p4(bi0 bi0Var, ea eaVar) {
        this.a = bi0Var;
        this.b = eaVar;
    }
}
