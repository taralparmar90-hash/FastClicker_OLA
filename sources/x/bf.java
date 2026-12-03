package x;

import android.content.ServiceConnection;

/* JADX INFO: loaded from: classes.dex */
public final class bf implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ ServiceConnection g;

    public /* synthetic */ bf(ServiceConnection serviceConnection, int i) {
        this.f = i;
        this.g = serviceConnection;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f) {
            case 0:
                this.g.onServiceConnected(hf.k, hf.h);
                break;
            default:
                this.g.onServiceDisconnected(hf.k);
                break;
        }
    }
}
