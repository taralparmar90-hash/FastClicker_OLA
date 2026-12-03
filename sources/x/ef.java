package x;

import android.os.IBinder;
import com.fastclicker.IFastInput;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

/* JADX INFO: loaded from: classes.dex */
public final class ef extends IFastInput.Stub {
    public final Object a = new Object();
    public Socket b;
    public DataInputStream c;
    public DataOutputStream d;

    public final boolean a(int[] iArr, int i) {
        synchronized (this.a) {
            for (int i2 = 0; i2 < 2; i2++) {
                if (!b()) {
                    return false;
                }
                try {
                    try {
                        this.d.writeByte(i);
                        for (int i3 : iArr) {
                            this.d.writeInt(i3);
                        }
                        this.d.flush();
                        return this.c.readByte() == 1;
                    } catch (IOException unused) {
                        this.b = null;
                    }
                } catch (Throwable unused2) {
                    Socket socket = this.b;
                    if (socket != null) {
                        socket.close();
                    }
                    this.b = null;
                }
            }
            return false;
        }
    }

    @Override // com.fastclicker.IFastInput.Stub, android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    public final boolean b() {
        try {
            try {
                Socket socket = this.b;
                if (socket != null && socket.isConnected() && !this.b.isClosed()) {
                    return true;
                }
                Socket socketE = hf.e(hf.g(), 2);
                socketE.setSoTimeout(4000);
                this.c = new DataInputStream(socketE.getInputStream());
                this.d = new DataOutputStream(socketE.getOutputStream());
                if (this.c.readByte() != 1) {
                    socketE.close();
                    return false;
                }
                this.c.readInt();
                this.c.readInt();
                this.b = socketE;
                return true;
            } catch (Throwable unused) {
                Socket socket2 = this.b;
                if (socket2 != null) {
                    socket2.close();
                }
                this.b = null;
                return false;
            }
        } catch (IOException unused2) {
            this.b = null;
            return false;
        }
    }

    @Override // com.fastclicker.IFastInput
    public final void destroy() {
        try {
            Socket socket = this.b;
            if (socket != null) {
                socket.close();
            }
        } catch (IOException unused) {
        }
        this.b = null;
    }

    @Override // com.fastclicker.IFastInput
    public final boolean ping() {
        return a(new int[0], 13);
    }

    @Override // com.fastclicker.IFastInput
    public final boolean swipe(int i, int i2, int i3, int i4, int i5) {
        return a(new int[]{i, i2, i3, i4, i5}, 12);
    }

    @Override // com.fastclicker.IFastInput
    public final boolean tap(int i, int i2) {
        return a(new int[]{i, i2}, 10);
    }

    @Override // com.fastclicker.IFastInput
    public final boolean tapDirect(int i, int i2) {
        return a(new int[]{i, i2}, 11);
    }
}
