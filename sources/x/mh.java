package x;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class mh implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;

    public /* synthetic */ mh(Object obj, boolean z, int i) {
        this.f = i;
        this.h = obj;
        this.g = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f) {
            case 0:
                ((nh) ((fh) this.h).g).g = this.g;
                return;
            default:
                try {
                    v50.E((Context) this.h, this.g);
                    while (v50.j) {
                        boolean z = v50.k;
                        v50.j = false;
                        v50.k = false;
                        v50.E((Context) this.h, z);
                    }
                    v50.i.set(false);
                    return;
                } catch (Throwable th) {
                    v50.i.set(false);
                    throw th;
                }
        }
    }
}
