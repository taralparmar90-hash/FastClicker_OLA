package x;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public final class h8 implements Handler.Callback {
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            th0.n(message.obj);
            throw null;
        }
        if (i != 1) {
            return false;
        }
        th0.n(message.obj);
        throw null;
    }
}
