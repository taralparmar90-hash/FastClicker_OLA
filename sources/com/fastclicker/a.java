package com.fastclicker;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import x.gl;
import x.y10;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ServiceConnection {
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        y10.i = false;
        if (iBinder != null) {
            try {
                if (iBinder.pingBinder()) {
                    y10.h = IFastInput.Stub.asInterface(iBinder);
                    y10.e.execute(new gl(3, y10.h));
                }
            } catch (Throwable unused) {
                y10.h = null;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        y10.h = null;
        y10.i = false;
    }
}
