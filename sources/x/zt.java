package x;

import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zt implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ zt(Object obj, int i, Object obj2) {
        this.f = i;
        this.g = obj;
        this.h = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        Object obj = this.h;
        Object obj2 = this.g;
        switch (i) {
            case 0:
                au auVar = (au) obj2;
                IBinder iBinder = (IBinder) obj;
                Iterator it = auVar.a.iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(auVar.b, iBinder);
                }
                break;
            default:
                zr zrVar = (zr) obj;
                try {
                    try {
                        ((Runnable) obj2).run();
                    } catch (RuntimeException unused) {
                        zrVar.getClass();
                        int i2 = ee0.g;
                    }
                } catch (RuntimeException unused2) {
                    return;
                }
                break;
        }
    }
}
