package x;

import android.os.IBinder;
import com.fastclicker.link.core.LinkRemoteProcess;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xt implements IBinder.DeathRecipient {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xt(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((LinkRemoteProcess) obj).lambda$new$0();
                break;
            default:
                ((au) obj).died();
                break;
        }
    }
}
