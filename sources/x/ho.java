package x;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class ho {
    public boolean b;
    public final Object a = new Object();
    public final ArrayList c = new ArrayList();

    public ho(sc scVar, lc lcVar) {
    }

    public final void a() {
        synchronized (this.a) {
            try {
                this.b = true;
                Iterator it = this.c.iterator();
                while (it.hasNext()) {
                    ((io) it.next()).a();
                }
                this.c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
