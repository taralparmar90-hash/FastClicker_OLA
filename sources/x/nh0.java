package x;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public final class nh0 implements Handler.Callback {
    public final /* synthetic */ aj0 a;

    public nh0(aj0 aj0Var) {
        this.a = aj0Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        aj0 aj0Var = this.a;
        th0.n(message.obj);
        synchronized (aj0Var.a) {
            th0.n(aj0Var.c);
            throw null;
        }
    }
}
