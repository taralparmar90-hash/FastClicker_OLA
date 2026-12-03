package x;

import android.content.Context;
import android.net.nsd.NsdManager;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;

/* JADX INFO: loaded from: classes.dex */
public final class i2 {
    public final NsdManager a;
    public final Context b;
    public final String c;
    public final h2 d;
    public boolean e;
    public boolean f;
    public String g;
    public final g2 h = new g2(this);

    public i2(Context context, String str, h2 h2Var) {
        this.b = context.getApplicationContext();
        this.a = (NsdManager) context.getApplicationContext().getSystemService("servicediscovery");
        this.c = str;
        this.d = h2Var;
    }

    public static boolean a(String str, int i) {
        try {
            ServerSocket serverSocket = new ServerSocket();
            try {
                serverSocket.bind(new InetSocketAddress(str, i), 1);
                serverSocket.close();
                return false;
            } catch (Throwable th) {
                try {
                    serverSocket.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
            return true;
        }
    }

    public final synchronized void b() {
        if (this.e) {
            return;
        }
        this.e = true;
        if (!this.f) {
            try {
                this.a.discoverServices(this.c, 1, this.h);
            } catch (Throwable unused) {
                this.e = false;
            }
        }
    }

    public final synchronized void c() {
        if (this.e) {
            this.e = false;
            if (this.f) {
                try {
                    this.a.stopServiceDiscovery(this.h);
                } catch (Throwable unused) {
                }
            }
        }
    }
}
