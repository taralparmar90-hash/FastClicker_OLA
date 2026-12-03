package x;

import android.content.ComponentName;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import java.util.HashSet;
import moe.shizuku.server.IShizukuServiceConnection;

/* JADX INFO: loaded from: classes.dex */
public final class au extends IShizukuServiceConnection.Stub {
    public static final Handler d = new Handler(Looper.getMainLooper());
    public final ComponentName b;
    public final HashSet a = new HashSet();
    public boolean c = false;

    public au(x40 x40Var) {
        this.b = x40Var.a;
    }

    @Override // moe.shizuku.server.IShizukuServiceConnection
    public final void connected(IBinder iBinder) {
        d.post(new zt(this, 0, iBinder));
        try {
            iBinder.linkToDeath(new xt(1, this), 0);
        } catch (RemoteException unused) {
        }
    }

    @Override // moe.shizuku.server.IShizukuServiceConnection
    public final void died() {
        if (this.c) {
            return;
        }
        this.c = true;
        d.post(new kc(7, this));
    }
}
