package androidx.lifecycle;

import com.fastclicker.link.core.LinkWire;
import x.bt;
import x.ft;
import x.ht;
import x.yf;
import x.yn0;
import x.zf;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultLifecycleObserverAdapter implements ft {
    public final yf a;
    public final ft b;

    public DefaultLifecycleObserverAdapter(yf yfVar, ft ftVar) {
        yn0.m(yfVar, "defaultLifecycleObserver");
        this.a = yfVar;
        this.b = ftVar;
    }

    @Override // x.ft
    public final void b(ht htVar, bt btVar) {
        int i = zf.a[btVar.ordinal()];
        yf yfVar = this.a;
        switch (i) {
            case 1:
            case 2:
            case LinkWire.F_ERROR /* 4 */:
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                yfVar.getClass();
                break;
            case LinkWire.F_EXIT /* 3 */:
                yfVar.a();
                break;
            case LinkWire.F_DESTROY /* 6 */:
                yfVar.getClass();
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        ft ftVar = this.b;
        if (ftVar != null) {
            ftVar.b(htVar, btVar);
        }
    }
}
