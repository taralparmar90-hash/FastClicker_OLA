package x;

import android.os.SystemClock;
import android.os.Trace;
import com.fastclicker.link.core.LinkWire;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class xi implements Runnable {
    public final /* synthetic */ int f;

    public /* synthetic */ xi(int i) {
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f) {
            case 0:
                try {
                    int i = ol0.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (ui.k != null) {
                        ui.a().c();
                        break;
                    }
                    return;
                } finally {
                    int i2 = ol0.a;
                    Trace.endSection();
                }
            case 1:
                try {
                    d60.b();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 2:
                d60.b();
                return;
            case LinkWire.F_EXIT /* 3 */:
                r50.a.post(new xi(5));
                return;
            case LinkWire.F_ERROR /* 4 */:
                n50.B();
                return;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                r50.c();
                return;
            case LinkWire.F_DESTROY /* 6 */:
                q50 q50Var = r50.h;
                if (q50Var != null) {
                    q50Var.s = SystemClock.uptimeMillis();
                    q50Var.invalidate();
                    return;
                }
                return;
            case 7:
                r50.b();
                return;
            case 8:
                w2 w2VarX = yn0.X("sh", "-c", "input keyevent 0 2>&1");
                v50.z = (w2VarX.g != 0 || ((String) w2VarX.h).contains("SecurityException")) ? 0 : 1;
                return;
            case 9:
                int iB = v50.B("service.adb.tcp.port");
                if (iB <= 0) {
                    iB = v50.B("persist.adb.tcp.port");
                }
                v50.m = iB;
                return;
            case LinkWire.IN_TAP /* 10 */:
                v50.t = v50.x(5555);
                return;
            case LinkWire.IN_TAP_DIRECT /* 11 */:
                try {
                    v50.w = !"true".equals(v50.L());
                    v50.f52x = true;
                    return;
                } finally {
                    v50.y.set(false);
                }
            case LinkWire.IN_SWIPE /* 12 */:
                y10.p();
                return;
        }
        while (true) {
            int iG = hf.g();
            if (iG <= 0) {
                synchronized (hf.class) {
                    hf.f = null;
                }
                return;
            }
            try {
                Socket socketE = hf.e(iG, 0);
                try {
                    socketE.setSoTimeout(2500);
                    DataInputStream dataInputStream = new DataInputStream(socketE.getInputStream());
                    DataOutputStream dataOutputStream = new DataOutputStream(socketE.getOutputStream());
                    byte b = dataInputStream.readByte();
                    int i3 = dataInputStream.readInt();
                    int i4 = dataInputStream.readInt();
                    try {
                        if (b == 1 && (i3 == 0 || i3 == 2000)) {
                            hf.d = i3;
                            if (hf.e == 0 || i4 == hf.e) {
                                hf.c();
                                while (true) {
                                    int i5 = 0;
                                    while (true) {
                                        try {
                                            dataInputStream.readByte();
                                            break;
                                        } catch (SocketTimeoutException e) {
                                            i5++;
                                            if (i5 >= 3) {
                                                throw e;
                                            }
                                            hf.b();
                                            Thread.sleep(700L);
                                        }
                                    }
                                }
                            } else {
                                try {
                                    dataOutputStream.writeByte(2);
                                    dataOutputStream.flush();
                                } catch (IOException unused2) {
                                }
                            }
                            hf.b();
                            Thread.sleep(700L);
                        }
                        Thread.sleep(700L);
                    } catch (InterruptedException unused3) {
                        return;
                    }
                    hf.b();
                    socketE.close();
                } catch (Throwable th) {
                    try {
                        socketE.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable unused4) {
                hf.b();
            }
        }
    }
}
